interface Assessed {
  marks: number;
  passed(): boolean;
}

class Person {
  constructor(public name: string, public email: string) {}
  introduction(): string {
    return this.name + ' <' + this.email + '>';
  }
}

class Student extends Person implements Assessed {
  constructor(
    public studentId: number,
    name: string,
    email: string,
    public department: string,
    public marks: number,
  ) {
    super(name, email);
  }
  passed(): boolean {
    return this.marks >= 40;
  }
  details(): string {
    return `${this.studentId} | ${this.introduction()} | ${this.department} | ${this.marks} | ${this.passed() ? 'Pass' : 'Fail'}`;
  }
}

const course: string = 'TypeScript';
const isLabActive: boolean = true;
let total: number = 0;
const students: Student[] = [
  new Student(101, 'Nikhil Rao', 'nikhil@example.edu', 'CSE', 86.5),
  new Student(102, 'Jaya Menon', 'jaya@example.edu', 'ECE', 72),
  new Student(103, 'Irfan Khan', 'irfan@example.edu', 'IT', 35),
];
function average(list: Student[]): number {
  let sum = 0;
  for (const student of list) sum += student.marks;
  return list.length === 0 ? 0 : sum / list.length;
}
console.log(course + ' Lab Active: ' + isLabActive);
for (const student of students) {
  console.log(student.details());
  total += student.marks;
}
console.log('Total marks: ' + total.toFixed(2));
console.log('Average marks: ' + average(students).toFixed(2));
console.log('Passed students: ' + students.filter(s => s.passed()).length);
