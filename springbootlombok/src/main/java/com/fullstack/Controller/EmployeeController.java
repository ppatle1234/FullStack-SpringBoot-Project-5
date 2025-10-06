package com.fullstack.Controller;

import com.fullstack.Model.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    List<Employee> employees = List.of(new Employee(101,"Prashant", 455873.23,9384842),
                              new Employee(102, "Nakul",34335.21,4344332),
                              new Employee(103,"Rakesh",345334.21,576454455));

    @GetMapping("/findall")
    public ResponseEntity<List<Employee>> findAll(){
        return new ResponseEntity<List<Employee>>(employees, HttpStatus.OK);
    }

    @GetMapping("/findbyid/{empId}")
    public ResponseEntity<Employee> findById(@PathVariable int empId){
        return new ResponseEntity<Employee>(employees.stream().filter(emp -> emp.getEmpId() == empId).toList().get(0), HttpStatus.OK);
    }

    @GetMapping("/findbysalary/{empSalary}")
    public ResponseEntity<List<Employee>> findBySalary(@PathVariable double empSalary){
        return new ResponseEntity<List<Employee>>(employees.stream().filter(emp -> emp.getEmpSalary() >= empSalary).toList(), HttpStatus.OK);
    }
}
