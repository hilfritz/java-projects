package com.itransport.dissem.ws;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public interface TSServiceProvider extends Remote
{
  public String getERPFileName(String str) 
      throws RemoteException;
  
  public String getRoadworkFileName(String str)
      throws RemoteException;
      
  public String getPlannedRoadOpeningFileName(String str)
      throws RemoteException;
  
  public String getIncidentFileName(String str)
      throws RemoteException;
  
  public String getTrafficInfoFileName(String str)
      throws RemoteException;
  
  public String getTravelTimeFileName(String str)
      throws RemoteException;
  
  public String getAlarmFileName(String str)
      throws RemoteException;
  
  public String getVMSFileName(String str)
      throws RemoteException;
  
  public String getImageFile(String str1, String str2)
      throws RemoteException;
      
  public String getStaticFileName(String str1, String str2)
      throws RemoteException;
      
  public String getPGSFileName(String str1)
      throws RemoteException;
      
  public String getTrafficTimeFileName(String str) 
      throws RemoteException;
     
  public String getTrafficSpeedFileName(String str) 
      throws RemoteException;
          
  public String getTrafficVolumeFileName(String str) 
      throws RemoteException;

  public String getEATravelTimeFileName(String str)
      throws RemoteException;
}
