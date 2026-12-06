package fr.nanterre.quiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class BanqueQuestions {

    private final List<Question> questions = new ArrayList<>();

    public BanqueQuestions() {
        chargerLinux();
        chargerGit();
        chargerJenkins();
        chargerDocker();
        chargerDevOps();
    }

    private void ajouter(Categorie c, String enonce, char reponse, String a, String b, String cc, String d) {
        questions.add(new Question(c, enonce, new String[]{a, b, cc, d}, reponse));
    }

    private void chargerLinux() {
        Categorie c = Categorie.LINUX;
        ajouter(c, "Quelle commande affiche le repertoire courant ?", 'B', "ls", "pwd", "cd", "whoami");
        ajouter(c, "Quelle commande rend un script executable ?", 'C', "chown +x script.sh", "run script.sh", "chmod +x script.sh", "exec script.sh");
        ajouter(c, "Que fait la commande 'cat fichier.txt' ?", 'A', "Affiche le contenu du fichier", "Supprime le fichier", "Copie le fichier", "Renomme le fichier");
        ajouter(c, "Quelle commande permet d'executer une commande en administrateur ?", 'D', "admin", "root", "su-exec", "sudo");
        ajouter(c, "Quelle commande affiche les processus en cours ?", 'B', "top -kill", "ps", "jobs -all", "proc");
        ajouter(c, "Quelle commande cree un repertoire ?", 'A', "mkdir", "touch", "rmdir", "mv");
        ajouter(c, "Quelle commande supprime un fichier ?", 'C', "del", "erase", "rm", "cut");
        ajouter(c, "Quel gestionnaire de paquets est utilise sous Ubuntu ?", 'B', "yum", "apt", "brew", "pacman");
        ajouter(c, "Que fait 'grep motif fichier' ?", 'D', "Renomme le fichier", "Compte les fichiers", "Compresse le fichier", "Affiche les lignes contenant le motif");
        ajouter(c, "Quelle commande change le repertoire courant ?", 'A', "cd", "pwd", "ls -l", "cp");
    }

    private void chargerGit() {
        Categorie c = Categorie.GIT;
        ajouter(c, "Quelle commande cree une nouvelle branche et bascule dessus ?", 'A', "git checkout -b nom", "git branch -d nom", "git merge nom", "git push nom");
        ajouter(c, "A quoi sert le fichier .gitignore ?", 'C', "Supprimer l'historique", "Bloquer les push", "Lister les fichiers que Git ne doit pas suivre", "Ignorer les conflits");
        ajouter(c, "Quelle commande envoie les commits locaux vers GitHub ?", 'D', "git pull", "git fetch", "git commit", "git push");
        ajouter(c, "Que fait 'git tag v1.0.0' ?", 'B', "Cree une branche v1.0.0", "Pose une etiquette de version sur un commit", "Supprime la version v1.0.0", "Publie l'image Docker");
        ajouter(c, "Quelle commande affiche l'historique des commits ?", 'C', "git status", "git diff", "git log", "git show-branch -r");
        ajouter(c, "Quelle commande ajoute des fichiers a la zone de preparation ?", 'B', "git commit", "git add", "git init", "git clone");
        ajouter(c, "Quelle commande fusionne une branche dans la branche courante ?", 'A', "git merge", "git rebase -d", "git tag", "git stash");
        ajouter(c, "Quelle commande recupere une copie complete d'un depot distant ?", 'D', "git init", "git remote", "git add", "git clone");
        ajouter(c, "Que montre 'git status' ?", 'C', "La liste des tags", "Les utilisateurs GitHub", "L'etat des fichiers modifies et suivis", "Les images Docker");
        ajouter(c, "Quelle branche contient en general la version stable ?", 'B', "feature", "main", "test", "tmp");
    }

    private void chargerJenkins() {
        Categorie c = Categorie.JENKINS;
        ajouter(c, "Comment s'appelle le fichier qui decrit un pipeline Jenkins dans le depot ?", 'A', "Jenkinsfile", "pipeline.yml", "Dockerfile", "build.xml");
        ajouter(c, "Que signifie CI dans CI/CD ?", 'B', "Code Inspection", "Integration Continue", "Conteneur Isole", "Commit Initial");
        ajouter(c, "Que se passe-t-il si un stage du pipeline echoue ?", 'D', "Jenkins ignore l'erreur", "Le stage suivant se lance quand meme", "Le code est supprime", "Le pipeline s'arrete et les stages suivants ne sont pas executes");
        ajouter(c, "Quel declencheur permet a Jenkins de verifier regulierement le depot ?", 'C', "Build periodically uniquement", "Manual trigger", "Poll SCM", "Docker trigger");
        ajouter(c, "Sur quel port Jenkins est-il accessible par defaut ?", 'A', "8080", "22", "3306", "443");
        ajouter(c, "Dans un Jenkinsfile declaratif, quel bloc regroupe les etapes ?", 'C', "jobs", "tasks", "stages", "runs");
        ajouter(c, "Quel bloc s'execute apres le pipeline selon le resultat ?", 'A', "post", "after", "finally", "end");
        ajouter(c, "Ou consulter le detail de l'execution d'un build ?", 'D', "Dans GitHub Projects", "Dans le Dockerfile", "Dans le .gitignore", "Dans la Console Output");
        ajouter(c, "Quel type de job lit le Jenkinsfile depuis le depot ?", 'B', "Freestyle sans SCM", "Pipeline script from SCM", "Job multiconfiguration", "Dossier");
        ajouter(c, "De quoi Jenkins a-t-il besoin pour fonctionner ?", 'C', "Python", "Node.js", "Java", "PHP");
    }

    private void chargerDocker() {
        Categorie c = Categorie.DOCKER;
        ajouter(c, "Quelle est la difference entre une image et un conteneur ?", 'B', "Aucune difference", "L'image est un modele, le conteneur est une instance en execution", "Le conteneur sert a construire l'image", "L'image tourne, le conteneur est fige");
        ajouter(c, "Quelle commande construit une image a partir d'un Dockerfile ?", 'A', "docker build", "docker run", "docker ps", "docker logs");
        ajouter(c, "A quoi sert un volume Docker ?", 'C', "Accelerer le reseau", "Augmenter la memoire", "Conserver des donnees en dehors du conteneur", "Compresser l'image");
        ajouter(c, "Quelle commande affiche les sorties d'un conteneur ?", 'D', "docker image ls", "docker inspect -f", "docker volume ls", "docker logs");
        ajouter(c, "Que fait 'docker ps -a' ?", 'B', "Supprime tous les conteneurs", "Liste tous les conteneurs, meme arretes", "Liste les images", "Arrete tous les conteneurs");
        ajouter(c, "Quel fichier decrit la construction d'une image ?", 'B', "Jenkinsfile", "Dockerfile", "docker.txt", "CHANGELOG.md");
        ajouter(c, "Quelle option de docker run monte un volume ?", 'A', "-v", "-p", "-d", "-e");
        ajouter(c, "Quelle commande supprime un conteneur ?", 'C', "docker rmi", "docker stop -a", "docker rm", "docker prune-image");
        ajouter(c, "Quelle option garde l'entree ouverte pour un programme console ?", 'D', "--rm", "--name", "-d seul", "-it");
        ajouter(c, "Quelle instruction definit le programme lance par le conteneur ?", 'B', "COPY", "ENTRYPOINT", "WORKDIR", "FROM");
    }

    private void chargerDevOps() {
        Categorie c = Categorie.DEVOPS;
        ajouter(c, "Quel est l'objectif principal du DevOps ?", 'A', "Rapprocher developpement et exploitation pour livrer plus vite et mieux", "Supprimer les tests", "Remplacer les developpeurs", "Travailler sans versionnement");
        ajouter(c, "Dans quel ordre se suivent ces etapes du cycle DevOps ?", 'C', "Deploy, Code, Plan", "Test, Plan, Build", "Plan, Code, Build, Test", "Monitor, Code, Release");
        ajouter(c, "Pourquoi automatiser les tests dans un pipeline ?", 'B', "Pour eviter d'ecrire du code", "Pour bloquer automatiquement une version defaillante", "Pour rendre le build plus lent", "Pour remplacer Git");
        ajouter(c, "Que signifie CD dans CI/CD ?", 'D', "Code Direct", "Commit Distant", "Controle Docker", "Deploiement / Livraison Continue");
        ajouter(c, "A quoi sert l'etape Monitor ?", 'A', "Surveiller l'application et detecter les erreurs", "Ecrire le code", "Creer les branches", "Choisir le langage");
        ajouter(c, "Que permet un tag de version comme v1.1.0 ?", 'C', "Supprimer l'ancienne version", "Lancer Docker", "Identifier precisement une version livree", "Creer un conteneur");
        ajouter(c, "Que doit-il se passer si un test echoue dans le pipeline ?", 'A', "Le deploiement est bloque", "Le deploiement continue", "Le test est supprime", "Le tag est cree");
        ajouter(c, "A quoi sert un tableau To Do / In Progress / Done ?", 'B', "Compiler le code", "Planifier et suivre les taches", "Deployer l'image", "Lire les logs");
        ajouter(c, "Que contient un CHANGELOG ?", 'D', "Les mots de passe", "Les images Docker", "La liste des branches", "Les changements entre versions");
        ajouter(c, "Quel est l'interet de l'automatisation en DevOps ?", 'C', "Rendre le travail plus long", "Eviter le versionnement", "Reduire les erreurs humaines et livrer plus souvent", "Supprimer les tests");
    }

    public List<Question> getToutes() {
        return new ArrayList<>(questions);
    }

    public List<Question> parCategorie(Categorie categorie) {
        List<Question> resultat = new ArrayList<>();
        for (Question q : questions) {
            if (q.getCategorie() == categorie) {
                resultat.add(q);
            }
        }
        return resultat;
    }

    public List<Question> tirer(Categorie categorie, int nombre, Random random) {
        List<Question> source = categorie == null ? getToutes() : parCategorie(categorie);
        Collections.shuffle(source, random);
        return new ArrayList<>(source.subList(0, Math.min(nombre, source.size())));
    }

    public int taille() {
        return questions.size();
    }
}
