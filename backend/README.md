# Spring Boot DevOps Project

## Pipeline Steps
1. **Git Checkout**: Pulls the latest code from GitHub.
2. **Maven Build**: Compiles the code and packages the JAR (skipping tests).
3. **Docker Build**: Builds the Docker image `backend-app:latest` from the `Dockerfile`.
4. **Docker Push**: Pushes the image to Docker Hub using Jenkins Credentials.
5. **Deploy MySQL**: Starts a MySQL container named `mysql` on a custom network.
6. **Deploy Backend**: Stops/removes the old `backend-app` container, pulls the new image, and starts it.
7. **Verification**: Runs `docker ps` and checks the backend logs.

## Docker Commands Used
- **Build Image**: `docker build -t Basi33/backend-app:latest .`
- **Run MySQL**: `docker run -d --name mysql --network app-network -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=mydb mysql:8.0`
- **Run Backend**: `docker run -d --name backend-app --network app-network -p 8080:8080 -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/mydb badi33/backend-app:latest`