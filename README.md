# spring-boot-devops

Backend Spring Boot de gestion de projets, conteneurisé avec Docker et déployé par un pipeline Jenkins (CD).

## Pipeline
Git → Jenkins → Build & Test Maven → Docker Build → Docker Push → Déploiement MySQL → Déploiement backend-app → Vérification (docker ps + logs)

## Conteneurs
- `mysql` : base de données MySQL 8 (volume persistant `mysql-data`)
- `backend-app` : application Spring Boot, exposée sur http://localhost:8081

## Prérequis
Jenkins avec les outils JAVA_HOME / M2_HOME, Docker, et le credential `dockerhub-credentials`.
