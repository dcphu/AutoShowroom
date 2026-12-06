FROM tomcat:10.1-jdk17-temurin

LABEL maintainer="Phu <contact@autolux.vn>"
LABEL description="AutoLux Motors Showroom Web Application on Render"

RUN rm -rf /usr/local/tomcat/webapps/*

COPY dist/AutoShowroom.war /usr/local/tomcat/webapps/ROOT.war

CMD sed -i "s/port=\"8080\"/port=\"${PORT:-8080}\"/g" /usr/local/tomcat/conf/server.xml && catalina.sh run
