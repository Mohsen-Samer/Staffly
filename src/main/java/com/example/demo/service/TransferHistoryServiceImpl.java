
package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.TransferHistoryRequestDTO;
import com.example.demo.dto.TransferHistoryResponseDTO;
import com.example.demo.entity.Employee;
import com.example.demo.entity.Department;
import com.example.demo.entity.TransferHistory;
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

    // Create Transfer
    @Override
    @Transactional
    public TransferHistoryResponseDTO createTransfer(
            TransferHistoryRequestDTO requestDTO) {

        Employee employee = employeeRepository.findById(requestDTO.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Department fromDepartment = departmentRepository
                .findById(requestDTO.getFromDepartmentId())
                .orElseThrow(() -> new RuntimeException("From Department not found"));

        Department toDepartment = departmentRepository
                .findById(requestDTO.getToDepartmentId())
                .orElseThrow(() -> new RuntimeException("To Department not found"));

        if (fromDepartment.getId().equals(toDepartment.getId())) {
            throw new RuntimeException("Departments must be different");
        }

        if (employee.getDepartment() == null ||
                !employee.getDepartment().getId().equals(fromDepartment.getId())) {
            throw new RuntimeException(
                    "Employee does not belong to the selected From Department");
        }

        TransferHistory transfer = new TransferHistory();

        transfer.setEmployee(employee);
        transfer.setFromDepartment(fromDepartment);
        transfer.setToDepartment(toDepartment);
        transfer.setTransferDate(requestDTO.getTransferDate());

        // Update employee's current department
        employee.setDepartment(toDepartment);
        employeeRepository.save(employee);

        TransferHistory savedTransfer =
                transferHistoryRepository.save(transfer);

        return convertToResponseDTO(savedTransfer);
    }

    // Get All Transfers
    @Override
    public List<TransferHistoryResponseDTO> getAllTransfers() {

        return transferHistoryRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Get Transfer By ID
    @Override
    public TransferHistoryResponseDTO getTransferById(Long id) {

        TransferHistory transfer = transferHistoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transfer not found"));

        return convertToResponseDTO(transfer);
    }

    // Delete Transfer
    @Override
    public void deleteTransfer(Long id) {

        TransferHistory transfer = transferHistoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transfer not found"));

        transferHistoryRepository.delete(transfer);
    }

    // Convert Entity to Response DTO
    private TransferHistoryResponseDTO convertToResponseDTO(
            TransferHistory transfer) {

        Employee employee = transfer.getEmployee();
        Department fromDepartment = transfer.getFromDepartment();
        Department toDepartment = transfer.getToDepartment();

        String employeeName = employee.getFirstName() + " "
                + employee.getLastName();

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
