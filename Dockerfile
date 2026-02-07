# Use a base image as jdk21
FROM eclipse-temurin:21-jre-alpine

# Maintainer of this docker fil
MAINTAINER Kashif<kk888654@gmail.com>

# set the working directory inside the container
WORKDIR /user/app

# Copy the springboot jar file into the container
COPY target/SB-REST-Docker-MySQL-0.0.1-SNAPSHOT.jar app.jar

# Expose the port
EXPOSE 8082

# Run the springboot application
ENTRYPOINT ["java", "-jar", "app.jar"]
