/*
 * STEWOSet.java
 *
 * Created on December 8, 2004, 5:26 PM
 */

package ste.umh.app.workorder;

import psdi.mbo.*;
import psdi.app.workorder.*;
import psdi.util.*;
import java.rmi.*;
import psdi.server.*;
import java.util.Date;
import java.util.Calendar;

/**
 *
 * @author  henry
 */

public class STEWOSet extends WOSet implements STEWOSetRemote
{
    
     	/*
 	 *	UMH Work Order Set
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_05 $
 	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/09/12 02:59:27 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEWOSet.java,v $
 	 *	@Revision History Revision 1.4  2005/09/12 02:59:27  henry
 	 *	@Revision History henry20050912:
 	 *	@Revision History changed the class path for CTE and FCT
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/09/09 07:43:53  henry
 	 *	@Revision History henry20050909:
 	 *	@Revision History added the class path for CTE, FCT, RCS, DAS, TSCAN, ITPT,UMH and J-Eyes
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:12:00  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
	/**
	* Construct the set
	*/
    public STEWOSet(MboServerInterface ms) throws MXException, RemoteException
    {
        super(ms);
    }
    
    protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException
    {
        String SITEID = getUserInfo().getSite();
        
        if (SITEID.trim().equalsIgnoreCase("EMAS")){
            return new ste.emas.app.workorder.STEWO(ms);
        }
        else if (SITEID.trim().equalsIgnoreCase("TLS")){
            return new ste.tls.app.workorder.STEWO(ms);
        }
        else if (SITEID.trim().equalsIgnoreCase("GLIDE")){
            return new ste.glide.app.workorder.STEWO(ms);
        }
        else if (SITEID.trim().equalsIgnoreCase("CTE")){
            return new ste.tuncte.app.workorder.STEWO(ms);
        }
        else if (SITEID.trim().equalsIgnoreCase("FCT")){
            return new ste.tunfort.app.workorder.STEWO(ms);
        }
        else if (SITEID.trim().equalsIgnoreCase("RCS")){
            return new ste.rcs.app.workorder.STEWO(ms);
        }
        else if (SITEID.trim().equalsIgnoreCase("TSCAN")){
            return new ste.tscan.app.workorder.STEWO(ms);
        }
		else if (SITEID.trim().equalsIgnoreCase("UMH")){
            return new ste.umhsite.app.workorder.STEWO(ms);
        }
		else if (SITEID.trim().equalsIgnoreCase("ITPT")){
            return new ste.itpt.app.workorder.STEWO(ms);
        }
		 else if (SITEID.trim().equalsIgnoreCase("DAS")){
            return new ste.das.app.workorder.STEWO(ms);
        }
        else if (SITEID.trim().equalsIgnoreCase("JEYES")){
            return new ste.jeyes.app.workorder.STEWO(ms);
        }
		else if (SITEID.trim().equalsIgnoreCase("PGS")){
            return new ste.pgs.app.workorder.STEWO(ms);
        }
		else if (SITEID.trim().equalsIgnoreCase("EA")){
            return new ste.emasart.app.workorder.STEWO(ms);
        }
        return new WO(ms);
    }
    
    public void initDataDictionary()
    {
       /* super.initDataDictionary();
        MboSetInfo mbosetinfo = getMboSetInfo();
        MboValueInfo mbovalueinfo = mbosetinfo.getMboValueInfo("wo1");
        mbovalueinfo.setPersistent(false); */

		super.initDataDictionary();
        MboSetInfo mbosetinfo = getMboSetInfo();
        MboValueInfo mbovalueinfo = new MboValueInfo("wo1");
        mbovalueinfo.setPersistent(false);
        mbosetinfo.addMboValueInfo(mbovalueinfo);

		MboSetInfo mbosetinfo1 = getMboSetInfo();
        MboValueInfo mbovalueinfo1 = new MboValueInfo("duplicatemsg");
        mbovalueinfo1.setPersistent(false);
        mbosetinfo1.addMboValueInfo(mbovalueinfo1);
		
	}
    
    public MboRemote add(long l) throws MXException, RemoteException
    {
        return super.add(l);
    }
    
    public ste.tls.app.workorder.STEWORemote addfromInterface(long l, String wo9) throws MXException, RemoteException
    { 
        ste.tls.app.workorder.STEWORemote steworemote = (ste.tls.app.workorder.STEWORemote) super.add(l);
        steworemote.setValue("wo9", wo9);
        return steworemote;
    }

}