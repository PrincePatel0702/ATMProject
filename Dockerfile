# Use tomcat:10.1-jdk17 instead if your servlets import jakarta.servlet.*
FROM tomcat:9.0-jdk17

# Clear default Tomcat apps so your project loads at the root URL "/"
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy your project files into Tomcat's ROOT directory
COPY . /usr/local/tomcat/webapps/ROOT/

# Compile ATMServlet.java and DBConnection.java into WEB-INF/classes
RUN mkdir -p /usr/local/tomcat/webapps/ROOT/WEB-INF/classes && \
    javac -cp "/usr/local/tomcat/lib/servlet-api.jar:/usr/local/tomcat/webapps/ROOT/WEB-INF/lib/*" \
    -d /usr/local/tomcat/webapps/ROOT/WEB-INF/classes \
    /usr/local/tomcat/webapps/ROOT/ATMServlet.java \
    /usr/local/tomcat/webapps/ROOT/DBConnection.java

EXPOSE 8080
CMD ["catalina.sh", "run"]