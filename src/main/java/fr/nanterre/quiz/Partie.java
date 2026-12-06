package fr.nanterre.quiz;

import java.util.ArrayList;
import java.util.List;

public class Partie {

    private final List<Question> questions;
    private int indexCourant = 0;
    private int score = 0;
    private final long debutMillis = System.currentTimeMillis();
    private long finMillis = -1;

    public Partie(List<Question> questions) {
        if (questions == null || questions.isEmpty()) {
            throw new IllegalArgumentException("Une partie doit contenir au moins une question");
        }
        this.questions = new ArrayList<>(questions);
    }

    public boolean estTerminee() {
        return indexCourant >= questions.size();
    }

    public Question questionCourante() {
        if (estTerminee()) {
            throw new IllegalStateException("La partie est terminee");
        }
        return questions.get(indexCourant);
    }

    public boolean repondre(String saisie) {
        Question q = questionCourante();
        boolean correcte = q.estCorrecte(saisie);
        if (correcte) {
            score += 2;
        }
        indexCourant++;
        if (estTerminee()) {
            finMillis = System.currentTimeMillis();
        }
        return correcte;
    }

    public int getScore() {
        return score;
    }

    public int getNombreQuestions() {
        return questions.size();
    }

    public int getNumeroQuestion() {
        return indexCourant + 1;
    }

    public double getPourcentage() {
        return score * 100.0 / questions.size();
    }

    public String getMessageFin() {
        double p = getPourcentage();
        if (p == 100) {
            return "Parfait ! Vous maitrisez le DevOps.";
        } else if (p >= 70) {
            return "Tres bien ! Encore un petit effort.";
        } else if (p >= 50) {
            return "Correct, mais il faut reviser certains points.";
        }
        return "A revoir : relisez le cours et retentez votre chance.";
    }

    public long getDureeSecondes() {
        long fin = finMillis >= 0 ? finMillis : System.currentTimeMillis();
        return Math.max(0, (fin - debutMillis) / 1000);
    }

    public static String formaterDuree(long secondes) {
        if (secondes < 0) {
            throw new IllegalArgumentException("La duree ne peut pas etre negative");
        }
        long minutes = secondes / 60;
        long reste = secondes % 60;
        if (minutes == 0) {
            return reste + " s";
        }
        return minutes + " min " + reste + " s";
    }
}
