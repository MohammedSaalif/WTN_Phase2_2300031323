import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Student, StudentService } from './student.service';
@Component({selector:'app-student',imports:[FormsModule],template:`
 <section><h2>Student Records</h2>
 <form (ngSubmit)="save()" #f="ngForm">
 <label>Name <input name="name" [(ngModel)]="draft.name" required></label>
 <label>Department <input name="department" [(ngModel)]="draft.department" required></label>
 <label>Marks <input name="marks" type="number" [(ngModel)]="draft.marks" min="0" max="100" required></label>
 <button [disabled]="f.invalid" type="submit">{{editing?'Update':'Add'}} student</button>
 <button type="button" (click)="clear()">Clear</button></form>
 @for(s of students;track s.id){<article>{{s.name}} · {{s.department}} · {{s.marks}}<button (click)="edit(s.id)">Edit</button><button (click)="remove(s.id)">Delete</button></article>}
 <p role="status">{{message}}</p>
 </section>`})
export class StudentComponent implements OnInit {
 students:Student[]=[]; editing:number|undefined; message='';
 draft={name:'',department:'',marks:0};
 constructor(private service:StudentService){}
 ngOnInit(){this.refresh();}
 refresh(){this.students=this.service.getStudents();}
 clear(){this.editing=undefined;this.draft={name:'',department:'',marks:0};}
 edit(id:number){const s=this.service.getStudentById(id);if(s){this.editing=id;this.draft={name:s.name,department:s.department,marks:s.marks};}}
 save(){if(this.editing===undefined){this.service.addStudent(this.draft);this.message='Student added.';}else{this.service.updateStudent(this.editing,this.draft);this.message='Student updated.';}this.clear();this.refresh();}
 remove(id:number){this.service.deleteStudent(id);this.message='Student deleted.';if(this.editing===id)this.clear();this.refresh();}
}

@Component({selector:'app-root',imports:[StudentComponent],template:'<main><h1>Student Service Demo</h1><app-student/></main>'})
export class AppComponent {}
