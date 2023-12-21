
package ste.tcs.app.equipment;

import java.rmi.RemoteException;
import psdi.app.equipment.Equipment;
import psdi.app.equipment.EquipmentRemote;
import psdi.mbo.*;
import psdi.util.MXAccessException;
import psdi.util.MXException;

public class STEEquipment extends Equipment
    implements EquipmentRemote, HierarchicalMboRemote, LinkedMboRemote
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/12/14 06:07:59 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEEquipment.java,v $
 	 *	@Revision History Revision 1.4  2005/12/14 06:07:59  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/22 09:43:24  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STEEquipment(MboSet mboset)
        throws MXException, RemoteException
    {
        super(mboset);
    }

    public void appValidate()
        throws MXException, RemoteException
    {
        //if(isNull("eqcode"))
        //    throw new MXAccessException("ste_custom", "requiredeqcode");
        if(isNull("EQPT_TYP")) {
            throw new MXAccessException("ste_custom", "requiredeqtype");
        //if(isNull("FELCODE"))
        //{
        //    throw new MXAccessException("ste_custom", "requiredeqfelscode");
        } else
        {
            String s = "";
            super.appValidate();
            return;
        }
    }

    public void add()
        throws MXException, RemoteException
    {
        super.add();
    }
}