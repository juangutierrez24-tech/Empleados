package com.tuempresa.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.tuempresa.demo.model.EmployeeEntity;
import com.tuempresa.demo.service.EmployeeService;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
@RequestMapping("/")
public class EmployeeMvcController {

    @Autowired
    EmployeeService service;

    @GetMapping("/")
    public String getAllEmployees(@RequestParam(required = false) String keyword, Model model) {

        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("employees", service.getEmployeesByName(keyword));
        } else {
            model.addAttribute("employees", service.getAllEmployees());
        }

        model.addAttribute("keyword", keyword);
        return "list-employees";
    }
    
    @GetMapping("/edit/{id}")
    public String editEmployee(@PathVariable Long id, Model model) {
        EmployeeEntity emp = service.getEmployeeById(id);

        model.addAttribute("employee", emp);
        return "add-edit-employee";
    }
    
    @GetMapping("/add")
    public String addEmployee(Model model) {
        model.addAttribute("employee", new EmployeeEntity());
        return "add-edit-employee";
    }

    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return "redirect:/";
    }
    
    @PostMapping("/save")
    public String saveEmployee(
            @Valid @ModelAttribute EmployeeEntity employee,
            BindingResult result,
            Model model) {
    	
    	if (result.hasErrors()) {
    	    model.addAttribute("employee", employee);
    	    return "add-edit-employee";
    	}

        if (service.existsByEmail(employee.getEmail())) {
            model.addAttribute("employee", employee);
            model.addAttribute("error", "El email ya existe");
            return "add-edit-employee";
        }
        
        service.createOrUpdate(employee);
        return "redirect:/";
    }
}
