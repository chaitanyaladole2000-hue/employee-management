package com.chaitanya.employeemanagement.service;

import com.chaitanya.employeemanagement.dto.EmployeeDTO;
import com.chaitanya.employeemanagement.exception.DuplicateEmailException;
import com.chaitanya.employeemanagement.exception.EmployeeNotFoundException;
import com.chaitanya.employeemanagement.model.Employee;
import com.chaitanya.employeemanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer: holds business logic and converts between
 * the Employee entity and EmployeeDTO, keeping the controller
 * and repository layers decoupled from each other.
 */
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public EmployeeDTO getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
        return toDTO(employee);
    }

    public EmployeeDTO createEmployee(EmployeeDTO dto) {
        employeeRepository.findByEmail(dto.getEmail()).ifPresent(e -> {
            throw new DuplicateEmailException("An employee with email " + dto.getEmail() + " already exists");
        });

        Employee employee = toEntity(dto);
        employee.setId(null); // ensure a new row is always created
        Employee saved = employeeRepository.save(employee);
        return toDTO(saved);
    }

    public EmployeeDTO updateEmployee(Long id, EmployeeDTO dto) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));

        employeeRepository.findByEmail(dto.getEmail()).ifPresent(e -> {
            if (!e.getId().equals(id)) {
                throw new DuplicateEmailException("Email " + dto.getEmail() + " is already used by another employee");
            }
        });

        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setDepartment(dto.getDepartment());
        existing.setSalary(dto.getSalary());

        Employee updated = employeeRepository.save(existing);
        return toDTO(updated);
    }

    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new EmployeeNotFoundException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
    }

    // ---- mapping helpers ----

    private EmployeeDTO toDTO(Employee employee) {
        return new EmployeeDTO(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getSalary()
        );
    }

    private Employee toEntity(EmployeeDTO dto) {
        return new Employee(
                dto.getId(),
                dto.getName(),
                dto.getEmail(),
                dto.getDepartment(),
                dto.getSalary()
        );
    }
}
