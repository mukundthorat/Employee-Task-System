import { Component, OnInit } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { User } from '../../core/models/user.model';
import { Task } from '../../core/models/task.model';
import { TaskService } from '../../core/services/task.service';
import { NgIf, NgClass, NgForOf } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [RouterOutlet, NgIf, NgClass, FormsModule, NgForOf],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent implements OnInit{

  user:User |null=null
  tasks:Task[]=[];
  newTask ={title: '',description:'',employeeId:0};
  error:string='';

  constructor(private taskService: TaskService){}
  
  ngOnInit() {
    //get user info from localstorage
    const storedUser=localStorage.getItem('user');
    
    console.log('📦 storedUser:', storedUser);

    if(storedUser){
      //the below line put after parse the storedUser into user
      this.user=JSON.parse(storedUser);
      console.log('👤 Logged-in user role:', this.user?.role);
    console.log('👤 Logged-in user id:', this.user?.id);
      this.loadTasks();
    }else{
      this.error='No user logged in';
    }
  }

  //this is what should be loaded on page at fist based on roles
  loadTasks(){
    if(!this.user) return;

    if(this.user.role === 'EMPLOYEE'){
      //Employee sees only their task
      this.taskService.getMyTasks(this.user.id).subscribe({
          next: tasks => this.tasks = tasks,
          error: err => this.error = 'Failed to load tasks'
      });
    }else if(this.user.role=== 'MANAGER' || this.user.role=== 'ADMIN'){
      this.taskService.getAllTasks().subscribe({
        next: tasks=>this.tasks=tasks,
        error:err =>this.error='Failed to load tasks'
      });
    }
  }

  createTask(){
    if(!this.user) {
      console.error('❌ No logged-in user');
      return;
    }

    if (this.user.role !== 'MANAGER') {
    this.error = 'Only MANAGER can create tasks';
    return;
    }


    if(!this.newTask.title.trim()  || !this.newTask.description.trim() || this.newTask.employeeId<=0){
      this.error="Fill all fields";
      return;
    }

    this.taskService.createTask(this.user.id,this.newTask.employeeId,this.newTask.title,this.newTask.description).subscribe({
      next:task =>{
        this.tasks.push(task);
        
        this.newTask={title:'',description:'',employeeId:0};
        },
        error: err => {
      console.error('❌ Backend error:', err.error);
      this.error = err.error?.message || 'Create task failed';
    }
        }
      );
    }

    updateTaskStatus(task:Task,status:'TODO' | 'IN_PROGRESS' | 'DONE'){
      
      if(!this.user) return;

      this.taskService.updateTaskStatus(task.id,status,this.user.id).subscribe({
        next: updatedTask =>{
          //local update
          task.status=updatedTask.status;
        },
        error:err => this.error = 'Failed to update task'
      });
    }

}
