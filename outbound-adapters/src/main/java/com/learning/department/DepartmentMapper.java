package com.learning.department;

import com.learning.domain.Department;
import org.mapstruct.Mapper;

@Mapper(componentModel = "cdi")
public interface DepartmentMapper {

    Department mapToDomain(DepartmentEntity entity);

    DepartmentEntity mapToEntity(Department domain);
}
