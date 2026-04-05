package com.learning.inbound.department;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Data
@RequiredArgsConstructor
@Schema(name = "DepartmentRequest", description = "Department Request Model")
public class DepartmentDto {

    @JsonProperty("Name")
    @Schema(name="Name", description = "Name of the Department")
    String name;

    @JsonProperty("Email")
    @Schema(name = "Email", description = "Email in the format as xyz@xyz.abc")
    String email;

    @JsonProperty("PhoneNumber")
    @Schema(name = "PhoneNumber", description = "Phone number of the Department")
    String phoneNumber;
}
