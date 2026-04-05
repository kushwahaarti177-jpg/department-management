package com.learning.port.usecase;

/**
 * Use case interface for deleting Department entities.
 * This interface defines the contract for deleting a Department.
 */
public interface DepartmentDeleteUseCase {

    void deleteDepartment(String name);
}
