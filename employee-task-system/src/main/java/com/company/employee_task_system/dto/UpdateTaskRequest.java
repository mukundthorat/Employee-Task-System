package com.company.employee_task_system.dto;

import com.company.employee_task_system.enums.TaskStatus;
import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class UpdateTaskRequest {
    private TaskStatus status;
    private Long userId;
}
