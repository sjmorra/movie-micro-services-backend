pipeline {
  agent any
  tools { maven 'Maven' }  // Jenkins tool name

  parameters {
    choice(name: 'SERVICE', choices: 'all\neureka-server\napi-gateway\nbooking-service\npricing-service\nweb', description: 'What to build/deploy')
  }

  environment {
    // use Docker Hub or ECR if you prefer images. If building locally on EC2, tags can be local only.
    REGISTRY   = 'your-dockerhub'   // or leave blank for local tags
    COMPOSE_DIR = "${WORKSPACE}"     // directory containing docker-compose.yml
  }

  stages {
    stage('Checkout') {
      steps {
        checkout scm
        sh 'echo "Checked out to ${WORKSPACE}"'
      }
    }

    stage('Build & Package') {
      steps {
        script {
          if (params.SERVICE in ['all','eureka-server','api-gateway','booking-service','pricing-service']) {
            // Build all Spring Boot JARs we need
            sh '''
              set -e
              for svc in eureka-server api-gateway booking-service pricing-service; do
                if [ "${SERVICE}" = "all" ] || [ "${SERVICE}" = "$svc" ]; then
                  echo "Building $svc ..."
                  (cd $svc && ./mvnw -B -DskipTests package || mvn -B -DskipTests package)
                fi
              done
            '''
          }
          if (params.SERVICE in ['all','web']) {
            // Angular: build happens inside Dockerfile stage, so nothing mandatory here
            sh 'echo "Web will be built in Docker image stage"'
          }
        }
      }
    }

    stage('Build Docker Images') {
      steps {
        script {
          // build images using each folder's Dockerfile (monorepo style)
          def svcs = ['eureka-server','api-gateway','booking-service','pricing-service','web']
          for (s in svcs) {
            if (params.SERVICE == 'all' || params.SERVICE == s) {
              sh """
                echo "Docker build ${s} ..."
                docker build -t ${REGISTRY}/${s}:latest ${s}
              """
            }
          }
        }
      }
    }

    stage('Deploy (docker compose)') {
      steps {
        dir("${COMPOSE_DIR}") {
          script {
            if (params.SERVICE == 'all') {
              sh 'docker compose up -d' // full stack
            } else {
              // redeploy only the changed service
              sh "docker compose up -d --no-deps ${params.SERVICE}"
            }
          }
        }
      }
    }

    stage('Smoke checks') {
      when { expression { return params.SERVICE == 'all' || params.SERVICE == 'api-gateway' || params.SERVICE == 'web' } }
      steps {
        script {
          // Adjust ports/paths as you’ve configured them
          sh '''
            echo "Eureka: http://localhost:8761"
            echo "Gateway health (if actuator exposed):"
            (curl -sf http://localhost:8080/actuator/health || true)
            echo "Web root (HTTP 200 expected):"
            (curl -sI http://localhost/ | head -n1 || true)
          '''
        }
      }
    }
  }

  post {
    success { echo "✅ Deploy OK (${params.SERVICE})" }
    failure { echo "❌ Pipeline failed — check logs above" }
    always  { sh 'docker ps --format "table {{.Names}}\t{{.Status}}\t{{.Ports}}"' }
  }
}
