pipeline {
    agent any

    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }

    environment {
        REGISTRY_USER = 'TON_USER_DOCKERHUB'
        DB_NAME       = 'devops_db'
        DB_PASSWORD   = 'secret'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Test Maven') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t backend-app:latest .'
                sh 'docker tag backend-app:latest $REGISTRY_USER/backend-app:latest'
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKER_USER',
                        passwordVariable: 'DOCKER_PASS')]) {
                    sh 'echo $DOCKER_PASS | docker login -u $DOCKER_USER --password-stdin'
                    sh 'docker push $REGISTRY_USER/backend-app:latest'
                }
            }
        }

        stage('Déploiement MySQL') {
            steps {
                sh '''
                    docker network create devops-net || true
                    docker rm -f mysql || true
                    docker run -d --name mysql --network devops-net \
                      -e MYSQL_ROOT_PASSWORD=$DB_PASSWORD \
                      -e MYSQL_DATABASE=$DB_NAME \
                      -v mysql-data:/var/lib/mysql mysql:8
                    sleep 30
                '''
            }
        }

        stage('Déploiement backend-app') {
            steps {
                sh '''
                    docker stop backend-app || true
                    docker rm backend-app || true
                    docker pull $REGISTRY_USER/backend-app:latest
                    docker run -d --name backend-app --network devops-net \
                      -p 8081:8080 --restart unless-stopped \
                      -e "SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/$DB_NAME?allowPublicKeyRetrieval=true&useSSL=false" \
                      -e SPRING_DATASOURCE_USERNAME=root \
                      -e SPRING_DATASOURCE_PASSWORD=$DB_PASSWORD \
                      $REGISTRY_USER/backend-app:latest
                '''
            }
        }

        stage('Vérification') {
            steps {
                sh 'sleep 25'
                sh 'docker ps'
                sh 'docker logs backend-app'
            }
        }
    }
}
