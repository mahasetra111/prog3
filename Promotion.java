import java.util.HashSet;
import java.util.Set;

public class Promotion {
    public final String nom;
    public final Set<String> groupes = new HashSet<>();

    public Promotion(String nom) {
        this.nom = nom;
    }
    public void ajouterGroupe(String groupe) {
        groupes.add(groupe);
    }  
}
