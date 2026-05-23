package com.super_admin_erp.service;

import java.util.Base64;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.UserCompanyInfoDTO;
import com.super_admin_erp.model.UserCompany;
import com.super_admin_erp.repository.UserCompanyRepository;

@Service
public class UserCompanyService {

	@Autowired
    private UserCompanyRepository companyRepository;

//    public UserCompany getCompanyInfo() {
//        return companyRepository.findFirstByOrderByIdAsc(); // Assuming only one company record
//    }

//	public UserCompany getCompanyInfo() {
//		 return companyRepository.findFirstByOrderByIdAsc(); // Assuming only one company record
//    }
	
	public UserCompanyInfoDTO getCompanyInfoDTO() {
	    UserCompany company = companyRepository.findFirstByOrderByIdAsc();
	    if (company != null) {
	        String base64Logo = null;
	        if (company.getLogo() != null) {
	            base64Logo = Base64.getEncoder().encodeToString(company.getLogo());
	        }
	        return new UserCompanyInfoDTO(company.getCompanyName(), base64Logo);
	    }
	    return null;
	}
}
