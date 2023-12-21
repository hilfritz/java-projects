
package ste.tscan.app.equipment;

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
        
		 //============================================================================================
		//For TSCAN, SYSTEM hardcoded as "S"
        //============================================================================================ 
        setValue("SYSTEM", "S");

    }

    public void appValidate()
        throws MXException, RemoteException
    {
    	
        if(isNull("eqcode")){
			throw new MXAccessException("ste_custom", "requiredeqcode");
      	} 
      	
        if(isNull("EQPT_TYP")){
			throw new MXAccessException("ste_custom", "requiredeqtype");       	
        }

        if(isNull("LOCATION")){
			throw new MXAccessException("ste_custom", "requiredlocation");	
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
}