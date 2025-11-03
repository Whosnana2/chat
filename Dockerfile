FROM eclipse-temurin:17-jdk AS build
WORKDIR /app
COPY . .
RUN ./mvnw -q -e -DskipTests package || mvn -q -e -DskipTests package

FROM jetty:11.0.17-jdk17
COPY --from=build /app/target/chat.war /var/lib/jetty/webapps/ROOT.war
EXPOSE 8080
