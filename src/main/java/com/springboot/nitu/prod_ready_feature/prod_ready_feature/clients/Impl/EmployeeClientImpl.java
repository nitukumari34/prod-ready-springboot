package com.springboot.nitu.prod_ready_feature.prod_ready_feature.clients.Impl;

import com.springboot.nitu.prod_ready_feature.prod_ready_feature.advice.ApiResponse;
import com.springboot.nitu.prod_ready_feature.prod_ready_feature.clients.EmployeeClient;
import com.springboot.nitu.prod_ready_feature.prod_ready_feature.dto.EmployeesDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeClientImpl implements EmployeeClient {
    private  final RestClient restClient;


    @Override
    public List<EmployeesDTO> getAllEmployee() {
        try{
           ApiResponse<List<EmployeesDTO>>employeesDTOLis=restClient.get()
                    .uri("employees").retrieve().body(new ParameterizedTypeReference<>() {
                    });
            return  employeesDTOLis.getData();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
