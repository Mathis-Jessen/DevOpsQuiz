# DevOpsQuiz

Jeu de quiz en console (Java) sur Linux, Git/GitHub, Jenkins, Docker et les principes DevOps,
avec une chaine CI/CD complete : GitHub -> Jenkins (javac + JUnit) -> Docker.

Projet L3 MIAGE APP - Universite Paris Nanterre - Module DevOps.
Auteurs : Mathis Jessen et Taha.

## Structure

```
src/main/java/fr/nanterre/quiz/   code de l'application
src/test/java/fr/nanterre/quiz/   tests JUnit 5
test.sh                           compilation + tests sans Maven
Jenkinsfile                       pipeline CI/CD
Dockerfile / .dockerignore        image Docker
CHANGELOG.md                      historique des versions
```

## Prerequis

Environnement : WSL Debian 12 (ou Ubuntu). Les commandes ci-dessous ont ete testees sous Debian 12.

### Java, Git, JUnit

```bash
sudo apt update
sudo apt install -y openjdk-17-jdk git curl unzip
sudo curl -L -o /usr/share/java/junit-platform-console-standalone.jar \
  https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar
```

Le chemin du JAR JUnit peut etre change avec la variable `JUNIT_JAR`.

### Docker

Installer Docker Engine depuis le depot officiel (docs.docker.com/engine/install/debian), puis :

```bash
sudo systemctl enable --now docker
sudo usermod -aG docker $USER
```

Se deconnecter / reconnecter, puis verifier avec `docker run --rm hello-world`.

### Jenkins

Jenkins LTS demande Java 21 ou 25 (Java 17 ne suffit pas). Sous Debian 12, installer Temurin 21
(depot Adoptium), puis Jenkins depuis son depot officiel (cle de signature 2026) :

```bash
sudo apt install -y apt-transport-https gnupg
sudo mkdir -p /etc/apt/keyrings
sudo curl -fsSL -o /etc/apt/keyrings/adoptium.asc https://packages.adoptium.net/artifactory/api/gpg/key/public
echo "deb [signed-by=/etc/apt/keyrings/adoptium.asc] https://packages.adoptium.net/artifactory/deb bookworm main" | sudo tee /etc/apt/sources.list.d/adoptium.list
sudo apt update
sudo apt install -y temurin-21-jdk

sudo curl -fsSL -o /etc/apt/keyrings/jenkins-keyring.asc https://pkg.jenkins.io/debian-stable/jenkins.io-2026.key
echo "deb [signed-by=/etc/apt/keyrings/jenkins-keyring.asc] https://pkg.jenkins.io/debian-stable binary/" | sudo tee /etc/apt/sources.list.d/jenkins.list
sudo apt update
sudo apt install -y fontconfig jenkins
sudo usermod -aG docker jenkins
sudo systemctl enable --now jenkins
```

Interface : http://localhost:8080 (mot de passe initial dans `/var/lib/jenkins/secrets/initialAdminPassword`).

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

Job de type « Pipeline script from SCM » sur https://github.com/Mathis-Jessen/DevOpsQuiz.git,
branche `*/main`, script `Jenkinsfile`.
Declenchement automatique par **Poll SCM** (verification du depot toutes les 2 minutes) : une instance Jenkins
locale (WSL) n'est pas joignable par un webhook GitHub.

Etapes : Informations Git -> Compilation Java -> Tests JUnit -> Construction image Docker
-> Verification conteneur (`--check`) -> Deploiement (conteneur `devopsquiz` + volume).
Si un test echoue, les etapes Docker ne s'executent pas : aucune version defaillante n'est deployee.
L'image est nommee d'apres `git describe --tags` (ex. `devopsquiz:v1.1.1`).

## Gestion des versions

- `main` : versions stables, taguees (`v1.0.0`, `v1.1.0`, `v1.1.1`).
- `develop` : integration ; `feature/*` : une branche par fonctionnalite, fusionnee par Pull Request.
- Publier une version : PR `develop` vers `main`, puis `git tag -a vX.Y.Z -m "..."` et `git push origin vX.Y.Z`.
- Les changements sont decrits dans `CHANGELOG.md`.

## Exploitation

```bash
docker ps                       # conteneurs en cours
docker stop devopsquiz          # arret
docker start devopsquiz         # redemarrage
docker rm -f devopsquiz         # suppression (les scores restent dans le volume)
```

## Journaux

L'application ecrit ses evenements (`INFO`, `WARN`, `ERROR`) sur la sortie d'erreur ; ils sont visibles avec :

```bash
docker logs devopsquiz
```
