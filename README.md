# nrtechsolutions.com.au
Home Page

# create docker file
```
touch Dockerfile
vi Dockerfile 
FROM openjdk:21-jdk-slim
    ARG JAR_FILE=target/*.jar
    COPY ${JAR_FILE} app.jar
    ENTRYPOINT ["java","-jar","/app.jar"]
   
# build image    
docker build --platform linux/amd64 -t rntech-first-app .

docker images
docker tag rntech-first-app nrtechdev/website:latest