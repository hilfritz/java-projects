package itransport.stm.rpt.common;

import java.io.File;
import java.util.Iterator;

import org.apache.commons.configuration.PropertiesConfiguration;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * 
 * @author suharman.djaja
 *
 */
public class Configurator 
{
	private static Configurator instance;
	private static Log logger = LogFactory.getLog(Configurator.class);
	
	public static String DEFAULT_CONFIG_FILE = "config.properties";

	private PropertiesConfiguration configuration;	

	public Configurator() 
	{
		logger.trace("Configurator : start");
		
		String configPath = System.getProperty("config.file", DEFAULT_CONFIG_FILE);
		
		try 
		{
			configuration = new PropertiesConfiguration();
			
			File file = new File(configPath);
			
			if (file.exists()) 
			{
				configuration = new PropertiesConfiguration(configPath);
				logger.info("Loaded configuration from file " + configPath);
			} 
			else 
			{
				logger.warn("Configuration file " + configPath + " does not exist!");
			}
		} 
		catch (Exception e) 
		{
			logger.warn("Error during loading of configuration from file "+ configPath);
		}
		
		logger.trace("Configurator : end");
	}
	
	public String getPropertyString(String key, String defvalue) 
	{
		return configuration.getString(key, defvalue);
	}
	
	public int getPropertyInt(String key, int defvalue) 
	{
		return configuration.getInt(key, defvalue);
	}

	public double getPropertyDouble(String key, double defvalue) 
	{
		return configuration.getDouble(key, defvalue);
	}
	
	public Iterator getPropertyKeys() 
	{
		return configuration.getKeys();
	}

	public static String getString(String key, String defvalue) 
	{
		return getInstance().getPropertyString(key, defvalue);
	}
	
	public static Iterator getKeys() 
	{
		return getInstance().getPropertyKeys();
	}

	public static int getInt(String key, int defvalue) 
	{
		return getInstance().getPropertyInt(key, defvalue);
	}

	public static double getDouble(String key, double defvalue) 
	{
		return getInstance().getPropertyDouble(key, defvalue);
	}
	
	private static synchronized Configurator getInstance() 
	{
		if (instance == null) 
		{
			instance = new Configurator();
		}
		return instance;
	}
}
