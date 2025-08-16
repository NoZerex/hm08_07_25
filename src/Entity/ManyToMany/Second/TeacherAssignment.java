import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class TeacherAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "starting_date")
    private LocalDate startingDate;

    @Column(name = "hours_per_week")
    private int hoursPerWeek;

    @ManyToMany
    @JoinTable(
            name = "teacher_assignment_classroom",
            joinColumns = @JoinColumn(name = "teacher_assignment_id"),
            inverseJoinColumns = @JoinColumn(name = "classroom_id")
    )
    private List<Classroom> classrooms;
}