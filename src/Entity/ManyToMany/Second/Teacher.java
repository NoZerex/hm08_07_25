import jakarta.persistence.*;

import java.util.List;

@Entity
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "teacher_name")
    private String name;

    @Column(name = "departament")
    private String departament;

    @ManyToMany(mappedBy = "teachers")
    private List<Classroom> classrooms;
}