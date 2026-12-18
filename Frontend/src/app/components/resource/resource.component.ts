import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BankService } from '../../services/bank.service';
import { UserPhotoService } from '../../services/user-photo.service';

@Component({ selector: 'app-resource', templateUrl: './resource.component.html' })
export class ResourceComponent implements OnInit {
  title = '';
  path = '';
  records: any[] = [];
  persons: any[] = [];
  clients: any[] = [];
  currencies: any[] = [];
  loading = false;
  saving = false;
  message = '';
  formOpen = false;
  editingId: number | null = null;
  form: any = {};
  conversion: any = { sourceCode: '', destinationCode: '', amount: null };
  conversionResult: number | null = null;

  constructor(private route: ActivatedRoute, private bank: BankService, public userPhotos: UserPhotoService) {}

  ngOnInit(): void {
    this.route.data.subscribe(data => {
      this.title = data['title'];
      this.path = data['path'];
      this.load();
      if (this.path === 'users') {
        this.bank.getAll('persons').subscribe({ next: rows => this.persons = rows || [] });
      }
      if (this.path === 'countries' || this.path === 'currencies') {
        this.bank.getAll('currencies').subscribe({ next: rows => this.currencies = rows || [] });
      }
      if (this.path === 'transfers') {
        this.bank.getAll('clients').subscribe({ next: rows => this.clients = rows || [] });
      }
    });
  }

  load(preserveMessage = false): void {
    this.loading = true;
    if (!preserveMessage) this.message = '';
    this.bank.getAll(this.path).subscribe({
      next: rows => { this.records = rows || []; this.loading = false; },
      error: error => { this.records = []; this.loading = false; this.message = this.errorText(error); }
    });
  }

  startNew(): void {
    this.editingId = null;
    this.formOpen = true;
    this.form = this.emptyForm();
    this.message = '';
  }

  edit(row: any): void {
    this.editingId = this.idOf(row);
    this.formOpen = true;
    this.form = { ...row };
    if (this.path === 'countries') this.form.currencyId = row.currency?.currencyId || '';
    if (this.path === 'users') this.form.personId = row.person?.personId || '';
    if (this.path === 'users') this.form.password = '';
    if (this.path === 'users') this.form.userPhoto = this.userPhotos.getPhoto(Number(row.userId)) || '';
  }

  closeForm(): void {
    this.formOpen = false;
    this.editingId = null;
  }

  save(): void {
    this.saving = true;
    const request = this.path === 'users'
      ? this.saveUser()
      : this.path === 'transfers'
        ? this.bank.create('transfers', this.toPayload())
        : this.editingId === null
          ? this.bank.create(this.path, this.toPayload())
          : this.bank.update(this.path, this.editingId, this.toPayload());

    request.subscribe({
      next: (savedRow: any) => {
        this.saving = false;
        let message = this.path === 'transfers' ? 'Transfer completed.' : 'Saved successfully.';
        const savedUserId = Number(savedRow?.userId || this.editingId || 0);
        if (this.path === 'users' && savedUserId) {
          try {
            if (this.form.userPhoto) this.userPhotos.savePhoto(savedUserId, this.form.userPhoto);
            else if (this.editingId !== null) this.userPhotos.removePhoto(savedUserId);
          } catch {
            message = 'User saved, but this browser could not store the profile photo.';
          }
        }
        this.message = message;
        this.closeForm();
        this.load(true);
      },
      error: (error: any) => { this.saving = false; this.message = this.errorText(error); }
    });
  }

  private saveUser(): any {
    const payload = {
      username: this.form.username,
      password: this.form.password || undefined,
      permissions: Number(this.form.permissions || 0)
    };

    if (this.editingId === null) {
      return this.bank.createUser(Number(this.form.personId), payload);
    }

    return this.bank.update('users', this.editingId, payload);
  }

  private toPayload(): any {
    if (this.path === 'persons') {
      return {
        firstName: this.form.firstName,
        lastName: this.form.lastName,
        email: this.form.email,
        phone: this.form.phone
      };
    }
    if (this.path === 'currencies') {
      return {
        currencyCode: this.form.currencyCode.trim().toUpperCase(),
        currencyName: this.form.currencyName,
        rate: Number(this.form.rate)
      };
    }
    if (this.path === 'countries') {
      return {
        countryName: this.form.countryName,
        currency: { currencyId: Number(this.form.currencyId) }
      };
    }
    if (this.path === 'transfers') {
      return {
        sourceClientId: Number(this.form.sourceClientId),
        destinationClientId: Number(this.form.destinationClientId),
        amount: Number(this.form.amount)
      };
    }
    return this.form;
  }

  private emptyForm(): any {
    if (this.path === 'persons') return { firstName: '', lastName: '', email: '', phone: '' };
    if (this.path === 'users') return { personId: '', username: '', password: '', permissions: 0 };
    if (this.path === 'currencies') return { currencyCode: '', currencyName: '', rate: 1 };
    if (this.path === 'countries') return { countryName: '', currencyId: '' };
    if (this.path === 'transfers') return { sourceClientId: '', destinationClientId: '', amount: null };
    return {};
  }

  convert(): void {
    this.conversionResult = null;
    this.bank.convertCurrency({
      sourceCode: this.conversion.sourceCode,
      destinationCode: this.conversion.destinationCode,
      amount: Number(this.conversion.amount)
    }).subscribe({
      next: result => this.conversionResult = result,
      error: error => this.message = this.errorText(error)
    });
  }

  remove(row: any): void {
    const id = this.idOf(row);
    if (!id || !confirm('Delete this record?')) return;
    this.bank.delete(this.path, id).subscribe({
      next: () => {
        if (this.path === 'users') this.userPhotos.removePhoto(id);
        this.message = 'Record deleted.';
        this.load(true);
      },
      error: error => this.message = this.errorText(error)
    });
  }

  supportsEdit(): boolean { return this.path !== 'transfers' && this.path !== 'login-logs'; }

  idOf(row: any): number {
    return row.personId || row.userId || row.currencyId || row.countryId || row.transferId || row.id;
  }

  summary(row: any): string {
    if (row.firstName) return [row.firstName, row.lastName, row.email, row.phone].filter(Boolean).join(' · ');
    if (row.username) return `Username: ${row.username} · Permissions: ${row.permissions}`;
    if (row.currencyCode) return `${row.currencyCode} · ${row.currencyName} · Rate: ${row.rate}`;
    if (row.countryName) return `${row.countryName} · ${row.currency?.currencyCode || 'Currency linked'}`;
    if (row.amount !== undefined) {
      const source = row.sourceClient?.accountNumber || `Client #${row.sourceClient?.clientId || '—'}`;
      const destination = row.destinationClient?.accountNumber || `Client #${row.destinationClient?.clientId || '—'}`;
      return `${source} → ${destination} · ${row.amount}`;
    }
    if (row.loginLogId !== undefined) return `${row.user?.username || 'System user'} signed in`;
    return `Record #${this.idOf(row)}`;
  }

  private errorText(error: any): string {
    if (error.status === 0) return 'Cannot connect to the bank server at localhost:8080.';
    if (error.status === 401) return 'Please sign in again.';
    if (error.status === 403) return 'Your account does not have permission for this action.';
    if (error.status === 404) return 'The requested record was not found.';
    if (error.status === 409) return 'This information conflicts with an existing record.';
    return error.error?.message || `The request failed (HTTP ${error.status}).`;
  }

  selectUserPhoto(event: Event): void {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0];
    if (!file) return;
    if (!['image/png', 'image/jpeg', 'image/webp'].includes(file.type)) {
      this.message = 'Choose a PNG, JPG, or WebP profile photo.';
      input.value = '';
      return;
    }
    if (file.size > 2 * 1024 * 1024) {
      this.message = 'The profile photo must be 2 MB or smaller.';
      input.value = '';
      return;
    }
    const reader = new FileReader();
    reader.onload = () => {
      const source = new Image();
      source.onload = () => {
        const size = 320;
        const scale = Math.min(1, size / Math.max(source.naturalWidth, source.naturalHeight));
        const canvas = document.createElement('canvas');
        canvas.width = Math.max(1, Math.round(source.naturalWidth * scale));
        canvas.height = Math.max(1, Math.round(source.naturalHeight * scale));
        const context = canvas.getContext('2d');
        if (!context) {
          this.message = 'The profile photo could not be prepared.';
          return;
        }
        context.drawImage(source, 0, 0, canvas.width, canvas.height);
        this.form.userPhoto = canvas.toDataURL('image/jpeg', 0.82);
        this.message = '';
      };
      source.onerror = () => this.message = 'The profile photo could not be opened.';
      source.src = String(reader.result);
    };
    reader.onerror = () => this.message = 'The profile photo could not be opened.';
    reader.readAsDataURL(file);
    input.value = '';
  }

  currencySymbol(code: string): string {
    const symbols: { [key: string]: string } = { USD: '$', EGP: 'E£', EUR: '€', GBP: '£', JPY: '¥', SAR: 'ر.س', AED: 'د.إ' };
    return symbols[String(code || '').toUpperCase()] || String(code || '¤').toUpperCase();
  }

  initials(value: string): string {
    const name = String(value || 'SU').trim();
    return name.slice(0, 2).toUpperCase();
  }
}
