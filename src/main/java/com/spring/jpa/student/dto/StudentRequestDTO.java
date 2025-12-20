package com.spring.jpa.student.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record StudentRequestDTO(

        @NotBlank(message = "Name is required") @Size(min = 2, max = 50, message = "Name size must be mminimum two charecters") String name,

        @Email(message = "Invalid email format") @NotBlank(message = "Email is required") @Size(min = 5, max = 100) String email) {

}
