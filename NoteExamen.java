import java.time.*;
import java.util.*;
class NoteExamen {
    private final Student etudiant;
    private final Exam examen;
    private final List<ChangementNote> historique = new ArrayList<>();

    public NoteExamen(Student etudiant, Exam examen, double valeurInitiale, String motifInitial) {
        this.etudiant = etudiant;
        this.examen = examen;
        ajouterChangement(valeurInitiale, motifInitial);
    }

    public void ajouterChangement(double nouvelleValeur, String motif) {
        historique.add(new ChangementNote(nouvelleValeur, motif, Instant.now()));
    }

    // Retourne la note valide à l'instant t
    public double getValeurA(Instant t) {
        ChangementNote derniere = null;
        for (ChangementNote c : historique) {
            if (!c.quand.isAfter(t)) {
                derniere = c;
            }
        }
        return derniere != null ? derniere.valeur : 0.0;
    }

    public Student getEtudiant() { return etudiant; }
    public Exam getExamen() { return examen; }
}