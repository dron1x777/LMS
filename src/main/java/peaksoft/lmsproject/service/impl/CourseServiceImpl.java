package peaksoft.lmsproject.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.lmsproject.entity.Course;
import peaksoft.lmsproject.entity.Lesson;
import peaksoft.lmsproject.entity.Student;
import peaksoft.lmsproject.repository.CourseRepository;
import peaksoft.lmsproject.service.CourseService;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional

public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;

    @Override
    public void saveCourse(Course course) {
        courseRepository.save(course);
        System.out.println("course saved");
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public List<Student> getStudentsFromCourse(Long id) {
        Course course1 = courseRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Course with id : "+id+" not found"));
        System.out.println(course1.getStudents());
        return course1.getStudents();
    }

    @Override
    public List<Lesson> getLessonsFromCourse(Long id) {
        Course course1 = courseRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Course with id : "+id+" not found"));
        System.out.println(course1.getLessons());
        return course1.getLessons();
    }

    @Override
    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Course with id : "+id+" not found"));
    }

    @Override
    public void updateCourse(Long id, Course course) {
        Course course1 = courseRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Course with id : "+id+" not found"));
        course1.setDescription(course.getDescription());
        course1.setTitle(course.getTitle());
        course1.setDateOfStart(course.getDateOfStart());
        course1.setStudents(course.getStudents());
        course1.setLessons(course.getLessons());
        courseRepository.save(course1);
        System.out.println("Course has updated");
    }

    @Override
    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new NoSuchElementException("Course with id :"+id+" is not exist");
        }
        courseRepository.deleteById(id);
        System.out.println("course deleted");
    }
}
