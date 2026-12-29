import { Component, Input, OnChanges, OnInit, DoCheck, AfterContentInit, AfterContentChecked, AfterViewInit, AfterViewChecked, OnDestroy, SimpleChanges } from '@angular/core';

@Component({selector:'app-lifecycle',template:`
 <section><h2>Student Records ({{ department }})</h2>
 @for(s of records;track s.name){<p>{{s.name}} · {{s.department}}</p>}
 <p>Records loaded by ngOnInit; filter changes trigger ngOnChanges.</p>
 <p>Open the browser developer console for hook logs.</p></section>`})
export class LifecycleComponent implements OnChanges,OnInit,DoCheck,AfterContentInit,AfterContentChecked,AfterViewInit,AfterViewChecked,OnDestroy {
 @Input() department='All';
 records:{name:string;department:string}[]=[];
 private all=[{name:'Dinesh',department:'CSE'},{name:'Saira',department:'ECE'},{name:'Ayesha',department:'IT'}];
 private timer?: ReturnType<typeof setInterval>;
 private log(hook:string){ console.log(hook); }
 private filter(){this.records=this.department==='All'?this.all:this.all.filter(s=>s.department===this.department);}
 ngOnChanges(changes:SimpleChanges){ console.log('ngOnChanges',changes['department']?.currentValue); this.filter(); }
 ngOnInit(){this.log('ngOnInit');this.filter();this.timer=setInterval(()=>console.log('Lifecycle component active'),10000);}
 ngDoCheck(){this.log('ngDoCheck');}
 ngAfterContentInit(){this.log('ngAfterContentInit');}
 ngAfterContentChecked(){this.log('ngAfterContentChecked');}
 ngAfterViewInit(){this.log('ngAfterViewInit');}
 ngAfterViewChecked(){this.log('ngAfterViewChecked');}
 ngOnDestroy(){this.log('ngOnDestroy: clearing timer');if(this.timer)clearInterval(this.timer);}
}

@Component({selector:'app-root',imports:[LifecycleComponent],template:`
 <main><h1>Angular Lifecycle Demo</h1>
 <button (click)="department='CSE'">CSE</button><button (click)="department='All'">All</button>
 <button (click)="visible=!visible">{{visible?'Remove':'Mount'}} component</button>
 @if(visible){<app-lifecycle [department]="department"/>}
 </main>`})
export class AppComponent { department='All'; visible=true; }
