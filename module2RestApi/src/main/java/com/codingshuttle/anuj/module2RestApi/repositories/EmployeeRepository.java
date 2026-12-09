package com.codingshuttle.anuj.module2RestApi.repositories;

import com.codingshuttle.anuj.module2RestApi.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
}
