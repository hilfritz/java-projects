// Decompiled by DJ v3.6.6.79 Copyright 2004 Atanas Neshkov  Date: 4/15/2005 3:46:17 PM
// Home Page : http://members.fortunecity.com/neshkov/dj.html  - Check often for new version!
// Decompiler options: packimports(3) 
// Source File Name:   STELocation.java

package ste.glide.app.location;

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
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/06/22 10:04:13 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STELocation.java,v $
 	 *	@Revision History Revision 1.3  2005/06/22 10:04:13  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STELocation(MboSet mboset)
        throws MXException, RemoteException
    {
        super(mboset);
    }

    public void save()
        throws MXException, RemoteException
    {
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