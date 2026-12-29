import { bootstrapApplication } from '@angular/platform-browser';
import { provideHttpClient } from '@angular/common/http';
import { provideZoneChangeDetection } from '@angular/core';
import { provideRouter } from '@angular/router';
import { AppComponent, routes } from './app/app.component';
bootstrapApplication(AppComponent,{providers:[provideZoneChangeDetection(),provideHttpClient(),provideRouter(routes)]}).catch(console.error);
