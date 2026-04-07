package com.example.haltt7_sd20303.service;


import com.example.haltt7_sd20303.entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();

    Employee findById(long id);

    Employee add(Employee employee);

    Employee update(Employee employee, long id);

    Employee delete(long id);


}
