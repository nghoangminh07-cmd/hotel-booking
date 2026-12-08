
package com.hotelbooking.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegistrationRequest {

    @NotBlank(message = "Full name must not be empty.")
    @Size(max = 120, message = "Full name is too long.")
    private String fullName;

    @NotBlank(message = "Email must not be empty.")
    @Email(message = "Please provide a valid email address.")
    @Size(max = 150, message = "Email is too long.")
    private String email;

    @NotBlank(message = "Password must not be empty.")
    @Size(
        min = 8,
        max = 72,
        message = "Password must contain between 8 and 72 characters."
    )
    private String password;

    @Size(max = 20, message = "Phone number is too long.")
    private String phone;

    @Size(max = 255, message = "Address is too long.")
    private String address;

    public RegistrationRequest() {
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
