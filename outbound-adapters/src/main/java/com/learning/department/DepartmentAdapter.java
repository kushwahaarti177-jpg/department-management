package com.learning.department;

import com.learning.domain.Department;
import com.learning.port.out.DepartmentPort;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.Cacheable;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.util.List;

@ApplicationScoped
@RequiredArgsConstructor
@Cacheable
public class DepartmentAdapter implements DepartmentPort, PanacheRepositoryBase<DepartmentEntity, String> {

    private final DepartmentMapper departmentMapper;

    /**
     * Saves a Department entity.
     *
     * @param Department The Department entity to be saved.
     * @return The saved Department entity.
     */
    @Override
    public Department save(Department Department) {
        DepartmentEntity entity = departmentMapper.mapToEntity(Department);
        persist(entity);
        return Department;
    }

    /**
     * Updates a Department entity.
     *
     * @param Department The Department entity to be updated.
     */
    @Override
    public void update(Department Department) {
        getEntityManager().merge(departmentMapper.mapToEntity(Department));
    }

    /**
     * Finds a Department entity by its unique identifier.
     *
     * @param name The unique identifier of the Department entity.
     * @return The Department entity if found, otherwise null.
     */
    @Override
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    public Department getDepartmentById(String name) {
        System.out.println("Fetching Department with ID: " + name);
        DepartmentEntity DepartmentEntity = findById(name);
        return departmentMapper.mapToDomain(DepartmentEntity);
    }

    /**
     * Deletes a Department entity by its unique identifier.
     *
     * @param name The unique identifier of the Department entity to be deleted.
     */
    @Override
    public void deleteDepartmentById(String name) {
        deleteById(name);
    }

    /**
     * Retrieves all Department entities.
     *
     * @return A list of all Department entities.
     */
    @Override
    public List<Department> retrieveAll() {
        List<DepartmentEntity> DepartmentEntities = listAll();
        return DepartmentEntities.stream().map(departmentMapper::mapToDomain).toList();
    }
}
