
package com.example.demo.service;

import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.TransferHistoryRequestDTO;
import com.example.demo.dto.TransferHistoryResponseDTO;
import com.example.demo.entity.Employee;
import com.example.demo.entity.Department;
import com.example.demo.entity.TransferHistory;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.TransferHistoryRepository;

@Service
public class TransferHistoryServiceImpl implements TransferHistoryService {

    private final TransferHistoryRepository transferHistoryRepository;
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public TransferHistoryServiceImpl(
            TransferHistoryRepository transferHistoryRepository,
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository) {

        this.transferHistoryRepository = transferHistoryRepository;
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    @Transactional
    @CacheEvict(
            value = {"employees", "departments"},
            allEntries = true
    )
    public TransferHistoryResponseDTO createTransfer(
            TransferHistoryRequestDTO requestDTO) {

        Employee employee = employeeRepository.findById(requestDTO.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + requestDTO.getEmployeeId()
                ));

        Department fromDepartment = departmentRepository
                .findById(requestDTO.getFromDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "From Department not found with ID: " + requestDTO.getFromDepartmentId()
                ));

        Department toDepartment = departmentRepository
                .findById(requestDTO.getToDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "To Department not found with ID: " + requestDTO.getToDepartmentId()
                ));

        if (fromDepartment.getId().equals(toDepartment.getId())) {
            throw new IllegalArgumentException(
                    "From Department and To Department must be different"
            );
        }

        if (employee.getDepartment() == null ||
                !employee.getDepartment().getId().equals(fromDepartment.getId())) {

            throw new IllegalArgumentException(
                    "Employee does not belong to the selected From Department"
            );
        }

        TransferHistory transfer = new TransferHistory();

        transfer.setEmployee(employee);
        transfer.setFromDepartment(fromDepartment);
        transfer.setToDepartment(toDepartment);
        transfer.setTransferDate(requestDTO.getTransferDate());

        employee.setDepartment(toDepartment);

        employeeRepository.save(employee);

        TransferHistory savedTransfer =
                transferHistoryRepository.save(transfer);

        return convertToResponseDTO(savedTransfer);
    }

    @Override
    public List<TransferHistoryResponseDTO> getAllTransfers() {

        return transferHistoryRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    public TransferHistoryResponseDTO getTransferById(Long id) {

        TransferHistory transfer = transferHistoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Transfer not found with ID: " + id
                ));

        return convertToResponseDTO(transfer);
    }

    @Override
    public void deleteTransfer(Long id) {

        TransferHistory transfer = transferHistoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Transfer not found with ID: " + id
                ));

        transferHistoryRepository.delete(transfer);
    }

    private TransferHistoryResponseDTO convertToResponseDTO(
            TransferHistory transfer) {

        Employee employee = transfer.getEmployee();
        Department fromDepartment = transfer.getFromDepartment();
        Department toDepartment = transfer.getToDepartment();

        String employeeName =
                employee.getFirstName() + " " + employee.getLastName();

        return new TransferHistoryResponseDTO(
                transfer.getId(),
                employee.getId(),
                employeeName,
                fromDepartment.getId(),
                fromDepartment.getName(),
                toDepartment.getId(),
                toDepartment.getName(),
                transfer.getTransferDate()
        );
    }
}
