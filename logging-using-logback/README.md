# Logging using logback in springboot

## Libraries used
- Spring boot
- logback

# Project configuration
- use IntelliJ IDE

#### Project configuration: *logback configuration*
- located at: */src/main/resources/logback-spring.xml*
- inside the file got **${LOG_PATH}**: - refers to the -DLOG_PATH from the command when running the project below via .bat file


# How to build the project (method #1)
- Open project with IntelliJ IDE
- In the maven toolbar -> double click **package**
- *.jar* file is generated inside **/target** folder

# How to build the project (method #2)
- Open cmd
- Navigate cmd to project directory
- run comman: mvn clean install 
- *.jar* file is generated (see printed logs in cmd for the location of .jar file)


## How to run the project in Windows (via *.bat* file)
- command: <java exe location> -jar <*.jar* file location> 

- example 1 .bat file contents: 
  
"C:\Program Files\Java\jdk1.8.0_251\bin\java" -DLOG_PATH="C://logs//demo1.logs" -jar "C://jar//demo.jar" -Dspring.config.location="classpath:file:///C://config//application.properties" 

  - example 2 .bat file contents: 
  
"C:\Program Files\Java\jdk1.8.0_251\bin\java" -DLOG_PATH="C://logs//demo1.logs" -jar "C://jar//demo.jar" -Dspring.config.location="C://config//application.properties" 
- create the .bat file if non existing yet 



