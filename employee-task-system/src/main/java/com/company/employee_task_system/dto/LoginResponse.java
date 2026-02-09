package com.company.employee_task_system.dto;

import com.company.employee_task_system.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoginResponse {
    private Long userId;
    private String name;
    private Role role;
}
