import jakarta.persistence.*;

import java.util.List;

@Entity
public class BookCopy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "ISBN")
    private String isbn;

    @Column(name = "Condition")
    private String condition;

    @OneToMany(mappedBy = "bookCopy")
    private List<Library> libraries;
}