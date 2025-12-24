package com.spring.jpa.student.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.jpa.shared.util.exception.DuplicateResourceException;
import com.spring.jpa.shared.util.exception.ResourceNotFoundException;
import com.spring.jpa.student.dao.StudentRepository;
import com.spring.jpa.student.dto.StudentRequestDTO;
import com.spring.jpa.student.dto.StudentResponseDTO;
import com.spring.jpa.student.dto.StudentUpdateRequestDTO;
import com.spring.jpa.student.entity.Student;
import com.spring.jpa.student.mapper.StudentMapper;
import com.spring.jpa.student.model.StudentModel;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    @Override
    public List<StudentResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(StudentMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public StudentResponseDTO getById(Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        return StudentMapper.toResponse(student);
    }

    @Override
    public StudentResponseDTO create(StudentRequestDTO dto) {
        if (repository.existsByEmail(dto.email())) {
            throw new DuplicateResourceException("Student with this email already exists");
        }

        Student student = StudentMapper.toEntity(dto);
        repository.save(student);

        return StudentMapper.toResponse(student);
    }

    @Override
    public StudentResponseDTO update(Long id, StudentUpdateRequestDTO dto) {
        Student entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        StudentModel model = StudentMapper.toModel(entity);

        if (dto.name() != null) {
            model.changeName(dto.name());
        }

        if (dto.email() != null) {
            if (repository.existsByEmail(dto.email())
                    && !dto.email().equals(entity.getEmail())) {
                throw new DuplicateResourceException("Student with this email already exists");
            }
            model.changeEmail(dto.email());
        }

        if (dto.active() != null && !dto.active()) {
            model.deactivate();
        }

        StudentMapper.updateEntity(entity, model);

        return StudentMapper.toResponse(entity);
    }

    @Override
    public StudentResponseDTO delete(Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        repository.delete(student);
        return StudentMapper.toResponse(student);
    }
}
