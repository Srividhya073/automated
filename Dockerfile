FROM eclipse-temurin:17
COPY target/automate.jar autoamte.jar
CMD ["java","-jar","automate.jar"]

