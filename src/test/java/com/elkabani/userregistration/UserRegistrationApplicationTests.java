package com.elkabani.userregistration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserRegistrationApplicationTests {

    @Autowired
    private UserService userService;

    @Test
    void contextLoads() {
    }
    
    @Test
    void testUserRegistration() {
        // Create a new user
        User user = new User();
        user.setName("John Doe");
        user.setEmail("john.doe@example.com");
        user.setPassword("password123");
        
        // Register the user
        User registeredUser = userService.registerUser(user);
        
        // Verify the user was registered
        assertNotNull(registeredUser);
        assertEquals("John Doe", registeredUser.getName());
        assertEquals("john.doe@example.com", registeredUser.getEmail());
    }
    
    @Test
    void testDuplicateUserRegistration() {
        // Create first user
        User user1 = new User();
        user1.setName("Jane Doe");
        user1.setEmail("jane.doe@example.com");
        user1.setPassword("password123");
        
        // Register first user
        userService.registerUser(user1);
        
        // Try to register second user with same email
        User user2 = new User();
        user2.setName("Jane Smith");
        user2.setEmail("jane.doe@example.com"); // Same email
        user2.setPassword("password456");
        
        // Should throw DuplicateUserException
        assertThrows(UserService.DuplicateUserException.class, () -> {
            userService.registerUser(user2);
        });
    }

}
