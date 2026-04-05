package com.learning.inbound.datahelper;

import com.learning.inbound.department.DepartmentRequest;

public class DepartmentDataHelper {

    public static DepartmentRequest getDepartmentRequest() {
        DepartmentRequest departmentRequest = new DepartmentRequest();
        departmentRequest.setName("John Doe");
        departmentRequest.setEmail("ran.sd@gmail.com");
        departmentRequest.setPhoneNumber("1234567890");
        return departmentRequest;
    }
}
