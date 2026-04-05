package com.learning.inbound;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.ws.rs.core.MediaType;
import org.junit.jupiter.api.Test;

import static com.learning.inbound.datahelper.DepartmentDataHelper.getDepartmentRequest;
import static io.restassured.RestAssured.given;

@QuarkusTest
class DepartmentResourceTest {
    @Test
    void givenDepartmentRequest_whenAddDepartment_thenVerifyAddedDepartment() {
        given()
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON)
                .body(getDepartmentRequest())
          .when().post("/Department/add")
          .then()
             .statusCode(201);
    }

}