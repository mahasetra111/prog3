import java.time.LocalDate;

public class Teacher {
    public final int id;
    public final String nom;
    public final String prenom;
    public final LocalDate dateNaissance;
    public final String email;
    public final String telephone;
    public final String specialite;

    public Teacher(int id, String nom, String prenom, LocalDate dateNaissance,
                   String email, String telephone, String specialite) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.email = email;
        this.telephone = telephone;
        this.specialite = specialite;
    }
    
}
