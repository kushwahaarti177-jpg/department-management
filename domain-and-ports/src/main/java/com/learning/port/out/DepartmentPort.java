package com.learning.port.out;

import com.learning.domain.Department;

import java.util.List;

/**
 * Port interface for managing Department entities.
 * This interface defines the operations that can be performed on Department entities,
 * such as saving, finding by ID, and deleting by ID.
 */
public interface DepartmentPort {

    /**
     * Saves a Department entity.
     *
     * @param Department The Department entity to be saved.
     * @return The saved Department entity.
     */
    Department save(Department Department);

    /**
     * Updates a Department entity.
     *
     * @param Department The Department entity to be updated.
     */
    void update(Department Department);

    /**
     * Finds a Department entity by its unique identifier.
     *
     * @param name The unique identifier of the Department entity.
     * @return The Department entity if found, otherwise null.
     */
    Department getDepartmentById(String name);

    /**
     * Deletes a Department entity by its unique identifier.
     *
     * @param name The unique identifier of the Department entity to be deleted.
     */
    void deleteDepartmentById(String name);

    /**
     * Retrieves all Department entities.
     *
     * @return A list of all Department entities.
     */
    List<Department> retrieveAll();
}
