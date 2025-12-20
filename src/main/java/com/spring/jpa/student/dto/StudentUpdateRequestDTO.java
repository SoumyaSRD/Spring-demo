package com.spring.jpa.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record StudentUpdateRequestDTO(

                @Size(max = 100) String name,

                @Email @Size(max = 150) String email,

                Boolean active // wrapper type → allows null
) {
}