package com.university.student.manager.service;
import com.university.student.manager.model.Student;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StudentService {

        private final List<Student> students = new ArrayList<>();
        private Long nextId = 1L;

        public List<Student> getAllStudents() {
            return new ArrayList<>(students);
        }

        public Optional<Student> getStudentById(Long id) {
            return students.stream()
                    .filter(s -> s.getId().equals(id))
                    .findFirst();
        }

        public Student createStudent(Student student) {
            student.setId(nextId++);
            students.add(student);
            return student;
        }

        public Student updateStudent(Long id, Student studentDetails) {
            return getStudentById(id).map(student -> {
                student.setFirstName(studentDetails.getFirstName());
                student.setLastName(studentDetails.getLastName());
                student.setEmail(studentDetails.getEmail());
                student.setAge(studentDetails.getAge());
                return student;
            }).orElse(null);
        }

        public boolean deleteStudent(Long id) {
            return students.removeIf(s -> s.getId().equals(id));
        }
    }

