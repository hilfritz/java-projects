package system.sequencers;

import org.apache.log4j.Logger;

public class ApplicationCallThreads
{
  /* Initialize log for this package */
  static Logger logger = Logger.getLogger(ApplicationCallThreads.class);
	
  /* Create instance for the System Methods */
  public static ApplicationThreadMethods sysMethods = new ApplicationThreadMethods();

  /**
   * @title initTmrSet
   * @desc  Initialize the Timer Configurations
   * @param clientsAuthentication
   */
  public void initTmrSet(final boolean clientsAuthentication)
  {
	logger.info("Starting Timer Thread...");
    new Thread(new Runnable() {
      public void run() {
        sysMethods.mInitTmrSet(clientsAuthentication);
      }
    }).start();
  }

  /**
   * @title initServer
   * @desc  Initialize the Server Thread
   */
  public void initServer()
  {
	logger.info("Starting Server Initialization Thread...");
	new Thread(new Runnable() {
      public void run() {
        sysMethods.mInitServer();
      }
    }).start();
  }


  /**
   * @title initDatabaseConnection
   * @desc  Initialize the Database Thread
   */
  public void initDatabaseConnection()
  {
	logger.info("Starting Database Initialization Thread...");
	new Thread(new Runnable() {
      public void run() {
        sysMethods.mInitDatabase();
      }
    }).start();
  }
  
  /**
   * @title initClient
   * @desc  Initialize the Client Thread
   */
  public void initClient()
  {
	logger.info("Starting Client Initialization Thread...");
    new Thread(new Runnable() {
      public void run() {
        sysMethods.mInitClient();
      }
    }).start();
  }

  /**
   * @title initSetMenu
   * @desc  Initialize the Set Menu
   * @param clientsAuthentication
   */
  public void initTest(final boolean clientsAuthentication)
  {
	logger.info("Starting Client Menu Thread...");
    new Thread(new Runnable() {
      public void run() {
        sysMethods.mInitTest(clientsAuthentication);
      }
    }).start();
  }
  
  /**
   * @title initSetMenu
   * @desc  Initialize the Set Menu
   * @param clientsAuthentication
   */
  public void initRemoteResponse(final boolean clientsAuthentication)
  {
	logger.info("Starting Checking of Remote Control Response...");
    new Thread(new Runnable() {
      public void run() {
        sysMethods.checkRemoteControlResponse(clientsAuthentication);
      }
    }).start();
  }
}