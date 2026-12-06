FROM eclipse-temurin:17-jdk AS compilation
WORKDIR /app
COPY src/main/ src/main/
RUN mkdir -p out && javac -encoding UTF-8 -d out $(find src/main -name "*.java")

FROM eclipse-temurin:17-jre
WORKDIR /app
ENV LANG=C.UTF-8
ENV QUIZ_DATA_DIR=/app/data
COPY --from=compilation /app/out /app/out
VOLUME /app/data
ENTRYPOINT ["java", "-cp", "/app/out", "fr.nanterre.quiz.DevOpsQuiz"]
