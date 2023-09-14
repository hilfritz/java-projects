package com.rtz.app_properties;

import com.rtz.app_properties.property.PropertyFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PropertiesFileApplication implements CommandLineRunner {

	PropertyFile propertyFile;

	PropertiesFileApplication(){

	}
	@Autowired
	PropertiesFileApplication(PropertyFile pf){
		this.propertyFile = pf;
	}


	public static void main(String[] args) {
		SpringApplication.run(PropertiesFileApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		log("MAIN [INFO] START");
		log("MAIN [INFO] checking property file");
		if (propertyFile==null){
			log("MAIN [ERROR]  property file missing");
			return;
		}
		log("MAIN [INFO] property file found");
		log("MAIN [INFO] property: version: "+propertyFile.getVersion());
		log("MAIN [INFO] property: appName: "+propertyFile.getAppName());





		log("MAIN [INFO] END");
	}

	public boolean checkProperties(){





		return true;
	}

	public void log(String str){
		System.out.println(str);
	}
}
