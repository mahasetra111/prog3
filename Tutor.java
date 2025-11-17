import java.time.LocalDate;

public class Tutor {
    public final int id;
    public final String nom;
    public final String prenom;
    public final LocalDate dateNaissance;
    public final String email;
    public final String telephone;
    public final String lienAvecEtudiant;

    public Tutor(int id, String nom, String prenom, LocalDate dateNaissance,
                 String email, String telephone, String lienAvecEtudiant) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.email = email;
        this.telephone = telephone;
        this.lienAvecEtudiant = lienAvecEtudiant;
    }
    
}
