import { Component, OnInit } from '@angular/core';
import { BankService } from '../../services/bank.service';
import { AuthService } from '../../services/auth.service';

@Component({ selector: 'app-dashboard', templateUrl: './dashboard.component.html' })
export class DashboardComponent implements OnInit {
  clients = 0;
  persons = 0;
  users = 0;
  transfers = 0;
  totalBalance: number | null = null;
  loading = true;
  message = '';

  constructor(private bank: BankService, public auth: AuthService) {}

  ngOnInit(): void {
    if (this.auth.hasPermission(1)) {
      this.bank.getAll('clients').subscribe({
        next: rows => { this.clients = rows.length; this.loading = false; },
        error: error => { this.message = this.errorText(error); this.loading = false; }
      });
    } else {
      this.loading = false;
    }

    if (this.auth.isAdministrator()) {
      this.bank.getAll('persons').subscribe({ next: rows => this.persons = rows.length });
    }
    if (this.auth.hasPermission(64)) {
      this.bank.getAll('users').subscribe({ next: rows => this.users = rows.length });
    }
    if (this.auth.hasPermission(32)) {
      this.bank.getAll('transfers').subscribe({ next: rows => this.transfers = rows.length });
      this.bank.getTotalBalance().subscribe({ next: balance => this.totalBalance = balance });
    }
  }

  private errorText(error: any): string {
    if (error.status === 0) return 'Cannot connect to the bank server at localhost:8080.';
    if (error.status === 401) return 'Please sign in again.';
    if (error.status === 403) return 'Your account does not have permission to view this information.';
    return `The request failed (HTTP ${error.status}).`;
  }
}
