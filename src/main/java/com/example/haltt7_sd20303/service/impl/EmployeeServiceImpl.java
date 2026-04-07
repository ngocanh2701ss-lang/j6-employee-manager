package com.example.haltt7_sd20303.service.impl;

import com.example.haltt7_sd20303.entity.Employee;
import com.example.haltt7_sd20303.exception.CustomResourceNotFoundException;
import com.example.haltt7_sd20303.repository.EmployeeRepository;
import com.example.haltt7_sd20303.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee findById(long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new CustomResourceNotFoundException("Không tìm thấy nhân viên có ID: " + id));
    }

    // --- HÀM THÊM MỚI (ADD) ---
    @Override
    public Employee add(Employee employee) {
        // Xóa ID nếu người dùng lỡ truyền vào để đảm bảo Hibernate tạo bản ghi mới (IDENTITY)
        employee.setId(null);
        return employeeRepository.save(employee);
    }

    // --- HÀM CẬP NHẬT (UPDATE) ---
    @Override
    public Employee update(Employee employee, long id) {
        return employeeRepository.findById(id)
                .map(existing -> {
                    // Cập nhật các trường dữ liệu
                    if (employee.getName() != null) existing.setName(employee.getName());
                    if (employee.getEmail() != null) existing.setEmail(employee.getEmail());

                    // Lưu ý: double là kiểu nguyên thủy nên không check null được bằng != null
                    // Nó sẽ lấy giá trị từ JSON bạn gửi lên (mặc định là 0.0 nếu thiếu)
                    existing.setSallary(employee.getSallary());

                    return employeeRepository.save(existing);
                })
                .orElseThrow(() -> new CustomResourceNotFoundException("Không tìm thấy nhân viên ID: " + id + " để cập nhật"));
    }

    // --- HÀM XÓA (DELETE) ---
    @Override
    public Employee delete(long id) {
        // Bước 1: Gọi findById để kiểm tra sự tồn tại. 
        // Nếu không có, hàm findById ở trên sẽ tự ném lỗi 404 về Postman.
        Employee deleteEmployee = findById(id);

        // Bước 2: Nếu tìm thấy, thực hiện xóa
        employeeRepository.deleteById(id);

        // Trả về đối tượng vừa xóa để Controller hiển thị thông báo
        return deleteEmployee;
    }
}