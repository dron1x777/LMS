package peaksoft.lmsproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import peaksoft.lmsproject.entity.Course;
import peaksoft.lmsproject.entity.Lesson;
import peaksoft.lmsproject.entity.Student;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course,Long> {
}
