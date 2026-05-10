package peaksoft.lmsproject.service;

import jakarta.persistence.Lob;
import peaksoft.lmsproject.entity.Course;
import peaksoft.lmsproject.entity.Lesson;
import peaksoft.lmsproject.entity.Student;

import java.util.List;

public interface StudentService {
    void saveStudent(Student student);
    void assignStudentToCourse(Long studentId, Long courseId);
    List<Student> getAllStudents();
    List<Course> getAllStudentsCourses(Long id);
    Student getStudentById(Long id);
    void updateStudent(Long id, Student student);
    void deleteStudent(Long id);
}
