package com.example.Employee_Management_system;
import  com.example.Employee_Management_system.Employee;
import  com.example.Employee_Management_system.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServices {
    private final EmployeeRepository repository;
    public EmployeeServices(EmployeeRepository repository){
        this.repository=repository;
    }

    public List<Employee>getAllEmployees(){
        return repository.findAll();
    }
    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }


    public Employee createEmployee(Employee employee){
        return repository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee employeeDetails){
        Employee employee = getEmployeeById(id);

        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setDepartment(employeeDetails.getDepartment());
        employee.setDesignation((employeeDetails.getDesignation()));
        employee.setSalary(employeeDetails.getSalary());
        employee.setJoiningDate(employeeDetails.getJoiningDate());
        return repository.save(employee);
    }

    public void deleteEmployee(Long id){
        Employee employee = getEmployeeById(id);
        repository.delete(employee);
    }

    public List<Employee>getEmployeeByDepartment(String department){
        return repository.findByDepartment(department);
    }

    public List<Employee>getEmployeeWithSalaryGreaterThan(double salary){
        return repository.findBySalaryGreaterThan(salary);
    }
}
