
package com.training.employee_management.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.training.employee_management.model.Employee;

public interface EmployeeRepository extends MongoRepository<Employee, Integer> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndEmployeeIdNot(String email, Integer employeeId);

    boolean existsByMobileNumber(String mobileNumber);

    boolean existsByMobileNumberAndEmployeeIdNot(String mobileNumber, Integer employeeId);

    List<Employee> findByDepartmentIgnoreCase(String department);

    List<Employee> findByEmploymentTypeIgnoreCase(String employmentType);
}
