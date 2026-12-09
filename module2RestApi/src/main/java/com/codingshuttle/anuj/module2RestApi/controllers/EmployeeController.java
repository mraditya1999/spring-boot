package com.codingshuttle.anuj.module2RestApi.controllers;

import com.codingshuttle.anuj.module2RestApi.dtos.EmployeeDTO;
import com.codingshuttle.anuj.module2RestApi.entities.Employee;
import com.codingshuttle.anuj.module2RestApi.exceptions.ResourceNotFoundException;
import com.codingshuttle.anuj.module2RestApi.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path = "/")
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(@RequestParam(required = false) Integer age, @RequestParam(required = false) String sortBy) {
        return ResponseEntity.ok(employeeService.getAllEmployees(age, sortBy));
    }

    @GetMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "employeeId") Long id) {
        Optional<EmployeeDTO> employeeDTO = employeeService.getEmployeeById(id);
        return employeeDTO.map(ResponseEntity::ok).orElseThrow(() -> new ResourceNotFoundException("Resource not found with id: " + id));
    }

    @PostMapping(path = "/")
    public ResponseEntity<EmployeeDTO> createNewEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {
        EmployeeDTO savedEmployeeDTO = employeeService.createNewEmployee(employeeDTO);
        return new ResponseEntity<>(savedEmployeeDTO, HttpStatus.CREATED);
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployeeDetails(@PathVariable Long id, @Valid @RequestBody EmployeeDTO employeeDTO) {
        return ResponseEntity.ok(employeeService.updateEmployeeDetails(id, employeeDTO));
    }

    @PatchMapping(path = "/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployeeDetail(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        EmployeeDTO employeeDTO = employeeService.updateEmployeeDetail(id, updates);
        if (employeeDTO == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeDTO);
    }

    @DeleteMapping(path = "/{id}")
    public void DeleteEmployeeById(@PathVariable Long id) {
        boolean isDeleted = employeeService.deleteEmployeeById(id);
        if (isDeleted) ResponseEntity.ok();
    }
}
