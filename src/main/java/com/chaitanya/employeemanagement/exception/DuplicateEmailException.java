package com.chaitanya.employeemanagement.exception;

/**
 * Thrown when trying to create/update an employee with an email
 * that already belongs to another employee.
 */
public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String message) {
        super(message);
    }
}
