package com.super_admin_erp.controller;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.dto.ApiResponse;
import com.super_admin_erp.dto.ApiResponseUserDashboard;
import com.super_admin_erp.dto.LoginRequest;
import com.super_admin_erp.dto.LoginResponse;
import com.super_admin_erp.model.User;
import com.super_admin_erp.model.UserMenu;
import com.super_admin_erp.model.UserMenuAssignment;
import com.super_admin_erp.repository.UserMenuAssignmentRepository;
import com.super_admin_erp.repository.UserMenuRepository;
import com.super_admin_erp.repository.UserRepository;

import lombok.RequiredArgsConstructor;

//@RestController
//@RequestMapping("/api/login")
//@RequiredArgsConstructor
//@CrossOrigin("http://localhost:4200")
public class LoginController {

//	private final UserRepository userRepository;
//	
////	adding for getting menu list when loged in 
//	private final UserMenuAssignmentRepository userMenuAssignmentRepository;
//    private final UserMenuRepository userMenuRepository;
//    
//    
//	
//	
//
////    @PostMapping
////    public ApiResponse login(@RequestBody Map<String, String> loginData) {
////        String username = loginData.get("username");
////        String password = loginData.get("password");
////
////        Optional<User> userOpt = userRepository.findAll().stream()
////                .filter(user -> user.getUserName().equals(username) && user.getPassword().equals(password))
////                .findFirst();
////
////        if (userOpt.isPresent()) {
////            return new ApiResponse("success", "Login successful", userOpt.get());
////        } else {
////            return new ApiResponse("fail", "Invalid credentials", null);
////        }
////    }
//    
//    
//    
////    ---------new code
//    
//    
////    @PostMapping
////    public ApiResponse login(@RequestBody Map<String, String> loginData) {
////        String username = loginData.get("username");
////        String password = loginData.get("password");
////
////        Optional<User> userOpt = userRepository.findAll().stream()
////                .filter(user -> user.getUserName().equals(username) && user.getPassword().equals(password))
////                .findFirst();
////
////        if (userOpt.isPresent()) {
////            User user = userOpt.get();
////
////            // Fetch assigned menuIds
////            List<UserMenuAssignment> assignments = assignmentRepo.findByUserId(user.getId());
////            List<UserMenu> menus = assignments.stream()
////                    .map(a -> menuRepo.findById(a.getMenuId()).orElse(null))
////                    .filter(Objects::nonNull)
////                    .collect(Collectors.toList());
////
////            // Return login details + menus
////            ApiResponseUserDashboard responseDTO = new ApiResponseUserDashboard(
////                user.getId(),
////                user.getUserName(),
////                user.getDesignation(),
////                user.getPhoneNumber(),
////                menus
////            );
////
////            return new ApiResponse("success", "Login successful", responseDTO);
////        } else {
////            return new ApiResponse("fail", "Invalid credentials", null);
////        }
////    }
//    
//    
//    
//    
////    2nd new code
//
//    
//    @PostMapping("/login")
//    public ApiResponse login(@RequestBody LoginRequest loginRequest) {
//        // 1. Validate username and password from DB
//        Optional<User> user = userRepository.findByUserNameAndPassword(loginRequest.getUsername(), loginRequest.getPassword());
//
//        if (user == null) {
//            return new ApiResponse("false", "Invalid username or password", null);
//        }
//        
//
//        // 2. Fetch Assigned Menus
//        List<Long> assignedMenuIds = userMenuAssignmentRepository.findMenuIdsByUserId(user.get().getId());
//
//        List<UserMenu> assignedMenus = userMenuRepository.findAllById(assignedMenuIds);
//
//        // 3. Return
//        LoginResponse loginResponse = new LoginResponse(user.get().getId(), user.get().getUserName(), assignedMenus);
//
//        return new ApiResponse("true", "Login successful", loginResponse);
//    }
}
