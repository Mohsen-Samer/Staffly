
package com.example.demo.dto;

import java.time.LocalDate;

public class TransferHistoryResponseDTO {

    private Long id;
    private Long employeeId;
    private String employeeName;
    private Long fromDepartmentId;
    private String fromDepartmentName;
    private Long toDepartmentId;
    private String toDepartmentName;
    private LocalDate transferDate;

    public TransferHistoryResponseDTO() {
    }

    public TransferHistoryResponseDTO(
            Long id,
            Long employeeId,
            String employeeName,
            Long fromDepartmentId,
            String fromDepartmentName,
            Long toDepartmentId,
            String toDepartmentName,
            LocalDate transferDate) {

        this.id = id;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.fromDepartmentId = fromDepartmentId;
        this.fromDepartmentName = fromDepartmentName;
        this.toDepartmentId = toDepartmentId;
        this.toDepartmentName = toDepartmentName;
        this.transferDate = transferDate;
    }

    public Long getId() {
        return id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public Long getFromDepartmentId() {
        return fromDepartmentId;
    }

    public String getFromDepartmentName() {
        return fromDepartmentName;
    }

    public Long getToDepartmentId() {
        return toDepartmentId;
    }

    public String getToDepartmentName() {
        return toDepartmentName;
    }

    public LocalDate getTransferDate() {
        return transferDate;
    }
}
