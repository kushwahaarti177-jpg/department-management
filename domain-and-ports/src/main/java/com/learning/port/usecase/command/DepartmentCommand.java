package com.learning.port.usecase.command;

import com.learning.common.validations.SelfValidating;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Command object for adding a new entity with Departmental details.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DepartmentCommand extends SelfValidating<DepartmentCommand> {

    @NotNull(message = "Please provide name of the Department")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "Name can only have alphabets and spaces")
    String name;

    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message = "Provided email is incorrectly formatted")
    String email;

    @NotNull(message = "Provide phone number")
    @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "Phone number is incorrectly formatted")
    String phoneNumber;

    public DepartmentCommand(String name, String email, String phoneNumber) {
        this.email = email;
        this.name = name;
        this.phoneNumber = phoneNumber;
        validateSelf();
    }
}
