package ste.umh.app.failure;

import java.rmi.RemoteException;

import psdi.app.failure.FailureList;
import psdi.app.failure.FailureListSet;
import psdi.app.failure.FailureListSetRemote;
import psdi.mbo.Mbo;
import psdi.mbo.MboServerInterface;
import psdi.mbo.MboSet;
import psdi.util.MXException;

public class STEFailureListSet extends FailureListSet implements FailureListSetRemote {

	/*
	 * Author : Adji
	 * @CVS $Revision: 1.3 $
	 * @Date Modified $Date: 2005/10/08 10:15:54 $
	 * @Modify By $Author: florence $
	 * @Revision History $Log: STEFailureListSet.java,v $
	 * @Revision History Revision 1.3 2005/10/08 10:15:54 florence
	 * @Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
	 * @Revision History Add codes to include Phase 2
	 * @Revision History
	 * @Revision History Revision 1.2 2005/06/22 10:42:10 adji
	 * @Revision History adji20050622 : add in cvs log
	 * @Revision History
	 */

	public STEFailureListSet(MboServerInterface ms) throws MXException, RemoteException {
		super(ms);
	}

	protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException {

		String siteID = getUserInfo().getSite();

		if (siteID.trim().equals("EMAS")) {
			return new ste.emas.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("TCS")) {
			return new ste.tcs.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("TLS")) {
			return new ste.tls.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("GLIDE")) {
			return new ste.glide.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("CTE")) {
			return new ste.tuncte.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("TSCAN")) {
			return new ste.tscan.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("UMH")) {
			return new ste.umhsite.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("ITPT")) {
			return new ste.itpt.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("DAS")) {
			return new ste.das.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("JEYES")) {
			return new ste.jeyes.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("PGS")) {
			return new ste.pgs.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("EA")) {
			return new ste.emasart.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("RCS")) {
			return new ste.rcs.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("FCT")) {
			return new ste.tunfort.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("WVT")) {
			return new ste.wvt.app.failure.STEFailureList(ms);
		} else if (siteID.trim().equals("SGT")) {
			return new ste.sgt.app.failure.STEFailureList(ms);
		}
		return new FailureList(ms);

	}

}