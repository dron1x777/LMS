package peaksoft.lmsproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import peaksoft.lmsproject.entity.Course;
import peaksoft.lmsproject.entity.Lesson;
import peaksoft.lmsproject.entity.Student;
import peaksoft.lmsproject.service.CourseService;
import peaksoft.lmsproject.service.LessonService;
import peaksoft.lmsproject.service.StudentService;

@SpringBootApplication
public class LmSprojectApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(LmSprojectApplication.class, args);
        CourseService courseService=context.getBean(CourseService.class);
        LessonService lessonService=context.getBean(LessonService.class);
        StudentService studentService=context.getBean(StudentService.class);

//        courseService.saveCourse(new Course("third","German","third reih"));
//        System.out.println(courseService.getAllCourses());
//        System.out.println(courseService.getCourseById(2L));
//        courseService.updateCourse(1L,new Course("first","France","1816"));
//        courseService.deleteCourse(1L);
//        courseService.getLessonsFromCourse(5L)
//        System.out.println(courseService.getStudentsFromCourse(4L));


//        lessonService.saveLesson(new Lesson(new Course("forth", "Russian","1917"), "about numbers","23 october","Math"));
//        System.out.println(lessonService.getAllLessons());
//        System.out.println(lessonService.getLessonById(2L));
//        lessonService.updateLesson(2L, new Lesson(new Course("fifth", "Belgian","1936"), "about science","23 january","Physics"));
//        lessonService.deleteLesson(2L);

//        studentService.saveStudent(new Student("0700 80 89 29","Ularbekov","Shamidin","usaamidin@gmauk.com"));
//        studentService.assignStudentToCourse(1L,4L);
//        studentService.deleteStudent(1L);
//        System.out.println(studentService.getAllStudents());
//        System.out.println(studentService.getStudentById(1L));
//        studentService.updateStudent(1L,new Student("0709 60 32 16","Kazakov","Daniel","kaza@gmauk.com"));
//        System.out.println(studentService.getAllStudentsCourses(1L));
    }
}
