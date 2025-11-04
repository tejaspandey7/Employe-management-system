package com.example.Employee_Management_system;
import com.example.Employee_Management_system.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long>{
    List<Employee>findByDepartment(String department );
    List<Employee>findByDesignation(String designation);
    List<Employee>findBySalaryGreaterThan(Double salary);
    List<Employee>findByFirstNameContainingIgnoreCase(String keyword);

}
