
package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.DepartmentRequestDTO;
import com.example.demo.dto.DepartmentResponseDTO;
import com.example.demo.entity.Department;
import com.example.demo.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // Create Department
    @Override
    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO requestDTO) {

        Department department = new Department();

        department.setName(requestDTO.getName());

        Department savedDepartment = departmentRepository.save(department);

        return convertToResponseDTO(savedDepartment);
    }

    // Get All Departments
    @Override
    public List<DepartmentResponseDTO> getAllDepartments() {

        return departmentRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Get Department By ID
    @Override
    public DepartmentResponseDTO getDepartmentById(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        return convertToResponseDTO(department);
    }

    // Update Department
    @Override
    public DepartmentResponseDTO updateDepartment(Long id, DepartmentRequestDTO requestDTO) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        department.setName(requestDTO.getName());

        Department updatedDepartment = departmentRepository.save(department);

        return convertToResponseDTO(updatedDepartment);
    }

    // Delete Department
    @Override
    public void deleteDepartment(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        departmentRepository.delete(department);
    }

    // Convert Entity to Response DTO
    private DepartmentResponseDTO convertToResponseDTO(Department department) {

        return new DepartmentResponseDTO(
                department.getId(),
                department.getName()
        );
    }
}
