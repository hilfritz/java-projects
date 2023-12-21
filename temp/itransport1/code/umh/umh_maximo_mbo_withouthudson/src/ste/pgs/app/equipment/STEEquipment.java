
package ste.pgs.app.equipment;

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
	 *	Author : Florence	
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
    	
        if(isNull("LOCATION")){
			throw new MXAccessException("ste_custom", "requiredlocation");	
        }
       
        if(isNull("MT_CODE")){
			throw new MXAccessException("ste_custom", "requiredmtcode");	
        } 
        
        else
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
	public void save()
        throws MXException, RemoteException
    {
        super.save();
    }
}