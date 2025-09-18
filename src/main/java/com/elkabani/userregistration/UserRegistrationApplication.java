package com.elkabani.userregistration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class UserRegistrationApplication {

    public static void main(String[] args) {
        
        ApplicationContext context = SpringApplication.run(UserRegistrationApplication.class, args);
        UserService userService = context.getBean(UserService.class);

        try {
            User user1 = userService.registerUser(new User(1L, "John Doe", "jdoe@example.com", "password123"));
            System.out.println("Success: User registered - " + user1.getName() + " (" + user1.getEmail() + ")\n");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }

        try {
            User user2 = userService.registerUser(new User(2L, "Jane Smith", "jsmith@example.com", "password456"));
            System.out.println("Success: User registered - " + user2.getName() + " (" + user2.getEmail() + ")\n");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }

        try {
            User duplicateUser = userService.registerUser(new User(3L, "John Doe", "jdoe@example.com", "password123"));
            System.out.println("Success: User registered - " + duplicateUser.getName() + " (" + duplicateUser.getEmail() + ")\n");
        } catch (UserService.DuplicateUserException e) {
            System.out.println("Duplicate found: " + e.getMessage() + "\n");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }

        try {
            User anotherDuplicate = userService.registerUser(new User(4L, "Johnny Doe", "jdoe@example.com", "password789"));
            System.out.println("Success: User registered - " + anotherDuplicate.getName() + " (" + anotherDuplicate.getEmail() + ")\n");
        } catch (UserService.DuplicateUserException e) {
            System.out.println("duplicate found: " + e.getMessage() + "\n");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }

    }
}
