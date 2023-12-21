
package ste.tscan.app.location;

import java.rmi.RemoteException;
import psdi.app.location.Location;
import psdi.app.location.LocationRemote;
import psdi.mbo.HierarchicalMboRemote;
import psdi.mbo.MboSet;
import psdi.util.MXException;

public class STELocation extends Location
    implements LocationRemote, HierarchicalMboRemote
{

	/*
	 *	Author : Florence	
	 */


    public STELocation(MboSet mboset)
        throws MXException, RemoteException
    {
        super(mboset);
        
        //============================================================================================
		//SYS_DISABLED and USR_DISABLED are set to N 
		//These 2 fields are used for Phase 1: SITEID: TLS
        //============================================================================================
        
        setValue("SYS_DISABLED", "N");
		setValue("USR_DISABLED", "N");
    	
    }

    public void save()
        throws MXException, RemoteException
    {
    	System.out.println("TSCAN:STELocation:save");
    	

        String s = "";
        if(toBeAdded())
        {
            String s1 = getString("lo3").toUpperCase();
            setValue("lo3", "");
            setValue("parent", s1, 2L);
        }
        super.save();
    }
}