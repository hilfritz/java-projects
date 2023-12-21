
package ste.tunfort.app.equipment;

import java.rmi.RemoteException;
import psdi.app.equipment.Equipment;
import psdi.app.equipment.EquipmentRemote;
import psdi.mbo.*;
import psdi.util.MXAccessException;
import psdi.util.MXException;

public class STEEquipment extends Equipment
    implements EquipmentRemote, HierarchicalMboRemote, LinkedMboRemote
{


    public STEEquipment(MboSet mboset)
        throws MXException, RemoteException
    {
        super(mboset);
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
        
        //if(isNull("FELCODE"))
        //{
        //    throw new MXAccessException("ste_custom", "requiredeqfelscode");
        //} 
    
        if(isNull("LOCATION")){
			throw new MXAccessException("ste_custom", "requiredlocation");	
        }
        
        else
        {
            String s = "";
            super.appValidate();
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
    
    
    
    public MboRemote duplicate()
        throws MXException, RemoteException
    {
    	MboRemote mboremote = super.duplicate();
    	mboremote.setValue("location",getString("location"));
    	mboremote.setValue("serialnum",getString("serialnum"));
    	mboremote.setValue("INSTALLDATE",getDate("INSTALLDATE"));
    	
        return mboremote;
    }
    
}