package fr.nanterre.quiz;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestionScores {

    public static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final Path fichier;

    public GestionScores(Path fichier) {
        this.fichier = fichier;
    }

    public Path getFichier() {
        return fichier;
    }

    public static String nettoyerPseudo(String pseudo) {
        if (pseudo == null || pseudo.isBlank()) {
            return "Anonyme";
        }
        return pseudo.trim().replace(";", "_");
    }

    public void enregistrer(String pseudo, int score, int total, LocalDateTime date) throws IOException {
        Path dossier = fichier.toAbsolutePath().getParent();
        if (dossier != null) {
            Files.createDirectories(dossier);
        }
        String ligne = nettoyerPseudo(pseudo) + ";" + score + ";" + total + ";" + date.format(FORMAT_DATE) + System.lineSeparator();
        Files.writeString(fichier, ligne, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public List<String[]> lire() throws IOException {
        List<String[]> lignes = new ArrayList<>();
        if (!Files.exists(fichier)) {
            return lignes;
        }
        for (String l : Files.readAllLines(fichier, StandardCharsets.UTF_8)) {
            String[] parts = l.split(";");
            if (parts.length == 4) {
                lignes.add(parts);
            }
        }
        return lignes;
    }

    public List<String[]> meilleurs(int nombre) throws IOException {
        List<String[]> lignes = lire();
        lignes.sort(Comparator.comparingInt((String[] p) -> Integer.parseInt(p[1])).reversed());
        return lignes.subList(0, Math.min(nombre, lignes.size()));
    }
}
