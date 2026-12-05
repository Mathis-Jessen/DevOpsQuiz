# DevOpsQuiz

Jeu de quiz en console (Java) sur Linux, Git/GitHub, Jenkins, Docker et les principes DevOps,
avec une chaine CI/CD complete : GitHub -> Jenkins (javac + JUnit) -> Docker.

Projet L3 MIAGE APP - Universite Paris Nanterre - Module DevOps.

## Structure

```
src/main/java/fr/nanterre/quiz/   code de l'application
src/test/java/fr/nanterre/quiz/   tests JUnit 5
test.sh                           compilation + tests sans Maven
Jenkinsfile                       pipeline CI/CD
Dockerfile / .dockerignore        image Docker
CHANGELOG.md                      historique des versions
```

## Prerequis (Ubuntu / WSL Ubuntu)

```bash
sudo apt update
sudo apt install -y openjdk-21-jdk git junit5
```

Le JAR JUnit utilise est `/usr/share/java/junit-platform-console-standalone.jar`
(un autre chemin peut etre donne avec la variable `JUNIT_JAR`).

## Compiler et lancer (sans Maven)

```bash
mkdir -p build/classes
javac --release 17 -encoding UTF-8 -d build/classes $(find src/main/java -name "*.java")
java -cp build/classes fr.nanterre.quiz.DevOpsQuiz
```

Verification non interactive (utilisee par le pipeline) :

```bash
java -cp build/classes fr.nanterre.quiz.DevOpsQuiz --check
```

## Lancer les tests

```bash
./test.sh
```

Le script compile le programme et les tests avec `javac` puis execute JUnit Platform Console Standalone.
Les rapports sont ecrits dans `build/test-reports/`.

## Docker

```bash
docker build -t devopsquiz:local .
docker volume create devopsquiz-data
docker run -it --rm -v devopsquiz-data:/app/data devopsquiz:local          # jouer
docker run --rm devopsquiz:local --check                                    # verification
```

Les scores sont stockes dans `/app/data/scores.csv`, sur le volume `devopsquiz-data` : ils sont conserves
quand le conteneur est supprime puis recree.

## Pipeline Jenkins

Job de type « Pipeline script from SCM » sur ce depot, branche `*/main`, script `Jenkinsfile`.
Declenchement automatique par **Poll SCM** (verification du depot toutes les 2 minutes) : une instance Jenkins
locale (WSL) n'est pas joignable par un webhook GitHub.

Etapes : Informations Git -> Compilation Java -> Tests JUnit -> Construction image Docker
-> Verification conteneur (`--check`) -> Deploiement (conteneur `devopsquiz` + volume).
Si un test echoue, les etapes Docker ne s'executent pas : aucune version defaillante n'est deployee.

## Journaux

L'application ecrit ses evenements (`INFO`, `WARN`, `ERROR`) sur la sortie d'erreur ; ils sont visibles avec :

```bash
docker logs devopsquiz
```
