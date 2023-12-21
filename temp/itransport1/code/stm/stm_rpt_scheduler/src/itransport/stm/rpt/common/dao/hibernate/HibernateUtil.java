package itransport.stm.rpt.common.dao.hibernate;

import java.util.Iterator;

import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.apache.regexp.RE;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import itransport.stm.rpt.common.Configurator;

public class HibernateUtil 
{
	private static SessionFactory sessionFactory = null;
	private static final String HIBERNATE_CONFIG_FILE = "hibernate.cfg.xml";
	private static ThreadLocal configurationHolder = new ThreadLocal();

	static {
		buildSessionFactory();
	}

    private static SessionFactory buildSessionFactory() 
    {
        try 
        {
        	configurationHolder.set(getConfiguration());

            // Create the SessionFactory from hibernate.cfg.xml
        	Configuration configuration = (Configuration) configurationHolder.get();

            return configuration.buildSessionFactory();
        }
        catch (Throwable ex) 
        {
            // Make sure you log the exception, as it might be swallowed
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    /**
     * Creates session factory from hibernate config file 
     * @return session factory
     */
    public static SessionFactory getSessionFactory() 
    {
    	if(sessionFactory != null) 
    	{
        	return sessionFactory;
        }

    	Configuration configuration = new Configuration().configure(HIBERNATE_CONFIG_FILE);
    	String sfName = configuration.getProperty(Environment.SESSION_FACTORY_NAME);
        if ( sfName != null)
        {
            try 
            {
                return (SessionFactory) new InitialContext().lookup(sfName);
            } 
            catch (NamingException ex) 
            {
                //throw new RuntimeException(ex);
            }
        } 
        else if (sessionFactory == null) 
        {
        	rebuildSessionFactory();
        }

        return sessionFactory;
    }

    /**
     * Rebuild the SessionFactory with the static Configuration.
     * <p>
     * Note that this method should only be used with static SessionFactory
     * management, not with JNDI or any other external registry. This method also closes
     * the old static variable SessionFactory before, if it is still open.
     */
    public static void rebuildSessionFactory() 
    {
    	rebuildSessionFactory(getConfiguration());
    }

    /**
     * Rebuild the SessionFactory with the given Hibernate Configuration.
     * <p>
     * HibernateUtil does not configure() the given Configuration object,
     * it directly calls buildSessionFactory(). This method also closes
     * the old static variable SessionFactory before, if it is still open.
     *
     * @param cfg
     */
     public static void rebuildSessionFactory(Configuration cfg) 
     {
        //logger.debug("Rebuilding the SessionFactory from given Configuration");   
    	
    	//for Hibernate 3.x for JDK 1.3.1x it doesn't support isClosed() method
        if (sessionFactory != null /*&& !sessionFactory.isClosed()*/)
        {
            sessionFactory.close();
        }

        if (cfg.getProperty(Environment.SESSION_FACTORY_NAME) != null) 
        {        	
        	//logger.debug("Managing SessionFactory in JNDI");        	
        	sessionFactory = cfg.buildSessionFactory();
        } 
        else 
        {
        	//logger.debug("Holding SessionFactory in static variable");        	
            sessionFactory = cfg.buildSessionFactory();
        }
     }

    private static Configuration getConfiguration()
    {
    	Configuration configuration = new Configuration().configure(HIBERNATE_CONFIG_FILE);

    	// Read properties from configuration file
        // Set the hibernate related properties into the hibernate configuration.
        String key;
        Iterator keys = Configurator.getKeys();
        while (keys.hasNext()) 
        {
        	key = (String) keys.next();

        	RE hibernateRE = new RE("^hibernate.*");
        	if (hibernateRE.match(key)) 
        	{
        		//System.out.println("Set "+key + " => "+ Configurator.getString(key, null));
        		configuration.setProperty(key, Configurator.getString(key, null));
        	}

        	RE serverRE = new RE("^server.*");
        	if (serverRE.match(key)) 
        	{
        		//System.out.println("Set "+key + " => "+ Configurator.getString(key, null));
        		configuration.setProperty(key, Configurator.getString(key, null));
        	}
        	
        	RE batchServerRE = new RE("^batchserver.*");
        	if (batchServerRE.match(key)) 
        	{
        		//System.out.println("Set "+key + " => "+ Configurator.getString(key, null));
        		configuration.setProperty(key, Configurator.getString(key, null));
        	}
        }
        
        
        
    	return configuration;
    }
    
    public static Configuration getHibernateConfiguration()
    {
    	Configuration configuration = (Configuration) configurationHolder.get();
    	if (configuration == null)
    	{
    		configurationHolder.set(getConfiguration());
    		configuration = (Configuration) configurationHolder.get();
    	}

    	return configuration;
    }

    public static void shutdown() 
    {
    	// Close caches and connection pools
    	getSessionFactory().close();
    }
}
