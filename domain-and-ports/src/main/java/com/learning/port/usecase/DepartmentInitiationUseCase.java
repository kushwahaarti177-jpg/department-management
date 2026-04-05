package com.learning.port.usecase;

import com.learning.domain.Department;
import com.learning.port.usecase.command.DepartmentCommand;

/**
 * Use case interface for initiating Department entities.
 * This interface defines the contract for adding a new Department.
 */
public interface DepartmentInitiationUseCase {

    Department addDepartment(DepartmentCommand command);
}
