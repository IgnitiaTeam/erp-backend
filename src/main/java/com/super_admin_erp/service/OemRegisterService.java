package com.super_admin_erp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.OemRegisterDto;
import com.super_admin_erp.dto.OemRegisterResponseDto;
import com.super_admin_erp.model.Vendor;
import com.super_admin_erp.model.VendorContacts;
import com.super_admin_erp.model.OemContacts;
import com.super_admin_erp.model.Oem;
import com.super_admin_erp.repository.OemContactRepository;
import com.super_admin_erp.repository.OemRepository;

import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class OemRegisterService {
	
	@Autowired
	 private  OemRepository repository;
	 
	@Autowired
	 private  OemContactRepository contactRepository;

	    public OemRegisterResponseDto saveOemDto(OemRegisterDto dto) {
	    	
	        Oem oem = new Oem();
	        oem.setName(dto.name);
	        oem.setAddress1(dto.address1);
	        oem.setAddress2(dto.address2);
	        oem.setPhone(dto.phone);
	        oem.setState(dto.state);
	        oem.setDistrict(dto.district);
	        oem.setPincode(dto.pincode);
	        oem.setEmail(dto.email);
	        oem.setPan(dto.pan);
	        oem.setGstin(dto.gstin);

	        String lastId = repository.findLastOemId();
	  		    int startId  = (lastId != null) ? Integer.parseInt(lastId.substring(1)) + 1 : 1;
	  		    AtomicInteger nextId = new AtomicInteger(startId);
	  		    oem.setOemId("O" + nextId);

	       
	        
	        
	        List<OemContacts> contacts = new ArrayList<>();
	        String lastContactId = contactRepository.findLastOemContactId();
  		    int startContactId  = (lastContactId != null) ? Integer.parseInt(lastContactId.substring(2)) + 1 : 1;
  		    AtomicInteger nextContactId = new AtomicInteger(startContactId);
  		    
	        OemContacts contact = new OemContacts();
	        for (OemRegisterDto.OemContactDTO c : dto.contacts) {
	        	
	            
	            contact.setName(c.name);
	            contact.setDesignation(c.designation);
	            contact.setEmail(c.email);
	            contact.setNumber(c.number);
	            contact.setOem(oem);
	
	            contact.setOemPersonId(("OC" + nextContactId.getAndIncrement()));
              
	            contacts.add(contact);
	        }
	        
	        

	        oem.setContacts(contacts);
	        Oem saved = repository.save(oem);

	        // Convert to response DTO
	        OemRegisterResponseDto response = new OemRegisterResponseDto();
	        response.id = saved.getOemId();
	        response.name = saved.getName();
	        response.address1 = saved.getAddress1();
	        response.address2 = saved.getAddress2();
	        response.phone = saved.getPhone();
	        response.state = saved.getState();
	        response.district = saved.getDistrict();
	        response.pincode = saved.getPincode();
	        response.email = saved.getEmail();
	        response.pan = saved.getPan();
	        response.gstin = saved.getGstin();

	        List<OemRegisterResponseDto.OemContactDTO> contactDtos = new ArrayList<>();
	        for (OemContacts contact1 : saved.getContacts()) {
	            OemRegisterResponseDto.OemContactDTO cdto = new OemRegisterResponseDto.OemContactDTO();
	            cdto.name = contact1.getName();
	            cdto.designation = contact1.getDesignation();
	            cdto.number = contact1.getNumber();
	            contactDtos.add(cdto);
	        }

	        response.contacts = contactDtos;

	        return response;
	    }

public void saveOEM(Oem oem) {
	    	
	      
//	        oem.setName(dto.name);
//	        oem.setAddress1(dto.address1);
//	        oem.setAddress2(dto.address2);
//	        oem.setPhone(dto.phone);
//	        oem.setState(dto.state);
//	        oem.setDistrict(dto.district);
//	        oem.setPincode(dto.pincode);
//	        oem.setEmail(dto.email);
//	        oem.setPan(dto.pan);
//	        oem.setGstin(dto.gstin);

	        String lastId = repository.findLastOemId();
	  		    int startId  = (lastId != null) ? Integer.parseInt(lastId.substring(1)) + 1 : 1;
	  		    AtomicInteger nextId = new AtomicInteger(startId);
	  		    oem.setOemId("O" + nextId);

	       
	        
	        
	        List<OemContacts> contacts = oem.getContacts();
	        
  		    
  		    
  		  if (contacts != null) {
  			String lastContactId = contactRepository.findLastOemContactId();
  		    int startContactId  = (lastContactId != null) ? Integer.parseInt(lastContactId.substring(2)) + 1 : 1;
  		    AtomicInteger nextContactId = new AtomicInteger(startContactId);
            for (OemContacts contact : contacts) {
            	
            	 String newVendorContactId = "OC" + nextContactId.getAndIncrement();

            	contact.setOemPersonId(newVendorContactId);
                contact.setOem(oem);
                System.out.println("setOemPersonId " + ( newVendorContactId));
            }
        }

        repository.save(oem);
//  		    
//	        OemContacts contact = new OemContacts();
//	        for (OemRegisterDto.OemContactDTO c : dto.contacts) {
//	        	
//	            
//	            contact.setName(c.name);
//	            contact.setDesignation(c.designation);
//	            contact.setEmail(c.email);
//	            contact.setNumber(c.number);
//	            contact.setOem(oem);
//	
//	            contact.setOemPersonId(("OC" + nextContactId.getAndIncrement()));
//              
//	            contacts.add(contact);
//	        }
//	        
//	        
//
//	        oem.setContacts(contacts);
//	        Oem saved = repository.save(oem);

	        // Convert to response DTO
//	        OemRegisterResponseDto response = new OemRegisterResponseDto();
//	        response.id = saved.getOemId();
//	        response.name = saved.getName();
//	        response.address1 = saved.getAddress1();
//	        response.address2 = saved.getAddress2();
//	        response.phone = saved.getPhone();
//	        response.state = saved.getState();
//	        response.district = saved.getDistrict();
//	        response.pincode = saved.getPincode();
//	        response.email = saved.getEmail();
//	        response.pan = saved.getPan();
//	        response.gstin = saved.getGstin();
//
//	        List<OemRegisterResponseDto.OemContactDTO> contactDtos = new ArrayList<>();
//	        for (OemContacts contact1 : saved.getContacts()) {
//	            OemRegisterResponseDto.OemContactDTO cdto = new OemRegisterResponseDto.OemContactDTO();
//	            cdto.name = contact1.getName();
//	            cdto.designation = contact1.getDesignation();
//	            cdto.number = contact1.getNumber();
//	            contactDtos.add(cdto);
//	        }
//
//	        response.contacts = contactDtos;
//
//	        return response;
	    }
	    public List<Oem> getAllOEMs() {
	        return repository.findAll();
	    }
	    
	    
	    
	    public List<OemRegisterResponseDto> getAllOEMsWithContacts() {
	        List<Oem> oems = repository.findAll();
	        List<OemRegisterResponseDto> dtos = new ArrayList<>();

	        for (Oem oem : oems) {
	            OemRegisterResponseDto dto = new OemRegisterResponseDto();
	            dto.setId(oem.getOemId());
	            dto.setName(oem.getName());
	            dto.setAddress1(oem.getAddress1());
	            dto.setAddress2(oem.getAddress2());
	            
	            dto.setPhone(oem.getPhone());
	            dto.setState(oem.getState());
	            dto.setDistrict(oem.getDistrict());
	            dto.setPincode(oem.getPincode());
	            dto.setEmail(oem.getEmail());
	            dto.setPan(oem.getPan());
	            dto.setGstin(oem.getGstin());

	            List<OemRegisterResponseDto.OemContactDTO> contacts = new ArrayList<>();
	            for (OemContacts contact : oem.getContacts()) {
	                OemRegisterResponseDto.OemContactDTO contactDto =
new OemRegisterResponseDto.OemContactDTO(contact.getName(), contact.getDesignation(),contact.getEmail(), contact.getNumber());
	                
	                contacts.add(contactDto);
	            }
	            dto.setContacts(contacts);

	            dtos.add(dto);
	        }

	        return dtos;
	    }
	    
	    
	    
	    
	    
	    
//	    public OemRegisterResponseDto getOEMById(Long id) {
//	        OemRegister oem = repository.findById(id)
//	                .orElseThrow(() -> new RuntimeException("OEM not found with id " + id));
//	        return new OemRegisterResponseDto(oem);
//	    }
	    
	 // ✅ Fetch by ID
	    public Oem getOEMById(String id) {
	        return repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Oem not found with id " + id));
	    }

//	    public OemRegisterResponseDto updateOEM(Long id, OemRegisterDto dto) {
	    	public Oem updateOEM(String id, Oem dto) {
	        Oem existing = repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("OEM not found with id " + id));

	        // update fields
	        existing.setName(dto.getName());
	        existing.setAddress1(dto.getAddress1());
	        existing.setAddress2(dto.getAddress2());

	        existing.setPhone(dto.getPhone());
	        existing.setState(dto.getState());
	        existing.setDistrict(dto.getDistrict());
	        existing.setPincode(dto.getPincode());
	        existing.setEmail(dto.getEmail());
	        existing.setPan(dto.getPan());
	        existing.setGstin(dto.getGstin());

	        // contacts
//	        existing.getContacts().clear();
	        if (existing.getContacts() != null) {
	            existing.getContacts().clear();
	        }
	        
	     // Handle Contact Persons
	        existing.getContacts().clear();
//	        if (dto.getContacts() != null) {
//	        	 String lastContactId = contactRepository.findLastOemContactId();
//		  		    int startContactId  = (lastContactId != null) ? Integer.parseInt(lastContactId.substring(2)) + 1 : 1;
//		  		    AtomicInteger nextContactId = new AtomicInteger(startContactId);
//	        	
//	        	dto.getContacts().forEach(contact -> {
//	                contact.setOem(existing);
//	                existing.getContacts().add(contact);
//	            });
//	        }
	        
	        
	        if (dto.getContacts() != null && !dto.getContacts().isEmpty()) {

	            // Generate new VendorPersonId for each contact
	            String lastContactId = contactRepository.findLastOemContactId();
	            int startContactId = (lastContactId != null) ? Integer.parseInt(lastContactId.substring(2)) + 1 : 1;
	            AtomicInteger nextContactId = new AtomicInteger(startContactId);

	            for (OemContacts contact : dto.getContacts()) {
	                contact.setOemPersonId("OP" + nextContactId.getAndIncrement());
	                contact.setOem(existing); // set parent
	                existing.getContacts().add(contact);
	            }
	        }

	        return repository.save(existing);
	    }
	    	
	    	
	    	@Transactional
	    	public void deleteOEM(String id) {
	    	    Oem existing = repository.findById(id)
	    	            .orElseThrow(() -> new RuntimeException("OEM not found with ID: " + id));
	    	    repository.delete(existing);
	    	}
}
