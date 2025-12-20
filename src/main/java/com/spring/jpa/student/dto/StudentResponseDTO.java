package com.spring.jpa.student.dto;

import java.time.OffsetDateTime;

public record StudentResponseDTO(
        Long id,
        String name,
        String email,
        boolean active,
        OffsetDateTime createdOn,
        OffsetDateTime updatedOn) {
}