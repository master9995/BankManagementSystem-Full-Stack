import { Component, ElementRef, ViewChild } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { BrandingService } from '../../services/branding.service';
import { UserPhotoService } from '../../services/user-photo.service';

@Component({ selector: 'app-shell', templateUrl: './shell.component.html', styleUrls: ['./shell.component.css'] })
export class ShellComponent {
  @ViewChild('brandPicker') brandPicker?: ElementRef<HTMLInputElement>;
  darkMode = localStorage.getItem('royal-bank-theme') === 'dark';
  logoError = '';
  constructor(public auth: AuthService, public branding: BrandingService, public userPhotos: UserPhotoService, private router: Router) { this.applyTheme(); }
  logout(): void { this.auth.logout(); this.router.navigate(['/login']); }
  toggleTheme(): void { this.darkMode = !this.darkMode; localStorage.setItem('royal-bank-theme', this.darkMode ? 'dark' : 'light'); this.applyTheme(); }
  private applyTheme(): void { document.body.classList.toggle('dark-theme', this.darkMode); }
  openBrandPicker(): void { this.brandPicker?.nativeElement.click(); }
  get username(): string { return this.auth.getUser()?.username || 'User'; }
  get userPhoto(): string | null {
    const userId = Number(this.auth.getUser()?.userId || 0);
    return userId ? this.userPhotos.getPhoto(userId) : null;
  }

  uploadBrandImage(event: Event): void {
    const input = event.target as HTMLInputElement;
    const image = input.files?.[0];
    this.logoError = '';
    if (!image) return;
    if (!['image/png', 'image/jpeg', 'image/webp'].includes(image.type)) {
      this.logoError = 'Choose a PNG, JPG, or WebP image.';
      input.value = '';
      return;
    }
    if (image.size > 2 * 1024 * 1024) {
      this.logoError = 'The image must be 2 MB or smaller.';
      input.value = '';
      return;
    }

    const reader = new FileReader();
    reader.onload = () => {
      try {
        this.branding.saveImage(String(reader.result));
      } catch {
        this.logoError = 'This image could not be saved in this browser. Choose a smaller file.';
      }
    };
    reader.onerror = () => this.logoError = 'The image could not be opened.';
    reader.readAsDataURL(image);
    input.value = '';
  }
}
