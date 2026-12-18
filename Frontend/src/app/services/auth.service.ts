import { Injectable } from '@angular/core';
import { BankService } from './bank.service';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private authenticated = false;
  private user: any = null;
  private credentials: { username: string; password: string } | null = null;

  constructor(private bankService: BankService) {}

  login(
    username: string,
    password: string,
    success: (user: any) => void,
    failure: (error: any) => void
  ): void {
    this.bankService.login(username, password).subscribe({
      next: (user) => {
        this.authenticated = true;
        this.user = user;
        this.credentials = { username, password };
        success(user);
      },
      error: (error) => failure(error)
    });
  }

  isLoggedIn(): boolean {
    return this.authenticated;
  }

  getUser(): any {
    return this.user;
  }

  getCredentials(): { username: string; password: string } | null {
    return this.credentials;
  }

  hasPermission(permission: number): boolean {
    const permissions = Number(this.user?.permissions || 0);
    return permissions === -1 || (permissions & permission) === permission;
  }

  isAdministrator(): boolean {
    return Number(this.user?.permissions) === -1;
  }

  logout(): void {
    this.authenticated = false;
    this.user = null;
    this.credentials = null;
  }
}
