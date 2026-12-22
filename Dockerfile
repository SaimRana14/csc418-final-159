FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY target/shopcalc.jar /app/shopcalc.jar
ENV REG_NO=FA23-BSE-159
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/shopcalc.jar"]
