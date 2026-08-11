package com.springboot.nitu.prod_ready_feature.prod_ready_feature.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeesDTO {

    private Long id;
    private String name;
    private String email;
    private int age;
    private boolean active;
    private LocalDate dateOfJoining;


}