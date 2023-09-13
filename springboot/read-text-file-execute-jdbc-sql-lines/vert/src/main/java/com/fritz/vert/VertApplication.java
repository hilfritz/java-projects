package com.fritz.vert;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Properties;

@SpringBootApplication
public class VertApplication {
	TextFileHandler successfulLog = new TextFileHandler("success.log");
	TextFileHandler failLog = new TextFileHandler("fail.log");
	LogDate logDate = new LogDate();
	long startTime = System.currentTimeMillis();
	//SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss,SSS");
	public static void main(String[] args) {
		SpringApplication.run(VertApplication.class, args);
		VertApplication main = new VertApplication();
		main.run(args);

	}

	public void run(String[] args){
		//CHECK ARGUMENTS
		log("arg0: "+args[0]);
		log("arg1: "+args[1]);
		log("arg len: "+args.length);
		if (args.length != 2) {
			log("Usage: property file not found");
			return;
		}
		String propertiesFilePath = args[1];
		log("PROPERTY(args): "+propertiesFilePath);
		try {
			successfulLog.deleteFile();
			failLog.deleteFile();
			successfulLog.createFileIfNotExists();
			failLog.createFileIfNotExists();

			Properties properties = new Properties();
			FileInputStream fileInputStream = new FileInputStream(propertiesFilePath);
			properties.load(fileInputStream);
			fileInputStream.close();

			String jdbcUrl = properties.getProperty("jdbc.url");
			String username = properties.getProperty("jdbc.username");
			String password = properties.getProperty("jdbc.password");
			String classForName = properties.getProperty("class.for.name");
			String sqlFile = properties.getProperty("sql.file");
			boolean isTestConnection = Boolean.parseBoolean(properties.getProperty("isTestConnection", "false"));
			boolean isTestReadFile = Boolean.parseBoolean(properties.getProperty("isTestReadFile", "false"));

			log("PROPERTY(file): jdbcUrl ="+jdbcUrl);
			log("PROPERTY(file): username ="+username);
			log("PROPERTY(file): password ="+password);
			log("PROPERTY(file): classForName ="+classForName);
			log("PROPERTY(file): sqlFile ="+sqlFile);

			//log("classpath: "+CheckClassPath.getRuntimeClassPath());
			//log("classpath: is present ("+classForName+")" +CheckClassPath.isPresentInProject(classForName));

			if (isTestConnection){
				if (testConnectivity(classForName,jdbcUrl, username, password)){
					log("[TEST] [INFO] DB CONNECT OK");
				}else{
					log("[TEST] [ERROR] DB CONNECT Failed");
				}
				return;
			}


			if (!isFileExist(sqlFile)){
				log("Usage: input file not found");
				return;
			}
			startTime = System.currentTimeMillis();
			if (isTestReadFile){
				testReadLineByLine(sqlFile);
			}else{
				readLineByLine(sqlFile, jdbcUrl, username, password, classForName);
			}
			long endTime = System.currentTimeMillis();
			long executionTimeMillis = endTime - startTime;
			double executionTimeSeconds = executionTimeMillis / 1000.0;
			String log1 = "[INFO] process took: "+ executionTimeSeconds +" (seconds)";
			String log2 = "[INFO] START at "+ logDate.getTimeStamp(startTime);
			String log3 = "[INFO] END at "+logDate.getTimestamp();
			log(log1);
			log(log2);
			log(log3);
			successfulLog.appendToFile(log1);
			successfulLog.appendToFile(log2);
			successfulLog.appendToFile(log3);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void readLineByLine(String sqlFile,String jdbcUrl, String username, String password, String classForName){
		int readLinesCount = 0;	//1 line to count of ';'. 1 ; indicates 1 line. there are instances where 2 lines only got ; in the seconds - this is considered 1 line.
		try {
			log("trying to connect");
			Class.forName(classForName);
			log("loading drivers");
			Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
			log("connection done");
			Statement statement = connection.createStatement();
			log("creating statement");
			try (BufferedReader reader = new BufferedReader(new FileReader(sqlFile))) {
				String line;
				StringBuilder queryBuilder = new StringBuilder();
				log("filereader done");
				while ((line = reader.readLine()) != null) {
					line = line.trim();
					if (!line.isEmpty()) {
						queryBuilder.append(line);
						if (line.endsWith(";")) {
							executeQuery(statement, queryBuilder.toString());
							queryBuilder.setLength(0);  // Clear the query builder
							readLinesCount++;
						}
					}
				}
			}
			statement.close();
			connection.close();
		} catch (ClassNotFoundException | SQLException | IOException e) {
			e.printStackTrace();
		}
		log("READ lines: "+readLinesCount);
	}

	public void testReadLineByLine(String sqlFile){

		int readLinesCount = 0;//1 line to count of ';'. 1 ; indicates 1 line. there are instances where 2 lines only got ; in the seconds - this is considered 1 line.
		try {
				try (BufferedReader reader = new BufferedReader(new FileReader(sqlFile))) {
				String line;
				StringBuilder queryBuilder = new StringBuilder();

				while ((line = reader.readLine()) != null) {
					line = line.trim();
					if (!line.isEmpty()) {
						queryBuilder.append(line);
						if (line.endsWith(";")) {
							String queryStr = queryBuilder.toString();
							log("[TEST-READ] ["+readLinesCount+"]: "+queryStr);
							queryBuilder.setLength(0);
							String timeStamp = logDate.getTimestamp();
							successfulLog.appendToFile(timeStamp+" [TEST-READ] success: ["+readLinesCount+"] "+queryStr);
							failLog.appendToFile(timeStamp+" [TEST-READ] fail: ["+readLinesCount+"] "+queryStr);
							readLinesCount++;
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		log("[TEST-READ] READ lines: " +readLinesCount);
	}

	public void executeQuery(Statement statement, String query) throws SQLException {
		String timeStamp = logDate.getTimestamp();
		try {
			boolean res = statement.execute(query);
			log("Query executed successfully: " + query);
			successfulLog.appendToFile(timeStamp+" - "+query);
		} catch (Exception e) {
			log("Error executing query: " + query);
			failLog.appendToFile(timeStamp +" - Query execute failed: "+query);
			failLog.appendToFile(timeStamp +" - Query execute failed: "+e.toString());
			e.printStackTrace();
		}
	}

	public static boolean testConnectivity(String jdbcDriver, String jdbcUrl, String username, String password) {
		try {
			Class.forName(jdbcDriver);
			Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
			connection.close();
			return true;
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean isFileExist(String filepath){
		File file = new File(filepath);
		return file!=null && file.exists();
	}
	public void log(String str){
		System.out.println(logDate.getTimestamp()+" "+str);
	}

	//public String getTimestamp(){
		//Date date = new Date(System.currentTimeMillis());
		//String formattedDate = dateFormat.format(date);
		//return formattedDate;
	//}

}
