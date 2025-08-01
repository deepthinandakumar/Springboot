package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/demo/employee")

public class EmployeeController {
    @Autowired // internaly connects controller and repository
    private EmployeeRepository employeeRepository; // to connect repository and controller
    @GetMapping   // to fech all data the data
    public List<Employee> getAllEmpDetails(){
        return employeeRepository.findAll(); //to fech the records in table
    }

    @PostMapping // to insert the dats
    public Employee insertEmp(@RequestBody  Employee employee){
       return employeeRepository.save(employee);
    }
    @GetMapping("{id}")
    public Employee getEmpById(@PathVariable long id){
        return employeeRepository.findById(id).orElse(null);
    }
    @PutMapping("{id}")
    public Employee updateEmp(@PathVariable long id, @RequestBody Employee e){

        Employee employee1 = employeeRepository.findById(id).orElse(null);
        employee1.setName(e.getName());
        employee1.setAddress(e.getAddress());
        return employeeRepository.save(employee1);

    }
    @DeleteMapping("{id}")
    public Employee deleteEmp(@PathVariable long id){
        Employee employe2 = employeeRepository.findById(id).orElse(null);
        if (employe2 != null){
            employeeRepository.delete(employe2);
        }
        return employe2;
    }
}
