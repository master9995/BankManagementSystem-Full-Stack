# Royal Bank Management Frontend

Angular 14 frontend for the Royal Bank Management application.

## Requirements
- Node.js compatible with Angular 14 (Node 16 is a safe choice).
- npm.
- The Bank Management Spring Boot API running locally.

## Run locally
1. Open a terminal in the `Frontend` directory.
2. Install dependencies: `npm install`
3. Start the development server: `npm start -- --port 4802`
4. Open `http://localhost:4802`.

## Backend API
The frontend currently calls the backend at `http://localhost:8080/api`. Check `src/app/services/bank.service.ts` if your backend uses a different host or port.

## Main features
- Sign-in and permission-aware navigation.
- Client accounts and personal details.
- System users and permissions.
- Transfers, currencies, and countries.
- Login history.
- Browser-local bank branding and user profile photos.

## Repository notes
- `node_modules/`, `.angular/`, and `dist/` are intentionally excluded. Run `npm install` after cloning.
- No backend source code or database credentials are included in this frontend repository.
- Authentication and authorization must also be enforced by the backend; frontend route guards and hidden UI elements are not security boundaries.
