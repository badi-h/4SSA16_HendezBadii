pipeline {
    agent any

    tools {
        maven 'Maven3'
        jdk 'JDK17'
    }

    environment {
        DOCKER_HUB_USER = 'badi33'
        IMAGE_NAME = "${DOCKER_HUB_USER}/backend-app:latest"
        NETWORK_NAME = 'app-network'
    }

    stages {
        stage('Checkout from GitHub') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/badi-h/4SSA16_HendezBadii.git'
            }
        }

        stage('Maven Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                sh "docker build -t ${IMAGE_NAME} ."
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'Docker', usernameVariable: 'USERNAME', passwordVariable: 'PASSWORD')]) {
                    sh 'echo $PASSWORD | docker login -u $USERNAME --password-stdin'
                    sh "docker push ${IMAGE_NAME}"
                }
            }
        }

        stage('Deploy MySQL') {
            steps {
                sh "docker network create ${NETWORK_NAME} || true"
                sh "docker rm -f mysql || true"
                sh "docker run -d --name mysql --network ${NETWORK_NAME} -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=mydb mysql:8.0"
            }
        }

        stage('Deploy Backend') {
            steps {
                sh "docker rm -f backend-app || true"
                sh "docker run -d --name backend-app --network ${NETWORK_NAME} -p 8080:8080 -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/mydb -e SPRING_DATASOURCE_USERNAME=root -e SPRING_DATASOURCE_PASSWORD=root ${IMAGE_NAME}"
            }
        }

        stage('Verification') {
            steps {
                echo "===== Docker PS ====="
                sh 'docker ps'
                echo "===== Backend Logs ====="
                sh 'sleep 10'
                sh 'docker logs backend-app'
            }
        }
    }
}