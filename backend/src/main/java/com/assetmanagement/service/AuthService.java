package com.assetmanagement.service;

import com.assetmanagement.config.JwtUtil;
import com.assetmanagement.dto.AuthResponse;
import com.assetmanagement.dto.LoginRequest;
import com.assetmanagement.entity.Admin;
import com.assetmanagement.entity.Employee;
import com.assetmanagement.repository.AdminRepository;
import com.assetmanagement.repository.EmployeeRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final EmployeeRepository employeeRepository;
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(EmployeeRepository employeeRepository,
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil) {
        this.employeeRepository = employeeRepository;
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponse login(LoginRequest request) {
        Admin admin = adminRepository.findByEmail(request.getEmail()).orElse(null);
        if (admin != null && passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            String token = jwtUtil.generateToken(admin.getEmail(), "ADMIN", admin.getAdminId());
            return new AuthResponse(token, "ADMIN", "Login successful", admin.getAdminId());
        }

        Employee employee = employeeRepository.findByEmail(request.getEmail()).orElse(null);
        if (employee == null) {
            return new AuthResponse(null, null, "Invalid credentials", null);
        }

        if (!passwordEncoder.matches(request.getPassword(), employee.getPassword())) {
            return new AuthResponse(null, null, "Invalid credentials", null);
        }

        String token = jwtUtil.generateToken(employee.getEmail(), "EMPLOYEE", employee.getEmpId());
        return new AuthResponse(token, "EMPLOYEE", "Login successful", employee.getEmpId());
    }
}
