
package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.dto.EmployeeRequestDTO;
import com.example.demo.dto.EmployeeResponseDTO;
import com.example.demo.entity.Employee;
import com.example.demo.entity.Department;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.specification.EmployeeSpecification;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository) {

        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    // Create Employee
    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO requestDTO) {

        Department department = departmentRepository.findById(requestDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        Employee employee = new Employee();

        employee.setFirstName(requestDTO.getFirstName());
        employee.setLastName(requestDTO.getLastName());
        employee.setEmail(requestDTO.getEmail());
        employee.setSalary(requestDTO.getSalary());
        employee.setHireDate(requestDTO.getHireDate());
        employee.setTerminationDate(requestDTO.getTerminationDate());
        employee.setStatus(Employee.EmployeeStatus.valueOf(requestDTO.getStatus()));
        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);

        return convertToResponseDTO(savedEmployee);
    }

    // Get All Employees
    @Override
    public List<EmployeeResponseDTO> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Get Employee By ID
    @Override
    public EmployeeResponseDTO getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return convertToResponseDTO(employee);
    }

    // Update Employee
    @Override
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO requestDTO) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Department department = departmentRepository.findById(requestDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        employee.setFirstName(requestDTO.getFirstName());
        employee.setLastName(requestDTO.getLastName());
        employee.setEmail(requestDTO.getEmail());
        employee.setSalary(requestDTO.getSalary());
        employee.setHireDate(requestDTO.getHireDate());
        employee.setTerminationDate(requestDTO.getTerminationDate());
        employee.setStatus(Employee.EmployeeStatus.valueOf(requestDTO.getStatus()));
        employee.setDepartment(department);

        Employee updatedEmployee = employeeRepository.save(employee);

        return convertToResponseDTO(updatedEmployee);
    }

    // Delete Employee
    @Override
    public void deleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employeeRepository.delete(employee);
    }

    // Convert Entity to Response DTO
    private EmployeeResponseDTO convertToResponseDTO(Employee employee) {

        Long departmentId = null;
        String departmentName = null;

        if (employee.getDepartment() != null) {
            departmentId = employee.getDepartment().getId();
            departmentName = employee.getDepartment().getName();
        }

        return new EmployeeResponseDTO(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getSalary(),
                employee.getHireDate(),
                employee.getTerminationDate(),
                employee.getStatus().name(),
                departmentId,
                departmentName
        );
    }

    // Search + Filtering + Sorting + Pagination
    @Override
    public Page<EmployeeResponseDTO> searchEmployees(
            String keyword,
            String status,
            Long departmentId,
            Pageable pageable) {

        return employeeRepository.findAll(
                EmployeeSpecification.filterEmployees(
                        keyword,
                        status,
                        departmentId
                ),
                pageable
        ).map(this::convertToResponseDTO);
    }
}
