package fr.nanterre.quiz;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class GestionScoresTest {

    @TempDir
    Path dossier;

    @Test
    void scoresEnregistresEtTries() throws Exception {
        GestionScores scores = new GestionScores(dossier.resolve("scores.csv"));
        scores.enregistrer("alice", 6, 10, LocalDateTime.of(2026, 12, 1, 10, 0));
        scores.enregistrer("bob", 9, 10, LocalDateTime.of(2026, 12, 2, 11, 30));
        List<String[]> top = scores.meilleurs(5);
        assertEquals(2, top.size());
        assertEquals("bob", top.get(0)[0]);
        assertEquals("02/12/2026 11:30", top.get(0)[3]);
    }
}
