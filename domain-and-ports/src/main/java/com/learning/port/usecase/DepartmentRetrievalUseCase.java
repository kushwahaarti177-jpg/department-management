package com.learning.port.usecase;

import com.learning.domain.Department;

import java.util.List;

/**
 * Use case interface for retrieving Department entities.
 * This interface defines the contract for fetching Department(s).
 */
public interface DepartmentRetrievalUseCase {

    Department retrieveDepartment(String name);

    List<Department> retrieveAllDepartments();
}
