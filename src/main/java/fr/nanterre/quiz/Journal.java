package fr.nanterre.quiz;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Journal {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private Journal() {
    }

    private static void ecrire(String niveau, String message) {
        System.err.println(LocalDateTime.now().format(FORMAT) + " [" + niveau + "] " + message);
    }

    public static void info(String message) {
        ecrire("INFO", message);
    }

    public static void warn(String message) {
        ecrire("WARN", message);
    }

    public static void erreur(String message) {
        ecrire("ERROR", message);
    }
}
