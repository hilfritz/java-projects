package ste.umh.app.company;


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
 	 *	@Date Modified $Date: 2005/10/13 04:30:20 $
 	 *	@Modify By $Author: florence $
 	 *	@Revision History $Log: STECompContact.java,v $
 	 *	@Revision History Revision 1.4  2005/10/13 04:30:20  florence
 	 *	@Revision History Florence 12102005 : Committed to be Tagged as TEST_FLORENCE_01
 	 *	@Revision History To test the this delivery on the new development server,
 	 *	@Revision History before deliver to production server
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/10/08 10:10:52  florence
 	 *	@Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
 	 *	@Revision History Add codes to include Phase 2.
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:31:22  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	
    public STECompContact(MboSet ms) throws MXException, RemoteException
    {
        super(ms);    
      	System.out.println("ste.umh.app.company.STECompContact");    
        
    }
        

  public void add() throws MXException, RemoteException
    {
    		
//        	setValue("cnt1","Postype");
            super.add();
     }


    public void modify()
        throws MXException, RemoteException
    {
    	
//        setValue("cnt1","Postype");
    	super.modify();
        
    	
    	
    }
    

}