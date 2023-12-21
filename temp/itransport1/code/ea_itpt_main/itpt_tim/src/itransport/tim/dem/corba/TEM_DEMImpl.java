package itransport.tim.dem.corba;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to implement TEM_DEM interface.</p>

 * @version 1.0
 */

import org.apache.log4j.Logger;

import itransport.structIPCmd;
import itransport.tim.TiHubIPObject;
import itransport.tim.TiHubUserInterface;
import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.visibroker.TiHubVBJUtility;

public class TEM_DEMImpl extends TEM_DEMPOA {
	private static final Logger log = Logger.getLogger(TEM_DEMImpl.class);
	
	/** implement IDL methos ID_AID_Traffic_Alert() */
	// public boolean ID_AID_Traffic_Alert(final structAIDTrafficAlert[] alert_list) {
	// try {
	// TiHubCommon.getErrorLog().write("ID_AID_Traffic_Alert:" + alert_list.length + "records");
	// // update GUI
	// TiHubUserInterface.setTEMCtrlSysTime(TiHubUserInterface.TEM_TA, System.currentTimeMillis());
	// // send to OI Engine
	// if (TiHubCommonCorba.getOIEServer() == null) {
	// TiHubVBJUtility.getOIECorbaServer();
	// }
	// if (TiHubCommonCorba.getOIEServer() == null) {
	// // log.info("get OI Engine CORBA Server not success");
	// TiHubCommon.getErrorLog().write("get OI Engine CORBA Server not success");
	// updateOIECorbaStatus(false);
	// } else {
	// TiHubCommon.getErrorLog().write("start DO_AID_Traffic_Alert");
	// // ST 07/07/2010: AID not used anymore
	// // TiHubCommonCorba.getOIEServer().DO_AID_Traffic_Alert(alert_list);
	// TiHubCommon.getErrorLog().write("end DO_AID_Traffic_Alert");
	// TiHubUserInterface.setInfoConOITime(TiHubUserInterface.TA_OI, System.currentTimeMillis());
	// updateOIECorbaStatus(true);
	// }
	// } catch (final Exception cf) {
	// // cf.printStackTrace();
	// TiHubCommon.getErrorLog().write(cf);
	// TiHubCommonCorba.setOIEServer(null);
	// updateOIECorbaStatus(false);
	// // TiHubCommon.getErrorLog().write("TEM_DEMImpl.ID_AID_Traffic_Alert "+cf.toString());
	// }
	// return true;
	// }

	/** implement IDL ID_IP() method */
	public boolean ID_IP(final int irId, final int ipId, final long genDate, final structIPCmd[] ipList,
			final int glideRelatedIPFlag) {
		try {
			log.info("start ID_IP:" + ipId);
			// upate GUI
			TiHubUserInterface.setTEMCtrlSysTime(TiHubUserInterface.TEM_IP, System.currentTimeMillis());
			// send to OI Engine
			if (TiHubCommonCorba.getOIEServer() == null) {
				TiHubVBJUtility.getOIECorbaServer();
			}
			if (TiHubCommonCorba.getOIEServer() == null) {
				// log.info("get OI Engine CORBA Server not success");
				log.warn("get OI Engine CORBA Server not success");
				updateOIECorbaStatus(false);
			} else {
				log.info("start DO_IP");
				TiHubCommonCorba.getOIEServer().DO_IP(irId, ipId, ipList, glideRelatedIPFlag);
				log.info("end DO_IP");
				TiHubUserInterface.setInfoConOITime(TiHubUserInterface.IP_OI, System.currentTimeMillis());
				updateOIECorbaStatus(true);
			}
			// write to historical database
			// only those with IP_ID>0 will be write to historical database
			if (ipId > 0) {
				TiHubCommon.getIPList().put(new TiHubIPObject(irId, ipId, genDate, ipList));
			}
			// TiHubWriteIPThread mt = new TiHubWriteIPThread(irId,ipId,genDate,ipList);
			// mt.start();
		} catch (final Exception cf) {
			// cf.printStackTrace();
			log.error(cf);
			TiHubCommonCorba.setOIEServer(null);
			updateOIECorbaStatus(false);
			// TiHubCommon.getErrorLog().write("TEM_DEMImpl.ID_IP "+cf.toString());
		}
		log.info("end ID_IP:" + ipId);
		return true;
	}

	/** implement IDL ID_AID_Status() method */
	// public boolean ID_AID_Status(final boolean ewayFlag, final int status) {
	// try {
	// TiHubCommon.getErrorLog().write("ID_AID_Status ewayFlag:" + ewayFlag + " stauts:" + status);
	// // upate GUI
	// if (status == 2)// AID false
	// {// AID false
	// TiHubUserInterface.setAidStatus(false);
	// } else {
	// TiHubUserInterface.setAidStatus(true);
	// }
	// TiHubUserInterface.setTEMCtrlSysTime(TiHubUserInterface.TEM_AID, System.currentTimeMillis());
	// if (ewayFlag) {// expressway
	// if (status == 0) {// AID on
	// TiHubUserInterface.setTemEAIDStatus(true);
	// } else {// AID off
	// TiHubUserInterface.setTemEAIDStatus(false);
	// }
	// TiHubUserInterface.setTEMCtrlSysTime(TiHubUserInterface.TEM_EAID, System.currentTimeMillis());
	// } else {// arterial
	// if (status == 0) {// AID on
	// TiHubUserInterface.setTemAAIDStatus(true);
	// } else {// AID off
	// TiHubUserInterface.setTemAAIDStatus(false);
	// }
	// TiHubUserInterface.setTEMCtrlSysTime(TiHubUserInterface.TEM_AAID, System.currentTimeMillis());
	// }
	// // send to OI Engine
	// if (TiHubCommonCorba.getOIEServer() == null) {
	// TiHubVBJUtility.getOIECorbaServer();
	// }
	// if (TiHubCommonCorba.getOIEServer() == null) {
	// // log.info("get OI Engine CORBA Server not success");
	// TiHubCommon.getErrorLog().write("get OI Engine CORBA Server not success");
	// updateOIECorbaStatus(false);
	// } else {
	// TiHubCommon.getErrorLog().write("start DO_AID_Status ewayFlag");
	// // ST 07/07/2010: AID not used anymore
	// // TiHubCommonCorba.getOIEServer().DO_AID_Status(ewayFlag, status);
	// TiHubCommon.getErrorLog().write("end DO_AID_Status ewayFlag");
	// TiHubUserInterface.setInfoConOITime(TiHubUserInterface.AID_OI, System.currentTimeMillis());
	// updateOIECorbaStatus(true);
	// }
	// } catch (final Exception cf) {
	// // cf.printStackTrace();
	// TiHubCommon.getErrorLog().write(cf);
	// TiHubCommonCorba.setOIEServer(null);
	// updateOIECorbaStatus(false);
	// // TiHubCommon.getErrorLog().write("TEM_DEMImpl.ID_AID_Status "+cf.toString());
	// }
	// // log.info("ID AID Status ewayFlag: "+ewayFlag+" status: "+status);
	// TiHubCommon.getErrorLog().write("end ID_AID_Status");
	// return true;
	// }

	/** update OIE Corba status on the TI-Hub GUI */
	private void updateOIECorbaStatus(final boolean flag) {
		if (TiHubUserInterface.isOieCorbaStatus() != flag) {
			TiHubUserInterface.setOieCorbaStatus(flag);
			TiHubUserInterface.setInfoConOITime(TiHubUserInterface.OI_OI, System.currentTimeMillis());
		}
	}

	public boolean ID_Ping() {
		return true;
	}
}