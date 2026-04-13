pipeline {
    agent any

    environment {
        MQTT_BROKER = "tcp://localhost:1883"
    }

    stages {

        stage('Start MQTT Broker') {
            steps {
                bat '''
                echo Starting Mosquitto...

                REM Kill existing broker if running
                taskkill /IM mosquitto.exe /F >nul 2>&1 || exit 0

                REM Start broker in background
                start /B mosquitto.exe -p 1883

                timeout /t 3
                '''
            }
        }

        stage('Checkout Handler') {
            steps {
                dir('handler') {
                    git 'https://github.com/Incarnate-Infinity/Stripe-Unit-Handler.git'
                }
            }
        }

        stage('Build Handler') {
            steps {
                dir('handler') {
                    bat 'mvn clean package'
                }
            }
        }

        stage('Start Handler') {
            steps {
                dir('handler') {
                    bat '''
                    echo Starting Handler...
                    start /B java -jar target\\handler.jar
                    timeout /t 5
                    '''
                }
            }
        }

        stage('Checkout Generator') {
            steps {
                dir('generator') {
                    git 'https://github.com/Incarnate-Infinity/Stripe-Unit-Generator.git'
                }
            }
        }

        stage('Build Generator') {
            steps {
                dir('generator') {
                    bat 'mvn clean package'
                }
            }
        }

        stage('Run Generator') {
            steps {
                dir('generator') {
                    bat 'java -jar target\\generator.jar'
                }
            }
        }
    }

    post {
        always {
            bat '''
            echo Cleaning up...
            taskkill /IM java.exe /F >nul 2>&1 || exit 0
            taskkill /IM mosquitto.exe /F >nul 2>&1 || exit 0
            '''
        }
    }
}