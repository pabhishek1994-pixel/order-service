# order-service

A small Spring Boot + Maven application for practising Jenkins CI and pushing a Docker image to Amazon ECR.

## Requirements on the Jenkins agent

- Java 21 (JDK, including `javac`)
- Maven 3.9+
- Docker CLI and access to a running Docker daemon
- AWS CLI v2
- An EC2 instance profile (recommended) or another AWS credential method with permission to push to ECR

## Run locally

```bash
mvn clean test
mvn package
java -jar target/order-service.jar
```

Test the endpoints:

```bash
curl http://localhost:8080/orders/health
curl http://localhost:8080/orders/101
```

## Before running Jenkins

1. Push this project to your GitHub repository.
2. Update the GitHub URL in `Jenkinsfile`.
3. Replace `123456789012` with your AWS account ID.
4. Create an ECR repository named `order-service` in `ap-south-1`.
5. Ensure the Jenkins agent's IAM role has ECR push permissions.
6. Ensure Docker and AWS CLI are installed and usable by the Jenkins agent.
7. Configure Jenkins credential ID `git-token` for GitHub access.

The Jenkins agent's IAM role needs, at minimum, ECR authentication and image upload permissions for this repository:
- `ecr:GetAuthorizationToken` on `*`
- `ecr:BatchCheckLayerAvailability`
- `ecr:InitiateLayerUpload`
- `ecr:UploadLayerPart`
- `ecr:CompleteLayerUpload`
- `ecr:PutImage`

## Pipeline stages

- Checkout: clones the GitHub `main` branch.
- Maven Compile: compiles Java source code.
- Unit Test: runs JUnit tests and publishes Surefire XML reports in Jenkins.
- Package JAR: creates `target/order-service.jar`.
- Docker Build: builds and tags the container image.
- Push to ECR: authenticates to ECR and pushes the image using the Jenkins build number as its tag.

The sample pipeline uses the Jenkins agent's AWS identity. Do not put AWS access keys directly in the Jenkinsfile.
# order-service
