import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { BrandingService } from '../../services/branding.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  darkMode = localStorage.getItem('royal-bank-theme') === 'dark';
  username = '';
  password = '';
  errorMessage = '';
  loading = false;

  constructor(private auth: AuthService, public branding: BrandingService, private router: Router) { this.applyTheme(); }

  toggleTheme(): void { this.darkMode = !this.darkMode; localStorage.setItem('royal-bank-theme', this.darkMode ? 'dark' : 'light'); this.applyTheme(); }
  private applyTheme(): void { document.body.classList.toggle('dark-theme', this.darkMode); }

  login(): void {
    this.errorMessage = '';
    if (!this.username.trim() || !this.password) {
      this.errorMessage = 'Please enter your username and password.';
      return;
    }
    this.loading = true;
    this.auth.login(this.username, this.password,
      () => { this.loading = false; this.router.navigate(['/dashboard']); },
      (error) => {
        this.loading = false;
        this.errorMessage = error.status === 0
          ? 'Cannot connect to the bank server. Make sure Spring Boot is running.'
          : 'Login failed. Please check your credentials or the server response.';
      });
  }
}
