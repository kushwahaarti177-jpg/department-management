package com.learning.inbound.department;

import com.learning.domain.Department;
import com.learning.port.usecase.command.DepartmentCommand;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "cdi")
public interface DepartmentMapper {

    DepartmentCommand mapToCommand(DepartmentRequest request);

    List<DepartmentDto> mapToDepartmentDtos(List<Department> Departments);

    DepartmentDto mapToDepartmentDto(Department Department);
}
