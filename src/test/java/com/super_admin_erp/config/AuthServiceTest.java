package com.super_admin_erp.config;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.super_admin_erp.model.UserManagement;
import com.super_admin_erp.repository.UserManagementRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class AuthServiceTest {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserManagementRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private static final String RAW_PASSWORD = "12345";
    private static final String USEREMAIL = "shubham@n2";
//    @Test
//    void testEncodingDirectly() {
//        String raw = "Ok@123123";
//        String encoded = passwordEncoder.encode(raw);
//
//        System.out.println("Newly encoded hash: " + encoded);
//        System.out.println("Matches? " + passwordEncoder.matches(raw, encoded));
//    }

    
//    @Test
//    void testPasswordVerification_AgainstExistingUser() {
//        Optional<UserManagement> userOpt = userRepo.findByUserEmail(USEREMAIL);
//
//        assertThat(userOpt).isPresent();
//
//        UserManagement user = userOpt.get();
//System.out.println("Password getting from db"+user.getPassword());
//        boolean matches = passwordEncoder.matches(RAW_PASSWORD, user.getPassword());
//
//        System.out.println("Password matches? " + matches);
////        assertThat(matches).isTrue();  // ✅ test will fail if password doesn't match
//    }
    

//  @BeforeEach
//  void setUp() {
//      // clear test data
//      userRepo.deleteAll();
//
//      // create test user
//      UserManagement user = new UserManagement();
//      user.setUserEmail(USEREMAIL);
//      user.setPassword(passwordEncoder.encode(RAW_PASSWORD));
//      userRepo.save(user);
//  }

//  @Test
//  void testPasswordVerification_Success() {
//      Optional<UserManagement> userOpt = userRepo.findByUserEmail(USEREMAIL);
//
//      assertThat(userOpt).isPresent();
//
//      UserManagement user = userOpt.get();
//
//      // verify using PasswordEncoder directly
//      boolean matches = passwordEncoder.matches(RAW_PASSWORD, user.getPassword());
//      assertThat(matches).isTrue();
//
//      // (if AuthService has a login/validate method, call it instead)
//      // boolean valid = authService.validateUser(USERNAME, RAW_PASSWORD);
//      // assertThat(valid).isTrue();
//  }
  
}