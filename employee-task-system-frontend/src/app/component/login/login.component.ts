import { Component } from '@angular/core';
import { AuthService } from '../../core/services/auth.service';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { User } from '../../core/models/user.model';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule,FormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  
  email:string='';
  password:string='';
  error:string='';


  constructor(private authService:AuthService,private router:Router){}

  login(){
    this.authService.login(this.email,this.password).subscribe({
      next:(user:any)=>{
        
        //avoid any case-senstive issue from backend while storing in localstorage
        const mappedUser = {
          id:user.id,
          name: user.name,
          email: user.email,
          role: user.role
        }


        console.log('Login Successful:',user);
        //store user info in localstorage
        localStorage.setItem('user',JSON.stringify(mappedUser));  //<-- store user info

        //navigate to dashboard
        this.router.navigate(['/dashboard']);
      },
      error:(err)=>{
        console.error('Login failed:',err);
        this.error="Invalid email or password";
      }
    });
  }
}
