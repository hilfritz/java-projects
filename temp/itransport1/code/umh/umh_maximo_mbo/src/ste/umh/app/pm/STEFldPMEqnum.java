package ste.umh.app.pm;

import java.rmi.RemoteException;

import psdi.app.pm.FldPMEqnum;
import psdi.mbo.Mbo;
import psdi.mbo.MboRemote;
import psdi.mbo.MboSetRemote;
import psdi.mbo.MboValue;
import psdi.util.MXException;

public class STEFldPMEqnum extends FldPMEqnum {

	/*
	 * Author : Adji
	 * @CVS $Revision: 1.2 $
	 * @Date Modified $Date: 2005/06/22 10:52:33 $
	 * @Modify By $Author: adji $
	 * @Revision History $Log: STEFldPMEqnum.java,v $
	 * @Revision History Revision 1.2 2005/06/22 10:52:33 adji
	 * @Revision History adji20050622 : add in cvs log
	 * @Revision History
	 */

	public STEFldPMEqnum(MboValue mbovalue) throws MXException {
		super(mbovalue);
	}

	public void validate() throws MXException, RemoteException {
		String siteID = getMboValue("siteID").getString();

		if (siteID.trim().equals("EMAS")) {
			getMboValue("EQPT_TYP").setValue(getEquipmentType(getMboValue("eqnum").getString()));
		} else if (siteID.trim().equals("TCS")) {
			getMboValue("EQPT_TYP").setValue(getEquipmentType(getMboValue("eqnum").getString()));
		} else if (siteID.trim().equals("SGT")) {
			getMboValue("EQPT_TYP").setValue(getEquipmentType(getMboValue("eqnum").getString()));
		} else if (siteID.trim().equals("TLS")) {

		}

		super.validate();
	}

	protected String getEquipmentType(String eqnum) throws MXException, RemoteException {

		Mbo mbo = getMboValue().getMbo();
		MboSetRemote mbosetremote = mbo.getMboSet("EQUIPMENT");
		mbosetremote.setWhere("EQNUM = '" + eqnum + "'");
		mbosetremote.reset();

		MboRemote mboremote1 = mbosetremote.getMbo(0);

		return mboremote1.getString("EQPT_TYP");

	}

}