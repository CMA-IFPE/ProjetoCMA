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
  name: string = '';
  email: string = '';
  user: string = '';
  password: string = '';
  confirmPassword: string = '';
  birthdate: string = '';
  gender: string = '';
  role: string = '';

  showPassword: boolean = false;
  showConfirmPassword: boolean = false;
  passwordsNoEquals: boolean = false;
  createdAccount: boolean = false;
  allDontFilled: boolean = false;
  passwordInvalid: boolean = false;
  backendErrorMessage: string = '';

  today: string;

  constructor(private service: AuthService, private router: Router) {}

  ngOnInit() {
    this.today = new Date().toISOString().split('T')[0];
  }

  validatePassword(password: string): boolean {
    const minLength = /.{8,}/;
    const hasNumber = /[0-9]/;
    const hasSpecialChar = /[@#$%^&*!.,;:?~<>_\-+=]/;

    return (
      minLength.test(password) &&
      hasNumber.test(password) &&
      hasSpecialChar.test(password)
    );
  }

  onSubmit(form: NgForm) {
    this.backendErrorMessage = '';

    if (form.invalid) {
      form.control.markAllAsTouched();
      this.allDontFilled = true;
      this.passwordsNoEquals = false;
      this.createdAccount = false;
      return;
    }

    if (this.password !== this.confirmPassword) {
      this.passwordsNoEquals = true;
      this.allDontFilled = false;
      this.createdAccount = false;
      return;
    }

    if (!this.validatePassword(this.password)) {
      this.passwordInvalid = true;
      this.passwordsNoEquals = false;
      this.allDontFilled = false;
      this.createdAccount = false;
      return;
    }

    const papelFormatado = this.role === 'Aluno' ? 'A' : 'P';
    const nascimentoFormatado = new Date(this.birthdate).toISOString();

    this.service
      .signup({
        nome: this.name,
        email: this.email,
        senha: this.password,
        usuario: this.user,
        dataNascimento: nascimentoFormatado,
        genero: this.gender,
        papel: papelFormatado,
      })
      .subscribe({
        next: (response) => {
          console.log('Account created:', response);
          this.createdAccount = true;
          this.passwordsNoEquals = false;
          this.allDontFilled = false;
          this.passwordInvalid = false;
          this.backendErrorMessage = '';

          // Resetar o formulário e seus estados
          form.resetForm();

          // Redirecionar após um tempo, se quiser
          setTimeout(() => {
            this.router.navigate(['/login']);
          }, 1500);
        },

        error: (error) => {
          console.log('Erro completo:', error);

          this.createdAccount = false;

          if (error.status === 422 && error.error && error.error.message) {
            const msg = error.error.message.toLowerCase();

            if (msg.includes('email já cadastrado')) {
              this.backendErrorMessage = 'Este e-mail já está em uso.';
            } else if (
              msg.includes('usuario já cadastrado') ||
              msg.includes('nome de usuário já cadastrado')
            ) {
              this.backendErrorMessage = 'Este nome de usuário já está em uso.';
            } else {
              this.backendErrorMessage = error.error.message;
            }
          } else if (error.status >= 500) {
            this.backendErrorMessage =
              'Erro interno do servidor. Tente novamente mais tarde.';
          } else {
            this.backendErrorMessage =
              'Erro ao criar a conta. Verifique os dados e tente novamente.';
          }
        },
      });
  }
}
