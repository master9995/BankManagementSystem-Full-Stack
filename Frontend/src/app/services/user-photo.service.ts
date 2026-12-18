import { Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class UserPhotoService {
  private readonly keyPrefix = 'royal-bank-user-photo-';

  getPhoto(userId: number): string | null {
    try {
      return localStorage.getItem(`${this.keyPrefix}${userId}`);
    } catch {
      return null;
    }
  }

  savePhoto(userId: number, photoData: string): void {
    localStorage.setItem(`${this.keyPrefix}${userId}`, photoData);
  }

  removePhoto(userId: number): void {
    try {
      localStorage.removeItem(`${this.keyPrefix}${userId}`);
    } catch {
    }
  }
}
