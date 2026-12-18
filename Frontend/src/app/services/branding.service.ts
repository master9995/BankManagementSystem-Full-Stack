import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class BrandingService {
  private readonly storageKey = 'royal-bank-brand-image';
  private readonly imageSubject = new BehaviorSubject<string | null>(this.readSavedImage());
  readonly image$ = this.imageSubject.asObservable();

  saveImage(imageData: string): void {
    localStorage.setItem(this.storageKey, imageData);
    this.imageSubject.next(imageData);
  }

  clearImage(): void {
    localStorage.removeItem(this.storageKey);
    this.imageSubject.next(null);
  }

  private readSavedImage(): string | null {
    try {
      return localStorage.getItem(this.storageKey);
    } catch {
      return null;
    }
  }
}
