import { Component, AfterViewInit, OnInit, ViewChild, Inject, ChangeDetectorRef } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { RouterOutlet, Routes } from '@angular/router';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatTableModule,MatTableDataSource } from '@angular/material/table';
import { MatPaginatorModule,MatPaginator } from '@angular/material/paginator';
import { MatSortModule,MatSort } from '@angular/material/sort';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatDialogModule,MatDialog,MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { Student,StudentInput,StudentService } from './student.service';

@Component({selector:'app-edit-dialog',imports:[FormsModule,MatFormFieldModule,MatInputModule,MatButtonModule,MatDialogModule],template:`
 <h2 mat-dialog-title>{{data?'Edit':'Add'}} Student</h2>
 <mat-dialog-content><form #f="ngForm">
 <mat-form-field><mat-label>Name</mat-label><input matInput name="studentName" [(ngModel)]="draft.studentName" required minlength="3"></mat-form-field>
 <mat-form-field><mat-label>Department</mat-label><input matInput name="department" [(ngModel)]="draft.department" required></mat-form-field>
 <mat-form-field><mat-label>Email</mat-label><input matInput name="email" [(ngModel)]="draft.email" required email></mat-form-field>
 <mat-form-field><mat-label>Marks</mat-label><input matInput type="number" name="marks" [(ngModel)]="draft.marks" required min="0" max="100"></mat-form-field>
 <button mat-flat-button [disabled]="f.invalid" (click)="save()">Save</button>
 <button mat-button mat-dialog-close>Cancel</button></form></mat-dialog-content>`})
export class StudentDialogComponent {
 draft:StudentInput;
 constructor(@Inject(MAT_DIALOG_DATA) public data:Student|null,private ref:MatDialogRef<StudentDialogComponent>){
  this.draft=data?{studentName:data.studentName,department:data.department,email:data.email,marks:data.marks}:{studentName:'',department:'',email:'',marks:0};
 }
 save(){this.ref.close(this.draft);}
}

@Component({selector:'app-dashboard',imports:[MatToolbarModule,MatSidenavModule,MatTableModule,MatPaginatorModule,MatSortModule,MatFormFieldModule,MatInputModule,MatButtonModule,MatDialogModule],template:`
 <mat-toolbar color="primary">Student Management Dashboard</mat-toolbar>
 <mat-sidenav-container style="min-height:80vh">
 <mat-sidenav mode="side" opened style="width:180px;padding:15px"><h3>Dashboard</h3><p>Student records</p><button mat-button (click)="load()">Refresh</button></mat-sidenav>
 <mat-sidenav-content style="padding:20px">
 <h1>Students</h1><button mat-flat-button (click)="edit()">Add student</button>
 <mat-form-field><mat-label>Search</mat-label><input matInput (input)="filter($any($event.target).value)"></mat-form-field>
 @if(loading){<p>Loading student records...</p>}@if(error){<p class="error" role="alert">{{error}}</p>}
 @if(message){<p class="ok" role="status">{{message}}</p>}
 <table mat-table [dataSource]="data" matSort>
 <ng-container matColumnDef="studentId"><th mat-header-cell *matHeaderCellDef mat-sort-header>ID</th><td mat-cell *matCellDef="let s">{{s.studentId}}</td></ng-container>
 <ng-container matColumnDef="studentName"><th mat-header-cell *matHeaderCellDef mat-sort-header>Name</th><td mat-cell *matCellDef="let s">{{s.studentName}}</td></ng-container>
 <ng-container matColumnDef="department"><th mat-header-cell *matHeaderCellDef mat-sort-header>Department</th><td mat-cell *matCellDef="let s">{{s.department}}</td></ng-container>
 <ng-container matColumnDef="email"><th mat-header-cell *matHeaderCellDef mat-sort-header>Email</th><td mat-cell *matCellDef="let s">{{s.email}}</td></ng-container>
 <ng-container matColumnDef="marks"><th mat-header-cell *matHeaderCellDef mat-sort-header>Marks</th><td mat-cell *matCellDef="let s">{{s.marks}}</td></ng-container>
 <ng-container matColumnDef="actions"><th mat-header-cell *matHeaderCellDef>Actions</th><td mat-cell *matCellDef="let s"><button mat-button (click)="edit(s)">Edit</button><button mat-button (click)="remove(s)">Delete</button></td></ng-container>
 <tr mat-header-row *matHeaderRowDef="columns"></tr><tr mat-row *matRowDef="let row; columns:columns"></tr>
 </table>
 <mat-paginator [pageSize]="5" [pageSizeOptions]="[5,10,20]" aria-label="Student pages"></mat-paginator>
 </mat-sidenav-content>
 </mat-sidenav-container>`})
export class DashboardComponent implements OnInit,AfterViewInit {
 columns=['studentId','studentName','department','email','marks','actions'];
 data=new MatTableDataSource<Student>([]);
 @ViewChild(MatPaginator) paginator!:MatPaginator;
 @ViewChild(MatSort) sort!:MatSort;
 loading=false;error='';message='';
 constructor(private service:StudentService,private dialog:MatDialog,private cdr:ChangeDetectorRef){}
 ngOnInit(){this.load();}
 ngAfterViewInit(){this.data.paginator=this.paginator;this.data.sort=this.sort;}
 load(){this.loading=true;this.error='';this.service.getStudents().subscribe({next:rows=>{this.data.data=rows;this.loading=false;this.cdr.markForCheck();},error:()=>{this.loading=false;this.error='Unable to load data. Check MySQL and backend.';this.cdr.markForCheck();}});}
 filter(value:string){this.data.filter=value.trim().toLowerCase();if(this.paginator)this.paginator.firstPage();}
 edit(student?:Student){this.error='';this.message='';if(student){this.service.getStudentById(student.studentId).subscribe({next:found=>this.openDialog(found),error:()=>{this.error='Unable to retrieve student.';this.cdr.markForCheck();}});}else this.openDialog(null);}
 openDialog(student:Student|null){this.dialog.open(StudentDialogComponent,{width:'420px',data:student}).afterClosed().subscribe((draft?:StudentInput)=>{if(!draft)return;const operation=student?this.service.updateStudent(student.studentId,draft):this.service.addStudent(draft);operation.subscribe({next:()=>{this.message='Student saved.';this.load();},error:()=>{this.error='Save failed. Verify the input and backend.';this.cdr.markForCheck();}});});}
 remove(student:Student){if(!confirm('Delete '+student.studentName+'?'))return;this.service.deleteStudent(student.studentId).subscribe({next:()=>{this.message='Student deleted.';this.load();},error:()=>{this.error='Delete failed.';this.cdr.markForCheck();}});}
}
export const routes:Routes=[{path:'',component:DashboardComponent}];
@Component({selector:'app-root',imports:[RouterOutlet],template:'<router-outlet/>'})
export class AppComponent {}
