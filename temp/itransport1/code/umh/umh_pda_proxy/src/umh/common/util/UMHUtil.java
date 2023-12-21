package umh.common.util;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.Properties;

import org.apache.regexp.RE;

import umh.common.Configurator;

public class UMHUtil 
{

	public static String objToString(Object text)
	{
		if (text == null)
			return "";
		
		return text.toString();
	}
	
	public static void print(String text)
	{
		System.out.print(text);
	}

	public static void println(String text)
	{
		System.out.println(text);
	}

	public static String getStackTrace(Exception ex)
	{
		StringWriter sw = new StringWriter();
		ex.printStackTrace(new PrintWriter(sw));
		String stacktrace = sw.toString();

		return stacktrace;
	}
	
	public static Properties getPropertyConfiguration()
	{
		Properties configuration = new Properties();

		String key;
        Iterator keys = Configurator.getKeys();
        while (keys.hasNext()) 
        {
        	key = (String) keys.next();

        	RE serverRE = new RE("^PTY.*");
        	if (serverRE.match(key)) 
        	{
        		//System.out.println("Set "+key + " => "+ Configurator.getString(key, null));
        		configuration.setProperty(key, Configurator.getString(key, null));
        	}
        }
        
        return configuration;
	}
}
