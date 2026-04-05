package com.learning.inbound.department;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Data
@RequiredArgsConstructor
@Schema(name = "DepartmentRequest", description = "Department Request Model")
public class DepartmentRequest {

    @JsonProperty("Name")
    @Schema(name="Name", description = "Name of the Department", example = "John Doe", required = true)
    String name;

    @JsonProperty("Email")
    @Schema(name = "Email", description = "Email in the format as xyz@xyz.abc", example = "ranjeet.singh@gmail.com", required = true)
    String email;

    @JsonProperty("PhoneNumber")
    @Schema(name = "PhoneNumber", description = "Phone number of the Department", example = "9876543210", required = true)
    String phoneNumber;
}
