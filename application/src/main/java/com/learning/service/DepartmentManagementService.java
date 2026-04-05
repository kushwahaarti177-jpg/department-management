package com.learning.service;

import com.learning.domain.Department;
import com.learning.port.out.DepartmentPort;
import com.learning.port.usecase.DepartmentDeleteUseCase;
import com.learning.port.usecase.DepartmentInitiationUseCase;
import com.learning.port.usecase.DepartmentRetrievalUseCase;
import com.learning.port.usecase.DepartmentUpdateUseCase;
import com.learning.port.usecase.command.DepartmentCommand;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;

import java.util.List;

/**
 * Service class implementing the DepartmentInitiationUseCase interface.
 * This class is responsible for handling the initiation of Department entities.
 */
@ApplicationScoped
@RequiredArgsConstructor
public class DepartmentManagementService implements DepartmentInitiationUseCase,
        DepartmentUpdateUseCase, DepartmentRetrievalUseCase, DepartmentDeleteUseCase {

    private final DepartmentPort departmentPort;

    @Override
    public Department addDepartment(DepartmentCommand command) {
        Department department = Department.makeDepartment(command);
        return departmentPort.save(department);
    }

    @Override
    public void updateDepartment(String name, DepartmentCommand command) {
        Department department = Department.makeDepartment(command);
        department.setName(name);
        departmentPort.update(department);
    }

    @Override
    public Department retrieveDepartment(String name) {
        return departmentPort.getDepartmentById(name);
    }

    @Override
    public List<Department> retrieveAllDepartments() {
        return departmentPort.retrieveAll();
    }

    @Override
    public void deleteDepartment(String name) {
        departmentPort.deleteDepartmentById(name);
    }
}
