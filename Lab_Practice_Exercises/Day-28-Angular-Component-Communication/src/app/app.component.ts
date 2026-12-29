import { Component, Input, Output, EventEmitter } from '@angular/core';

interface Student { id:number; name:string; department:string; marks:number; }

@Component({selector:'app-child',template:`<button (click)="selected.emit(student)">Select {{ student.name }}</button>`})
export class ChildComponent {
 @Input({required:true}) student!:Student;
 @Output() selected = new EventEmitter<Student>();
}

@Component({selector:'app-student-card',imports:[ChildComponent],template:`
 <article><h2>{{ student.name }}</h2><p>{{student.department}} · {{student.marks}} marks</p>
 <app-child [student]="student" (selected)="selected.emit($event)"/></article>`})
export class StudentCardComponent {
 @Input({required:true}) student!:Student;
 @Output() selected=new EventEmitter<Student>();
}

@Component({selector:'app-parent',imports:[StudentCardComponent],template:`
 <h1>Parent and Child Components</h1>
 @for (item of students; track item.id) {
  <app-student-card [student]="item" (selected)="select($event)"/>
 }
 @if(chosen) { <p role="status">Selected: {{chosen.name}} (ID {{chosen.id}})</p> }
 `})
export class ParentComponent {
 students=[{id:1,name:'Divya',department:'CSE',marks:83},{id:2,name:'Ramesh',department:'IT',marks:74},{id:3,name:'Noor',department:'ECE',marks:91}];
 chosen?:Student;
 select(student: Student){this.chosen=student;}
}

@Component({selector:'app-root',imports:[ParentComponent],template:'<main><app-parent/></main>'})
export class AppComponent {}
