pipeline {
    agent any

    environment {
        // Identifiant Jenkins de type "Username with password" (Docker Hub)
        DOCKERHUB      = credentials('dockerhub-creds')
        DOCKERHUB_USER = "${DOCKERHUB_USR}"
        TAG            = "${BUILD_NUMBER}"
        BACKEND_IMAGE  = "${DOCKERHUB_USR}/gestion-projets-backend"
        FRONTEND_IMAGE = "${DOCKERHUB_USR}/gestion-projets-frontend"
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t $BACKEND_IMAGE:$TAG  -t $BACKEND_IMAGE:latest  ./backend'
                sh 'docker build -t $FRONTEND_IMAGE:$TAG -t $FRONTEND_IMAGE:latest ./frontend'
            }
        }

        stage('Docker Push') {
            steps {
                sh 'echo $DOCKERHUB_PSW | docker login -u $DOCKERHUB_USR --password-stdin'
                sh 'docker push $BACKEND_IMAGE:$TAG  && docker push $BACKEND_IMAGE:latest'
                sh 'docker push $FRONTEND_IMAGE:$TAG && docker push $FRONTEND_IMAGE:latest'
            }
        }

        stage('Deploy (Docker Compose)') {
            steps {
                sh 'docker compose -p gestion-projets down || true'
                sh 'docker compose -p gestion-projets up -d'
                sh 'docker compose -p gestion-projets ps'
            }
        }
    }

    post {
        always {
            sh 'docker logout || true'
        }
    }
}
