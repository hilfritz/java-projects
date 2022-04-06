# Logging using logback in springboot

## Libraries used
- Spring boot
- logback

# Project configuration
- use IntelliJ IDE
- /src/main/resources/logback-spring.xml

-- logback configuration

-- **${LOG_PATH}** refers to the -DLOG_PATH from the command when running the project below via .bat file


# How to build the project
- Open project with IntelliJ IDE
- In the maven -> double click **package**
- *.jar* file is generated inside **/target** folder

## How to run the project in Windows (via *.bat* file)
- command: <java exe location> -jar <*.jar* file location> 

- example 1 .bat file contents: 
  
"C:\Program Files\Java\jdk1.8.0_251\bin\java" -DLOG_PATH="C://logs//demo1.logs" -jar "C://jar//demo.jar" -Dspring.config.location="classpath:file:///C://deleteme8-sms-march29-2020//new//application.properties" 

  - example 2 .bat file contents: 
  
"C:\Program Files\Java\jdk1.8.0_251\bin\java" -DLOG_PATH="C://logs//demo1.logs" -jar "C://jar//demo.jar" -Dspring.config.location="C://deleteme8-sms-march29-2020//new//application.properties" 
- create the .bat file if non existing yet 



