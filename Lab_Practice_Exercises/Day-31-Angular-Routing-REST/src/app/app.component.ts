import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink, RouterOutlet, ActivatedRoute, Router, Routes } from '@angular/router';
import { Student, StudentInput, StudentService } from './student.service';

@Component({selector:'app-home', imports:[RouterLink],template:'<section><h2>Home</h2><p>View live student records stored in MySQL.</p><a routerLink="/students">Open student list</a></section>'})
export class HomeComponent {}

@Component({selector:'app-list', imports:[RouterLink],template:`
 <section><h2>Students</h2>@if(loading){<p>Loading records...</p>}
 @if(error){<p class="error" role="alert">{{error}}</p><button (click)="load()">Retry</button>}
 @for(s of students;track s.studentId){<article><a [routerLink]="['/students',s.studentId]">{{s.studentName}}</a> · {{s.department}} · {{s.marks}}</article>}
 @if(!loading&&!error&&students.length===0){<p>No students yet.</p>}
 <a routerLink="/add-student">Register a student</a></section>`})
export class StudentListComponent implements OnInit {
 students:Student[]=[];loading=false;error='';
 constructor(private service:StudentService,private cdr:ChangeDetectorRef){}
 ngOnInit(){this.load();}
 load(){this.loading=true;this.error='';this.service.getStudents().subscribe({next:rows=>{this.students=rows;this.loading=false;this.cdr.markForCheck();},error:()=>{this.error='Unable to load students. Start the backend and MySQL.';this.loading=false;this.cdr.markForCheck();}});}
}

@Component({selector:'app-detail',imports:[RouterLink],template:`
 <section><h2>Student Details</h2>@if(loading){<p>Loading...</p>}@if(error){<p class="error">{{error}}</p>}
 @if(student){<p>{{student.studentName}} · {{student.department}}</p><p>{{student.email}} · {{student.marks}} marks</p>}
 <a routerLink="/students">Back to students</a></section>`})
export class StudentDetailComponent implements OnInit {
 student?:Student;loading=true;error='';
 constructor(private route:ActivatedRoute,private service:StudentService,private cdr:ChangeDetectorRef){}
 ngOnInit(){this.route.paramMap.subscribe(params=>{this.loading=true;this.error='';this.student=undefined;const id=Number(params.get('id'));if(!Number.isInteger(id)||id<=0){this.error='Invalid student ID';this.loading=false;return;}this.service.getStudentById(id).subscribe({next:s=>{this.student=s;this.loading=false;this.cdr.markForCheck();},error:()=>{this.error='Student unavailable.';this.loading=false;this.cdr.markForCheck();}});});}
}

@Component({selector:'app-add',imports:[FormsModule,RouterLink],template:`
 <form (ngSubmit)="save()" #form="ngForm"><h2>Register Student</h2>
 <label>Name <input name="studentName" required [(ngModel)]="draft.studentName"></label>
 <label>Department <input name="department" required [(ngModel)]="draft.department"></label>
 <label>Email <input name="email" type="email" email required [(ngModel)]="draft.email"></label>
 <label>Marks <input name="marks" type="number" min="0" max="100" required [(ngModel)]="draft.marks"></label>
 <button [disabled]="form.invalid || saving" type="submit">{{saving?'Saving…':'Add student'}}</button>
 @if(error){<p class="error">{{error}}</p>}</form><a routerLink="/students">Cancel</a>`})
export class AddStudentComponent {
 draft:StudentInput={studentName:'',department:'',email:'',marks:0};saving=false;error='';
 constructor(private service:StudentService,private router:Router,private cdr:ChangeDetectorRef){}
 save(){this.saving=true;this.error='';this.service.addStudent(this.draft).subscribe({next:student=>{this.saving=false;this.router.navigate(['/students',student.studentId]);},error:()=>{this.saving=false;this.error='Registration failed. Check input and backend.';this.cdr.markForCheck();}});}
}

export const routes:Routes=[
 {path:'',pathMatch:'full',redirectTo:'home'},{path:'home',component:HomeComponent},
 {path:'students',component:StudentListComponent},{path:'students/:id',component:StudentDetailComponent},
 {path:'add-student',component:AddStudentComponent},{path:'**',redirectTo:'home'}
];
@Component({selector:'app-root',imports:[RouterLink,RouterOutlet],template:`
 <header><h1>Student Management</h1></header><nav><a routerLink="/home">Home</a><a routerLink="/students">Students</a><a routerLink="/add-student">Add Student</a></nav>
 <main><router-outlet/></main>`})
export class AppComponent {}
