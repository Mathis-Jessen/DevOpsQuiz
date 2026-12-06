# Changelog

Toutes les modifications notables du projet DevOpsQuiz sont listees ici.

## [1.1.1] - 2026-12-06
### Modifie
- README mis a jour : prerequis (Debian, Java 21 pour Jenkins, Docker), versions et exploitation.

## [1.1.0] - 2026-12-06
### Ajoute
- Affichage de la duree de la partie dans l ecran de resultat et dans les logs.
- Tests JUnit sur le format de la duree.

## [1.0.0] - 2026-12-06
### Ajoute
- Menu principal : commencer un quiz, regles, meilleurs scores, quitter.
- 50 questions (10 par categorie : Linux, Git/GitHub, Jenkins, Docker, principes DevOps), 4 choix et une seule bonne reponse.
- Choix d'une categorie ou d'un quiz general de 10 questions.
- Score sur 10, pourcentage et message de fin.
- Sauvegarde du pseudo, du score et de la date dans `data/scores.csv`.
- Affichage des 5 meilleurs scores.
- Tests JUnit, script `test.sh`, Jenkinsfile et Dockerfile.
