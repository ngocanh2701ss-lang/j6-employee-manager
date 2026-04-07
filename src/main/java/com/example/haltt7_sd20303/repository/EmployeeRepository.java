package com.example.haltt7_sd20303.repository;

import com.example.haltt7_sd20303.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.haltt7_sd20303.repository.EmployeeRepository;
import java.util.List; // Để dùng được List<Employee>
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

//    // Tìm kiếm theo tên (chứa từ khóa, không phân biệt hoa thường)
//    List<Employee> findByNameContainingIgnoreCase(String name);
//
//    // Sắp xếp theo tên từ A-Z
//    List<Employee> findAllByOrderByNameAsc();
}
