import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css'],
})
export class LoginComponent implements OnInit {
  email: string = '';
  password: string = '';
  loginError: boolean = false;

  constructor(private service: AuthService, private router: Router) {}

  ngOnInit(): void {
    if (this.service.isAuthenticated()) {
      this.router.navigate(['/client/lobby']);
    }
  }

  onSubmit() {
    console.log(this.email, this.password);
    this.service.login(this.email, this.password).subscribe({
      next: () => {
        this.loginError = false;
        this.router.navigate(['/client/lobby']);
      },
      error: () => {
        this.loginError = true;
      },
    });
  }
}
