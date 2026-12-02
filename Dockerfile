FROM eclipse-temurin:8-jre
ENV TZ=Asia/Shanghai \
    JAVA_OPTS="-Xms256m -Xmx512m"
WORKDIR /opt/test
COPY ./target/*.jar /opt/test/ghcr-test.jar
EXPOSE 8080
ENTRYPOINT ["sh","-c","exec java $JAVA_OPTS -jar /opt/test/ghcr-test.jar"]