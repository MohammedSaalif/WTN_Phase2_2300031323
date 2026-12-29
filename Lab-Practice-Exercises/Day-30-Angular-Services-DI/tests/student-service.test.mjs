import assert from 'node:assert/strict';
import fs from 'node:fs';
import ts from 'typescript';
import '@angular/compiler';

// Transpile the actual Angular service into a temporary module for a Node-only logic test.
const temp = new URL('./.student-service.test-output.mjs', import.meta.url);
const source = fs.readFileSync(new URL('../src/app/student.service.ts', import.meta.url), 'utf8');
const result = ts.transpileModule(source, {
  compilerOptions: { target: ts.ScriptTarget.ES2022, module: ts.ModuleKind.ES2022, experimentalDecorators: true }
});
fs.writeFileSync(temp, result.outputText);
try {
  const { StudentService } = await import(temp.href);
  const service = new StudentService();
  assert.equal(service.getStudents().length, 2);
  assert.equal(service.getStudentById(1).name, 'Varsha');
  const created = service.addStudent({ name: 'Test Student', department: 'ECE', marks: 82 });
  assert.equal(service.getStudents().length, 3);
  assert.equal(service.updateStudent(created.id, { name: 'Updated Student', department: 'ECE', marks: 91 }), true);
  assert.equal(service.getStudentById(created.id).marks, 91);
  assert.equal(service.deleteStudent(created.id), true);
  assert.equal(service.getStudentById(created.id), undefined);
  assert.equal(service.getStudents().length, 2);
  console.log('PASS: getStudents, getStudentById, addStudent, updateStudent, deleteStudent');
} finally {
  fs.rmSync(temp);
}
