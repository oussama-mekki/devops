pipeline {
    agent any
    tools { jdk 'JAVA_HOME'; maven 'M2_HOME' }
    environment {
        IMAGE = 'oussamamekki/backend-app:latest'
    }
    stages {
        stage('GIT') {
            steps { checkout scm }
        }
        stage('Build') {
            steps { sh 'mvn -B compile' }
        }
        stage('Tests Unitaires') {
            steps { sh 'mvn -B test' }
        }
        stage('Tests Statiques') {
            steps {
                withSonarQubeEnv('sonarqube') {
                    sh 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=spring-boot-devops -Dsonar.projectName=spring-boot-devops'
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
            steps { sh 'mvn -B package -DskipTests' }
        }
        stage('Docker Build') {
            steps { sh 'docker build -t $IMAGE .' }
        }
        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-credentials', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                    sh '''
                        echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                        docker push $IMAGE
                    '''
                }
            }
        }
        stage('Deploy with Docker Compose') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-credentials', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                    sh '''
                        echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                        docker compose down || true
                        docker compose pull
                        docker compose up -d
                    '''
                }
            }
        }
        stage('Vérification') {
            steps {
                sh '''
                    sleep 40
                    docker ps
                    docker logs springapp --tail 40
                    docker logs mysqldb --tail 20
                '''
            }
        }
    }
}
