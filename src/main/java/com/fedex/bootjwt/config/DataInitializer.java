package com.fedex.bootjwt.config;

import com.fedex.bootjwt.entity.Employee;
import com.fedex.bootjwt.entity.User;
import com.fedex.bootjwt.repository.EmployeeRepository;
import com.fedex.bootjwt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Seeds the H2 in-memory database with default users and sample employees on startup.
 * <p>
 * Default credentials
 * admin / admin123  (ROLE_ADMIN)
 * user  / user123   (ROLE_USER)
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedUsers();
        seedEmployees();
    }

    private void seedUsers() {
        if (userRepository.count() == 0) {
            userRepository.save(User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .role("ADMIN")
                    .build());

            userRepository.save(User.builder()
                    .username("user")
                    .password(passwordEncoder.encode("user123"))
                    .role("USER")
                    .build());

            log.info("✔ Seeded 2 users: admin / user");
        }
    }

    private void seedEmployees() {
        if (employeeRepository.count() == 0) {
            employeeRepository.save(Employee.builder().name("Alice Johnson").comp("FedEx").exp(5).build());
            employeeRepository.save(Employee.builder().name("Bob Smith").comp("FedEx").exp(3).build());
            employeeRepository.save(Employee.builder().name("Charlie Brown").comp("UPS").exp(7).build());
            log.info("✔ Seeded 3 sample employees");
        }
    }
}

