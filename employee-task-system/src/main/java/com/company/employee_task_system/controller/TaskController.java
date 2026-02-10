package com.company.employee_task_system.controller;

import com.company.employee_task_system.dto.TaskRequest;
import com.company.employee_task_system.dto.UpdateTaskRequest;
import com.company.employee_task_system.entity.Task;
import com.company.employee_task_system.enums.TaskStatus;
import com.company.employee_task_system.services.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    //MANAGER ONLY --> task assigned by manager to employee
    @PostMapping
    public Task createTask(@RequestBody TaskRequest request){
        return taskService.createTask(
                request.getManagerId(),
                request.getEmployeeId(),
                request.getTitle(),
                request.getDescription()

        );
    }

    // EMPLOYEE--get all his task
    @GetMapping("/my")
    public List<Task> getMyTasks(
            @RequestParam Long userId
    ){
        return taskService.getMyTasks(userId);
    }

    // MANAGER (and ADMIN later) -> find all the task entries
    @GetMapping
    public List<Task> getAllTasks(){
        return taskService.getAllTasks();
    }

    // EMPLOYEE or MANAGER  --> updating task via status
    @PutMapping("/update/{taskId}")
    public Task updateTaskStatus(
            @PathVariable Long taskId,
            @RequestBody UpdateTaskRequest request
            ){
        return taskService.updateTaskStatus(taskId,
                request.getStatus(),
                request.getUserId());
    }
}
