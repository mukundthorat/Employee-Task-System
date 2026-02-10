package com.company.employee_task_system.services;

import com.company.employee_task_system.entity.Task;
import com.company.employee_task_system.entity.User;
import com.company.employee_task_system.enums.Role;
import com.company.employee_task_system.enums.TaskStatus;
import com.company.employee_task_system.repository.TaskRepository;
import com.company.employee_task_system.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepo;
    private final UserRepository userRepo;

    public TaskService(TaskRepository taskRepo, UserRepository userRepo) {
        this.taskRepo = taskRepo;
        this.userRepo = userRepo;
    }

    //MANAGER ONLY --> task assigned by manager to employee
    public Task createTask(Long managerId,Long employeeId,String title,String description){
        //imp comments
        //"find a user by managerid"
        User manager=userRepo.findById(managerId)
                .orElseThrow(()->new RuntimeException("Manager not found"));

        //verify if the user is manager by his role
        if(manager.getRole() != Role.MANAGER){
            throw new RuntimeException("Only MANAGER can create tasks");
        }

        //now find the user by employeeId(if it exsits)
        User employee=userRepo.findById(employeeId)
                .orElseThrow(()-> new RuntimeException("Employee not found"));

        //then we finally create a task
        Task task=new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(TaskStatus.TODO);
        task.setAssignedTo(employee);
        task.setCreatedBy(manager);

        return taskRepo.save(task);
    }

    // EMPLOYEE --get all his task
    public List<Task> getMyTasks(Long employeeId){
        return taskRepo.findByAssignedToId(employeeId);
    }

    // MANAGER (and ADMIN later) -> find all the task entries
    public List<Task> getAllTasks(){
        return taskRepo.findAll();
    }

    // EMPLOYEE or MANAGER  --> updating task via status

    public Task  updateTaskStatus(Long taskId, TaskStatus status,Long userId){
        Task task=taskRepo.findById(taskId)
                .orElseThrow(()-> new RuntimeException("Task not found"));

        //at this point the user can be employee or manager
        User user=userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        //The user is an EMPLOYEE AND this task is assigned to that same employee.
        boolean isEmployeeOwner=
                user.getRole() == Role.EMPLOYEE &&
                        task.getAssignedTo().getId().equals(userId);

        //the user is manager if yes then he can update anyone's task status
        boolean isManager=
                user.getRole()==Role.MANAGER;

        //if not both condition true then return error
        if(!isEmployeeOwner && !isManager ){
            throw  new RuntimeException("Access Denied");
        }

        task.setStatus(status);

        return  taskRepo.save(task);
    }


}
