import jakarta.persistence.*;

@Entity
public class UserSettings {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "darkmode")
    private boolean darkMode;

    @Column(name = "language")
    private String language;

    @OneToOne(mappedBy = "userSettings")
    private User user;
}