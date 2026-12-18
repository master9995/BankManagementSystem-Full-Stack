# Royal Bank Management Frontend

Angular 14 frontend for the Royal Bank Management Spring Boot API.

## Requirements

- Node.js and npm
- Angular CLI 14
- Spring Boot backend running at `http://localhost:8080`

## Run the project

```bash
npm install
npm start
```

Open `http://localhost:4200`.

## Build

```bash
npm run build
```

## Angular structure

- `components`: application pages and reusable views
- `services`: API communication, authentication, branding and user photos
- `guards`: route access control
- `interceptors`: authentication headers for API requests
- `app-routing.module.ts`: application routes
- `app.module.ts`: NgModule declarations, imports and providers

The project uses Angular 14 with NgModule-based configuration. It keeps the concepts used in Lecture 09: components, services, dependency injection, FormsModule, HttpClientModule, routing, `router-outlet`, `routerLink`, `Router.navigate()`, `CanActivate`, and HTTP interceptors.
