package com.spring.jpa.student.service;

import java.util.List;

import com.spring.jpa.student.dto.StudentRequestDTO;
import com.spring.jpa.student.dto.StudentResponseDTO;
import com.spring.jpa.student.dto.StudentUpdateRequestDTO;

public interface StudentService {

    List<StudentResponseDTO> getAll();

    StudentResponseDTO getById(Long id);

    StudentResponseDTO create(StudentRequestDTO dto);

    StudentResponseDTO update(Long id, StudentUpdateRequestDTO dto);

    StudentResponseDTO delete(Long id);
}
