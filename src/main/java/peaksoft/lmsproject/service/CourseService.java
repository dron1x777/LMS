package peaksoft.lmsproject.service;

import peaksoft.lmsproject.entity.Course;
import peaksoft.lmsproject.entity.Lesson;
import peaksoft.lmsproject.entity.Student;

import java.util.List;

public interface CourseService {
    void saveCourse(Course course);
    List<Course> getAllCourses();
    List<Student> getStudentsFromCourse(Long id);
    List<Lesson> getLessonsFromCourse(Long id);
    Course getCourseById(Long id);
    void updateCourse(Long id, Course course);
    void deleteCourse(Long id);
}
