package itransport.tem.businessobject;

import java.util.Vector;

import itransport.tem.ime.TEMException;

public class IpTem extends HistActivatedIPCmd {

	public IpTem() throws TEMException {
		super();
		// TODO Auto-generated constructor stub
	}

	public Vector getLPLocks() {
		// TODO Auto-generated method stub
		return new Vector(getLPLocksList());
	}

	public Vector getLUSSigns() {
		// TODO Auto-generated method stub
		return new Vector(getLUSList());
	}

	public Vector getPageCmd() {
		// TODO Auto-generated method stub
		return new Vector(getPageCmdList());
	}

	public Vector getPhoneCmd() {
		// TODO Auto-generated method stub
		return new Vector(getPhoneCmdList());
	}

	public Vector getSPLocks() {
		// TODO Auto-generated method stub
		return new Vector(getSPLocksList());
	}

	public Vector getTEDSigns() {
		// TODO Auto-generated method stub
		return new Vector(getTEDList());
	}

	public Vector getTIDSigns() {
		// TODO Auto-generated method stub
		return new Vector(getTIDList());
	}

	public Vector getTMDSigns() {
		// TODO Auto-generated method stub
		return new Vector(getTMDList());
	}

	public Vector getTSDSigns() {
		// TODO Auto-generated method stub
		return new Vector(getTSDList());
	}

	public Vector getTTDSigns() {
		// TODO Auto-generated method stub
		return new Vector(getTTDList());
	}

}
