/*
 * STEWORemote.java
 * Created on September 2, 2005, 3:55 AM
 */

package ste.sgt.app.workorder;

import java.rmi.RemoteException;

import psdi.app.workorder.WORemote;
import psdi.app.workorder.WOSetRemote;
import psdi.util.MXException;

/**
 * 
 * @author Henry Ongkojoyo
 */
public interface STEWORemote extends WORemote {
	/*
	 * @Date 15 April 2014
	 */
	public abstract WOSetRemote getSimilarWorkOrders2() throws MXException, RemoteException;

}