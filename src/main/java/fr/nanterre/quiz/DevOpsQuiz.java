package fr.nanterre.quiz;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class DevOpsQuiz {

    public static final String VERSION = "1.1.1";
    public static final int QUESTIONS_PAR_PARTIE = 10;

    private final BanqueQuestions banque = new BanqueQuestions();
    private final GestionScores scores;
    private final Scanner scanner;

    public DevOpsQuiz(GestionScores scores, Scanner scanner) {
        this.scores = scores;
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        String dossier = System.getenv().getOrDefault("QUIZ_DATA_DIR", "data");
        Path fichierScores = Paths.get(dossier, "scores.csv");
        GestionScores scores = new GestionScores(fichierScores);

        if (args.length > 0 && args[0].equals("--check")) {
            System.exit(verifier(scores));
        }

        Journal.info("Demarrage de DevOpsQuiz v" + VERSION + " (scores : " + fichierScores + ")");
        new DevOpsQuiz(scores, new Scanner(System.in)).lancer();
        Journal.info("Arret de DevOpsQuiz");
    }

    static int verifier(GestionScores scores) {
        BanqueQuestions banque = new BanqueQuestions();
        System.out.println("DevOpsQuiz v" + VERSION + " - verification non interactive");
        System.out.println("Questions chargees : " + banque.taille());
        for (Categorie c : Categorie.values()) {
            int n = banque.parCategorie(c).size();
            System.out.println("  " + c.getLibelle() + " : " + n);
            if (n < QUESTIONS_PAR_PARTIE) {
                Journal.erreur("Pas assez de questions pour la categorie " + c.getLibelle());
                return 1;
            }
        }
        System.out.println("Fichier des scores : " + scores.getFichier().toAbsolutePath());
        System.out.println("CHECK OK");
        return 0;
    }

    private String lireLigne() {
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine();
    }

    public void lancer() {
        while (true) {
            System.out.println();
            System.out.println("===== DEVOPS QUIZ =====");
            System.out.println("1. Commencer un quiz");
            System.out.println("2. Consulter les regles");
            System.out.println("3. Afficher les meilleurs scores");
            System.out.println("4. Quitter");
            System.out.print("Votre choix : ");
            String choix = lireLigne();
            if (choix == null) {
                return;
            }
            switch (choix.trim()) {
                case "1":
                    jouer();
                    break;
                case "2":
                    afficherRegles();
                    break;
                case "3":
                    afficherMeilleursScores();
                    break;
                case "4":
                    System.out.println("Au revoir !");
                    return;
                default:
                    System.out.println("Choix invalide, tapez un nombre entre 1 et 4.");
                    Journal.warn("Choix de menu invalide : " + choix);
            }
        }
    }

    private void afficherRegles() {
        System.out.println();
        System.out.println("----- REGLES -----");
        System.out.println("- Choisissez une categorie ou le quiz general.");
        System.out.println("- Repondez a " + QUESTIONS_PAR_PARTIE + " questions en tapant A, B, C ou D.");
        System.out.println("- Chaque bonne reponse rapporte 1 point.");
        System.out.println("- A la fin, votre note sur " + QUESTIONS_PAR_PARTIE + " et votre pourcentage sont affiches.");
        System.out.println("- Votre score est enregistre avec votre pseudo et la date.");
    }

    private Categorie choisirCategorie() {
        while (true) {
            System.out.println();
            System.out.println("Choisissez une categorie :");
            Categorie[] cats = Categorie.values();
            for (int i = 0; i < cats.length; i++) {
                System.out.println((i + 1) + ". " + cats[i].getLibelle());
            }
            System.out.println((cats.length + 1) + ". Quiz general (toutes categories)");
            System.out.print("Votre choix : ");
            String saisie = lireLigne();
            if (saisie == null) {
                return null;
            }
            if (saisie.trim().equals(String.valueOf(cats.length + 1))) {
                return null;
            }
            try {
                return Categorie.depuisChoix(saisie);
            } catch (IllegalArgumentException e) {
                System.out.println("Categorie invalide, recommencez.");
                Journal.warn(e.getMessage());
            }
        }
    }

    private void jouer() {
        System.out.print("Votre pseudo : ");
        String pseudo = lireLigne();
        if (pseudo == null) {
            return;
        }
        pseudo = GestionScores.nettoyerPseudo(pseudo);
        Categorie categorie = choisirCategorie();
        List<Question> tirage = banque.tirer(categorie, QUESTIONS_PAR_PARTIE, new Random());
        Partie partie = new Partie(tirage);
        Journal.info("Nouvelle partie : " + pseudo + " / " + (categorie == null ? "general" : categorie.getLibelle()));

        while (!partie.estTerminee()) {
            Question q = partie.questionCourante();
            System.out.println();
            System.out.println("Question " + partie.getNumeroQuestion() + "/" + partie.getNombreQuestions());
            System.out.print(q.afficher());
            String reponse = demanderReponse();
            if (reponse == null) {
                return;
            }
            if (partie.repondre(reponse)) {
                System.out.println("Bonne reponse !");
            } else {
                System.out.println("Mauvaise reponse.");
            }
        }

        System.out.println();
        System.out.println("===== RESULTAT =====");
        System.out.println("Note : " + partie.getScore() + "/" + partie.getNombreQuestions());
        System.out.printf("Pourcentage : %.0f%%%n", partie.getPourcentage());
        System.out.println(partie.getMessageFin());
        System.out.println("Temps : " + Partie.formaterDuree(partie.getDureeSecondes()));
        Journal.info("Fin de partie : " + pseudo + " en " + partie.getDureeSecondes() + " s");

        try {
            scores.enregistrer(pseudo, partie.getScore(), partie.getNombreQuestions(), LocalDateTime.now());
            Journal.info("Score enregistre : " + pseudo + " " + partie.getScore() + "/" + partie.getNombreQuestions());
        } catch (IOException e) {
            System.out.println("Le score n'a pas pu etre enregistre.");
            Journal.erreur("Impossible d'enregistrer le score dans " + scores.getFichier() + " : " + e);
        }
    }

    private String demanderReponse() {
        while (true) {
            System.out.print("Votre reponse (A/B/C/D) : ");
            String saisie = lireLigne();
            if (saisie == null) {
                return null;
            }
            if (Question.estSaisieValide(saisie)) {
                return saisie;
            }
            System.out.println("Saisie invalide : tapez seulement A, B, C ou D.");
            Journal.warn("Reponse invalide : " + saisie);
        }
    }

    private void afficherMeilleursScores() {
        System.out.println();
        System.out.println("----- MEILLEURS SCORES -----");
        try {
            List<String[]> top = scores.meilleurs(5);
            if (top.isEmpty()) {
                System.out.println("Aucun score enregistre pour le moment.");
                return;
            }
            int rang = 1;
            for (String[] s : top) {
                System.out.println(rang + ". " + s[0] + " - " + s[1] + "/" + s[2] + " (" + s[3] + ")");
                rang++;
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Impossible de lire les scores.");
            Journal.erreur("Lecture des scores impossible : " + e);
        }
    }
}
