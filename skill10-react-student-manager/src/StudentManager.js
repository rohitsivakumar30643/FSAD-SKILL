import React, { useState } from 'react';
import './StudentManager.css';

const StudentManager = () => {
  const [students, setStudents] = useState([
    { id: 1, name: 'Anem', course: 'FSAD' },
    { id: 2, name: 'John', course: 'Java' },
    { id: 3, name: 'Jane', course: 'React' },
    { id: 4, name: 'Mike', course: 'SQL' },
    { id: 5, name: 'Sara', course: 'Cloud' }
  ]);

  const [newStudent, setNewStudent] = useState({ id: '', name: '', course: '' });

  const addStudent = () => {
    if (newStudent.id && newStudent.name && newStudent.course) {
      setStudents([...students, newStudent]);
      setNewStudent({ id: '', name: '', course: '' });
    }
  };

  const deleteStudent = (id) => {
    setStudents(students.filter(student => student.id !== id));
  };

  return (
    <div className="container">
      <h2>Student Manager</h2>
      <div className="input-group">
        <input placeholder="ID" value={newStudent.id} onChange={(e) => setNewStudent({...newStudent, id: e.target.value})} />
        <input placeholder="Name" value={newStudent.name} onChange={(e) => setNewStudent({...newStudent, name: e.target.value})} />
        <input placeholder="Course" value={newStudent.course} onChange={(e) => setNewStudent({...newStudent, course: e.target.value})} />
        <button onClick={addStudent}>Add Student</button>
      </div>

      {students.length === 0 ? <p>No students available</p> : (
        <table>
          <thead><tr><th>ID</th><th>Name</th><th>Course</th><th>Action</th></tr></thead>
          <tbody>
            {students.map(s => (
              <tr key={s.id}>
                <td>{s.id}</td><td>{s.name}</td><td>{s.course}</td>
                <td><button onClick={() => deleteStudent(s.id)}>Delete</button></td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
};
export default StudentManager;