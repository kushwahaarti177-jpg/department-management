package com.learning.inbound.department;

import com.learning.domain.Department;
import com.learning.port.usecase.DepartmentDeleteUseCase;
import com.learning.port.usecase.DepartmentInitiationUseCase;
import com.learning.port.usecase.DepartmentRetrievalUseCase;
import com.learning.port.usecase.DepartmentUpdateUseCase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
@RequiredArgsConstructor
public class DepartmentResource implements DepartmentApi {

    private final DepartmentInitiationUseCase departmentInitiationUseCase;

    private final DepartmentDeleteUseCase departmentDeleteUseCase;

    private final DepartmentRetrievalUseCase departmentRetrievalUseCase;

    private final DepartmentUpdateUseCase departmentUpdateUseCase;

    private final DepartmentMapper departmentMapper;

    /**
     * API endpoint to add a new Department.
     *
     * @param request The DepartmentRequest object containing the details of the Department to be added.
     * @return A confirmation message or the added Department object.
     */
    @Transactional
    @Override
    public Response addDepartment(DepartmentRequest request) {
        Department addedDepartment = departmentInitiationUseCase.addDepartment(departmentMapper.mapToCommand(request));
        return Response.status(Response.Status.CREATED).entity(addedDepartment).build();
    }

    @Transactional
    @Override
    public Response updateDepartment(String name, DepartmentRequest request) {
        departmentUpdateUseCase.updateDepartment(name, departmentMapper.mapToCommand(request));
        return Response.status(Response.Status.OK).build();
    }

    @Transactional
    @Override
    public Response deleteDepartment(String name) {
        departmentDeleteUseCase.deleteDepartment(name);
        return Response.status(Response.Status.OK).build();
    }

    @Override
    public Response retrieve(String name) {
        Department Department = departmentRetrievalUseCase.retrieveDepartment(name);
        DepartmentDto DepartmentDto = departmentMapper.mapToDepartmentDto(Department);
        return Response.status(Response.Status.OK)
                .entity(DepartmentDto).build();
    }

    @Override
    public Response retrieveAll() {
        List<Department> Departments = departmentRetrievalUseCase.retrieveAllDepartments();
        List<DepartmentDto> DepartmentDtos = departmentMapper.mapToDepartmentDtos(Departments);
        return Response.status(Response.Status.OK)
                .entity(DepartmentDtos).build();
    }
}
