import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({selector:'app-student', imports:[FormsModule], template:`
  <section>
    <h2>Student Profile</h2>
    <p><strong>{{ student.name }}</strong> ({{ student.department }})</p>
    <p>Roll number: {{ student.id }} | Marks: {{ student.marks }}</p>
    <label>Student name <input [(ngModel)]="student.name"></label>
    <label>Department <select [(ngModel)]="student.department"><option>CSE</option><option>ECE</option><option>IT</option></select></label>
    <label>Marks <input type="number" [(ngModel)]="student.marks" min="0" max="100"></label>
    <input [value]="student.id" [disabled]="true" aria-label="Read-only roll number">
    <button [disabled]="student.marks >= 100" (click)="increase()">Add one mark</button>
    <p [class.pass]="student.marks >= 40" [class.fail]="student.marks < 40">{{ student.marks >= 40 ? 'Pass' : 'Fail' }}</p>
    <p role="status">{{ message }}</p>
  </section>`})
export class StudentComponent {
  student={id:250124,name:'Keerthi Rao',department:'IT',marks:78};
  message='Edit the profile to see bindings update.';
  increase(){ this.student.marks++; this.message='Marks updated.'; }
}

@Component({selector:'app-root',imports:[StudentComponent],template:'<main><h1>Angular Data Binding</h1><app-student/></main>'})
export class AppComponent {}
