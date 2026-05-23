package com.super_admin_erp.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.CustomerMasterDto;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.model.CustomerOfficeMaster;
import com.super_admin_erp.repository.CustomerMasterRepository;
import com.super_admin_erp.repository.CustomerOfficeMasterRepository;

import jakarta.persistence.Column;

@Service
public class CustomerOfficeMasterService {

    @Autowired
    private CustomerMasterRepository customerMasterRepository;
    @Autowired
    private CustomerOfficeMasterRepository customerOfficeMasterRepository;

    
    public CustomerOfficeMaster saveCustomerOffice(Map<String, Object> params) {
        // Generate new ID
        String lastId = customerOfficeMasterRepository.findLastCustomerOfficeId(); // e.g., "CO5"
        int nextId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
        String newCustomerId = "CO" + nextId;

        CustomerOfficeMaster customerToSave = new CustomerOfficeMaster();
        customerToSave.setCustomerOfficeId(newCustomerId);

        String cid=(String) params.get("customerId");
//        System.out.println("gettin cid"+cid);
//        
//        CustomerMaster cm =  customerMasterRepository.findById(cid).orElse(null);
//       
//        	customerToSave.setCustomerId(cm);    
        
        	
        	 Optional<CustomerMaster> optionalCustomer = customerMasterRepository.findById(cid);
             if (optionalCustomer.isPresent()) {
                 CustomerMaster customer1 = optionalCustomer.get();
                 System.out.println("Getting Customer Id "+cid);
                 customerToSave.setCustomerId(customer1);
             } else {
                 throw new RuntimeException("Customer not found with ID: " + cid);
             }
       
        
        

        
        // Map params
        customerToSave.setOfficeName((String) params.get("customerOfficeName"));
        customerToSave.setOfficeAddress1((String) params.get("customerOfficeAddress1"));
        customerToSave.setOfficeAddress2((String) params.get("customerOfficeAddress2"));
        customerToSave.setOfficeState((String) params.get("customerOfficeState"));
        customerToSave.setOfficeDistrict((String) params.get("customerOfficeDistrict"));
        customerToSave.setOfficePincode(Integer.parseInt(params.get("customerOfficePincode").toString()));
        customerToSave.setOfficeEmail((String) params.get("customerOfficeEmail"));
        customerToSave.setOfficerContact(Long.parseLong(params.get("customerOfficeContact").toString()));
        customerToSave.setOfficeType((String) params.get("customerOfficeType"));
        customerToSave.setOfficeGstin((String) params.get("customerOfficeGstin"));

        return customerOfficeMasterRepository.save(customerToSave);
    }
    
    public CustomerOfficeMaster saveCustomer(CustomerOfficeMaster customer) {
        
        CustomerOfficeMaster customerToSave;


            // Generate new CID
            String lastId = customerOfficeMasterRepository.findLastCustomerOfficeId(); // e.g., "C5"
            int nextId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
            String newCustomerId = "CO" + nextId;

            customerToSave = new CustomerOfficeMaster();
            customerToSave.setCustomerOfficeId(newCustomerId);
        

        // Set/Update details
//            customerToSave.setCustomerId(newCustomerId);  
         customerToSave.setOfficeName(customer.getOfficeName());
         customerToSave.setOfficeAddress1(customer.getOfficeAddress1());
         customerToSave.setOfficeAddress2(customer.getOfficeAddress2());
         customerToSave.setOfficeState(customer.getOfficeState());
         customerToSave.setOfficeDistrict(customer.getOfficeDistrict());
         customerToSave.setOfficePincode(customer.getOfficePincode());
         customerToSave.setOfficeEmail(customer.getOfficeEmail());
         customerToSave.setOfficerContact(customer.getOfficerContact());
         customerToSave.setOfficeGstin(customer.getOfficeGstin());
    	         // Save and return saved entity
        return customerOfficeMasterRepository.save(customerToSave);
    }
    
    
    
    public CustomerOfficeMaster updateCustomer(CustomerOfficeMaster customer) {
       
        

        CustomerOfficeMaster customerToUpdate = customer;
        System.out.println("Found existing customer, updating...");

     // Set/Update details
        customerToUpdate.setCustomerId(customer.getCustomerId());  
        customerToUpdate.setOfficeName(customer.getOfficeName());
        customerToUpdate.setOfficeAddress1(customer.getOfficeAddress1());
     customerToUpdate.setOfficeAddress2(customer.getOfficeAddress2());
     customerToUpdate.setOfficeState(customer.getOfficeState());
     customerToUpdate.setOfficeDistrict(customer.getOfficeDistrict());
     customerToUpdate.setOfficePincode(customer.getOfficePincode());
     customerToUpdate.setOfficeEmail(customer.getOfficeEmail());
     customerToUpdate.setOfficerContact(customer.getOfficerContact());
     customerToUpdate.setOfficeGstin(customer.getOfficeGstin());

        return customerOfficeMasterRepository.save(customerToUpdate);
    }
    
    // Get All Customers
    public List<CustomerOfficeMaster> getAllCustomers() {
        return customerOfficeMasterRepository.findAll();
    }

    // Get by ID
    public List<CustomerOfficeMaster> getCustomerById(String customerId) {
        return customerOfficeMasterRepository.findListByCustomerId(customerId);
    }

    // Delete
//    public void deleteCustomer(String customerId) {
//    	customerRepo.deleteById(customerId);
//    }
    
    public void deleteCustomer(String customerId) {
        try {
        	customerOfficeMasterRepository.deleteById(customerId);
        } catch (DataIntegrityViolationException ex) {
            throw ex; // Let GlobalExceptionHandler handle it
        }
    }
}