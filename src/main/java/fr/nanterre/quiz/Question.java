package fr.nanterre.quiz;

public class Question {

    public static final String LETTRES = "ABCD";

    private final Categorie categorie;
    private final String enonce;
    private final String[] choix;
    private final char bonneReponse;

    public Question(Categorie categorie, String enonce, String[] choix, char bonneReponse) {
        if (choix == null || choix.length != 4) {
            throw new IllegalArgumentException("Une question doit avoir exactement 4 choix");
        }
        char reponse = Character.toUpperCase(bonneReponse);
        if (LETTRES.indexOf(reponse) < 0) {
            throw new IllegalArgumentException("La bonne reponse doit etre A, B, C ou D");
        }
        this.categorie = categorie;
        this.enonce = enonce;
        this.choix = choix.clone();
        this.bonneReponse = reponse;
    }

    public static boolean estSaisieValide(String saisie) {
        if (saisie == null) {
            return false;
        }
        String s = saisie.trim().toUpperCase();
        return s.length() == 1 && LETTRES.contains(s);
    }

    public boolean estCorrecte(String saisie) {
        if (!estSaisieValide(saisie)) {
            throw new IllegalArgumentException("Saisie invalide : " + saisie);
        }
        return saisie.trim().toUpperCase().charAt(0) == bonneReponse;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public String getEnonce() {
        return enonce;
    }

    public String[] getChoix() {
        return choix.clone();
    }

    public char getBonneReponse() {
        return bonneReponse;
    }

    public String getTexteBonneReponse() {
        return choix[LETTRES.indexOf(bonneReponse)];
    }

    public String afficher() {
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(categorie.getLibelle()).append("] ").append(enonce).append("\n");
        for (int i = 0; i < 4; i++) {
            sb.append("  ").append(LETTRES.charAt(i)).append(") ").append(choix[i]).append("\n");
        }
        return sb.toString();
    }
}
