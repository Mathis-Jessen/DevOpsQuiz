pipeline {
    agent any

    triggers {
        pollSCM('H/2 * * * *')
    }

    environment {
        IMAGE = 'devopsquiz'
        CONTENEUR = 'devopsquiz'
        VOLUME = 'devopsquiz-data'
    }

    stages {
        stage('Informations Git') {
            steps {
                sh 'git log -1 --oneline'
                script {
                    env.VERSION_TAG = sh(script: 'git describe --tags --always', returnStdout: true).trim()
                }
                echo "Version construite : ${env.VERSION_TAG}"
            }
        }

        stage('Compilation Java') {
            steps {
                sh 'rm -rf build/classes && mkdir -p build/classes'
                sh 'javac --release 17 -encoding UTF-8 -d build/classes $(find src/main/java -name "*.java")'
            }
        }

        stage('Tests JUnit') {
            steps {
                sh 'chmod +x test.sh'
                sh './test.sh'
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'build/test-reports/*.xml'
                }
            }
        }

        stage('Construction image Docker') {
            steps {
                sh 'docker build -t ${IMAGE}:${VERSION_TAG} -t ${IMAGE}:latest .'
            }
        }

        stage('Verification conteneur') {
            steps {
                sh 'docker run --rm ${IMAGE}:${VERSION_TAG} --check'
            }
        }

        stage('Deploiement') {
            steps {
                sh 'docker volume create ${VOLUME}'
                sh 'docker rm -f ${CONTENEUR} || true'
                sh 'docker run -dit --name ${CONTENEUR} -v ${VOLUME}:/app/data ${IMAGE}:${VERSION_TAG}'
                sh 'docker ps --filter name=${CONTENEUR}'
            }
        }
    }

    post {
        success {
            echo "PIPELINE REUSSI : version ${env.VERSION_TAG} deployee"
        }
        failure {
            echo 'PIPELINE ECHOUE : aucun deploiement effectue, consulter la Console Output'
        }
    }
}
