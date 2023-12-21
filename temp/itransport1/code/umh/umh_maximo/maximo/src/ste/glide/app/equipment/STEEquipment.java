// Decompiled by DJ v3.6.6.79 Copyright 2004 Atanas Neshkov  Date: 4/15/2005 3:45:04 PM
// Home Page : http://members.fortunecity.com/neshkov/dj.html  - Check often for new version!
// Decompiler options: packimports(3) 
// Source File Name:   STEEquipment.java

package ste.glide.app.equipment;

import java.rmi.RemoteException;
import psdi.app.equipment.Equipment;
import psdi.app.equipment.EquipmentRemote;
import psdi.mbo.*;
import psdi.util.MXException;

public class STEEquipment extends Equipment
    implements EquipmentRemote, HierarchicalMboRemote, LinkedMboRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/06/22 10:02:28 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEEquipment.java,v $
 	 *	@Revision History Revision 1.3  2005/06/22 10:02:28  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STEEquipment(MboSet mboset)
        throws MXException, RemoteException
    {
        super(mboset);
    }
}