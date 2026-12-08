pipeline {
    agent any
    tools { jdk 'JAVA_HOME'; maven 'M2_HOME' }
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
        stage('Deploy with Docker Compose') {
            steps {
                sh 'docker compose down || true'
                sh 'docker compose up -d --build'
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
