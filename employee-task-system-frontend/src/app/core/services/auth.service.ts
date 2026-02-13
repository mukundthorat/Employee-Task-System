import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { User } from '../models/user.model';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private baseUrl='http://localhost:8080/auth';
  

  //injecting HTTP CLIENT
  constructor(private http:HttpClient) { }

  //method -login
  login(email:string,password:string):Observable<User>{
    return this.http.post<User>(`${this.baseUrl}/login`,{email,password});
  }

  register(name:string,email:string,password:string,role:string){
    return this.http.post(`${this.baseUrl}/register`,{name,email,password,role});
  }
  

}
