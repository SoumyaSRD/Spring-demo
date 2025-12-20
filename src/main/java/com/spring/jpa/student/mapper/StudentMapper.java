package com.spring.jpa.student.mapper;

import com.spring.jpa.student.dto.StudentRequestDTO;
import com.spring.jpa.student.dto.StudentResponseDTO;
import com.spring.jpa.student.entity.Student;
import com.spring.jpa.student.model.StudentModel;

public class StudentMapper {
    public static Student toEntity(StudentRequestDTO dto) {
        return new Student(dto.name(), dto.email());
    }

    public static StudentModel toModel(Student entity) {
        return new StudentModel(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.isActive());
    }

    public static void updateEntity(Student entity, StudentModel model) {
        entity.setName(model.getName());
        entity.setEmail(model.getEmail());
        if (!model.isActive()) {
            entity.deactivate();
        }
    }

    public static StudentResponseDTO toResponse(Student student) {
        return new StudentResponseDTO(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.isActive(),
                student.getCreatedOn(),
                student.getUpdatedOn());
    }

}
