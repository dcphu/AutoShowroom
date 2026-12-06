FROM tomcat:10.1-jdk17-temurin

LABEL maintainer="Phu <contact@autolux.vn>"
LABEL description="AutoLux Motors Showroom Web Application (Jakarta EE 10 / Servlet / JSP)"

RUN rm -rf /usr/local/tomcat/webapps/*

COPY netbeans/dist/AutoShowroom.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080
CMD sed -i "s/port=\"8080\"/port=\"${PORT:-8080}\"/g" /usr/local/tomcat/conf/server.xml && catalina.sh run
