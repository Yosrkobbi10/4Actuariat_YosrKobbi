pipeline {
    agent any
    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }
    environment {
        // A MODIFIER : compte DockerHub, nom et classe, en minuscules
        DOCKER_USER    = 'kobbi10'
        APP_NAME       = 'yosrkobbi-4actuariat-gestionprojets'
        BACKEND_IMAGE  = "${DOCKER_USER}/${APP_NAME}:${BUILD_NUMBER}"
        FRONTEND_IMAGE = "${DOCKER_USER}/${APP_NAME}-frontend:${BUILD_NUMBER}"
    }
    stages {
        stage('GIT') {
            steps { checkout scm }
        }
        stage('Build') {
            steps { dir('backend') { sh 'mvn -B clean compile' } }
        }
        stage('Tests') {
            steps { dir('backend') { sh 'mvn -B verify' } }
        }
        stage('SonarQube') {
            steps {
                dir('backend') {
                    withSonarQubeEnv('SonarQube') {
                        sh 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=gestion-projets -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml'
                    }
                }
            }
        }
        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }
        stage('Package') {
            steps { dir('backend') { sh 'mvn -B package -DskipTests' } }
        }
        stage('Docker Build') {
            steps { sh 'docker compose build' }
        }
        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub', usernameVariable: 'U', passwordVariable: 'P')]) {
                    sh 'echo "$P" | docker login -u "$U" --password-stdin'
                    sh 'docker compose push backend frontend'
                }
            }
        }
        stage('Deploy') {
            steps {
                sh "sed -E 's#(image: kobbi10/[^:]+):.*#\\1:${BUILD_NUMBER}#' k8s/app.yaml | kubectl apply -f -"
                sh 'kubectl rollout status deployment/mysql --timeout=300s'
                sh 'kubectl rollout status deployment/backend --timeout=300s'
                sh 'kubectl rollout status deployment/frontend --timeout=300s'
            }
        }
    }
    post {
        always {
            emailext(
                to: 'yosrkobbi@gmail.com',
                subject: "${env.JOB_NAME} #${env.BUILD_NUMBER} : ${currentBuild.currentResult}",
                body: "Resultat : ${currentBuild.currentResult}\nDetails : ${env.BUILD_URL}"
            )
        }
    }
}
