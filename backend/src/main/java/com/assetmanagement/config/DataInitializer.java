package com.assetmanagement.config;

import com.assetmanagement.entity.Admin;
import com.assetmanagement.entity.Employee;
import com.assetmanagement.repository.AdminRepository;
import com.assetmanagement.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner createDefaultData(AdminRepository adminRepository,
            EmployeeRepository employeeRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {
            if (adminRepository.findByEmail("admin@gmail.com").isEmpty()) {
                Admin admin = new Admin();
                admin.setName("System Admin");
                admin.setEmail("admin@gmail.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole("ADMIN");
                adminRepository.save(admin);
            }

            List<Employee> demoEmployees = List.of(
                    buildEmployee("EMP1001", "John Carter", "Software Engineer", "IT", "9876543210", "john.carter@company.com", "john123", passwordEncoder),
                    buildEmployee("EMP1002", "Aisha Khan", "HR Executive", "HR", "9876543211", "aisha.khan@company.com", "aisha123", passwordEncoder),
                    buildEmployee("EMP1003", "Ravi Kumar", "Support Analyst", "IT", "9876543212", "ravi.kumar@company.com", "ravi123", passwordEncoder)
            );

            for (Employee employee : demoEmployees) {
                if (employeeRepository.findByEmail(employee.getEmail()).isEmpty()) {
                    employeeRepository.save(employee);
                }
            }
        };
    }

    private Employee buildEmployee(String employeeId,
            String name,
            String role,
            String department,
            String phoneNumber,
            String email,
            String password,
            PasswordEncoder passwordEncoder) {
        Employee employee = new Employee();
        employee.setEmployeeId(employeeId);
        employee.setName(name);
        employee.setRole(role);
        employee.setDepartment(department);
        employee.setPhoneNumber(phoneNumber);
        employee.setEmail(email);
        employee.setPassword(passwordEncoder.encode(password));
        employee.setStatus("APPROVED");
        return employee;
    }
}
