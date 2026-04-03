# 1-р шат: Build хийх (Maven + JDK 17)
FROM eclipse-temurin:17-jdk AS build

WORKDIR /app

# бүх файлыг container руу хуулна
COPY . .

# mvnw executable болгоно
RUN chmod +x mvnw

# jar build хийнэ
RUN ./mvnw clean package -DskipTests


# 2-р шат: Run хийх (JRE only)
FROM eclipse-temurin:17-jre

WORKDIR /app

# build шатнаас jar файлыг copy хийнэ
COPY --from=build /app/target/*.jar app.jar

# port нээх
EXPOSE 8080

# app ажиллуулах
ENTRYPOINT ["java", "-jar", "app.jar"]