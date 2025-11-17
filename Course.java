public class Course {
    public final int id;
    public final String label;      // PROG1, WEB2...
    public final int credits;
    public final Teacher enseignant;

    public Course(int id, String label, int credits, Teacher enseignant) {
        this.id = id;
        this.label = label;
        this.credits = credits;
        this.enseignant = enseignant;
    }
    
}
