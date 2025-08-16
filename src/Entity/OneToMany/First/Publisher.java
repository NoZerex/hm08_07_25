import jakarta.persistence.*;

import java.util.List;

@Entity
public class Publisher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "publisher_name")
    private String publisherName;

    @Column(name = "publisher_country")
    private String country;

    @OneToMany(mappedBy = "publisher")
    private List<Magazine> magazines;
}