import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class BankService {
  private readonly api = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  login(username: string, password: string): Observable<any> {
    return this.http.post<any>(`${this.api}/auth/login`, { username, password });
  }

  getAll(path: string): Observable<any[]> {
    return this.http.get<any[]>(`${this.api}/${path}`);
  }

  getTotalBalance(): Observable<number> {
    return this.http.get<number>(`${this.api}/clients/total-balance`);
  }

  findClientByAccount(accountNumber: string): Observable<any> {
    return this.http.get<any>(`${this.api}/clients/by-account/${encodeURIComponent(accountNumber)}`);
  }

  getById(path: string, id: number): Observable<any> {
    return this.http.get<any>(`${this.api}/${path}/${id}`);
  }

  create(path: string, data: any): Observable<any> {
    return this.http.post<any>(`${this.api}/${path}`, data);
  }

  createClient(personId: number, data: any): Observable<any> {
    const params = new HttpParams().set('personId', String(personId));
    return this.http.post<any>(`${this.api}/clients`, data, { params });
  }

  createUser(personId: number, data: any): Observable<any> {
    const params = new HttpParams().set('personId', String(personId));
    return this.http.post<any>(`${this.api}/users`, data, { params });
  }

  update(path: string, id: number, data: any): Observable<any> {
    return this.http.put<any>(`${this.api}/${path}/${id}`, data);
  }

  delete(path: string, id: number): Observable<any> {
    return this.http.delete<any>(`${this.api}/${path}/${id}`);
  }

  deposit(clientId: number, amount: number): Observable<any> {
    const params = new HttpParams().set('amount', String(amount));
    return this.http.post<any>(`${this.api}/clients/${clientId}/deposit`, null, { params });
  }

  withdraw(clientId: number, amount: number): Observable<any> {
    const params = new HttpParams().set('amount', String(amount));
    return this.http.post<any>(`${this.api}/clients/${clientId}/withdraw`, null, { params });
  }

  convertCurrency(request: { sourceCode: string; destinationCode: string; amount: number }): Observable<number> {
    return this.http.post<number>(`${this.api}/currencies/convert`, request);
  }
}
