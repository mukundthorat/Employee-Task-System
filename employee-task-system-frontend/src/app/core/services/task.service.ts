import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Task } from '../models/task.model';

@Injectable({
  providedIn: 'root'
})
export class TaskService {

  private baseUrl='http://localhost:8080/task'

  constructor(private http:HttpClient) { }

  //methods
  getMyTasks(userId:number):Observable<Task[]>{
    return this.http.get<Task[]>(`${this.baseUrl}/my?userId=${userId}`);
  }

  getAllTasks():Observable<Task[]>{
    return this.http.get<Task[]>(this.baseUrl);
  }

  createTask(managerId: number, employeeId: number, title: string, description: string):Observable<Task>
  {
      const request={managerId,employeeId,title,description};
    return this.http.post<Task>(this.baseUrl,request);
  }

  updateTaskStatus(taskId:number,status:'TODO' | 'IN_PROGRESS' | 'DONE',userId:number):Observable<Task>{
      const request={status,userId};
    return this.http.put<Task>(`${this.baseUrl}/update/${taskId}`,request);
  }  

}
