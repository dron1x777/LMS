package peaksoft.lmsproject.service;

import peaksoft.lmsproject.entity.Course;
import peaksoft.lmsproject.entity.Lesson;
import peaksoft.lmsproject.entity.Student;

import java.util.List;

public interface LessonService {
    void saveLesson(Lesson lesson);
    List<Lesson> getAllLessons();
    Lesson getLessonById(Long id);
    void updateLesson(Long id, Lesson lesson);
    void deleteLesson(Long id);
}
