import jakarta.persistence.*;

import java.util.List;

@Entity
public class Classroom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "roomNumber")
    private String roomNumber;

    @Column(name = "building")
    private String building;

    @ManyToMany(mappedBy = "classrooms")
    private List<TeacherAssignment> teacherAssignments;
}