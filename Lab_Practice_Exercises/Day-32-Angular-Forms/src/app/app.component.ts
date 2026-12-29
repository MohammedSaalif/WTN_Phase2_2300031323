import { Component, ChangeDetectorRef } from '@angular/core';
import { FormBuilder, FormsModule, NgForm, ReactiveFormsModule, Validators } from '@angular/forms';
import { RouterLink,RouterOutlet,Routes } from '@angular/router';
import { StudentInput,StudentService } from './student.service';

@Component({selector:'app-template-form',imports:[FormsModule],template:`
 <form #form="ngForm" (ngSubmit)="save(form)"><h2>Template-Driven Registration</h2>
 <label>Name <input name="studentName" [(ngModel)]="draft.studentName" #name="ngModel" required minlength="3"></label>
 @if(name.invalid&&name.touched){<p class="error">Name is required and must contain 3 characters.</p>}
 <label>Department <input name="department" [(ngModel)]="draft.department" #dep="ngModel" required pattern="[A-Za-z ]{2,20}"></label>
 @if(dep.invalid&&dep.touched){<p class="error">Department must contain 2–20 letters.</p>}
 <label>Email <input name="email" [(ngModel)]="draft.email" #mail="ngModel" required email></label>
 @if(mail.invalid&&mail.touched){<p class="error">Enter a valid email address.</p>}
 <label>Marks <input name="marks" type="number" [(ngModel)]="draft.marks" #marks="ngModel" required min="0" max="100"></label>
 @if(marks.invalid&&marks.touched){<p class="error">Marks must be between 0 and 100.</p>}
 <button type="submit" [disabled]="form.invalid || saving">Register</button>
 @if(loadingText){<p role="status">{{loadingText}}</p>}@if(error){<p class="error">{{error}}</p>}</form>`})
export class TemplateFormComponent {
 draft:StudentInput={studentName:'',department:'',email:'',marks:0};saving=false;loadingText='';error='';
 constructor(private service:StudentService,private cdr:ChangeDetectorRef){}
 save(form:NgForm){if(form.invalid)return;this.saving=true;this.error='';this.loadingText='Saving...';this.service.addStudent(this.draft).subscribe({next:s=>{this.saving=false;this.loadingText='Registered student #'+s.studentId;this.draft={studentName:'',department:'',email:'',marks:0};form.resetForm(this.draft);this.cdr.markForCheck();},error:()=>{this.saving=false;this.loadingText='';this.error='Registration failed. Check backend or duplicate email.';this.cdr.markForCheck();}});}
}

@Component({selector:'app-reactive-form',imports:[ReactiveFormsModule],template:`
 <form [formGroup]="form" (ngSubmit)="save()"><h2>Reactive Registration</h2>
 <label>Name <input formControlName="studentName"></label>
 @if(form.controls.studentName.invalid&&form.controls.studentName.touched){<p class="error">Name must have at least 3 characters.</p>}
 <label>Department <input formControlName="department"></label>
 @if(form.controls.department.invalid&&form.controls.department.touched){<p class="error">Use 2–20 letters.</p>}
 <label>Email <input formControlName="email" type="email"></label>
 @if(form.controls.email.invalid&&form.controls.email.touched){<p class="error">Enter a valid email.</p>}
 <label>Marks <input formControlName="marks" type="number"></label>
 @if(form.controls.marks.invalid&&form.controls.marks.touched){<p class="error">Marks must be 0–100.</p>}
 <button type="submit" [disabled]="form.invalid || saving">Register</button>
 @if(message){<p role="status">{{message}}</p>}@if(error){<p class="error">{{error}}</p>}</form>`})
export class ReactiveFormComponent {
 form; saving=false;message='';error='';
 constructor(fb:FormBuilder,private service:StudentService,private cdr:ChangeDetectorRef){
  this.form=fb.nonNullable.group({
  studentName:['',[Validators.required,Validators.minLength(3)]],
  department:['',[Validators.required,Validators.pattern('[A-Za-z ]{2,20}')]],
  email:['',[Validators.required,Validators.email]],
  marks:[0,[Validators.required,Validators.min(0),Validators.max(100)]]
  });
 }
 save(){if(this.form.invalid)return;this.saving=true;this.error='';this.message='Saving...';this.service.addStudent(this.form.getRawValue()).subscribe({next:s=>{this.saving=false;this.message='Registered student #'+s.studentId;this.form.reset();this.cdr.markForCheck();},error:()=>{this.saving=false;this.message='';this.error='Registration failed. Check backend or duplicate email.';this.cdr.markForCheck();}});}
}
export const routes:Routes=[{path:'',pathMatch:'full',redirectTo:'template'},{path:'template',component:TemplateFormComponent},{path:'reactive',component:ReactiveFormComponent}];
@Component({selector:'app-root',imports:[RouterOutlet,RouterLink],template:'<header><h1>Angular Forms</h1></header><nav><a routerLink="/template">Template-driven</a><a routerLink="/reactive">Reactive</a></nav><main><router-outlet/></main>'})
export class AppComponent {}
