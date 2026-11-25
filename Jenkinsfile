pipeline {
    agent any
    tools {
        maven 'Maven'   // Must match the name in Jenkins Global Tool Configuration
        jdk 'JDK17'     // Adjust according to your project's JDK version
    }
    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/badi-h/4SSA16_HendezBadii'
            }
        }
        stage('Maven Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
            post {
                success {
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }
    }
}