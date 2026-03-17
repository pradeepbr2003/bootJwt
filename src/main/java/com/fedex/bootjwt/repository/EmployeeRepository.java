package com.fedex.bootjwt.repository;

import com.fedex.bootjwt.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}

