
package com.example.demo.specification;

import org.springframework.data.jpa.domain.Specification;

import com.example.demo.entity.Employee;

public class EmployeeSpecification {

    public static Specification<Employee> filterEmployees(
            String keyword,
            String status,
            Long departmentId) {

        return (root, query, criteriaBuilder) -> {

            // Start with an empty condition
            var predicate = criteriaBuilder.conjunction();

            // 1. Filter by employee name or email
            if (keyword != null && !keyword.trim().isEmpty()) {

                String search = "%" + keyword.trim().toLowerCase() + "%";

                var firstName = criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("firstName")),
                        search
                );

                var lastName = criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("lastName")),
                        search
                );

                var email = criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("email")),
                        search
                );

                predicate = criteriaBuilder.and(
                        predicate,
                        criteriaBuilder.or(
                                firstName,
                                lastName,
                                email
                        )
                );
            }

            // 2. Filter by employee status
            if (status != null && !status.trim().isEmpty()) {

                predicate = criteriaBuilder.and(
                        predicate,
                        criteriaBuilder.equal(
                                root.get("status"),
                                Employee.EmployeeStatus.valueOf(
                                        status.trim().toUpperCase()
                                )
                        )
                );
            }

            // 3. Filter by department ID
            if (departmentId != null) {

                predicate = criteriaBuilder.and(
                        predicate,
                        criteriaBuilder.equal(
                                root.get("department").get("id"),
                                departmentId
                        )
                );
            }

            return predicate;
        };
    }
}
