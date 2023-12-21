package itransport.library.corba;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * interface : abstract of remote service <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */


public interface RemoteService {
  /**
   * start up service
   *
   * @exception Exception
   * */
  void startUp() throws Exception;

  /**
   * register the specified servant object and name into remote service
   *
   * @param name String
   * @param servant org.omg.CORBA.Object
   * @exception Exception
   * */
  void register(String name, org.omg.CORBA.Object servant) throws Exception;

  /**
   * fully register the object into the remote service
   *
   * @exception Exception
   * */
  void register() throws Exception;

  /**
   * lookup object based on the name passed in
   *
   * @param name String
   * @return Object
   * @exception Exception
   * */
  org.omg.CORBA.Object lookup(String name) throws Exception;

  /**
   * remote service is available or not
   *
   * @return boolean
   * */
  boolean isUp();

  /**
   * set Remote Service status
   *
   * @param upOrNot boolean
   * */
  void setStatus(boolean upOrNot);

  /**
   * shutdown remote service
   *
   * @exception Exception
   * */
  void shutdown() throws Exception;

  /**
   * run the service
   *
   * @exception Exception
   * */
  void run() throws Exception;

  /**
   * destroy the service
   *
   * @exception Exception
   * */
  void destroy() throws Exception;
}
