/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ptv;

import com.mycompany.ptv.Login;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/**
 *
 * @author Student
 */
public class loginTest {
     @Test
    public void testValidCredentials() {
        Login login = new Login();
        assertTrue(login.validateCredentials("username@gmail.com", "password123#"), 
                  "Valid credentials should be accepted");
    }
    
    @Test
    public void testInvalidUsername() {
        Login login = new Login();
        assertFalse(login.validateCredentials("wronguser@gmail.com", "password123#"), 
                   "Invalid username should be rejected");
    }
    
    @Test
    public void testInvalidPassword() {
        Login login = new Login();
        assertFalse(login.validateCredentials("username@gmail.com", "wrongpassword"), 
                   "Invalid password should be rejected");
    }
    
    @Test
    public void testUsernameValidation() {
        Login login = new Login();
        assertTrue(login.isValidUsernameFormat("test@gmail.com"), 
                  "Valid username format should be accepted");
        assertFalse(login.isValidUsernameFormat("test@yahoo.com"), 
                   "Non-gmail username should be rejected");
        assertFalse(login.isValidUsernameFormat("invalid-email"), 
                   "Invalid email format should be rejected");
    }
    
    @Test
    public void testPasswordValidation() {
        Login login = new Login();
        assertTrue(login.isValidPasswordFormat("password123#"), 
                  "Valid password should be accepted");
        assertFalse(login.isValidPasswordFormat("short"), 
                   "Short password should be rejected");
        assertFalse(login.isValidPasswordFormat("nospecialchars123"), 
                   "Password without special chars should be rejected");
    
}

    private void assertFalse(boolean validPasswordFormat, String password_without_special_chars_should_be_) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertTrue(boolean validPasswordFormat, String valid_password_should_be_accepted) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
