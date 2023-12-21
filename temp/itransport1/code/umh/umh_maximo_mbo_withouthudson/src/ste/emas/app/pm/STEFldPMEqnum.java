

/**
 *
 * @author  adji
 */
 
package ste.emas.app.pm;

import java.rmi.RemoteException;
import psdi.app.pm.FldPMEqnum;
import psdi.mbo.*;
import psdi.util.MXException;

public class STEFldPMEqnum extends FldPMEqnum
{

	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 09:58:30 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEFldPMEqnum.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 09:58:30  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    public STEFldPMEqnum(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }

    public void validate()
        throws MXException, RemoteException
    {
        getMboValue("EQPT_TYP").setValue(getEquipmentType(getMboValue("eqnum").getString()));
        super.validate();
    }

    protected String getEquipmentType(String s)
        throws MXException, RemoteException
    {
        Mbo mbo = getMboValue().getMbo();
        MboSetRemote mbosetremote = mbo.getMboSet("EQUIPMENT");
        mbosetremote.setWhere("EQNUM = '" + s + "'");
        mbosetremote.reset();
        MboRemote mboremote = mbosetremote.getMbo(0);
        return mboremote.getString("EQPT_TYP");
    }
}