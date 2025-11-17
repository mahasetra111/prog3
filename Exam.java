import java.time.Instant;

public class Exam {
    public final int id;
    public final String titre;
    public final Course cours;
    public final Instant dateHeure;
    public final int coefficient;

    public Exam(int id, String titre, Course cours, Instant dateHeure, int coefficient) {
        this.id = id;
        this.titre = titre;
        this.cours = cours;
        this.dateHeure = dateHeure;
        this.coefficient = coefficient;
    }
}
    

