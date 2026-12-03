pipeline {
    agent any

    stages {
        stage('Docker') {
            steps {
                sh 'docker --version'
                sh 'docker build -t spring-petclinic:local .'
            }
        }
    }
}
