package com.super_admin_erp.service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.DistributorRegisterDto;
import com.super_admin_erp.model.VendorContacts;
import com.super_admin_erp.model.Vendor;
import com.super_admin_erp.model.Oem;
import com.super_admin_erp.repository.VendorContactRepository;
import com.super_admin_erp.repository.VendorRepository;

import groovyjarjarantlr4.v4.parse.ANTLRParser.finallyClause_return;
import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@RequiredArgsConstructor
public class DistributorRegisterService {
//
	 private final VendorRepository repository;
	 private final VendorContactRepository contactRepository;

	    
	    public void saveDistributor(Vendor distributor) {

	    	   
	        String lastId = repository.findLastVendorId();
		    int startId  = (lastId != null) ? Integer.parseInt(lastId.substring(1)) + 1 : 1;
		    AtomicInteger nextId = new AtomicInteger(startId);
		    distributor.setVendorId("V" + nextId);

	        // Handle Distributor Contacts
	        List<VendorContacts> contacts = distributor.getContacts();
	        if (contacts != null) {
	        	  String lastContactId = contactRepository.findLastVendorContactId();
		  		    int startContactId  = (lastContactId != null) ? Integer.parseInt(lastContactId.substring(2)) + 1 : 1;
		  		    AtomicInteger nextContactId = new AtomicInteger(startContactId);
	            for (VendorContacts contact : contacts) {
	            	
	            	 String newVendorContactId = "VC" + nextContactId.getAndIncrement();

	            	contact.setVendorPersonId(newVendorContactId);
	                contact.setVendor(distributor);
	                System.out.println("setVendorPersonId " + ("VC" + nextContactId));
	            }
	        }

	        repository.save(distributor);
	    }
	    public List<Vendor> getAllDistributors() {
	    	System.out.println("getting all distri "+repository.findAll());
	    	repository.findAll().forEach(System.out::println);
	        return repository.findAll();
	    }
	    
	    
	    // ✅ Fetch by ID
	    public Vendor getDistributorById(String id) {
	        return repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Distributor not found with id " + id));
	    }
	    
	    public Vendor updateDistributor(String id, Vendor updatedDistributor) {
	        Optional<Vendor> optionalDistributor = repository.findById(id);

	        if (optionalDistributor.isEmpty()) {
	            throw new RuntimeException("Distributor not found with id: " + id);
	        }

	        Vendor existingDistributor = optionalDistributor.get();

	        // Update main distributor fields
	        existingDistributor.setName(updatedDistributor.getName());
	        existingDistributor.setAddress1(updatedDistributor.getAddress1());
	        existingDistributor.setAddress2(updatedDistributor.getAddress2());
	        existingDistributor.setPhone(updatedDistributor.getPhone());
	        existingDistributor.setState(updatedDistributor.getState());
	        existingDistributor.setDistrict(updatedDistributor.getDistrict());
	        existingDistributor.setPincode(updatedDistributor.getPincode());
	        existingDistributor.setEmail(updatedDistributor.getEmail());
	        existingDistributor.setPan(updatedDistributor.getPan());
	        existingDistributor.setGstin(updatedDistributor.getGstin());
	        existingDistributor.setNickName(updatedDistributor.getNickName());

	        // Handle Contact Persons
	        existingDistributor.getContacts().clear();
//	        if (updatedDistributor.getContacts() != null) {
//	        	
//	        	try {
////		            entity.getProductDetails().clear();
//		            contactRepository.deleteAll(existingDistributor.getContacts());
//		            contactRepository.flush(); 
//		            existingDistributor.getContacts().clear();
//		        } catch (Exception e) {
//		            System.out.println("❌ Error clearing productDetails: " + e.getMessage());
//		            e.printStackTrace();
//		            existingDistributor.setContacts(new ArrayList<>()); // reset if clear fails
//		        }
//	        	
//	            updatedDistributor.getContacts().forEach(contact -> {
//	            	
//	            	
//	            	
//	                contact.setVendor(existingDistributor);
//	                existingDistributor.getContacts().add(contact);
//	            });
//	        }
	        
	        
//	        new if 
	        if (updatedDistributor.getContacts() != null && !updatedDistributor.getContacts().isEmpty()) {

	            // Generate new VendorPersonId for each contact
	            String lastContactId = contactRepository.findLastVendorContactId();
	            int startContactId = (lastContactId != null) ? Integer.parseInt(lastContactId.substring(2)) + 1 : 1;
	            AtomicInteger nextContactId = new AtomicInteger(startContactId);

	            for (VendorContacts contact : updatedDistributor.getContacts()) {
	                contact.setVendorPersonId("VC" + nextContactId.getAndIncrement());
	                contact.setVendor(existingDistributor); // set parent
	                existingDistributor.getContacts().add(contact);
	            }
	        }
//	        new if ends here
	        
	        
	        

	        return repository.save(existingDistributor);
	    }
	    
	    @Transactional
    	public void deleteVendor(String id) {
    	    Vendor existing = repository.findById(id)
    	            .orElseThrow(() -> new RuntimeException("Vendor not found with ID: " + id));
    	    repository.delete(existing);
    	}
	}

