package ste.umh.app.pm;

import java.rmi.RemoteException;

import psdi.app.pm.PM;
import psdi.app.pm.PMSet;
import psdi.app.pm.PMSetRemote;
import psdi.mbo.HierarchicalMboSetRemote;
import psdi.mbo.Mbo;
import psdi.mbo.MboServerInterface;
import psdi.mbo.MboSet;
import psdi.util.MXException;

public class STEPMSet extends PMSet implements PMSetRemote, HierarchicalMboSetRemote {

	/*
	 * Author : Adji
	 * @CVS $Revision: 1.3 $
	 * @Date Modified $Date: 2005/10/08 10:18:26 $
	 * @Modify By $Author: florence $
	 * @Revision History $Log: STEPMSet.java,v $
	 * @Revision History Revision 1.3 2005/10/08 10:18:26 florence
	 * @Revision History Florence 08102005 : Committed and to be Tagged for RD119_MAX_03_05.
	 * @Revision History Added codes to include Phase 2
	 * @Revision History
	 * @Revision History Revision 1.2 2005/06/22 10:52:33 adji
	 * @Revision History adji20050622 : add in cvs log
	 * @Revision History
	 */

	public STEPMSet(MboServerInterface ms) throws MXException, RemoteException {
		super(ms);
	}

	protected Mbo getMboInstance(MboSet ms) throws MXException, RemoteException {

		String siteID = getUserInfo().getSite();

		if (siteID.trim().equals("EMAS")) {
			return new ste.emas.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("TCS")) {
			return new ste.tcs.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("TLS")) {
			return new ste.tls.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("GLIDE")) {
			return new ste.glide.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("CTE")) {
			return new ste.tuncte.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("UMH")) {
			return new ste.umhsite.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("TSCAN")) {
			return new ste.tscan.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("ITPT")) {
			return new ste.itpt.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("DAS")) {
			return new ste.das.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("JEYES")) {
			return new ste.jeyes.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("PGS")) {
			return new ste.pgs.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("EA")) {
			return new ste.emasart.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("RCS")) {
			return new ste.rcs.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("FCT")) {
			return new ste.tunfort.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("WVT")) {
			return new ste.wvt.app.pm.STEPM(ms);
		} else if (siteID.trim().equals("SGT")) {
			return new ste.sgt.app.pm.STEPM(ms);
		}
		return new PM(ms);

	}

}