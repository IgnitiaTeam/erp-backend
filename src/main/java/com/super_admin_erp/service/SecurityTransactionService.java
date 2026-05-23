package com.super_admin_erp.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.super_admin_erp.dto.EmdConversionPayload; // ASSUMED new DTO for conversion
import com.super_admin_erp.dto.SecurityTransactionDTO;
import com.super_admin_erp.dto.SecurityTransactionReturnDTO;
import com.super_admin_erp.exceptions.DuplicateFieldException;
import com.super_admin_erp.model.EmdDeposit;
import com.super_admin_erp.model.FinancialYear;
import com.super_admin_erp.model.SecurityDeposit;
import com.super_admin_erp.model.SecurityDepositId;
import com.super_admin_erp.repository.CustomerMasterRepository;
import com.super_admin_erp.repository.EmdDepositRepository;
import com.super_admin_erp.repository.SecurityDepositRepository;

@Service
public class SecurityTransactionService {

    @Autowired
    private EmdDepositRepository emdRepository;

    @Autowired
    private SecurityDepositRepository securityRepository;
    
    @Autowired
    private FinancialYearService financialYearService;

    @Autowired
    private CustomerMasterRepository customerRepository; // Kept but unused in logic below

    @Autowired
    private ModelMapper modelMapper;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // ----------------------------------------------------------------------------------
    //                         DEPOSIT FLOW METHOD (UNIFIED ENTRY POINT)
    // ----------------------------------------------------------------------------------

    @Transactional
    public SecurityTransactionDTO saveDeposit(SecurityTransactionDTO dto) {

        if (dto.getDepositCategory() == 0) {
            // Category 0: EMD DEPOSIT
            return saveEmdDeposit(dto);
        } else if (dto.getDepositCategory() == 1) {
            // Category 1: SECURITY DEPOSIT
            return saveSecurityDeposit(dto);
        } else {
            throw new IllegalArgumentException("Invalid deposit category: " + dto.getDepositCategory());
        }
    }
    
    // ----------------------------------------------------------------------------------
    //                         RETURN FLOW METHOD (UNIFIED ENTRY POINT)
    // ----------------------------------------------------------------------------------

    /**
     * Fetches all deposits (regardless of status) for the main grid.
     * The grid itself should filter by status "Active" to show returnable items.
     * @param category 0 for EMD, 1 for Security
     * @return List of SecurityTransactionDTOs matching the frontend payload structure.
     */
    public List<SecurityTransactionDTO> getActiveDepositsForReturn(Integer category) {
        if (category == null || (category != 0 && category != 1)) {
            return Collections.emptyList();
        }

        // Define the statuses the frontend grid needs to display
        List<String> statuses = List.of("Active", "Returned", "Converted"); 

        if (category == 0) {
            // ⚠️ ASSUMPTION: EmdDepositRepository has findByStatusInIgnoreCase(Collection<String> statuses)
            List<EmdDeposit> emdEntities = emdRepository.findByStatusInIgnoreCase(statuses);
            
            return emdEntities.stream()
                    .map(this::mapEmdEntityToDto)
                    .collect(Collectors.toList());

        } else { // category == 1
            // ⚠️ ASSUMPTION: SecurityDepositRepository has findByStatusInIgnoreCase(Collection<String> statuses)
            List<SecurityDeposit> securityEntities = securityRepository.findByStatusInIgnoreCase(statuses);
            
            return securityEntities.stream()
                    .map(this::mapSecurityEntityToDto)
                    .collect(Collectors.toList());
        }
    }

    /**
     * Processes the standard return/cancellation of an EMD or Security Deposit.
     * Updated to handle simplified return payload (returnAmount is optional).
     */
 // File: com.super_admin_erp.service.SecurityTransactionService.java

    @Transactional
    public void processReturn(SecurityTransactionReturnDTO returnDTO) {
        
        // 1. Validate mandatory fields provided by the frontend (Original ID, Category, Date)
        if (returnDTO.getOriginalTransactionId() == null || returnDTO.getOriginalTransactionId().trim().isEmpty() ||
            returnDTO.getCancellationDate() == null ||
            returnDTO.getDepositCategory() == null) {
            
            throw new IllegalArgumentException("Missing required fields (Original ID, Return Date, or Deposit Category) for return processing.");
        }

        // 2. Generate/Default Missing Data
        String originalTxId = returnDTO.getOriginalTransactionId();
        LocalDate cancellationDate = returnDTO.getCancellationDate();
        BigDecimal returnAmount = returnDTO.getReturnAmount(); // Kept, as it's optional/null
        String returnRemark = Optional.ofNullable(returnDTO.getRemark()).orElse(""); 
        
        // --- GENERATE RETURN REFERENCE NUMBER (Formerly required as transactionId) ---
        // This honors the frontend requirement to only send date/remark
        String returnRefNo = generateUniqueReturnReference(originalTxId); 
        
        // --- DEFAULT RETURN MODE (Formerly required) ---
        String returnMode = Optional.ofNullable(returnDTO.getReturnMode())
                                  .filter(mode -> !mode.trim().isEmpty())
                                  .orElse("SYSTEM DEFAULT/INTERNAL"); 
        
        // 3. Route to the specific return processing method based on category
        if (returnDTO.getDepositCategory() == 0) {
            // Category 0: EMD RETURN
            processEmdReturn(originalTxId, returnRefNo, returnAmount, cancellationDate, returnMode, returnRemark);
            
        } else if (returnDTO.getDepositCategory() == 1) {
            // Category 1: SECURITY RETURN 
            
            // --- SECURITY SPECIFIC VALIDATION ---
            if (returnDTO.getPoNumber() == null || returnDTO.getPoNumber().trim().isEmpty()) {
                throw new IllegalArgumentException("PO Number is required for Security Deposit return processing (Category 1).");
            }
            
            processSecurityReturn(returnDTO.getPoNumber(), originalTxId, returnRefNo, returnAmount, cancellationDate, returnMode, returnRemark);
            
        } else {
            throw new IllegalArgumentException("Invalid deposit category: " + returnDTO.getDepositCategory());
        }
    }

    // NOTE: You must also add the necessary imports: java.util.UUID;
    
    /**
     * Generates a unique return reference number for the new return transaction.
     * @param originalTxId The ID of the original deposit for context.
     * @return A unique String reference.
     */
    private String generateUniqueReturnReference(String originalTxId) {
        // Generates a reference like: RET-20251014-000006-A3B4C5
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        
        // Use part of the original ID for traceability
        String txIdPart = originalTxId.substring(0, Math.min(originalTxId.length(), 6));
        
        // Use a short UUID segment for uniqueness
        String uniqueIdPart = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        
        return "RET-" + datePart + "-" + txIdPart + "-" + uniqueIdPart;
    }
    
    // ----------------------------------------------------------------------------------
    //                         EMD CONVERSION FLOW (NEW)
    // ----------------------------------------------------------------------------------

    /**
     * Converts an Active EMD Deposit (BG/FDR) into a new Active Security Deposit.
     * The original EMD is marked as 'Converted'.
     * @param payload The conversion details.
     */
    @Transactional
    public void convertEmdToSecurity(EmdConversionPayload payload) {

        // 1. Validate mandatory conversion fields
        if (payload.getOriginalTransactionId() == null || payload.getOriginalTransactionId().trim().isEmpty() ||
            payload.getNewPoNumber() == null || payload.getNewPoNumber().trim().isEmpty() ||
            payload.getNewInstrumentNo() == null || payload.getNewInstrumentNo().trim().isEmpty() ||
            payload.getConversionDate() == null) {
            
            throw new IllegalArgumentException("Missing required fields (Original ID, New PO Number, New Instrument No, or Conversion Date) for EMD conversion.");
        }

        // 2. Fetch the original EMD transaction and validate its status
        // ASSUMING originalTransactionId is the primary key (or a unique key).
        // FIX/CLARIFICATION: Use findById and filter/check status explicitly
        EmdDeposit originalEmd = emdRepository.findById(payload.getOriginalTransactionId())
            .orElseThrow(() -> new IllegalArgumentException("EMD Deposit not found for ID: " + payload.getOriginalTransactionId()));

        if (!"Active".equalsIgnoreCase(originalEmd.getStatus())) {
             throw new IllegalStateException("EMD Deposit ID: " + payload.getOriginalTransactionId() + " has status: " + originalEmd.getStatus() + ". Only 'Active' deposits can be converted.");
        }

        // 3. Validation: Check if the original deposit mode is convertible (BG or FDR)
        String emdMode = originalEmd.getDepositMode().toUpperCase();
        if (!("BG".equals(emdMode) || "FDR".equals(emdMode))) {
            throw new IllegalStateException("EMD with mode " + emdMode + " is not eligible for conversion to Security Deposit.");
        }
        
        // 4. Fetch the Customer Name (Using customerRepository)
        String customerName = customerRepository.findById(originalEmd.getCustomerId())
            .map(customer -> customer.getCustomerName())
            .orElseThrow(() -> new IllegalArgumentException("Customer not found for ID: " + originalEmd.getCustomerId()));


        // 5. Create the new Security Deposit record
        SecurityDepositId newSecurityId = new SecurityDepositId(payload.getNewPoNumber(), payload.getNewInstrumentNo());

        if (securityRepository.existsById(newSecurityId)) {
            throw new DuplicateFieldException("Security Deposit for PO '" + payload.getNewPoNumber() +
                                             "' and Instrument No. '" + payload.getNewInstrumentNo() + "' already exists.");
        }

        // --- MAPPING/DUPLICATION ---
        SecurityDeposit newSecurity = SecurityDeposit.builder()
            .id(newSecurityId) 
            .customerId(originalEmd.getCustomerId())
            .customerName(customerName) // <-- Use the fetched customerName
            .depositAmount(originalEmd.getDepositAmount()) 
            .depositMode(originalEmd.getDepositMode()) 
            
            // Use instrument details from the EMD
            .issuedDate(originalEmd.getIssuedDate()) 
            .issuingBranch(originalEmd.getIssuingBranch())
            // For BG/FDR, the bank name is stored in guarantorBank
            .guarantorBank(originalEmd.getGuarantorBank()) 
            .tenureDate(originalEmd.getTenureDate())
            .interestRate(originalEmd.getInterestRate())
            
            // New Security-specific fields
            .poDate(null) // PO Date is typically new/separate, kept as null
            .status("Active")
            .cancellationDate(null)
            .build();

        securityRepository.save(newSecurity);

        // 6. Update/Cancel the original EMD record
        originalEmd.setStatus("Converted"); 
        originalEmd.setCancellationDate(payload.getConversionDate());
        originalEmd.setReturnRemark(Optional.ofNullable(payload.getRemark()).orElse("") + 
                                   " | Converted to Security Deposit (PO: " + payload.getNewPoNumber() + ", Key: " + payload.getNewInstrumentNo() + ")");
        
        // Clear return fields as it's a conversion, not a return
        originalEmd.setReturnReferenceNo(null);
        originalEmd.setReturnAmount(null);
        originalEmd.setReturnMode(null);

        emdRepository.save(originalEmd);
    }

    // ----------------------------------------------------------------------------------
    //                         PRIVATE RETURN FLOW IMPLEMENTATION (MODIFIED)
    // ----------------------------------------------------------------------------------

    private void processEmdReturn(String originalTxId, String returnRefNo, BigDecimal returnAmount, LocalDate cancellationDate, String returnMode, String returnRemark) {
        
        // 1. Check for duplicate return reference
        if (emdRepository.existsByReturnReferenceNo(returnRefNo)) {
            throw new DuplicateFieldException("The return reference number '" + returnRefNo + "' is already in use for an EMD return.");
        }
        
        // 2. Fetch the original deposit record
        EmdDeposit emd = emdRepository.findByOriginalTransactionIdAndStatusIgnoreCase(originalTxId, "Active")
            .orElseThrow(() -> new IllegalArgumentException("Active EMD Deposit not found for ID: " + originalTxId));

        // 3. Determine Final Return Amount (MODIFIED for simplified return)
        BigDecimal finalReturnAmount = (returnAmount != null) ? returnAmount : emd.getDepositAmount(); 
        
        // 4. Validate Return Amount
        if (finalReturnAmount.compareTo(emd.getDepositAmount()) > 0) {
             throw new IllegalArgumentException("Return Amount (" + finalReturnAmount + ") cannot exceed the Original Deposit Amount (" + emd.getDepositAmount() + ") for EMD Deposit.");
        }
        
        // 5. Apply Return Updates 
        emd.setStatus("Returned");
        emd.setCancellationDate(cancellationDate);
        emd.setReturnAmount(finalReturnAmount); 
        emd.setReturnReferenceNo(returnRefNo);
        emd.setReturnMode(returnMode);      
        emd.setReturnRemark(returnRemark);  

        // 6. Save/Update
        emdRepository.save(emd);
    }

    private void processSecurityReturn(String poNumber, String originalTxId, String returnRefNo, BigDecimal returnAmount, LocalDate cancellationDate, String returnMode, String returnRemark) {
        
        // 1. Check for duplicate return reference
        if (securityRepository.existsByReturnReferenceNo(returnRefNo)) {
            throw new DuplicateFieldException("The return reference number '" + returnRefNo + "' is already in use for a Security return.");
        }
        
        // 2. Fetch the original deposit record using the COMPOSITE KEY and Status
        SecurityDepositId id = new SecurityDepositId(poNumber, originalTxId);
        
        SecurityDeposit security = securityRepository.findById(id)
            .filter(sec -> "Active".equalsIgnoreCase(sec.getStatus())) // Filter by Active status
            .orElseThrow(() -> new IllegalArgumentException("Active Security Deposit not found for PO/Instrument ID: " + poNumber + "/" + originalTxId));

        // 3. Determine Final Return Amount (MODIFIED for simplified return)
        BigDecimal finalReturnAmount = (returnAmount != null) ? returnAmount : security.getDepositAmount(); 

        // 4. Validate Return Amount
        if (finalReturnAmount.compareTo(security.getDepositAmount()) > 0) {
            throw new IllegalArgumentException("Return Amount (" + finalReturnAmount + ") cannot exceed the Original Deposit Amount (" + security.getDepositAmount() + ") for Security Deposit.");
        }
        
        // 5. Apply Return Updates 
        security.setStatus("Returned");
        security.setCancellationDate(cancellationDate);
        security.setReturnAmount(finalReturnAmount); 
        security.setReturnReferenceNo(returnRefNo);
        security.setReturnMode(returnMode);      
        security.setReturnRemark(returnRemark);  
        
        // 6. Save/Update
        securityRepository.save(security);
    }

    // ----------------------------------------------------------------------------------
    //                         PRIVATE DEPOSIT FLOW IMPLEMENTATION (EXISTING + CC/Online Logic Confirmed)
    // ----------------------------------------------------------------------------------

    private SecurityTransactionDTO saveEmdDeposit(SecurityTransactionDTO dto) {
        if (emdRepository.existsByOriginalTransactionId(dto.getTransactionId())) { // Check by Txn ID, not Bid No. for consistency
            throw new DuplicateFieldException("EMD Deposit with Transaction ID '" + dto.getTransactionId() + "' already exists.");
        }

        EmdDeposit emd = mapDtoToEmdEntity(dto);
        emdRepository.save(emd);

        return dto;
    }

    /** MAPPING: Maps the unified DTO to the EMD-specific Entity. */
    private EmdDeposit mapDtoToEmdEntity(SecurityTransactionDTO dto) {

        LocalDate bidDate = (dto.getBidDate() != null && !dto.getBidDate().isEmpty())
                                     ? LocalDate.parse(dto.getBidDate(), DATE_FORMATTER) : null;
        LocalDate issuedDate = (dto.getIssuedDate() != null && !dto.getIssuedDate().isEmpty())
                                     ? LocalDate.parse(dto.getIssuedDate(), DATE_FORMATTER) : null;
        LocalDate tenureDate = (dto.getTenure() != null && !dto.getTenure().isEmpty())
                                     ? LocalDate.parse(dto.getTenure(), DATE_FORMATTER) : null;

        String depositMode = dto.getDepositMode().toUpperCase();

        String beneficiaryBank = null;
        String guarantorBank = null;
        String onlineSubMode = null; 

        if ("ONLINE".equals(depositMode)) {
            beneficiaryBank = dto.getBankName();
            onlineSubMode = dto.getAccountNo(); // 'RTGS/NEFT' or 'Credit/Debit Card'
        } else { // BG, FDR, DD Modes (Instruments)
            guarantorBank = dto.getBankName();
        }

        return EmdDeposit.builder()
            .bidNo(dto.getBidNo())
            .originalTransactionId(dto.getTransactionId())
            .bidDate(bidDate)
            .customerId(dto.getCustomerId())
//            .customerName(dto.getCustomerName()) // Assuming customerName is set in controller or entity
            .depositAmount(BigDecimal.valueOf(dto.getDepositAmount()))
            .depositMode(depositMode)
            .instrumentId(dto.getInstrumentNo()) // For CC/Debit Card, this is the card no. For others, the instrument no.
            .issuedDate(issuedDate)
            .issuingBranch(dto.getIssuingBranch())

            .beneficiaryBankName(beneficiaryBank)
            .guarantorBank(guarantorBank)

            .tenureDate(tenureDate)
            .interestRate(depositMode.equals("FDR") && dto.getInterestRate() != null
                            ? BigDecimal.valueOf(dto.getInterestRate()) : null)

            .onlineSubMode(onlineSubMode)
            .status(dto.getStatus() != null ? dto.getStatus() : "Active")
            .cancellationDate(null)
            .build();
    }

    private SecurityTransactionDTO saveSecurityDeposit(SecurityTransactionDTO dto) {

        SecurityDepositId id = new SecurityDepositId(dto.getPoNumber(), dto.getInstrumentNo());

        if (securityRepository.existsById(id)) {
            throw new DuplicateFieldException("Security Deposit for PO '" + dto.getPoNumber() +
                                             "' and Instrument No. '" + dto.getInstrumentNo() + "' already exists.");
        }

        SecurityDeposit security = mapDtoToSecurityEntity(dto, id);
        securityRepository.save(security);

        return dto;
    }

    /** MAPPING: Maps the unified DTO to the Security-specific Entity, using the composite key. */
    private SecurityDeposit mapDtoToSecurityEntity(SecurityTransactionDTO dto, SecurityDepositId id) {

        LocalDate poDate = (dto.getPoDate() != null && !dto.getPoDate().isEmpty())
                                     ? LocalDate.parse(dto.getPoDate(), DATE_FORMATTER) : null;
        LocalDate issuedDate = (dto.getIssuedDate() != null && !dto.getIssuedDate().isEmpty())
                                     ? LocalDate.parse(dto.getIssuedDate(), DATE_FORMATTER) : null;
        LocalDate tenureDate = (dto.getTenure() != null && !dto.getTenure().isEmpty())
                                     ? LocalDate.parse(dto.getTenure(), DATE_FORMATTER) : null;

        String depositMode = dto.getDepositMode().toUpperCase();

        String guarantorBank = null;

        if (!"ONLINE".equals(depositMode)) {
            guarantorBank = dto.getBankName();
        }

        return SecurityDeposit.builder()
            .id(id) 
            .poDate(poDate)
            .customerId(dto.getCustomerId())
            .customerName(dto.getCustomerName())
            .depositAmount(BigDecimal.valueOf(dto.getDepositAmount()))
            .depositMode(depositMode)
            .issuedDate(issuedDate)
            .issuingBranch(dto.getIssuingBranch())
            .guarantorBank(guarantorBank)

            .tenureDate(tenureDate)
            .interestRate(depositMode.equals("FDR") && dto.getInterestRate() != null
                            ? BigDecimal.valueOf(dto.getInterestRate()) : null)
            .status(dto.getStatus() != null ? dto.getStatus() : "Active")
            .cancellationDate(null)
            .build();
    }
    
    // ----------------------------------------------------------------------------------
    //                         PRIVATE MAPPING HELPERS FOR RETURN FLOW (EXISTING)
    // ----------------------------------------------------------------------------------

    /** MAPPING: Maps the EMD-specific Entity to the unified DTO. */
    private SecurityTransactionDTO mapEmdEntityToDto(EmdDeposit emd) {
        SecurityTransactionDTO dto = modelMapper.map(emd, SecurityTransactionDTO.class);

        dto.setDepositCategory(0); 
        dto.setTransactionId(emd.getOriginalTransactionId()); 
        dto.setInstrumentNo(emd.getInstrumentId()); 
        dto.setTenure(emd.getTenureDate() != null ? emd.getTenureDate().format(DATE_FORMATTER) : null);
        
        if (emd.getDepositMode().equalsIgnoreCase("ONLINE")) {
            dto.setBankName(emd.getBeneficiaryBankName()); 
            dto.setAccountNo(emd.getOnlineSubMode()); 
        } else {
            dto.setBankName(emd.getGuarantorBank());
            dto.setAccountNo(null);
        }

        dto.setBidDate(emd.getBidDate() != null ? emd.getBidDate().format(DATE_FORMATTER) : null);
        dto.setIssuedDate(emd.getIssuedDate() != null ? emd.getIssuedDate().format(DATE_FORMATTER) : null);
        dto.setDepositAmount(emd.getDepositAmount() != null ? emd.getDepositAmount().doubleValue() : null);
        dto.setInterestRate(emd.getInterestRate() != null ? emd.getInterestRate().doubleValue() : null);

        dto.setReturnReferenceNo(emd.getReturnReferenceNo());
        dto.setReturnAmount(emd.getReturnAmount() != null ? emd.getReturnAmount().doubleValue() : null);
        dto.setCancellationDate(emd.getCancellationDate() != null ? emd.getCancellationDate().format(DATE_FORMATTER) : null);
        dto.setReturnMode(emd.getReturnMode());
        dto.setReturnRemark(emd.getReturnRemark()); 

        return dto;
    }

    /** MAPPING: Maps the Security-specific Entity to the unified DTO. */
    private SecurityTransactionDTO mapSecurityEntityToDto(SecurityDeposit sec) {
        SecurityTransactionDTO dto = modelMapper.map(sec, SecurityTransactionDTO.class);
        
        dto.setDepositCategory(1); 

        dto.setPoNumber(sec.getId().getPoNumber());
        dto.setInstrumentNo(sec.getId().getInstrumentId());
        dto.setTransactionId(sec.getId().getInstrumentId()); 

        dto.setBankName(sec.getGuarantorBank()); 
        
        dto.setPoDate(sec.getPoDate() != null ? sec.getPoDate().format(DATE_FORMATTER) : null);
        dto.setIssuedDate(sec.getIssuedDate() != null ? sec.getIssuedDate().format(DATE_FORMATTER) : null);
        dto.setTenure(sec.getTenureDate() != null ? sec.getTenureDate().format(DATE_FORMATTER) : null);
        dto.setDepositAmount(sec.getDepositAmount() != null ? sec.getDepositAmount().doubleValue() : null);
        dto.setInterestRate(sec.getInterestRate() != null ? sec.getInterestRate().doubleValue() : null);
        
        dto.setBidNo(null);
        dto.setBidDate(null);
        dto.setAccountNo(null);

        dto.setReturnReferenceNo(sec.getReturnReferenceNo());
        dto.setReturnAmount(sec.getReturnAmount() != null ? sec.getReturnAmount().doubleValue() : null);
        dto.setCancellationDate(sec.getCancellationDate() != null ? sec.getCancellationDate().format(DATE_FORMATTER) : null);
        dto.setReturnMode(sec.getReturnMode());
        dto.setReturnRemark(sec.getReturnRemark()); 

        return dto;
    }
    
//  [[[[[[[[[[[[[[[[[[[[[[[new code 06/03/2026]]]]]]]]]]]]]]]]]]]]]]]
    
    public List<SecurityTransactionDTO> getActiveDepositsForReturnByFy(
        Integer category,
        String financialYear) {

    if (category == null || (category != 0 && category != 1)) {
        return Collections.emptyList();
    }

    // ✅ Get FY from DB
    FinancialYear fy = financialYearService.getByDisplayName(financialYear);

    List<String> statuses = List.of("Active", "Returned", "Converted");

    if (category == 0) {

        List<EmdDeposit> emds =
                emdRepository.findByStatusInAndIssuedDateBetween(
                        statuses,
                        fy.getStartDate(),
                        fy.getEndDate()
                );

        return emds.stream()
                .map(this::mapEmdEntityToDto)
                .toList();

    } else {

        List<SecurityDeposit> secs =
                securityRepository.findByStatusInAndIssuedDateBetween(
                        statuses,
                        fy.getStartDate(),
                        fy.getEndDate()
                );

        return secs.stream()
                .map(this::mapSecurityEntityToDto)
                .toList();
    }
}
}