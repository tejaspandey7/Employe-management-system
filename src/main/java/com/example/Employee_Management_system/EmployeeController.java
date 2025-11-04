package com.example.Employee_Management_system;
import com.example.Employee_Management_system.EmployeeManagementSystemApplication;
import com.example.Employee_Management_system.Employee;
import com.example.Employee_Management_system.EmployeeServices;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/employees")
public class EmployeeController {
    public final EmployeeServices services;

    public EmployeeController(EmployeeServices services){
        this.services = services;
    }

    @GetMapping
    public List<Employee>getAllEmployee(){
        return services.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id){
        return services.getEmployeeById(id);
    }

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee){
        return services.createEmployee(employee);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, Employee employee){
        return services.updateEmployee(id,employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id){
        services.deleteEmployee(id);
        return "Employee with" + id + "deleted successfully!";
    }

    @GetMapping("/department/{dept}")
    public List<Employee> getByDepartment(@PathVariable String dept){
        return services.getEmployeeByDepartment(dept);
    }

    @GetMapping("/salary/{amount}")
    public List<Employee> getBySalaryGreaterThan(Double amount){
        return services.getEmployeeWithSalaryGreaterThan(amount);
    }
}
