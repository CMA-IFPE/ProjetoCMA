import { Component, OnInit } from '@angular/core';
import { NgForm } from '@angular/forms';

@Component({
  selector: 'app-signup',
  templateUrl: './signup.component.html',
  styleUrls: ['./signup.component.css'],
})
export class SignupComponent implements OnInit {
  name: string;
  email: string;
  password: string;
  confirmPassword: string;
  birthdate: string;
  gender: string;
  role: string;

  passwordsNoEquals: boolean = false;
  createdAccount: boolean = false;
  allDontFilled: boolean = false;
  today: string;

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

    // Se tudo estiver válido
    this.passwordsNoEquals = false;
    this.allDontFilled = false;
    this.createdAccount = true;

    console.log({
      name: this.name,
      email: this.email,
      password: this.password,
      birthdate: this.birthdate,
      gender: this.gender,
      role: this.role,
    });
  }
}
