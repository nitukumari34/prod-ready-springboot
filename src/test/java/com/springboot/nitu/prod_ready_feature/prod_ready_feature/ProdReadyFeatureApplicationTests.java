package com.springboot.nitu.prod_ready_feature.prod_ready_feature;

import com.springboot.nitu.prod_ready_feature.prod_ready_feature.clients.EmployeeClient;
import com.springboot.nitu.prod_ready_feature.prod_ready_feature.dto.EmployeesDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class ProdReadyFeatureApplicationTests {


	@Autowired
	private EmployeeClient employeeClient;
	@Test
	void getAllEmployees(){
		List<EmployeesDTO> employeesDTOList=employeeClient.getAllEmployee();
		System.out.println(employeesDTOList);
	}

}
