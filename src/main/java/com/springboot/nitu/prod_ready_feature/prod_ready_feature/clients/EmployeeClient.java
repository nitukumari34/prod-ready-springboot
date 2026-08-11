package com.springboot.nitu.prod_ready_feature.prod_ready_feature.clients;

import com.springboot.nitu.prod_ready_feature.prod_ready_feature.dto.EmployeesDTO;

import java.util.List;

public interface EmployeeClient {
    List<EmployeesDTO> getAllEmployee();
}
