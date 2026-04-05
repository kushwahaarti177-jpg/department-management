package com.learning.domain;

import com.learning.port.usecase.command.DepartmentCommand;
import lombok.Builder;
import lombok.Data;

/**
 * Represents a Department with basic attributes.
 */
@Builder
@Data
public class Department {

    String name;
    String email;
    String phoneNumber;

    public static Department makeDepartment(DepartmentCommand command) {
        return Department.builder()
                .name(command.getName())
                .email(command.getEmail())
                .phoneNumber(command.getPhoneNumber())
                .build();
    }
}
