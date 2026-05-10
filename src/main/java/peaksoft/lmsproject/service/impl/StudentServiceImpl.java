package peaksoft.lmsproject.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.lmsproject.entity.Course;
import peaksoft.lmsproject.entity.Lesson;
import peaksoft.lmsproject.entity.Student;
import peaksoft.lmsproject.repository.CourseRepository;
import peaksoft.lmsproject.repository.StudentRepository;
import peaksoft.lmsproject.service.StudentService;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    @Override
    public void saveStudent(Student student) {
        studentRepository.save(student);
        System.out.println("Student has saved");
    }

    @Override
    public void assignStudentToCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId).orElseThrow(()-> new NoSuchElementException("Student with id : "+studentId+" not found"));
        Course course = courseRepository.findById(courseId).orElseThrow(()-> new NoSuchElementException("Course with id : "+courseId+" not found"));
        course.getStudents().add(student);
        student.getCourses().add(course);
        System.out.println("student has assigned");
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public List<Course> getAllStudentsCourses(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Student with id : "+id+" not found"));
        System.out.println(student.getCourses());
        return student.getCourses();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Student with id : "+id+" not found"));
    }

    @Override
    public void updateStudent(Long id, Student student) {
        Student student1 = studentRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Student with id : "+id+" not found"));
        student1.setCourses(student.getCourses());
        student1.setEmail(student.getEmail());
        student1.setFirstName(student.getFirstName());
        student1.setLastName(student.getLastName());
        student1.setPhoneNumber(student.getPhoneNumber());
        studentRepository.save(student1);
        System.out.println("Student has updated");
    }

    @Override
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new NoSuchElementException("Student with id :"+id+" is not exist");
        }
        studentRepository.deleteById(id);
        System.out.println("Student has deleted");
    }
}
