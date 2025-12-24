package com.spring.jpa.student.mapper;

import com.spring.jpa.student.dto.StudentRequestDTO;
import com.spring.jpa.student.dto.StudentResponseDTO;
import com.spring.jpa.student.dto.StudentUpdateRequestDTO;
import com.spring.jpa.student.entity.Student;
import com.spring.jpa.student.model.StudentModel;

public final class StudentMapper {

    private StudentMapper() {
        // prevent instantiation
    }

    // DTO → ENTITY (CREATE)
    public static Student toEntity(StudentRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return new Student(dto.name(), dto.email());
    }

    // ENTITY → DOMAIN MODEL
    public static StudentModel toModel(Student entity) {
        if (entity == null) {
            return null;
        }
        return new StudentModel(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.isActive());
    }

    // DOMAIN MODEL → ENTITY (UPDATE)
    public static void updateEntity(Student entity, StudentModel model) {
        if (entity == null || model == null) {
            return;
        }

        entity.setName(model.getName());
        entity.setEmail(model.getEmail());

        if (!model.isActive()) {
            entity.deactivate();
        } else {
            entity.activate(); // if supported
        }
    }

    // ENTITY → DTO (RESPONSE)
    public static StudentResponseDTO toResponse(Student entity) {
        if (entity == null) {
            return null;
        }

        return new StudentResponseDTO(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.isActive(),
                entity.getCreatedOn(),
                entity.getUpdatedOn());
    }
}
