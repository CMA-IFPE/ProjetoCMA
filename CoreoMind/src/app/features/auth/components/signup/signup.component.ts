import { Component, OnInit } from '@angular/core';
import { NgForm } from '@angular/forms';
import { AuthService } from '../../services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-signup',
  templateUrl: './signup.component.html',
  styleUrls: ['./signup.component.css'],
})
export class SignupComponent implements OnInit {
  name: string;
  email: string;
  user: string;
  password: string;
  confirmPassword: string;
  birthdate: string;
  gender: string;
  role: string;

  passwordsNoEquals: boolean = false;
  createdAccount: boolean = false;
  allDontFilled: boolean = false;
  today: string;

  constructor(private service: AuthService, private router: Router) {}

  ngOnInit() {
    this.today = new Date().toISOString().split('T')[0]; // para limitar a data no input
  }

  onSubmit(form: NgForm) {
    if (form.invalid) {
      form.control.markAllAsTouched(); // <<< Isso força os campos a "tocarem"
      this.allDontFilled = true;
      this.createdAccount = false;
      return; // evita requisição se o formulário for inválido
    }

    if (this.password !== this.confirmPassword) {
      this.passwordsNoEquals = true;
      this.allDontFilled = false;
      this.createdAccount = false;
      return;
    }

    if (this.role == 'aluno') {
      this.role = 'A';
    } else {
      this.role = 'P';
    }


    let nas="2025-06-05T19:45:19.269Z"

    this.service
      .signup({
        nome: this.name,
        email: this.email,
        senha: this.password,
        usuario: this.user,
        dataNascimento: nas,
        genero: this.gender,
        papel: this.role,
      })
      .subscribe({
        next: (response) => {
          console.log('Account created:', response);
          this.createdAccount = true;
          this.passwordsNoEquals = false;
          this.allDontFilled = false;
          this.router.navigate(['/login']);
        },
        error: (error) => {
          console.error('Signup error:', error);
          this.createdAccount = false;
        },
      });
  }
}
