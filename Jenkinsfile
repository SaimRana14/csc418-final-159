pipeline {
    agent any

    triggers {
        pollSCM('H/2 * * * *')
    }

    environment {
        APP_PORT = '8159'
        IMAGE_NAME = 'shopcalc-159'
        REG_NO = 'FA23-BSE-159'
    }

    stages {
        stage('Build') {
            steps {
                sh 'mvn -B -DskipTests compile'
            }
        }
        stage('Test') {
            steps {
                sh 'mvn -B test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        stage('Package') {
            steps {
                sh 'mvn -B -DskipTests package'
                archiveArtifacts artifacts: 'target/shopcalc.jar', fingerprint: true
            }
        }
        stage('Docker Image') {
            steps {
                sh 'docker build -t ${IMAGE_NAME}:${BUILD_NUMBER} .'
            }
        }
        stage('Approval') {
            steps {
                timeout(time: 10, unit: 'MINUTES') {
                    input message: 'Deploy ShopCalc build ${BUILD_NUMBER}?', ok: 'Deploy'
                }
            }
        }
        stage('Deploy') {
            steps {
                sh """
                    docker rm -f ${IMAGE_NAME} || true
                    docker run -d --name ${IMAGE_NAME} --restart always                       -e REG_NO=${REG_NO} -p ${APP_PORT}:8080                       ${IMAGE_NAME}:${BUILD_NUMBER}
                """
            }
        }
        stage('Smoke Test') {
            steps {
                sh """
                    for i in $(seq 1 20); do
                      if curl -fs "http://localhost:${APP_PORT}/health" >/dev/null; then break; fi
                      sleep 2
                    done
                    test "$(curl -fs "http://localhost:${APP_PORT}/score?x=5")" = "43"
                    test "$(curl -fs "http://localhost:${APP_PORT}/score?x=7")" = "59"
                """
            }
        }
    }

    post {
        success {
            echo 'ShopCalc deployment completed successfully.'
        }
        failure {
            echo 'ShopCalc pipeline failed. Check the stage logs.'
        }
        always {
            sh 'docker image prune -f || true'
        }
    }
}
