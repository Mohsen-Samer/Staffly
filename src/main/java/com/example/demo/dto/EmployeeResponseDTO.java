
package com.example.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EmployeeResponseDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private BigDecimal salary;
    private LocalDate hireDate;
    private LocalDate terminationDate;
    private String status;
    private Long departmentId;
    private String departmentName;

    public EmployeeResponseDTO() {
    }

    public EmployeeResponseDTO(
            Long id,
            String firstName,
            String lastName,
            String email,
            BigDecimal salary,
            LocalDate hireDate,
            LocalDate terminationDate,
            String status,
            Long departmentId,
            String departmentName) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.salary = salary;
        this.hireDate = hireDate;
        this.terminationDate = terminationDate;
        this.status = status;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public LocalDate getTerminationDate() {
        return terminationDate;
    }

    public String getStatus() {
        return status;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }
}
