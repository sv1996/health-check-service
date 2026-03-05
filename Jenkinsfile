pipeline {
    agent any

    environment {
        BUILD_VERSION = "1.0.${BUILD_NUMBER}"
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Run Tests') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }

    }

    post {
        success {
            archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
        }
    }
}

/*
Security scanning:
A stage can be added after build to upload the generated JAR to a
security scanning tool such as Veracode for static analysis.

Deployment:
For deployment, another stage can be added that uploads the JAR
to an AWS EC2 instance or builds a Docker image and pushes it
to a registry such as Amazon ECR before deploying via Kubernetes
or a server script.
*/