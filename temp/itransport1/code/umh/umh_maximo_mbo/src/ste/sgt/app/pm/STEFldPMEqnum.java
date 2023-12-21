/**
 * 
 * @author adji
 */

package ste.sgt.app.pm;

import java.rmi.RemoteException;

import psdi.app.pm.FldPMEqnum;
import psdi.mbo.Mbo;
import psdi.mbo.MboRemote;
import psdi.mbo.MboSetRemote;
import psdi.mbo.MboValue;
import psdi.util.MXException;

public class STEFldPMEqnum extends FldPMEqnum {

	/*
	 * @Date 15 April 2014
	 */

	public STEFldPMEqnum(MboValue mbovalue) throws MXException {
		super(mbovalue);
	}

	public void validate() throws MXException, RemoteException {
		getMboValue("EQPT_TYP").setValue(getEquipmentType(getMboValue("eqnum").getString()));
		super.validate();
	}

	protected String getEquipmentType(String s) throws MXException, RemoteException {
		Mbo mbo = getMboValue().getMbo();
		MboSetRemote mbosetremote = mbo.getMboSet("EQUIPMENT");
		mbosetremote.setWhere("EQNUM = '" + s + "'");
		mbosetremote.reset();
		MboRemote mboremote = mbosetremote.getMbo(0);
		return mboremote.getString("EQPT_TYP");
	}
}