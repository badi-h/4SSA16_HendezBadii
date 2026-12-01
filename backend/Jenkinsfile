pipeline {
    agent any

    tools {
        maven 'Maven3'
        jdk 'JDK17'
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
    }
    environment {
            DOCKER_HUB_USER = 'badi33'
            IMAGE_NAME = "${DOCKER_HUB_USER}/backend-app:latest"
            NETWORK_NAME = 'app-network'
        }

    stage('Docker Build') {
        steps {
            sh "docker build -t ${IMAGE_NAME} ."
        }
    }


   stage('Docker Push') {
            steps {
                // ⚠️ Make sure 'dockerhub-cred' is the exact ID of your credentials in Jenkins
                withCredentials([usernamePassword(credentialsId: 'Docker', usernameVariable: 'USERNAME', passwordVariable: 'PASSWORD')]) {
                    sh 'echo $PASSWORD | docker login -u $USERNAME --password-stdin'
                    sh "docker push ${IMAGE_NAME}"
                }
            }



                        }
     stage('Deploy MySQL') {
            steps {
                // Create network if it doesn't exist (ignores error if it already does)
                sh "docker network create ${NETWORK_NAME} || true"

                // Stop and remove old MySQL container if it exists
                sh "docker rm -f mysql || true"

                // Run new MySQL container
                sh "docker run -d --name mysql --network ${NETWORK_NAME} -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=mydb mysql:8.0"
            }
        }

   stage('Deploy Backend') {
               steps {
                   // Stop and remove old backend container
                   sh "docker rm -f backend-app || true"

                   // Run the new backend container, linking it to MySQL
                   sh "docker run -d --name backend-app --network ${NETWORK_NAME} -p 8080:8080 -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/mydb -e SPRING_DATASOURCE_USERNAME=root -e SPRING_DATASOURCE_PASSWORD=root ${IMAGE_NAME}"
               }
           }

           stage('Verification') {
               steps {
                   echo "===== Docker PS ====="
                   sh 'docker ps'

                   echo "===== Backend Logs ====="
                   // Wait a few seconds to let Spring Boot start
                   sh 'sleep 10'
                   sh 'docker logs backend-app'
               }
           }
       }



}