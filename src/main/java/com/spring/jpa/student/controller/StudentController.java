package com.spring.jpa.student.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.jpa.shared.util.response.AbstractApiController;
import com.spring.jpa.shared.util.response.ApiResponse;
import com.spring.jpa.student.dto.StudentRequestDTO;
import com.spring.jpa.student.dto.StudentResponseDTO;
import com.spring.jpa.student.dto.StudentUpdateRequestDTO;
import com.spring.jpa.student.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController extends AbstractApiController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentResponseDTO>>> getAll() {
        return ok("Students Fetched successfully", service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> getById(@PathVariable Long id) {
        return ok("Student Fetched successfully", service.getById(id));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StudentResponseDTO>> create(
            @Valid @RequestBody StudentRequestDTO dto) {

        return created("Student created successfully", service.create(dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> update(
            @PathVariable Long id,
            @RequestBody StudentUpdateRequestDTO dto) {

        return ok("Student Updated successfully", service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDTO>> delete(@PathVariable Long id) {
        return ok("Student deleted successfully", service.delete(id));
    }
}
