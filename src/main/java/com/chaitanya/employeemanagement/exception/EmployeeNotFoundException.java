package com.chaitanya.employeemanagement.exception;

/**
 * Thrown when an employee with the given id (or email) cannot be found.
 */
public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
