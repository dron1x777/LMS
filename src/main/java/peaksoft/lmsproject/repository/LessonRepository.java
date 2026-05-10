package peaksoft.lmsproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import peaksoft.lmsproject.entity.Lesson;

@Repository
public interface LessonRepository extends JpaRepository<Lesson,Long> {
}
