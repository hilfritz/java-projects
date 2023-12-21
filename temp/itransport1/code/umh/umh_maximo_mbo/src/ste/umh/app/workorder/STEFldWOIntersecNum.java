/*
 * STEFldWOIntersecNum.java
 *
 * Created on January 26, 2005, 5:53 PM
 */

package ste.umh.app.workorder;

import java.rmi.RemoteException;
import java.util.Date;
import psdi.app.equipment.EquipmentServiceRemote;
import psdi.app.location.FldLocation;
import psdi.mbo.*;
import psdi.server.*;
import psdi.util.MXApplicationException;
import psdi.util.MXException;
import psdi.app.workorder.*;
import psdi.app.location.*;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEFldWOIntersecNum extends FldLocation
{
    
     	/*
 	 *	This class is called when the intersection number on a work order record is populated
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:12:00 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEFldWOIntersecNum.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:12:00  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    public STEFldWOIntersecNum(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }

    public void validate()
        throws MXException, RemoteException
    {
        String siteid = getMboValue("siteId").getString().trim();
        if (siteid.equalsIgnoreCase("TLS")){
            // intersection number from look up is actually a traffic signal id
            String Location = getMboValue("Intersec_Num").getString();
            //System.out.println("intersec num which is actually a ts id: " + Location);
            if (!Location.equals("")){
                Mbo mbo = getMboValue().getMbo();
                MboSetRemote mbosetremote = mbo.getMboSet("WO_WOLocation");
                mbosetremote.setWhere("Location = '" + Location + "'");
                mbosetremote.reset();
                MboRemote mboremote = mbosetremote.getMbo(0);

                String Loc_Typ = mboremote.getString("Loc_Typ");
                //String Intersec_Num = mboremote.getString("Intersec_Num");

                getMboValue("Loc_Typ").setValue(Loc_Typ);
                
                getMboValue("Location").setValue(Location);
            }
            
            //getMboValue("Intersec_Num").setValue(Intersec_Num);
        }
    }
    
    protected String getLocType(String Location)
        throws MXException, RemoteException
    {
        Mbo mbo = getMboValue().getMbo();
        MboSetRemote mbosetremote = mbo.getMboSet("WO_WOLocation");
        mbosetremote.setWhere("Location = '" + Location + "'");
        mbosetremote.reset();
        MboRemote mboremote = mbosetremote.getMbo(0);
        return mboremote.getString("LOC_TYP");
    }

}