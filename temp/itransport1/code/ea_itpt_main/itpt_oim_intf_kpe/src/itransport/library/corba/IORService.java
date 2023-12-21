package itransport.library.corba;

import itransport.utils.exception.IORServiceException;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public abstract class IORService implements RemoteService {
  private ORB m_orb = null;
  private POA m_root_poa = null;
  private boolean isAvailable = false;

  public IORService(ORB _orb) throws IORServiceException{
    this.m_orb = _orb;
    this.startUp();
  }

  /**
   * start up service
   *
   * @exception IORServiceException
   * */
  public void startUp() throws IORServiceException{
    m_root_poa = this.getRootPOA();
  }

  /**
   * register the specified servant object and name into remote service
   *
   * @param filePath String ior file path
   * @param servant org.omg.CORBA.Object
   * @exception IORServiceException
   * */
  public void register(String filePath, org.omg.CORBA.Object servant) throws IORServiceException{
    try{
      PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(
          filePath)));
      writer.println(m_orb.object_to_string(servant));
      writer.flush();
      writer.close();
    }catch(Exception ex){
      throw new IORServiceException(ex);
    }
  }

  /**
   * run the naming service
   *
   * @exception IORServiceException
   * */
  public void run() throws IORServiceException{
    try{
      m_root_poa.the_POAManager().activate();
    }catch(Exception ex){
      throw new IORServiceException(ex);
    }
    this.m_orb.run();
  }

  /**
   * get ior string based on the filePath passed in
   *
   * @param filePath String
   * @return String
   * @exception Exception
   * */
  protected String getIORString(String filePath) throws Exception{
    String iorStr = null;
    BufferedReader input = new BufferedReader(new FileReader(filePath));
    iorStr = input.readLine();
    return iorStr;
  }
  /**
   * fully register the object into the remote service
   *
   * @exception Exception
   * */
  public abstract void register() throws Exception;

  /**
   * lookup object based on the name passed in
   *
   * @param filePath String ior string
   * @return org.omg.CORBA.Object
   * @exception IORServiceException
   * */
  public org.omg.CORBA.Object lookup(String filePath) throws IORServiceException{
    try{
      org.omg.CORBA.Object object = m_orb.string_to_object(this.getIORString(filePath));
      this.setStatus(true);
      return object;
    }catch(Exception ex){
      this.setStatus(false);
      throw new IORServiceException(ex);
    }
  }

  /**
   * shutdown remote service
   *
   * @exception Exception
   * */
  public void shutdown() throws Exception{
    this.destoryRootPOA();
  }

  /**
   * remote service is available or not
   *
   * @return boolean
   * */
  public synchronized boolean isUp(){
    return this.isAvailable;
  }

  /**
   * set the IOR service status
   *
   * @param upOrNot boolean
   * */
  public synchronized void setStatus(boolean upOrNot){
    this.isAvailable = upOrNot;
  }

  /**
   * get root POA
   *
   * @return POA
   * @exception IORServiceException
   * */
  protected POA getRootPOA() throws IORServiceException{
    try{
      return POAHelper.narrow(m_orb.resolve_initial_references("RootPOA"));
    }catch(Exception ex){
      throw new IORServiceException(ex);
    }
  }

  /**
   * destroy root poa
   * */
  protected void destoryRootPOA(){
    if (m_root_poa != null) {
      try{
        m_root_poa.the_POAManager()._release();
        m_root_poa = null;
      }catch (Exception ex) {
        m_root_poa = null;
      }
    }
  }
}
