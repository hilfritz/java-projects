/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.app;

import system.database.dbInstance;
import system.properties.App_Properties;

/**
 *
 * @author tharvylo
 */
public class InitApplication {
    
    public void initApplicationConfig(String[] args) throws Exception{
        
            System.out.println("Initializing Application Arguments...\n");
            App_Properties.loadMainArgument(args);

            System.out.println("Loading Application Properties...\n");
            App_Properties.loadProperties();

            System.out.println("Initializing Application Logging...\n");
            App_Properties.initLog();

            System.out.println("Initializing Database Instance...\n");
            dbInstance.initJDBC();
    }
    
}
