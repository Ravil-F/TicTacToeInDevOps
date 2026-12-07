# 1 этап: сборка

# вариант с gradle
FROM gradle:8-jdk21 AS build_gradle
WORKDIR /app

# Сначала копируем фалы только для сборки, так будет эффективно
COPY build.gradle* setting.gradle* ./
COPY src ./src

# Собираем приложения, без тестов - для скорости, без демона - чтобы не висел процесс
RUN gradle build_gradle -x test --no-daemon

# 2 этап: Запуск
FROM    eclipse-temurin:21-alpine AS build_jdk
WORKDIR /app

# JAR файлы, при сборке Gradle, лежат в build/libs/
COPY --from=build_gradle /app/build/libs/*jar app.jar

# Создаем непривилегированного пользователя (для безопасности)
RUN addgroup -S spring && adduser -S spring -G spring
# переключение на пользователя spring
USER spring:spring

# Порт, на котором слушает Spring Boot
#EXPOSE — это как вывеска на магазине.
#Она говорит, что магазин работает по такому-то адресу.
#Но чтобы покупатели могли войти, нужно ещё открыть дверь — это -p 8080:8080
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]


# вариант с maven
# FROM maven:3.9-eclipse-termurin-21 AS build_maven
# WORKDIR /app
#COPY pom.xml .
#RUN mvn dependency:go-offline -B
#COPY src ./src
#RUN mvn clean package -DskipTests