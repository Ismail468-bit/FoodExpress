
FROM tomcat:10.1-jdk21-temurin

WORKDIR /app

COPY src/main/java/ /app/src/
COPY src/main/webapp/ /app/webapp/

RUN mkdir -p /app/webapp/WEB-INF/classes

RUN find /app/src -name "*.java" > sources.txt && \
    javac -encoding UTF-8 \
    -cp "/usr/local/tomcat/lib/*:/app/webapp/WEB-INF/lib/*" \
    -d /app/webapp/WEB-INF/classes \
    @sources.txt

RUN mkdir -p /usr/local/tomcat/webapps/ROOT && \
    cp -r /app/webapp/. /usr/local/tomcat/webapps/ROOT/

EXPOSE 8080

CMD ["catalina.sh", "run"]
