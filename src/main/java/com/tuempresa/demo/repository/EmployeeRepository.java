package com.tuempresa.demo.repository;

import org.springframework.data.repository.CrudRepository;
import com.tuempresa.demo.model.EmployeeEntity;

public interface EmployeeRepository extends CrudRepository<EmployeeEntity, Long> {
	boolean existsByEmail(String email);
}