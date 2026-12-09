package com.codingshuttle.anuj.module2RestApi.services;

import com.codingshuttle.anuj.module2RestApi.dtos.EmployeeDTO;
import com.codingshuttle.anuj.module2RestApi.entities.Employee;
import com.codingshuttle.anuj.module2RestApi.exceptions.ResourceNotFoundException;
import com.codingshuttle.anuj.module2RestApi.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;
    private final ObjectMapper objectMapper;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper, ObjectMapper objectMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
        this.objectMapper = objectMapper;
    }

    public List<EmployeeDTO> getAllEmployees(Integer age, String sortBy) {
        List<Employee> employees = employeeRepository.findAll();
//        return employees.stream().map(employee -> new EmployeeDTO(employee.getId(),employee.getName(),employee.getEmail(),employee.getAge(),employee.getDateOfJoining(),employee.getIsActive())).toList();
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeDTO.class)).toList();
    }


    public Optional<EmployeeDTO> getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .map(employee -> modelMapper.map(employee, EmployeeDTO.class));
    }

    public EmployeeDTO createNewEmployee(EmployeeDTO employeeDTO) {
        Employee employee = modelMapper.map(employeeDTO, Employee.class);
        Employee savedEmployee = employeeRepository.save(employee);
        return modelMapper.map(savedEmployee, EmployeeDTO.class);
    }

    public EmployeeDTO updateEmployeeDetails(Long id, EmployeeDTO employeeDTO) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Resource Not Found with id: " + id));
        modelMapper.map(employeeDTO, employee);
        employee.setId(id);
        Employee savedEmployee = employeeRepository.save(employee);
        return modelMapper.map(savedEmployee, EmployeeDTO.class);
    }

    public void isExistById(Long id) {
        boolean exists = employeeRepository.existsById(id);
        if(!exists) throw new ResourceNotFoundException("Resource Not Found with id: " + id);
    }

    public EmployeeDTO updateEmployeeDetail(Long id, Map<String, Object> updates) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Resource Not Found with id: " + id));
// REFLECION API
//        updates.forEach((field, value) -> {
//            if (field.equals("id")) return; // Protect primary key
//
//            Field fieldToBeUpdated = ReflectionUtils.findField(Employee.class, field);
//            if (fieldToBeUpdated != null) {
//                fieldToBeUpdated.setAccessible(true);
//                ReflectionUtils.setField(fieldToBeUpdated, employee, value);
//            }
//        });

//      OBJECTMAPPER
        updates.remove("id"); // Prevent client from overwriting primary key
        try {
            objectMapper.updateValue(employee, updates);
        } catch (JacksonException e) {
            throw new IllegalArgumentException("Invalid update fields provided", e);
        }
        Employee savedEmployee = employeeRepository.save(employee);
        return modelMapper.map(savedEmployee, EmployeeDTO.class);
    }

    public Boolean deleteEmployeeById(Long id) {
        isExistById(id);
        employeeRepository.deleteById(id);
        return true;
    }
}
