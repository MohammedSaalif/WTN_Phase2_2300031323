import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, timeout } from 'rxjs';

export interface Student {
  studentId:number;
  studentName:string;
  department:string;
  email:string;
  marks:number;
}
export type StudentInput = Omit<Student,'studentId'>;
@Injectable({providedIn:'root'})
export class StudentService {
  private readonly url='/api/students';
  constructor(private http:HttpClient){}
  getStudents():Observable<Student[]> {return this.http.get<Student[]>(this.url).pipe(timeout(8000));}
  getStudentById(id:number):Observable<Student>{return this.http.get<Student>(this.url+'/'+id).pipe(timeout(8000));}
  addStudent(student:StudentInput):Observable<Student>{return this.http.post<Student>(this.url,student).pipe(timeout(8000));}
  updateStudent(id:number,student:StudentInput):Observable<Student>{return this.http.put<Student>(this.url+'/'+id,student).pipe(timeout(8000));}
  deleteStudent(id:number):Observable<void>{return this.http.delete<void>(this.url+'/'+id).pipe(timeout(8000));}
}
