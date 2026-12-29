import { Component } from '@angular/core';

@Component({selector:'app-header', template:'<header><h1>Student Portal</h1><p>WTN Angular Lab</p></header>'})
export class HeaderComponent {}

@Component({selector:'app-home', template:'<section><h2>Home</h2><p>Welcome to the student management portal.</p></section>'})
export class HomeComponent {}

@Component({selector:'app-student', template:'<section><h2>Student</h2><p>{{ name }} — {{ department }} · Roll {{ roll }}</p></section>'})
export class StudentComponent {
  name='Ananya Sharma'; department='CSE'; roll=240201;
}

@Component({selector:'app-footer', template:'<footer>WTN Full Stack Practice · Day 25</footer>'})
export class FooterComponent {}

@Component({selector:'app-root', imports:[HeaderComponent,HomeComponent,StudentComponent,FooterComponent],
 template:'<app-header/><main><app-home/><app-student/></main><app-footer/>'})
export class AppComponent {}
