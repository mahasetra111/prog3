import java.time.Instant;
import java.time.LocalDate;

public class test {
    
    
    public static void main(String[] args) {
        GestionNotes ecole = new GestionNotes();

        Tutor tuteur = new Tutor(1, "Dupont", "Marie", LocalDate.of(1980,1,1),
                                "m","0","Mère");

        Student jean = new Student(101, "Rabe", "Jean", LocalDate.of(2002,5,10),
                                  "jean@","032","G1", tuteur);

        Teacher paul = new Teacher(201, "Rakoto", "Paul", LocalDate.of(1975,8,20),
                                  "paul@","034","Back-end");

        Course prog2 = new Course(301, "PROG2", 6, paul);

        Exam ds1 = new Exam(1, "DS1", prog2, Instant.now(), 2);
        Exam ds2 = new Exam(2, "DS2", prog2, Instant.now(), 3);

        // Notes
        NoteExamen n1 = new NoteExamen(jean, ds1, 10.0, "Première correction");
        n1.ajouterChangement(14.0, "Recorrection acceptée");

        NoteExamen n2 = new NoteExamen(jean, ds2, 15.0, "Note finale");

        ecole.ajouter(n1);
        ecole.ajouter(n2);

        Instant maintenant = Instant.now();

        System.out.println("DS1 : " + ecole.getExamGrade(ds1, jean, maintenant));     // 14.0
        System.out.println("Moyenne PROG2 : " + ecole.getCourseGrade(prog2, jean, maintenant));
        // (14×2 + 15×3) / 5 = 14.6
    }
}
        
    