package ste.sgt.app.servicecontract;

import java.rmi.RemoteException;

import psdi.app.servicecontract.ServiceContract;
import psdi.app.servicecontract.ServiceContractRemote;
import psdi.mbo.MboSet;
import psdi.server.MXServer;
import psdi.util.MXException;

/**
 * 
 * @author adji
 */

public class STEServiceContract extends ServiceContract implements ServiceContractRemote {

	/*
	 * @Date 15 April 2014
	 */

	public STEServiceContract(MboSet mboset) throws MXException, RemoteException {
		super(mboset);

		isModified = false;
	}

	public void modify() throws MXException, RemoteException {
		if (!isModified) {
			isModified = true;
			setValue("MODIFIED_DT", MXServer.getMXServer().getDate(), 2L);
			setValue("MODIFIED_BY", getUserInfo().getUserName(), 2L);
		}
	}

	protected void save() throws MXException, RemoteException {
		super.save();
	}

	boolean isModified;
}