import java.time.Instant;

public class ChangementNote {
    public final double valeur;
    public final String motif;
    public final Instant quand;

    public ChangementNote(double valeur, String motif, Instant quand) {
        this.valeur = valeur;
        this.motif = motif;
        this.quand = quand;
    }
    
}
