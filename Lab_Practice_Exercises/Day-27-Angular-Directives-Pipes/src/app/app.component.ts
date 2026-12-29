import { Component } from '@angular/core';
import { NgClass, NgStyle, UpperCasePipe, LowerCasePipe, DatePipe, CurrencyPipe, DecimalPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({selector:'app-root', imports:[FormsModule,NgClass,NgStyle,UpperCasePipe,LowerCasePipe,DatePipe,CurrencyPipe,DecimalPipe],template:`
 <main><h1>Student List</h1>
 <label>Filter by department <select [(ngModel)]="department"><option>All</option><option>CSE</option><option>ECE</option><option>IT</option><option>MECH</option></select></label>
 @if (filtered.length === 0) {
    <p class="error">No students in this department.</p>
 } @else {
    @for (student of filtered; track student.id) {
      <article [ngClass]="{pass: student.marks>=40, fail: student.marks<40}" [ngStyle]="{'border-left':'5px solid '+(student.marks>=40?'green':'red')}">
        <h2>{{ student.name | uppercase }}</h2>
        <p>{{ student.email | lowercase }}</p>
        <p>Enrolled {{ student.enrolled | date:'mediumDate' }} · Fee {{ student.fee | currency:'INR' }} · Score {{ student.marks | number:'1.1-2' }}</p>
        @switch(student.department) {
          @case('CSE') { <p>Computing track</p> }
          @case('ECE') { <p>Electronics track</p> }
          @default { <p>Technology track</p> }
        }
      </article>
    }
 }
 </main>`})
export class AppComponent {
 department='All';
 students=[
  {id:1,name:'Naveen',department:'CSE',email:'NAVEEN@EXAMPLE.EDU',enrolled:'2026-07-01',fee:24000,marks:85.5},
  {id:2,name:'Rajitha',department:'ECE',email:'RAJITHA@EXAMPLE.EDU',enrolled:'2026-07-04',fee:25000,marks:76},
  {id:3,name:'Faizan',department:'IT',email:'FAIZAN@EXAMPLE.EDU',enrolled:'2026-07-08',fee:23000,marks:36.2}
 ];
 get filtered(){return this.department==='All'?this.students:this.students.filter(s=>s.department===this.department);}
}
