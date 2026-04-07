package com.example.haltt7_sd20303.controller;


import com.example.haltt7_sd20303.entity.Employee;
import com.example.haltt7_sd20303.service.EmployeeService;
import com.example.haltt7_sd20303.repository.EmployeeRepository; // PHẢI CÓ DÒNG NÀY
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeRepository employeeRepository;

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.findAll();

        return ResponseEntity
                .ok()
                .header("Custom-Header", "Custom-Value")
                .body(employees);

    }

    @GetMapping("{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable("id") long id) {

        Employee employee = employeeService.findById(id);
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Employee> addEmployee(@Valid @RequestBody Employee employee) {
        Employee savedEmployee = employeeService.add(employee);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @PutMapping("{id}")

    public ResponseEntity<Employee> updateEmployee(@Valid @RequestBody Employee employee, @PathVariable long id) {
        Employee updateEmployee = employeeService.update(employee, id);
        return new ResponseEntity<>(updateEmployee, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Employee> deleteEmployee(@PathVariable long id) {
        Employee deleteEmployee = employeeService.delete(id);
        return new ResponseEntity<>(deleteEmployee, HttpStatus.OK);
    }

//    // Endpoint tìm kiếm: /api/employees/search?name=Anh
//    @GetMapping("/search")
//    public List<Employee> search(@RequestParam String name) {
//        return employeeRepository.findByNameContainingIgnoreCase(name);
//    }
//
//    @GetMapping("/sort")
//    public List<Employee> sort() {
//        return employeeRepository.findAllByOrderByNameAsc();
//    }
//}
}




