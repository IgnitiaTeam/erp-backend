package com.super_admin_erp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.CustomerMasterDto;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.repository.CustomerMasterRepository;

@Service
public class CustomerMasterService {

    @Autowired
    private CustomerMasterRepository customerRepo;

    // Save or Update
//    public CustomerMaster saveCustomer(CustomerMaster customer) {
//    	
//        	
//        	 
//        	 
//        	 
//        	 Optional<CustomerMaster> existingCustomer =
//             		customerRepo.findByCustomerNameAndCustomerTypeAndCustomerDistrict(
//             				customer.getCustomerName(), customer.getCustomerType(), customer.getCustomerDistrict());
//
//        	 CustomerMaster newCustomer = new CustomerMaster();
//
//             System.out.println(
//             	    "CustomerDTO => " +
//             	    "ID: " + customer.getCustomerID() + ", " +
//             	    "Name: " + customer.getCustomerName() + ", " +
//             	    "Address1: " + customer.getCustomerAddress1() + ", " +
//             	    "Address2: " + customer.getCustomerAddress2() + ", " +
//             	    "State: " + customer.getCustomerState() + ", " +
//             	    "District: " + customer.getCustomerDistrict() + ", " +
//             	    "Pincode: " + customer.getCustomerPincode() + ", " +
//             	    "Email: " + customer.getCustomerEmail() + ", " +
//             	    "Contact: " + customer.getCustomerContact() + ", " +
//             	    "Type: " + customer.getCustomerType() + ", " +
//             	    "GSTIN: " + customer.getCustomerGstin() + ", " +
//             	    "Department: " + customer.getCustomerDepartment() + ", " +
//             	    "Ministry: " + customer.getCustomerMinistry()
//             	);
//             
//             if (existingCustomer.isPresent()) {
//                 // If customer exists → reuse existing customer
//            	 newCustomer = existingCustomer.get();
//                 System.out.println("Found existing customer");
//             }
//             else {
//            	 System.out.println("NOT found existing customer");
//            	 
//                 // Step 2: Generate new CID
//                 String lastId = customerRepo.findLastCustomerId(); // e.g., "C5"
//                 int nextId = (lastId != null) ? Integer.parseInt(lastId.substring(1)) + 1 : 1;
//                 String newCustomerId = "C" + nextId;
//
//
//                 newCustomer.setCustomerID(newCustomerId);
//                 newCustomer.setCustomerName(customer.getCustomerName());
//                 newCustomer.setCustomerAddress1(customer.getCustomerAddress1());
//                 newCustomer.setCustomerAddress2(customer.getCustomerAddress2());
//                 newCustomer.setCustomerState(customer.getCustomerState());
//                 newCustomer.setCustomerDistrict(customer.getCustomerDistrict());
//                 newCustomer.setCustomerPincode(customer.getCustomerPincode());
//                 newCustomer.setCustomerEmail(customer.getCustomerEmail());
//                 newCustomer.setCustomerContact(customer.getCustomerContact());
//                 newCustomer.setCustomerType(customer.getCustomerType());
//                 newCustomer.setCustomerGstin(customer.getCustomerGstin());
//                 newCustomer.setCustomerDepartment(customer.getCustomerDepartment());
//                 newCustomer.setCustomerMinistry(customer.getCustomerMinistry());
//
//                 // save if not exists
//                 if (!customerRepo.existsById(newCustomerId)) {
//                     customerRepo.save(customer);
//                 }
//                 
//                 
//             }
//         	
//        
//        return customerRepo.save(customer);
//    }

    
    public CustomerMaster saveCustomer(CustomerMaster customer) {
//        Optional<CustomerMaster> existingCustomer =
//                customerRepo.findByCustomerNameAndCustomerTypeAndCustomerDistrict(
//                        customer.getCustomerName(),
//                        customer.getCustomerType(),
//                        customer.getCustomerDistrict()
//                );

        CustomerMaster customerToSave;

//        if (existingCustomer.isPresent()) {
//            // If customer exists → reuse it (update details if needed)
//            customerToSave = existingCustomer.get();
//            System.out.println("Found existing customer");
//        } else {
            System.out.println("NOT found existing customer");

            // Generate new CID
            String lastId = customerRepo.findLastCustomerId(); // e.g., "C5"
            int nextId = (lastId != null) ? Integer.parseInt(lastId.substring(1)) + 1 : 1;
            String newCustomerId = "C" + nextId;

            customerToSave = new CustomerMaster();
            customerToSave.setCustomerID(newCustomerId);
//        }

        // Set/Update details
        customerToSave.setCustomerName(customer.getCustomerName());
        customerToSave.setCustomerAddress1(customer.getCustomerAddress1());
        customerToSave.setCustomerAddress2(customer.getCustomerAddress2());
        customerToSave.setCustomerState(customer.getCustomerState());
        customerToSave.setCustomerDistrict(customer.getCustomerDistrict());
        customerToSave.setCustomerPincode(customer.getCustomerPincode());
        customerToSave.setCustomerEmail(customer.getCustomerEmail());
        customerToSave.setCustomerContact(customer.getCustomerContact());
        customerToSave.setCustomerType(customer.getCustomerType());
        customerToSave.setCustomerGstin(customer.getCustomerGstin());
        customerToSave.setCustomerDepartment(customer.getCustomerDepartment());
        customerToSave.setCustomerMinistry(customer.getCustomerMinistry());

        // Save and return saved entity
        return customerRepo.save(customerToSave);
    }
    
    
    
//    public CustomerMaster updateCustomer(CustomerMaster customer) {
////        Optional<CustomerMaster> existingCustomer =
////                customerRepo.findByCustomerNameAndCustomerTypeAndCustomerDistrict(
////                        customer.getCustomerName(),
////                        customer.getCustomerType(),
////                        customer.getCustomerDistrict()
////                );
//
////        if (existingCustomer.isEmpty()) {
////            // No customer found → throw exception
////            throw new RuntimeException("Customer not found with given Name, Type and District");
////        }
//
////        CustomerMaster customerToUpdate = existingCustomer.get();
//        CustomerMaster customerToUpdate =customer;
//        System.out.println("Found existing customer, updating...");
//
//        // Update fields
//        customerToUpdate.setCustomerName(customer.getCustomerName());
//        customerToUpdate.setCustomerAddress1(customer.getCustomerAddress1());
//        customerToUpdate.setCustomerAddress2(customer.getCustomerAddress2());
//        customerToUpdate.setCustomerState(customer.getCustomerState());
//        customerToUpdate.setCustomerDistrict(customer.getCustomerDistrict());
//        customerToUpdate.setCustomerPincode(customer.getCustomerPincode());
//        customerToUpdate.setCustomerEmail(customer.getCustomerEmail());
//        customerToUpdate.setCustomerContact(customer.getCustomerContact());
//        customerToUpdate.setCustomerType(customer.getCustomerType());
//        customerToUpdate.setCustomerGstin(customer.getCustomerGstin());
//        customerToUpdate.setCustomerDepartment(customer.getCustomerDepartment());
//        customerToUpdate.setCustomerMinistry(customer.getCustomerMinistry());
//
//        return customerRepo.save(customerToUpdate);
//    }
    
    public CustomerMaster updateCustomer(CustomerMaster customer) {
        CustomerMaster customerToUpdate = customerRepo.findById(customer.getCustomerID())
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + customer.getCustomerID()));

        customerToUpdate.setCustomerName(customer.getCustomerName());
        customerToUpdate.setCustomerAddress1(customer.getCustomerAddress1());
        customerToUpdate.setCustomerAddress2(customer.getCustomerAddress2());
        customerToUpdate.setCustomerState(customer.getCustomerState());
        customerToUpdate.setCustomerDistrict(customer.getCustomerDistrict());
        customerToUpdate.setCustomerPincode(customer.getCustomerPincode());
        customerToUpdate.setCustomerEmail(customer.getCustomerEmail());
        customerToUpdate.setCustomerContact(customer.getCustomerContact());
        customerToUpdate.setCustomerType(customer.getCustomerType());
        customerToUpdate.setCustomerGstin(customer.getCustomerGstin());
        customerToUpdate.setCustomerDepartment(customer.getCustomerDepartment());
        customerToUpdate.setCustomerMinistry(customer.getCustomerMinistry());

        return customerRepo.save(customerToUpdate);
    }
    
    // Get All Customers
    public List<CustomerMaster> getAllCustomers() {
        return customerRepo.findAll();
    }

    // Get by ID
    public Optional<CustomerMaster> getCustomerById(String customerId) {
        return customerRepo.findById(customerId);
    }

    // Delete
//    public void deleteCustomer(String customerId) {
//    	customerRepo.deleteById(customerId);
//    }
    
    public void deleteCustomer(String customerId) {
        try {
            customerRepo.deleteById(customerId);
        } catch (DataIntegrityViolationException ex) {
            throw ex; // Let GlobalExceptionHandler handle it
        }
    }
}