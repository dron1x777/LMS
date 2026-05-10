package peaksoft.lmsproject.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "lessons")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Lesson {
    @Id
    @GeneratedValue(generator = "lesson_gen",strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "lesson_gen",sequenceName = "lesson_seq",allocationSize = 1)
    private Long id;
    private String title;
    private String publishedDate;
    private String description;

    @ManyToOne(cascade = CascadeType.ALL)
    private Course course;

    public Lesson(Course course, String description, String publishedDate, String title) {
        this.course = course;
        this.description = description;
        this.publishedDate = publishedDate;
        this.title = title;
    }

    @Override
    public String toString() {
        return "Lesson{" +
                ", title='" + title + '\'' +
                ", publishedDate='" + publishedDate + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
