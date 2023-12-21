// Decompiled by DJ v3.6.6.79 Copyright 2004 Atanas Neshkov Date: 4/15/2005 3:44:13 PM
// Home Page : http://members.fortunecity.com/neshkov/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: FldVendor.java

package ste.sgt.app.servicecontract;

import java.rmi.RemoteException;

import psdi.mbo.CrossOverDomain;
import psdi.mbo.Mbo;
import psdi.mbo.MboRemote;
import psdi.mbo.MboSetRemote;
import psdi.mbo.MboValue;
import psdi.util.MXException;

public class FldVendor extends CrossOverDomain {

	/*
	 * @Date 15 April 2014
	 */

	public FldVendor(MboValue mbovalue) throws MXException {
		super(mbovalue);

		System.out.println("Required? : ste.sgt.app.servicecontract.FldVendor");

		String s = mbovalue.getName();
		String s1 = "company=:" + s;
		if (onlyEnabled()) {
			s1 = s1 + " and disabled = :no";
		}

		setRelationship("companies", s1);
		if (onlyEnabled()) {
			setListCriteria("disabled = :no");
		}
		setErrorMessage("company", "InvalidCompany");
	}

	public boolean onlyEnabled() {
		return true;
	}

	protected String getContactName(String s, String s1) throws MXException, RemoteException {
		Mbo mbo = getMboValue().getMbo();
		MboSetRemote mbosetremote = mbo.getMboSet("serv_comp2");
		mbosetremote.setWhere("CONTACT_ID = '" + s1 + "'");
		mbosetremote.reset();
		MboRemote mboremote = mbosetremote.getMbo(0);
		return mboremote.getString("CONTACT");
	}

	public void validate() throws MXException, RemoteException {
	}
}