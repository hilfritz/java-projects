package ste.emasart.app.company;


import psdi.app.company.*;
import ste.umh.app.company.*;
import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.util.MXException;



public class STECompContact extends CompContact  
     implements CompContactRemote
{
	
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/12/14 06:04:30 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STECompContact.java,v $
 	 *	@Revision History Revision 1.4  2005/12/14 06:04:30  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/22 09:42:03  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STECompContact(MboSet ms) throws MXException, RemoteException
    {
         super(ms);        
        
        
    }
        

  public void add() throws MXException, RemoteException
    {
    		
         super.add();
     }


    public void modify()
        throws MXException, RemoteException
    {
    	
    	 super.modify();
        
    	
    	
    }
    

}