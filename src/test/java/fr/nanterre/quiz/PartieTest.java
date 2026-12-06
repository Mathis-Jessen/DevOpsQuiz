package fr.nanterre.quiz;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.Test;

class PartieTest {

    @Test
    void calculDuScore() {
        BanqueQuestions banque = new BanqueQuestions();
        List<Question> questions = banque.tirer(null, 10, new Random(42));
        Partie partie = new Partie(questions);
        for (int i = 0; i < 7; i++) {
            Question q = partie.questionCourante();
            partie.repondre(String.valueOf(q.getBonneReponse()));
        }
        for (int i = 0; i < 3; i++) {
            Question q = partie.questionCourante();
            char fausse = q.getBonneReponse() == 'A' ? 'B' : 'A';
            partie.repondre(String.valueOf(fausse));
        }
        assertTrue(partie.estTerminee());
        assertEquals(7, partie.getScore());
        assertEquals(70.0, partie.getPourcentage());
    }

    @Test
    void chaqueCategorieFournitDixQuestions() {
        BanqueQuestions banque = new BanqueQuestions();
        assertTrue(banque.taille() >= 20);
        for (Categorie c : Categorie.values()) {
            assertEquals(10, banque.tirer(c, 10, new Random()).size());
        }
    }

    @Test
    void formatDeLaDuree() {
        assertEquals("45 s", Partie.formaterDuree(45));
        assertEquals("1 min 42 s", Partie.formaterDuree(102));
        assertEquals("2 min 0 s", Partie.formaterDuree(120));
    }

    @Test
    void dureeNegativeRefusee() {
        assertThrows(IllegalArgumentException.class, () -> Partie.formaterDuree(-1));
    }

    @Test
    void dureeDePartieNonNegative() {
        List<Question> questions = new BanqueQuestions().tirer(null, 10, new Random(1));
        Partie partie = new Partie(questions);
        while (!partie.estTerminee()) {
            partie.repondre("A");
        }
        assertTrue(partie.getDureeSecondes() >= 0);
    }
}
