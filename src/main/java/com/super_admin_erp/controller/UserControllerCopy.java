//package com.super_admin_erp.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.super_admin_erp.config.DataSourceConfig;
//import com.super_admin_erp.config.DatabaseContextHolder;
//import com.super_admin_erp.dto.ApiResponse;
//import com.super_admin_erp.model.User;
//import com.super_admin_erp.model.UserManagement;
//import com.super_admin_erp.service.UserService;
//
//import jakarta.servlet.http.HttpServletRequest;
//import lombok.RequiredArgsConstructor;
//
//@RestController
//@RequestMapping("/api/users")
////@CrossOrigin("http://localhost:4200")
////@CrossOrigin(origins = {"http://localhost:4200", "http://172.16.1.151:8080"})
//@RequiredArgsConstructor
//public class UserControllerCopy extends BaseController {
//
//	
//	private final UserService userService;
//	@Autowired
//    private DataSourceConfig dataSourceConfig;
//	
//    
// private final BCryptPasswordEncoder passwordEncoder;
// 
//	@PostMapping("/create")
//    public ResponseEntity<ApiResponse> createUser(@RequestBody User user, HttpServletRequest request) {
//        setDatabaseContextFromHeader(request);
//        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//        
//        String rawPasswordEncoded=passwordEncoder.encode(user.getPassword());
//        user.setPassword(rawPasswordEncoded);
//
//        ApiResponse response = userService.createUser(user,request.getHeader("X-Company-Id"),request.getHeader("X-Company-Name"),request.getHeader("X-DB-Name"));
//        return ResponseEntity.ok(response);
//    }
//
//    @GetMapping("/all")
//    public ResponseEntity<ApiResponse> getAllUsers(HttpServletRequest request) {
//    	System.out.println("entering inside for showing all usernames");
//        setDatabaseContextFromHeader(request);
//        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//        ApiResponse response = new ApiResponse("success", "Users fetched successfully", userService.getAllUsers());
//        return ResponseEntity.ok(response);
//    }
//    
//    @GetMapping("/email/{email}")
//    public ResponseEntity<ApiResponse> getUserId(HttpServletRequest request, @PathVariable String email) {
//    	System.out.println("ololololoooooo");
//    	  System.out.println("Entering inside for showing user ID by email: " + email);
//    	    
//    	
//        setDatabaseContextFromHeader(request);
////        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//        dataSourceConfig.registerNewDataSource(request.getHeader("X-Calling-DB-Name"));
//        
//        DatabaseContextHolder.setCurrentDb(request.getHeader("X-Calling-DB-Name"));
//
//        ApiResponse response = new ApiResponse("success", "Users fetched successfully", userService.getUserByEmail(email));
//        return ResponseEntity.ok(response);
//    }
//
//    @GetMapping("/with-roles")
//    public ResponseEntity<ApiResponse> getAllUsersWithRoles(HttpServletRequest request) {
//        setDatabaseContextFromHeader(request);
//        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//       
//        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//        ApiResponse response = new ApiResponse("success", "Users with roles fetched successfully", userService.getAllUsers());
//        return ResponseEntity.ok(response);
//    }
//
////    @PutMapping("/update/{id}")
//    @PostMapping("/update/{id}")
//    public ResponseEntity<ApiResponse> updateUser(@PathVariable Long id, @RequestBody UserManagement user, HttpServletRequest request) {
//        System.out.println("cominig indside the update function in controller"+"id"+id+"user details"+user);
//    	setDatabaseContextFromHeader(request);
//        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//        ApiResponse response = userService.updateUser(id, user);
//        return ResponseEntity.ok(response);
//    }
//
//    @DeleteMapping("/delete/{id}")
//    public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long id, HttpServletRequest request) {
//        setDatabaseContextFromHeader(request);
//        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//        userService.deleteUser(id);
//        return ResponseEntity.ok(new ApiResponse("success", "User deleted successfully", null));
//    }
//    
//    
////    @GetMapping("/get-assigned-menus")
////    public ResponseEntity<ApiResponse> getAllAssignedRoles(HttpServletRequest request) {
////    	
////    	System.out.println("coming till hereherherherherher");
////        setDatabaseContextFromHeader(request);
////        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
////        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
////
////        ApiResponse response = new ApiResponse("success", "Users with roles fetched successfully", userService.getAllUsersMenus());
////        return ResponseEntity.ok(response);
////    }
//    
//    
//}
