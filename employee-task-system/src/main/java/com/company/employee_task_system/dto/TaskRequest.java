package com.company.employee_task_system.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskRequest {
    private Long managerId;

    // EMPLOYEE id to whom task is assigned
    private Long employeeId;
    private String title;
    private String description;

}
