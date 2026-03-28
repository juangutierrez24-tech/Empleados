package com.tuempresa.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tuempresa.demo.model.EmployeeEntity;
import com.tuempresa.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository repository;

    public List<EmployeeEntity> getAllEmployees() {
        return StreamSupport
                .stream(repository.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }

    public List<EmployeeEntity> getEmployeesByName(String name) {
        return StreamSupport
                .stream(repository.findAll().spliterator(), false)
                .filter(emp -> emp.getFirstName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }
    
    public EmployeeEntity getEmployeeById(Long id) {
        return repository.findById(id).orElse(null);
    }
    
    public List<String> getEmployeeNames() {
        return StreamSupport
                .stream(repository.findAll().spliterator(), false)
                .map(emp -> emp.getFirstName() + " " + emp.getLastName())
                .collect(Collectors.toList());
    }
    
    public List<EmployeeEntity> getEmployeesSorted() {
        return StreamSupport
                .stream(repository.findAll().spliterator(), false)
                .sorted((e1, e2) -> e1.getFirstName().compareTo(e2.getFirstName()))
                .collect(Collectors.toList());
    }
    
    
    public EmployeeEntity createOrUpdate(EmployeeEntity entity) {
       return repository.save(entity);
    }

    public boolean existsByEmail(String email) {
        return StreamSupport
                .stream(repository.findAll().spliterator(), false)
                .anyMatch(emp -> emp.getEmail().equalsIgnoreCase(email));
    }
    
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }
}