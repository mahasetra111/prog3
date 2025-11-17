
import java.time.*;
import java.util.*;

class GestionNotes {
    private final List<NoteExamen> toutesLesNotes = new ArrayList<>();

    public void ajouter(NoteExamen note) {
        toutesLesNotes.add(note);
    }

    // Méthode 1 : note à un examen à un instant précis
    public double getExamGrade(Exam exam, Student student, Instant t) {
        for (NoteExamen n : toutesLesNotes) {
            if (n.getExamen().equals(exam) && n.getEtudiant().equals(student)) {
                return n.getValeurA(t);
            }
        }
        return 0.0;
    }

    // Méthode 2 : moyenne finale d’un cours à un instant précis
    public double getCourseGrade(Course course, Student student, Instant t) {
        double sommePonderee = 0;
        int totalCoeff = 0;

        for (NoteExamen n : toutesLesNotes) {
            Exam ex = n.getExamen();
            if (n.getEtudiant().equals(student) && ex.cours.equals(course)) {
                double note = n.getValeurA(t);
                sommePonderee += note * ex.coefficient;
                totalCoeff += ex.coefficient;
            }
        }
        return totalCoeff == 0 ? 0.0 : sommePonderee / totalCoeff;
    }
}