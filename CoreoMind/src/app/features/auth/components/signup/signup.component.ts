import { Component } from '@angular/core';
import { NgForm } from '@angular/forms';

@Component({
  selector: 'app-signup',
  templateUrl: './signup.component.html',
  styleUrls: ['./signup.component.css'],
})
export class SignupComponent {
  name: string;
  email: string;
  password: string;
  confirmPassword: string;

  passwordsNoEquals: boolean;
  createdAccount: boolean;
  allDontFilled: boolean;

  onSubmit(form: NgForm) {
    if (form.invalid) {
      form.control.markAllAsTouched(); // <<< Isso força os campos a "tocarem"
      return; // evita requisição se o formulário for inválido
    }
  }
}
