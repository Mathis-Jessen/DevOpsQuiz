package fr.nanterre.quiz;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class QuestionTest {

    private Question exemple() {
        return new Question(Categorie.LINUX, "Quelle commande affiche le repertoire courant ?",
                new String[]{"ls", "pwd", "cd", "whoami"}, 'B');
    }

    @Test
    void bonneReponseEstAcceptee() {
        assertTrue(exemple().estCorrecte("B"));
        assertTrue(exemple().estCorrecte(" b "));
    }

    @Test
    void mauvaiseReponseEstRefusee() {
        assertFalse(exemple().estCorrecte("A"));
    }

    @Test
    void saisieInvalideEstDetectee() {
        assertFalse(Question.estSaisieValide("E"));
        assertFalse(Question.estSaisieValide(""));
        assertFalse(Question.estSaisieValide("AB"));
        assertFalse(Question.estSaisieValide(null));
        assertThrows(IllegalArgumentException.class, () -> exemple().estCorrecte("Z"));
    }

    @Test
    void categorieValideEstReconnue() {
        assertEquals(Categorie.LINUX, Categorie.depuisChoix("1"));
        assertEquals(Categorie.DOCKER, Categorie.depuisChoix("4"));
    }

    @Test
    void categorieInvalideEstRefusee() {
        assertThrows(IllegalArgumentException.class, () -> Categorie.depuisChoix("9"));
        assertThrows(IllegalArgumentException.class, () -> Categorie.depuisChoix("abc"));
    }
}
