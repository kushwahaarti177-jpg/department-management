package com.learning.port.usecase;

import com.learning.port.usecase.command.DepartmentCommand;

/**
 * Use case interface for updating Department entities.
 * This interface defines the contract for updating a Department.
 */
public interface DepartmentUpdateUseCase {

    void updateDepartment(String name, DepartmentCommand command);
}
