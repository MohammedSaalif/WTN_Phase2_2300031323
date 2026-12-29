import { Injectable } from '@angular/core';

export interface Student { id:number; name:string; department:string; marks:number; }
@Injectable({providedIn:'root'})
export class StudentService {
 private students:Student[]=[
  {id:1,name:'Varsha',department:'CSE',marks:88},
  {id:2,name:'Rizwan',department:'IT',marks:75}
 ];
 private nextId=3;
 getStudents():Student[]{return this.students.map(s=>({...s}));}
 getStudentById(id:number):Student|undefined {const s=this.students.find(s=>s.id===id);return s?{...s}:undefined;}
 addStudent(student:Omit<Student,'id'>):Student{const record={...student,id:this.nextId++};this.students.push(record);return {...record};}
 updateStudent(id:number,student:Omit<Student,'id'>):boolean{const i=this.students.findIndex(s=>s.id===id);if(i<0)return false;this.students[i]={...student,id};return true;}
 deleteStudent(id:number):boolean{const i=this.students.findIndex(s=>s.id===id);if(i<0)return false;this.students.splice(i,1);return true;}
}
