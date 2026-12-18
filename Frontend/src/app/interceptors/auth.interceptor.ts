import { Injectable } from '@angular/core';
import {
  HttpEvent,
  HttpHandler,
  HttpInterceptor,
  HttpRequest
} from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from '../services/auth.service';

@Injectable()
export class AuthInterceptor implements HttpInterceptor {

  constructor(private authService: AuthService) {}

  intercept(
    request: HttpRequest<any>,
    next: HttpHandler
  ): Observable<HttpEvent<any>> {

    const credentials = this.authService.getCredentials();

    if (!credentials || !request.url.startsWith('http://localhost:8080/api/')) {
      return next.handle(request);
    }

    const encodedCredentials = btoa(
      `${credentials.username}:${credentials.password}`
    );

    const authenticatedRequest = request.clone({
      setHeaders: {
        Authorization: `Basic ${encodedCredentials}`
      }
    });

    return next.handle(authenticatedRequest);
  }
}