package com.sanabel.sanabel_shop.dto;

import jakarta.validation.constraints.*;

public class UserDTO {

    private Long id;

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @Size(max = 50, message = "Phone number is too long")
    @Pattern(regexp = "\\+?[0-9]{7,15}", message = "Phone must be a valid number")
    private String phone;

    @Size(max = 50, message = "Country number is too long")
    private String country;

    @Size(max = 50, message = "City number is too long")
    private String city;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    private String role;
    private String token;

    public UserDTO() {}

    public UserDTO(Long id, String firstName, String lastName, String email,
                   String phone, String country, String city, String password, String role, String token) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.country = country;
        this.city = city;
        this.password = password;
        this.role = role;
        this.token = token;
    }

    public Long getId() { return this.id; }
    public String getFirstName() { return this.firstName; }
    public String getLastName() { return this.lastName; }
    public String getEmail() { return this.email; }
    public String getPhone() { return this.phone; }
    public String getCountry() { return this.country; }
    public String getCity() { return this.city; }
    public String getPassword() { return this.password; }
    public String getRole() { return this.role; }
    public String getToken() { return this.token; }

    public void setId(Long id) { this.id = id; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setCountry(String country) { this.country = country; }
    public void setCity(String city) { this.city = city; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }
    public void setToken(String token) { this.token = token; }
}