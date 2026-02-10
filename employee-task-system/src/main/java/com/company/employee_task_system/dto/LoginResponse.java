package com.company.employee_task_system.dto;

import com.company.employee_task_system.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoginResponse {

    //the fields are important and case sensetive
    // towards frontend entity if we want to use loalstorage
    private Long id;
    private String name;
    private Role role;
    private String email;
}
