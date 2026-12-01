
package com.example.demo.service;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import com.example.demo.dto.DepartmentRequestDTO;
import com.example.demo.dto.DepartmentResponseDTO;
import com.example.demo.entity.Department;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    @CacheEvict(value = "departments", allEntries = true)
    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO requestDTO) {

        Department department = new Department();
        department.setName(requestDTO.getName());

        Department savedDepartment = departmentRepository.save(department);

        return convertToResponseDTO(savedDepartment);
    }

    @Override
    @Cacheable(value = "departments")
    public List<DepartmentResponseDTO> getAllDepartments() {

        return departmentRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    public DepartmentResponseDTO getDepartmentById(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + id
                ));

        return convertToResponseDTO(department);
    }

    @Override
    @CacheEvict(value = "departments", allEntries = true)
    public DepartmentResponseDTO updateDepartment(
            Long id, DepartmentRequestDTO requestDTO) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + id
                ));

        department.setName(requestDTO.getName());

        Department updatedDepartment = departmentRepository.save(department);

        return convertToResponseDTO(updatedDepartment);
    }

    @Override
    @CacheEvict(value = "departments", allEntries = true)
    public void deleteDepartment(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + id
                ));

        departmentRepository.delete(department);
    }

    private DepartmentResponseDTO convertToResponseDTO(Department department) {

        return new DepartmentResponseDTO(
                department.getId(),
                department.getName()
        );
    }
}
