import { Component, OnInit } from '@angular/core';
import { BankService } from '../../services/bank.service';

@Component({ selector: 'app-clients', templateUrl: './clients.component.html' })
export class ClientsComponent implements OnInit {
  clients: any[] = [];
  persons: any[] = [];
  loading = false;
  saving = false;
  message = '';
  selected: any = null;
  createOpen = false;
  transactionClient: any = null;
  transactionType: 'deposit' | 'withdraw' = 'deposit';
  transactionAmount: number | null = null;
  accountSearch = '';
  newClient: any = { personId: '', accountNumber: '', pinCode: '' };

  constructor(private bank: BankService) {}

  ngOnInit(): void {
    this.load();
    this.bank.getAll('persons').subscribe({
      next: rows => this.persons = rows || [],
      error: () => this.persons = []
    });
  }

  load(): void {
    this.loading = true;
    this.message = '';
    this.bank.getAll('clients').subscribe({
      next: rows => { this.clients = rows || []; this.loading = false; },
      error: err => { this.clients = []; this.loading = false; this.message = this.errorText(err); }
    });
  }

  search(): void {
    const accountNumber = this.accountSearch.trim();
    if (!accountNumber) {
      this.load();
      return;
    }
    this.loading = true;
    this.message = '';
    this.bank.findClientByAccount(accountNumber).subscribe({
      next: client => { this.clients = [client]; this.loading = false; },
      error: error => { this.clients = []; this.loading = false; this.message = this.errorText(error); }
    });
  }

  create(): void {
    const personId = Number(this.newClient.personId);
    const payload = {
      accountNumber: this.newClient.accountNumber.trim(),
      pinCode: this.newClient.pinCode
    };
    this.saving = true;
    this.bank.createClient(personId, payload).subscribe({
      next: () => {
        this.saving = false;
        this.createOpen = false;
        this.newClient = { personId: '', accountNumber: '', pinCode: '' };
        this.message = 'Client account created with a zero balance.';
        this.load();
      },
      error: err => { this.saving = false; this.message = this.errorText(err); }
    });
  }

  edit(client: any): void {
    this.selected = {
      clientId: client.clientId,
      accountNumber: client.accountNumber,
      pinCode: ''
    };
  }

  save(): void {
    if (!this.selected) return;
    const data: any = { accountNumber: this.selected.accountNumber.trim() };
    if (this.selected.pinCode) data.pinCode = this.selected.pinCode;

    this.bank.update('clients', this.selected.clientId, data).subscribe({
      next: () => { this.message = 'Client updated.'; this.selected = null; this.load(); },
      error: err => this.message = this.errorText(err)
    });
  }

  openTransaction(client: any, type: 'deposit' | 'withdraw'): void {
    this.transactionClient = client;
    this.transactionType = type;
    this.transactionAmount = null;
  }

  submitTransaction(): void {
    if (!this.transactionClient || !this.transactionAmount) return;
    const action = this.transactionType === 'deposit'
      ? this.bank.deposit(this.transactionClient.clientId, this.transactionAmount)
      : this.bank.withdraw(this.transactionClient.clientId, this.transactionAmount);

    action.subscribe({
      next: () => {
        this.message = this.transactionType === 'deposit' ? 'Deposit completed.' : 'Withdrawal completed.';
        this.transactionClient = null;
        this.load();
      },
      error: err => this.message = this.errorText(err)
    });
  }

  remove(client: any): void {
    if (!confirm(`Delete client ${client.accountNumber}?`)) return;
    this.bank.delete('clients', client.clientId).subscribe({
      next: () => { this.message = 'Client deleted.'; this.load(); },
      error: err => this.message = this.errorText(err)
    });
  }

  personName(personId: number): string {
    const person = this.persons.find(row => row.personId === personId);
    return person ? `${person.firstName} ${person.lastName}` : 'Linked profile';
  }

  private errorText(error: any): string {
    if (error.status === 0) return 'Cannot connect to the bank server at localhost:8080.';
    if (error.status === 401) return 'Please sign in again.';
    if (error.status === 403) return 'Your account does not have permission for this action.';
    if (error.status === 404) return 'The requested record was not found.';
    if (error.status === 409) return 'This information conflicts with an existing record.';
    return error.error?.message || `The request failed (HTTP ${error.status}).`;
  }
}
