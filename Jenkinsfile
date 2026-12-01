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
                    url: 'https://github.com/badi-h/4SSA16_HendezBadii.git.'
            }
        }

        stage('Maven Clean & Install') {
            steps {
                sh 'mvn clean install'
            }
        }

        stage('Maven Package') {
            steps {
                sh 'sh 'mvn clean package -DskipTests''
            }
        }
    }
}