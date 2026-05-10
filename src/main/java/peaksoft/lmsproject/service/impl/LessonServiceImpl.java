package peaksoft.lmsproject.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.lmsproject.entity.Lesson;
import peaksoft.lmsproject.repository.LessonRepository;
import peaksoft.lmsproject.service.LessonService;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional


public class LessonServiceImpl implements LessonService {
    private  final LessonRepository lessonRepository;
    @Override
    public void saveLesson(Lesson lesson) {
        lessonRepository.save(lesson);
        System.out.println("Lesson has saved");
    }

    @Override
    public List<Lesson> getAllLessons() {
        return lessonRepository.findAll();
    }

    @Override
    public Lesson getLessonById(Long id) {
        return lessonRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Lesson with id : "+id+" not found"));
    }

    @Override
    public void updateLesson(Long id, Lesson lesson) {
        Lesson lesson1 = lessonRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Lesson with id : "+id+" not found"));
        lesson1.setCourse(lesson.getCourse());
        lesson1.setDescription(lesson.getDescription());
        lesson1.setTitle(lesson.getTitle());
        lesson1.setPublishedDate(lesson.getPublishedDate());
        lessonRepository.save(lesson1);
        System.out.println("Lesson has updated");
    }

    @Override
    public void deleteLesson(Long id) {
        if (!lessonRepository.existsById(id)) {
            throw new NoSuchElementException("Lesson with id :"+id+" is not exist");
        }
        lessonRepository.deleteById(id);
        System.out.println("lesson has deleted");
    }
}
