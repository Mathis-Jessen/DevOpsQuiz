package fr.nanterre.quiz;

public enum Categorie {
    LINUX("Linux"),
    GIT("Git / GitHub"),
    JENKINS("Jenkins"),
    DOCKER("Docker"),
    DEVOPS("Principes DevOps");

    private final String libelle;

    Categorie(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }

    public static Categorie depuisChoix(String choix) {
        if (choix == null) {
            throw new IllegalArgumentException("Choix de categorie vide");
        }
        try {
            int numero = Integer.parseInt(choix.trim());
            if (numero >= 1 && numero <= values().length) {
                return values()[numero - 1];
            }
        } catch (NumberFormatException e) {
            // traite plus bas
        }
        throw new IllegalArgumentException("Categorie invalide : " + choix);
    }
}
