package itransport.tim.dem.corba;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to implement OIE_DEM interface.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang DongYun
 * @version 1.0
 */

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.DetectorCountStruct;
import itransport.EMASTrafficMeasure;
import itransport.ERPTrafficMeasure;
import itransport.FgVmsBitmap;
import itransport.JE1TrafficMeasure;
import itransport.KPEMCETrafficMeasure;
import itransport.RegionSADSStruct;
import itransport.STTrafficMeasure;
import itransport.SiteVolStruct;
import itransport.TCSTrafficMeasure;
import itransport.TSTrafficMeasure;
import itransport.Tech_Alarm_GLIDE;
import itransport.UMH_ITPT_WO;
import itransport.structGlideAlarm;
import itransport.structIPCmd;
import itransport.structPartialIR;
import itransport.structPoint;
import itransport.structTEMIR;
import itransport.structalert;
import itransport.structincident;
import itransport.structroadworkreal;
import itransport.ea.CMSInfo;
import itransport.ea.EAAdjustedSpeedData;
import itransport.ea.EATrafficMeasure;
import itransport.ea.PGSInfoData;
import itransport.ea.TravelTime;
import itransport.tim.TiHubActivatedIPObject;
import itransport.tim.TiHubCurrTrafficInfo;
import itransport.tim.TiHubDeleteIRThread;
import itransport.tim.TiHubGLIDEDetectorDataObject;
import itransport.tim.TiHubRemoveIPAPThread;
import itransport.tim.TiHubSendDissRoadOpeningThread;
import itransport.tim.TiHubSendDissRoadRealTimeThread;
import itransport.tim.TiHubSendIncidentObject;
import itransport.tim.TiHubSendingStatusThread;
import itransport.tim.TiHubUserInterface;
import itransport.tim.TiHubVars;
import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.misc.IncidentObject;
import itransport.tim.misc.TiHubCanning;
import itransport.tim.misc.TiHubEaVMSMsg;
import itransport.tim.misc.TiHubTTCalculation;
import itransport.tim.misc.TiHubVMSMsg;
import itransport.tim.utils.TiHubConstant;

public class OIE_DEMImpl extends OIE_DEMPOA {
	private static final Logger log = Logger.getLogger(OIE_DEMImpl.class);
	
	// added by Wang Dongyun on 26/04/2005 for KPE
	private static boolean	KPEStatus_	= false;

	//

	/**
	 * contructor, get KPE status from database added by Wang Dongyun on
	 * 26/04/2005
	 */
	public OIE_DEMImpl() {
		getKPEStatusFromDB();
	}

	/** implement IDL OD_EMAS_Traffic_Measure() method */
	public boolean OD_EMAS_Traffic_Measure(final EMASTrafficMeasure[] traffic) {
		try {
			log.info("OD_EMAS_Traffic_Measure size:" + traffic.length);
			if (traffic.length > 0) {
				TiHubUserInterface.setExtSysTime(TiHubUserInterface.EMAS, System.currentTimeMillis());
				TiHubCurrTrafficInfo.fuseEmasData(traffic);
				// added by Wang DongYun on 2008-09-08 for EMAS logs as the
				// fused data not tally with input data
				for (int i = 0; i < traffic.length; i++) {
					log.info("EMAS:" + new Date(traffic[i].dateTime).toString() + ","
													+ traffic[i].LinkId + "," + traffic[i].AverageSpeed + ","
													+ traffic[i].FlowForAllVehicles + ","
													+ traffic[i].AverageOccupancyRate);
				}

			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_EMAS_Traffic_Measure "+e.toString());
		}
		log.info("OD_EMAS_Traffic_Measure end");
		return true;
	}

	/** implement IDL OD_ST_Traffic_Measure() method */
	public boolean OD_ST_Traffic_Measure(final STTrafficMeasure[] traffic) {
		try {
			log.info("OD_ST_Traffic_Measure size:" + traffic.length);
			if (traffic.length > 0) {
				TiHubUserInterface.setExtSysTime(TiHubUserInterface.ST, System.currentTimeMillis());
				TiHubCurrTrafficInfo.fuseSTData(traffic);
			}
		} catch (final Exception e) {
			log.error(e);
		}
		log.info("OD_ST_Traffic_Measure end");
		return true;
	}

	/**
	 * implement IDL OD_KPE_MCE_Traffic_Measure() method, modified by Wang Dongyun
	 * on 20050118 for KPE
	 */
	public boolean OD_KPE_MCE_Traffic_Measure(final KPEMCETrafficMeasure[] traffic) {
		try {
			log.info("OD_KPE_MCE_Traffic_Measure size:" + traffic.length);
			TiHubUserInterface.setExtSysTime(TiHubUserInterface.KPE_MCE, System.currentTimeMillis());
			TiHubCurrTrafficInfo.fuseKPEData(traffic);

		} catch (final Exception e) {
			log.error(e);
		}

		log.info("OD_KPE_MCE_Traffic_Measure end");
		return true;
	}

	//

	/** implement IDL OD_EMAS_VMS_Message() method */
	public boolean OD_EMAS_VMS_Message(final String eqt_id, final String attr, final String msg) {
		try {
			// log.info("EQT: "+eqt_id+" ATTR: "+attr+" MSG: "+msg);
			log.info("OD_EMAS_VMS_Message EQT: " + eqt_id + " ATTR: " + attr + " MSG: " + msg);
			TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.VMS, System.currentTimeMillis());
			final TiHubVMSMsg temp_vms = new TiHubVMSMsg(System.currentTimeMillis(), eqt_id, attr, msg);
			if (TiHubCommon.isSendDisseminationFlag()) {
				TiHubCurrTrafficInfo.getDissVMSList().put(eqt_id + attr, temp_vms);
			}
			// if (TiHubApp._sendTelecomFlag)
			// {
			// TiHubCurrTrafficInfo._Telecom_VMSList.put(eqt_id + attr,
			// temp_vms);
			// }
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_EMAS_VMS_Message "+e.toString());
		}
		log.info("OD_EMAS_VMS_Message end");
		return true;
	}

	/**
	 * implement IDL OD_KPE_MCE_VMS_Message() method added by Wang Donguyun on
	 * 20050201 for KPE
	 */
	public boolean OD_KPE_MCE_VMS_Message(final String eqt_id, final String attr, final String msg) {
		try {
			log.info("OD_KPE_MCE_VMS_Message EQT: " + eqt_id + " ATTR: " + attr + " MSG: " + msg);
			TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.KVMS, System.currentTimeMillis());
			final TiHubVMSMsg temp_vms = new TiHubVMSMsg(System.currentTimeMillis(), eqt_id, attr, msg);
			if (TiHubCommon.isSendDisseminationFlag() && TiHubConstant.getKPEIRVMSDisplay()) {
				TiHubCurrTrafficInfo.getDissVMSList().put(eqt_id + attr, temp_vms);
			}
		} catch (final Exception e) {
			log.error(e);
		}
		log.info("OD_KPE_MCE_VMS_Message end");
		return true;
	}

	/**
	 * implement IDL OD_St_VMS_Message() method added by Wang Donguyun on
	 * 20061201 for FCT
	 */
	public boolean OD_ST_VMS_Message(final String eqt_id, final String attr, final String msg) {
		try {
			log.info("OD_ST_VMS_Message EQT: " + eqt_id + " ATTR: " + attr + " MSG: " + msg);
			TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.ST_VMS, System.currentTimeMillis());
			final TiHubVMSMsg temp_vms = new TiHubVMSMsg(System.currentTimeMillis(), eqt_id, attr, msg);
			if (TiHubCommon.isSendDisseminationFlag()) {
				TiHubCurrTrafficInfo.getDissVMSList().put(eqt_id + attr, temp_vms);
			}
		} catch (final Exception e) {
			log.error(e);
		}
		log.info("OD_ST_VMS_Message end");
		return true;
	}

	/** implement IDL OD_JE1_Traffic_Measure() method */
	public boolean OD_JE1_Traffic_Measure(final JE1TrafficMeasure[] traffic) {
		try {
			// for (int i=0;i<traffic.length;i++)
			// {
			// log.info("link ID: "+traffic[i].LinkID+" SPEED: "+traffic[i].averageSpeed+" VOL: "+traffic[i].Volume+" OCC: "+traffic[i].Occupancy);
			// }
			// log.info("JEYE Traffic Measure size "+traffic.length);
			// log.info("OD_JE1_Traffic_Measure size:"+traffic.length);
			// TiHubUserInterface.setExtSysTime(TiHubUserInterface.JEYES,
			// System.currentTimeMillis());
			// TiHubCurrTrafficInfo.fuseJeyesData(traffic);
			// //log.info("write histical DB for JE1 traffic measure");
			// TiHubApp._JEYEDataList.put(traffic);
			// TiHubWriteJEYESDataThread t = new
			// TiHubWriteJEYESDataThread(traffic);
			// t.start();
		} catch (final Exception e) {
			// e.printStackTrace();
			// log.error(e);
			// log.info("OIE_DEMImpl.OD_JE1_Traffic_Measure "+e.toString());
		}
		// log.info("OD_JE1_Traffic_Measure end");
		return true;
	}

	/** implement IDL OD_ERP_Traffic_Measure */
	public boolean OD_ERP_Traffic_Measure(final ERPTrafficMeasure[] traffic) {
		try {
			// for (int i=0;i<traffic.length;i++)
			// {
			// log.info("link ID: "+traffic[i].LinkID+" SPEED: "+traffic[i].AverageSpeed+" VOL: "+traffic[i].Volume+" OCC: "+traffic[i].Occupancy);
			// }
			// log.info("ERP Traffic Measure size "+traffic.length);
			log.info("OD_ERP_Traffic_Measure size:" + traffic.length);
			TiHubUserInterface.setExtSysTime(TiHubUserInterface.ERP, System.currentTimeMillis());
			TiHubCurrTrafficInfo.fuseErpData(traffic);
			// log.info("write historical DB for ERP traffic measure");
			TiHubCommon.getERPDataList().put(traffic);
			// TiHubWriteERPDataThread t = new TiHubWriteERPDataThread(traffic);
			// t.start();
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_ERP_Traffic_Measure "+e.toString());
		}
		log.info("OD_ERP_Traffic_Measure end");
		return true;
	}

	/** implement IDL OD_TraffiScan_Traffic_Measure() method */
	public boolean OD_TrafficScan_Traffic_Measure(final TSTrafficMeasure[] traffic) {
		try {
			// for (int i=0;i<traffic.length;i++)
			// {
			// log.info("link ID: "+traffic[i].LinkID+" SPEED: "+traffic[i].Speed);
			// }
			// log.info("TrafficScan Traffic Measure size "+traffic.length);
			log.info("OD_TrafficScan_Traffic_Measure size:" + traffic.length);
			TiHubUserInterface.setExtSysTime(TiHubUserInterface.TrafficScan, System.currentTimeMillis());
			
			// Buffer the traffic measure and fuse it 1 by 1 to prevent Timeout
			TiHubCommon.getTsTrafficMeasureList().put(traffic);
			
			// log.info("write historical DB for TrafficScan traffic measure");
			TiHubCommon.getTSDataList().put(traffic);
			// TiHubWriteTSDataThread t = new TiHubWriteTSDataThread(traffic);
			// t.start();
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_TrafficScan_Traffic_Measure "+e.toString());
		}
		log.info("OD_TrafficScan_Traffic_Measure end");
		return true;
	}

	/** implement IDL OD_GLIDE_DS() method */
	public boolean OD_GLIDE_DS(final RegionSADSStruct ss_info) {
		// Sent by OIM every 5 minutes
		final int size = ss_info.sadsInfo.length;
		int[] saNo = new int[size];
		int[] saDs = new int[size];
		try {
			// log.info("region Name: "+ss_info.RegionName);
			log.info("OD_GLIDE_DS region Name: " + ss_info.RegionName);
			// for (int i=0;i<ss_info.sadsInfo.length;i++)
			// {
			// System.out.print(" sa No: "+ss_info.sadsInfo[i].saNo+" sa DS: "+ss_info.sadsInfo[i].saDs);
			// }
			TiHubUserInterface.setExtSysTime(TiHubUserInterface.GLIDE, System.currentTimeMillis());
			// send degree of saturation to inference module
			if (TiHubCommon.isSendInferenceFlag()) {
				for (int i = 0; i < size; i++) {
					saNo[i] = ss_info.sadsInfo[i].saNo & 0xFF;
					saDs[i] = ss_info.sadsInfo[i].saDs & 0xFF;
				}
				sendTEMGlideDS(System.currentTimeMillis(), ss_info.RegionName, saNo, saDs);
			}
			// save to historical database
			// if (checkGLIDESMDTime(ss_info.RegionName))
			// {
			// log.info("write historical DB for GLIDE SMD data");
			// TiHubApp._GLIDESMDList.put(new
			// TiHubGLIDESMDObject(ss_info.SMDDate,ss_info.RegionName,ss_info.SS_SMD_List));
			// TiHubWriteGLIDESMDThread t = new
			// TiHubWriteGLIDESMDThread(ss_info.SMDDate, ss_info.RegionName,
			// ss_info.SS_SMD_List);
			// t.start();
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_GLIDE_SMD "+e.toString());
		} finally {
			saNo = null;
			saDs = null;
		}
		log.info("OD_GLIDE_DS end");
		return true;
	}

	/** implement IDL OD_GLIDE_DETECTOR_COUNT() method */
	public boolean OD_GLIDE_DETECTOR_COUNT(final long time, final int site_id, final SiteVolStruct[] site_info,
											final DetectorCountStruct[] detector_info) {
		try {
			// for (int i=0;i<site_info.length;i++)
			// {
			// log.info("site ID: "+site_id+" link ID: "+site_info[i].linkId+" link VOL: "+site_info[i].linkVol);
			// for (int j=0;j<site_info[i].detInfo.length;j++)
			// {
			// log.info("det ID: "+site_info[i].detInfo[j].detId+" det VOL: "+site_info[i].detInfo[j].detVol);
			// }
			// }
			// log.info("GLIDE Detector Count size "+site_info.length);
			log.info("OD_GLIDE_DETECTOR_COUNT size:" + site_info.length);
			TiHubUserInterface.setExtSysTime(TiHubUserInterface.GLIDE, System.currentTimeMillis());
			// TiHubCurrTrafficInfo.fuseGlideDetectorData(time, site_info);
			TiHubCurrTrafficInfo.fuseGlideDetectorData(System.currentTimeMillis(), site_info);
			// if (checkGLIDEDetectorTime(site_id))
			// {
			// log.info("write historical DB for GLIDE detector data");
			TiHubCommon.getGLIDEDetectorDataList().put(new TiHubGLIDEDetectorDataObject(time, site_id, detector_info));
			// TiHubWriteGLIDEDetectorDataThread t = new
			// TiHubWriteGLIDEDetectorDataThread(time, site_id, site_info);
			// t.start();
			// }
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_GLIDE_DETECTOR_COUNT "+e.toString());
		}
		log.info("OD_GLIDE_DETECTOR_COUNT end");
		return true;
	}

	/** implement IDL OD_RIMS_RO() method */
	public boolean OD_RIMS_RO(final structincident[] inclist) {
		String[] msg = null;
		try {
			// for (int i=0;i<inclist.length;i++)
			// log.info("end Date: "+inclist[i].edt_date+" road Name: "+inclist[i].road_name+" start Date: "+inclist[i].sdt_date+" Type: "+inclist[i].typ);
			log.info("OD_RIMS_RO size:" + inclist.length);
			// update GUI
			TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.RIMS, System.currentTimeMillis());
			msg = new String[inclist.length];
			// add road opening to web and telecom incident list
			for (int i = 0; i < inclist.length; i++) {
				msg[i] = TiHubCanning.canMsg(inclist[i]);
				// if (TiHubApp._sendWebFlag)
				// {
				// TiHubCurrTrafficInfo._Web_IncidentList.put(inclist[i].num,
				// new IncidentObject(inclist[i], msg[i]));
				// }
				// if (TiHubApp._sendTelecomFlag)
				// {
				// TiHubCurrTrafficInfo._Telecom_IncidentList.put(inclist[i].num,
				// new IncidentObject(inclist[i],
				// msg[i]));
				// }
			}
			// log.info("check flag of send to DISS");
			// start a new thread and send the road opening to the Dissemination
			// Server
			if (TiHubCommon.isSendDisseminationFlag() && TiHubConstant.getSendROToDissem().equals("Y")) {
				// log.info("will start road opening thread");
				final TiHubSendDissRoadOpeningThread t = new TiHubSendDissRoadOpeningThread(inclist, msg, false);
				t.start();
			} else {
				if (TiHubConstant.getSendROToDissem().equals("N")) {
					log.info("SEND_RO_TO_DISSEM is disabled, not sending to Dissem");
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_RIMS_RO "+e.toString());
		}
		log.info("OD_RIMS_RO end");
		return true;
	}

	/** implement IDL OD_RIMS_RO_Planned() method */
	public boolean OD_RIMS_RO_Planned(final structincident[] inclist) {
		String[] msg = null;
		try {
			// for (int i=0;i<inclist.length;i++)
			// log.info("end Date: "+inclist[i].edt_date+" road Name: "+inclist[i].road_name+" start Date: "+inclist[i].sdt_date+" Type: "+inclist[i].typ);
			log.info("OD_RIMS_RO_Planned size:" + inclist.length);
			// update GUI
			TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.RIMS, System.currentTimeMillis());
			msg = new String[inclist.length];
			// can road opening for dissemination server
			for (int i = 0; i < inclist.length; i++) {
				msg[i] = TiHubCanning.canMsg(inclist[i]);
			}
			// log.info("check flag of send to DISS");
			// start a new thread and send the road opening to the Dissemination
			// Server
			if (TiHubCommon.isSendDisseminationFlag() && TiHubConstant.getSendROToDissem().equals("Y")) {
				// log.info("will start road opening thread");
				final TiHubSendDissRoadOpeningThread t = new TiHubSendDissRoadOpeningThread(inclist, msg, true);
				t.start();
			} else {
				if (TiHubConstant.getSendROToDissem().equals("N")) {
					log.info("SEND_RO_TO_DISSEM is disabled, not sending to Dissem");
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_RIMS_RO_Planned "+e.toString());
		}
		return true;
	}

	/** implement IDL OD_Partial_IR_Update() method */
	public boolean OD_Partial_IR_Update(final structPartialIR inc) {
		boolean flag = false;
		try {
			log.info("OD_Partial_IR_Update ID:" + inc.id);
			printIRDetails(inc);
			TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.INC, System.currentTimeMillis());
			flag = updateIncidentAux(inc, false);
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_Partial_IR_Update "+e.toString());
		}
		log.info("OD_Partial_IR_Update end ID:" + inc.id);
		return flag;
	}

	/** implement IDL OD_Partial_IR_Finish() method */
	public boolean OD_Partial_IR_Finish(final structPartialIR inc) {
		// log.info("IR ID: "+inc.id+" is finished");
		log.info("OD_Partial_IR_Finish ID:" + inc.id);
		printIRDetails(inc);
		// remove IR ID from the hash table
		TiHubCommon.getIrIdTable().remove(new Integer(inc.id));
		if (inc.id >= 100000000) {// remove TEM plan & activated plan from hist
									// DB if IR is simulated IR
			new TiHubRemoveIPAPThread(inc.id).start();
		}
		// send to TEM
		if (TiHubCommon.isSendInferenceFlag()) {
			sendTEMIRFinish(inc.id);
		}
		// send to SIM
		if (TiHubCommon.isSendSimulationFlag()) {
			// put into SIM CORBA buffer
			TiHubCommon.getSIMObjectList().put(new Integer(inc.id));
			// sendSIMIRFinish(inc.id);
		}
		log.info("OD_Partial_IR_Finish end ID:" + inc.id);
		return true;
	}

	/** implement IDL OD_Partial_IR_New() method */
	public boolean OD_Partial_IR_New(final structPartialIR inc) {
		boolean flag = false;
		try {
			log.info("OD_Partial_IR_New ID:" + inc.id);
			printIRDetails(inc);
			TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.INC, System.currentTimeMillis());
			flag = updateIncidentAux(inc, true);
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_Partial_IR_New "+e.toString());
		}
		log.info("OD_Partial_IR_New end ID:" + inc.id);
		return flag;
	}

	/** implement IDL OD_GLIDE_Tech_Alarm() method */
	public boolean OD_GLIDE_Tech_Alarm(final Tech_Alarm_GLIDE alarm) {
		String msg = null;

		try {
			// log.info("node ID: "+alarm.node_id+" alarm Type: "+alarm.alarm_type);
			log.info("OD_GLIDE_Tech_Alarm node ID:" + alarm.node_id + " site ID:"
											+ alarm.source_id + " type:" + alarm.alarm_type);
			// update GUI
			TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.ALM, System.currentTimeMillis());
			if (alarm.status.equalsIgnoreCase("closed") && (alarm.clearDate == 0)) {
				alarm.clearDate = System.currentTimeMillis();
			}
			msg = TiHubCanning.canMsg(alarm.detectDate, alarm.clearDate, alarm.alarm_type, alarm.source_id); // can
			// message
			// log.info("canning message: "+msg);
			log.info("canning message:" + msg);
			// add to web server and dissemination server alarm list, set ID to
			// "GL"+NODE_ID
			final String temp_id = "GL" + alarm.node_id;
			if (TiHubCommon.isSendWebFlag()) {
				final structalert alert = new structalert(	temp_id,
															getDate(alarm.detectDate),
															getTime(alarm.detectDate),
															getDate(alarm.clearDate),
															getTime(alarm.clearDate),
															"",
															0,
															alarm.node_id,
															(byte) alarm.alarm_type);
				if (TiHubCurrTrafficInfo.getWebAlarmList().containsKey(temp_id))// same
																				// alarm
				{
					TiHubCurrTrafficInfo.getWebAlarmList().remove(temp_id);
					log.info("Duplicated, remove this alarm for Web, site ID:" + alarm.source_id);
				}
				TiHubCurrTrafficInfo.getWebAlarmList().put(temp_id, new IncidentObject(alert, msg));
			}

			if (TiHubCommon.isSendDisseminationFlag()) {
				final structGlideAlarm alert = new structGlideAlarm(temp_id,
																	alarm.node_id,
																	alarm.detectDate,
																	alarm.clearDate,
																	alarm.alarm_type);
				if (TiHubCurrTrafficInfo.getDissAlarmList().containsKey(temp_id)) {// same
																					// alarm
					TiHubCurrTrafficInfo.getDissAlarmList().remove(temp_id);
					log.info("Duplicated, remove this alarm for Diss,site ID:" + alarm.source_id);
				}
				TiHubCurrTrafficInfo.getDissAlarmList().put(temp_id, new IncidentObject(alert, msg));
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_GLIDE_Tech_Alarm "+e.toString());
		}
		log.info("OD_GLIDE_Tech_Alarm end");
		return true;
	}

	/**
	 * implement IDL OD_UMH_WO() method modified by Wang Dongyun on 20050114 for
	 * UMH
	 */
	public boolean OD_UMH_WO(final UMH_ITPT_WO wo, final int siteId, final int nodeId) {
		// commented by Wang Dongyun on 28/12/2005 as requested by LTA
		// String msg = null;
		// byte alarm_type = 0;
		// long close_time = 0l;
		//
		// try
		// {
		// log.info("OD_UMH_WO node ID:"+nodeId+" site ID:"+siteId);
		// if (siteId==-1)
		// {
		// log.info("node ID: "+nodeId+
		// " site ID: "+siteId);
		// return true;
		// }
		// if (wo.Problem_Occurred_Time==0)
		// {
		// log.info("node ID: "+nodeId+
		// " site ID: "+siteId+" no problem occur time, ignore");
		// return true;
		// }
		// if (!wo.Status.equalsIgnoreCase("CAN") &&
		// !wo.Status.equalsIgnoreCase("CLOSE") && wo.Problem_Occurred_Time <
		// (System.currentTimeMillis() - 60*60*1000))
		// {//problem occured one hour before and status is not close or cancel
		// log.info("node ID: "+nodeId+
		// " site ID: "+siteId+" Status: "+wo.Status+" problem occurred one hour before("+new
		// Date(wo.Problem_Occurred_Time).toString()+"), ignore");
		// return true;
		// }
		// //update GUI
		// TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.ALM,
		// System.currentTimeMillis());
		// if (wo.Problem_Code.equalsIgnoreCase("BO"))
		// {
		// alarm_type = TiHubVars.BLACKOUT;
		// }
		// else if (wo.Problem_Code.equalsIgnoreCase("FY"))
		// {
		// alarm_type = TiHubVars.FLASHINGYELLOW;
		// }
		// else
		// {
		// return true;
		// }
		// if (wo.Status.equalsIgnoreCase("CLOSE") ||
		// wo.Status.equalsIgnoreCase("CAN")) //alarm over
		// {
		// close_time = wo.Status_Time;
		// }
		// msg = TiHubCanning.canMsg(wo.Problem_Occurred_Time, close_time,
		// alarm_type, siteId); //can message
		// log.info("canning message:"+msg);
		// //add to web server and dissemination server alarm list, set ID to
		// "GL"+NODE_ID
		// String temp_id = "GL" + nodeId;
		// if (TiHubApp._sendWebFlag)
		// {
		// structalert alert = new structalert(temp_id,
		// getDate(wo.Problem_Occurred_Time),
		// getTime(wo.Problem_Occurred_Time), getDate(close_time),
		// getTime(close_time),
		// "", 0, nodeId, alarm_type);
		// if (TiHubCurrTrafficInfo._Web_AlarmList.containsKey(temp_id)) //same
		// alarm
		// {
		// structalert temp_alert =
		// ((IncidentObject)TiHubCurrTrafficInfo._Web_AlarmList.get(temp_id)).getAlert();
		// if (((temp_alert.e_date!=0) && (alert.e_date!=0)) ||
		// ((temp_alert.e_date==0) && (alert.e_date==0))) //both
		// alarm open or close
		// {
		// //replace with the latest one
		// TiHubCurrTrafficInfo._Web_AlarmList.remove(temp_id);
		// TiHubCurrTrafficInfo._Web_AlarmList.put(temp_id, new
		// IncidentObject(alert, msg));
		// log.info("Duplicate alarm for Web, site ID:"+siteId);
		// }
		// else //open and close, or close and open, just remove it
		// {
		// TiHubCurrTrafficInfo._Web_AlarmList.remove(temp_id);
		// log.info("Remove this alarm for Web, site ID:"+siteId);
		// }
		// }
		// else
		// {
		// TiHubCurrTrafficInfo._Web_AlarmList.put(temp_id, new
		// IncidentObject(alert, msg));
		// }
		// }
		// if (TiHubApp._sendDisseminationFlag)
		// {
		// structGlideAlarm alarm = new structGlideAlarm(temp_id, nodeId,
		// wo.Problem_Occurred_Time, close_time, alarm_type);
		// if (TiHubCurrTrafficInfo._Diss_AlarmList.containsKey(temp_id))//same
		// alarm
		// {
		// structGlideAlarm temp_alarm =
		// ((IncidentObject)TiHubCurrTrafficInfo._Diss_AlarmList.get(temp_id)).getGlideAlarm();
		// if (((temp_alarm.end_date!=0) && (alarm.end_date!=0)) ||
		// ((temp_alarm.end_date==0) && (alarm.end_date==0)))
		// //both alarm open or close
		// {
		// //replace with the latest one
		// TiHubCurrTrafficInfo._Diss_AlarmList.remove(temp_id);
		// TiHubCurrTrafficInfo._Diss_AlarmList.put(temp_id, new
		// IncidentObject(alarm, msg));
		// log.info("Duplicate alarm for Diss, site ID:"+siteId);
		// }
		// else
		// {//close and open, or open and close, just remove it
		// TiHubCurrTrafficInfo._Diss_AlarmList.remove(temp_id);
		// log.info("Remove this alarm for Diss, site ID:"+siteId);
		// }
		// }
		// else
		// {
		// TiHubCurrTrafficInfo._Diss_AlarmList.put(temp_id, new
		// IncidentObject(alarm, msg));
		// }
		// }
		// }
		// catch(Exception e)
		// {
		// log.error(e);
		// }
		// log.info("OD_UMH_WO end node ID:"+nodeId+" site ID:"+siteId);
		return true;
	}

	//

	/** this method not in use any more */
	// commentd by Wang Dongyun on 05/04/2006 as TSM removed
	/*
	 * public boolean OD_TSM_Fault(TSMFault fault, int siteId, int nodeId) {
	 * String msg = null; byte type = 0; try {
	 * //log.info("node ID: "+nodeId+ " site ID: "+siteId);
	 * log.info("OD_TSM_Fault node ID:"+nodeId+
	 * " site ID: "+siteId); if (siteId==-1) {
	 * log.info("node ID: "+nodeId+ " site ID: "+siteId);
	 * return true; } //update GUI
	 * TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.ALM,
	 * System.currentTimeMillis()); if (fault.status.equalsIgnoreCase("closed")
	 * && fault.clearDate==0) { fault.clearDate = System.currentTimeMillis(); }
	 * for (int i=0;i<fault.detail.length;i++) { if
	 * (fault.detail[i].fault_type.equalsIgnoreCase("BO")) { type =
	 * TiHubVars.BLACKOUT; break; } else if
	 * (fault.detail[i].fault_type.equalsIgnoreCase("FY")) { type =
	 * TiHubVars.FLASHINGYELLOW; break; } } msg =
	 * TiHubCanning.canMsg(fault.rpt_time,fault.clearDate,type,siteId); //can
	 * message //log.info("canning message: "+msg);
	 * log.info("canning message: "+msg); //add to web
	 * server and dissemination server alarm list, set alarm ID to "GL"+NODE_ID
	 * String temp_id = "GL" + nodeId; //log.info("alarm ID: " +
	 * temp_id); structalert alert = new structalert(temp_id,
	 * getDate(fault.rpt_time), getTime(fault.rpt_time),
	 * getDate(fault.clearDate), getTime(fault.clearDate), "", 0, nodeId, type);
	 * if (TiHubApp._sendWebFlag) { if
	 * (TiHubCurrTrafficInfo._Web_AlarmList.containsKey(temp_id)) {
	 * TiHubCurrTrafficInfo._Web_AlarmList.remove(temp_id); } else {
	 * TiHubCurrTrafficInfo._Web_AlarmList.put(temp_id, new
	 * IncidentObject(alert, msg)); } } // if (TiHubApp._sendTelecomFlag) // {
	 * // if (TiHubCurrTrafficInfo._Telecom_AlarmList.containsKey(temp_id)) // {
	 * // TiHubCurrTrafficInfo._Telecom_AlarmList.remove(temp_id); // } // else
	 * // { // TiHubCurrTrafficInfo._Telecom_AlarmList.put(temp_id, new
	 * IncidentObject(alert, msg)); // } // } if
	 * (TiHubApp._sendDisseminationFlag) {
	 * if(TiHubCurrTrafficInfo._Diss_AlarmList.containsKey(temp_id)) {
	 * TiHubCurrTrafficInfo._Diss_AlarmList.remove(temp_id); } else {
	 * TiHubCurrTrafficInfo._Diss_AlarmList.put(temp_id, new IncidentObject(new
	 * structGlideAlarm(temp_id, nodeId, fault.rpt_time, fault.clearDate, type),
	 * msg)); } } } catch(Exception e) { //e.printStackTrace();
	 * log.error(e);
	 * //log.info("OIE_DEMImpl.OD_TSM_Fault "
	 * +e.toString()); } return true; }
	 */

	/** implement IDL OD_Activated_IP() method */
	public boolean OD_Activated_IP(final int ir_id, final int ap_id, final long activated_date,
									final structIPCmd[] ap_list) {
		try {
			log.info("OD_Activated_IP:" + ir_id + "," + ap_id);
			// log.info("ir ID: "+ir_id+" ap ID: "+ap_id);
			// for (int i=0;i<ap_list.length;i++)
			// log.info("cmd ID: "+ap_list[i].cmd_id+" cmd Parameter: "+ap_list[i].cmd_parameter_list+" cmd Status: "+ap_list[i].cmd_status+" Ope Status: "+ap_list[i].eqt_ope_status+" ctrl Type: "+ap_list[i].eqt_ctrl_type+" eqt ID: "+ap_list[i].eqt_site_id+" sys ID: "+ap_list[i].sys_id);
			// display on GUI
			TiHubUserInterface.setOICtrlSysTime(TiHubUserInterface.OI_ACTION, System.currentTimeMillis());
			// send to inference module
			if (TiHubCommon.isSendInferenceFlag()) {
				if (TiHubCommonCorba.getTEMServer() == null) { // get TEM CORBA
																// Server not
																// success
					// log.info("get TEM CORBA Server not success");
					log.warn("get TEM CORBA Server not success");
					updateTEMCorbaStatus(false);
				} else { // get TEM CORBA Server success
					try {
						log.info("start DI_Activated_IP:" + ir_id + "," + ap_id);
						TiHubCommonCorba.getTEMServer().DI_Activated_IP(ir_id, ap_id, activated_date, ap_list);
						log.info("end DI_Activated_IP:" + ir_id + "," + ap_id);
						TiHubUserInterface.setInfoConTEMTime(TiHubUserInterface.IP_TEM, System.currentTimeMillis());
						updateTEMCorbaStatus(true);
					} catch (final Exception ce) {
						TiHubCommonCorba.setTEMServer(null);
						updateTEMCorbaStatus(false);
						// ce.printStackTrace();
						log.error(ce);
						// log.info("OIE_DEMImpl.OD_Activated_IP(send to TEM) "
						// + ce.toString());
					}
				}
			}
			// send to simulation module
			if (TiHubCommon.isSendSimulationFlag()) {
				// put activated IP to SIM buffer
				TiHubCommon.getSIMObjectList().put(new TiHubActivatedIPObject(ir_id, ap_id, activated_date, ap_list));
				// if (TiHubCommonCorba.getSIMServer() == null)
				// { //get SIM CORBA Server
				// log.info("get SIM CORBA Server not success");
				// updateSIMCorbaStatus(false);
				// }
				// else
				// { //get SIM CORBA Server success
				// try
				// {
				// log.info("start DS_Activated_IP:"+ir_id);
				// TiHubCommonCorba.getSIMServer().DS_Activated_IP(ir_id, ap_id,
				// activated_date, ap_list);
				// log.info("end DS_Activated_IP:"+ir_id);
				// TiHubUserInterface.setInfoConSIMTime(TiHubUserInterface.IP_SIM,
				// System.currentTimeMillis());
				// updateSIMCorbaStatus(true);
				// }
				// catch (Exception ce)
				// {
				// TiHubCommonCorba.getSIMServer() = null;
				// updateSIMCorbaStatus(false);
				// log.info(ce);
				// }
				// }
			}
			// write to historical database
			// log.info("write historical DB for activated IP");
			TiHubCommon.getActivatedIPList().put(new TiHubActivatedIPObject(ir_id, ap_id, activated_date, ap_list));
			// TiHubWriteActivatedIPThread mt = new
			// TiHubWriteActivatedIPThread(ir_id,ap_id,activated_date,ap_list);
			// mt.start();
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_Activated_IP "+e.toString());
		}
		log.info("OD_Activated_IP end:" + ir_id + "," + ap_id);
		return true;
	}

	/**
	 * implement IDL OD_Activated_IP_ACK() method modified by Wang Dongyun on
	 * 20050119 for KPE
	 */
	// public boolean OD_Activated_IP_ACK(int ir_id, int ap_id, String ack)
	// {
	// try
	// {
	// log.info("OD_Activated_IP_ACK:"+ir_id+","+ap_id+","+ack);
	// TiHubUserInterface.setOICtrlSysTime(TiHubUserInterface.OI_ACTION,
	// System.currentTimeMillis());
	// //update historical database
	// TiHubApp._KPEAPAckList.put(new TiHubKPEAPAckObject(ir_id,ap_id,ack));
	// }
	// catch(Exception e)
	// {
	// log.error(e);
	// }
	// log.info("OD_Activated_IP_ACK end");
	// return true;
	// }

	// added by Wang Dongyun on 20050201 for KPE
	/*
	 * public boolean OD_KPE_Link_Status(boolean status) {
	 * log.info("OD_KPE_Link_Status:"+status);
	 * 
	 * Thread d = new Thread(new Runnable() { public void run() { //send KPE
	 * link status to dissemination server if (TiHubApp._sendDisseminationFlag)
	 * { int nTry = 0; while (nTry < 2) { if (TiHubCommonCorba.getDISSServer()
	 * == null) { TiHubVBJUtility.getDISSCorbaServer(); } if
	 * (TiHubCommonCorba.getDISSServer() == null) {
	 * TiHubCommon.getErrorLog().write
	 * ("get Dissemination CORBA Server not success"); nTry++; try {
	 * Thread.sleep(5000); } catch(Exception timeout) {} } else { try {
	 * log.info("start DD_KPE_Link_Status");
	 * //TiHubCommonCorba.getDISSServer().DD_KPE_Link_Status(status);
	 * log.info("end DD_KPE_Link_Status"); nTry = 2; }
	 * catch (Exception cf) { log.info(cf);
	 * TiHubCommonCorba.getDISSServer() = null; nTry++; try {
	 * Thread.sleep(5000); } catch(Exception timeout) {} } } } } //send KPE link
	 * status to web server if (TiHubApp._sendWebFlag) { if
	 * (TiHubCommon.getWebServerTrafInfoCons()==null) {
	 * TiHubCommon.getWebServerTrafInfoCons() = new
	 * WebServerTrafInfoCons[TiHubConstant.getNoWebServer()]; } for (int i = 0;
	 * i < TiHubCommon.getWebServerTrafInfoCons().length; i++) { int nTry = 0;
	 * while (nTry <2 ) { if (TiHubCommon.getWebServerTrafInfoCons()[i] == null)
	 * { TiHubVBJUtility.getWebCorbaServer(i); } if
	 * (TiHubCommon.getWebServerTrafInfoCons()[i] == null) {
	 * log.info("get Web server " + i +
	 * " CORBA Server not success"); nTry++; try { Thread.sleep(5000); }
	 * catch(Exception timeout) {} } else { try {
	 * log.info("start DW_KPE_Link_Status");
	 * //TiHubCommon.getWebServerTrafInfoCons().DD_KPE_Link_Status(status);
	 * log.info("end DW_KPE_Link_Status"); nTry = 2; }
	 * catch (Exception cf) { log.info(cf);
	 * TiHubCommon.getWebServerTrafInfoCons()[i] = null; nTry++; try {
	 * Thread.sleep(5000); } catch(Exception timeout) {} } } } } } } });
	 * d.start();
	 * 
	 * log.info("OD_KPE_Link_Status end"); return true; }
	 * //
	 */

	/** implement IDL OD_JE3_Map_Upload_Notification() method */
	public boolean OD_JE3_Map_Upload_Notification(final String[] shape_file) {
		try {
			log.info("OD_JE3_Map_Upload_Notification size:" + shape_file.length);
			// D04|SHAPE_FILE_NAME={filename1,filename2}|;
			String str = "D04|SHAPE_FILE_NAME={";
			for (int i = 0; i < shape_file.length; i++) {
				str += shape_file[i] + ",";
			}
			str = str.substring(0, str.length() - 1) + "}|";
			TiHubCommon.getSocketMsg().put(str);
			str = null;
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_JE3_Map_Upload_Notification "+e.toString());
		}
		log.info("OD_JE3_Map_Upload_Notification end");
		return true;
	}

	/** implement IDL OD_RIMS_Map_Ready() method */
	public boolean OD_RIMS_Map_Ready(final structPoint[] points, final String[] layer_name, final String transmit_date) {
		// log.info("received OD_RIMS_Map_Ready");
		log.info("OD_RIMS_Map_Ready");
		String mStr = "D03|";
		try {
			// TRANSMIT_DATE=20/12/2002\n
			// process layer names
			if (layer_name.length != 0) { // no layer
				mStr += "NUM_LYR=" + layer_name.length + "|"; // case 2
				// process layer name
				if (!layer_name[0].equalsIgnoreCase("")) // case 3 or 5
				{
					mStr += "LYR_NAME={";
					for (int i = 0; i < layer_name.length; i++) {
						mStr += layer_name[i] + ",";
					}
					mStr = mStr.substring(0, mStr.length() - 1) + "}|";
				}
				// process points
				if (points.length != 0) // case 4 or 5
				{ // has areas
					mStr += "AREA={";
					for (int i = 0; i < points.length; i++) {
						mStr += "(" + Double.toString(points[i].x_coor) + "," + Double.toString(points[i].y_corr)
								+ "),";
					}
					mStr = mStr.substring(0, mStr.length() - 1) + "}|";
				}
			}
			mStr += "TRANSMIT_DATE=" + transmit_date; // case 1
			// log.info(mStr);
			TiHubCommon.getSocketMsg().put(mStr);
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_RIMS_Map_Ready "+e.toString());
		}
		mStr = null;
		log.info("OD_RIMS_Map_Ready end");
		return true;
	}

	/** implement IDL OD_RIMS_Map_Upload_Adhoc_Req_Ack() method */
	public boolean OD_RIMS_Map_Upload_Adhoc_Req_Ack(final int msg_type) {
		log.info("OD_RIMS_Map_Upload_Adhoc_Req_Ack");
		TiHubCommon.getSocketMsg().put("D02|MSG_TYPE=" + msg_type);
		log.info("OD_RIMS_Map_Upload_Adhoc_Req_Ack end");
		return true;
	}

	/** implement IDL OD_Need_IP() method */
	public boolean OD_Need_IP(final boolean flag) {
		boolean ret = false;
		try {
			// log.info("Request IP: "+flag);
			log.info("OD_Need_IP:" + flag);
			TiHubUserInterface.setIpReqStatus(flag);
			TiHubUserInterface.setOICtrlSysTime(TiHubUserInterface.OI_REQIP, System.currentTimeMillis());
			if (TiHubCommon.isSendInferenceFlag()) {
				if (TiHubCommonCorba.getTEMServer() == null) { // get TEM CORBA
																// Server not
																// success
					// log.info("get TEM CORBA Server not success");
					log.warn("get TEM CORBA Server not success");
					updateTEMCorbaStatus(false);
				} else { // get TEM CORBA Server success
					try {
						log.info("start DI_Need_IP");
						TiHubCommonCorba.getTEMServer().DI_Need_IP(flag);
						log.info("end DI_Need_IP");
						updateTEMCorbaStatus(true);
						ret = true;
					} catch (final Exception ce) {
						ret = false;
						// ce.printStackTrace();
						log.error(ce);
						TiHubCommonCorba.setTEMServer(null);
						updateTEMCorbaStatus(false);
						// log.info("OIE_DEMImpl.OD_SystemStatus (send to TEM) "
						// +
						// ce.toString());
					}
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_Need_IP "+e.toString());
		}
		log.info("OD_Need_IP end");
		return ret;
	}

	/** implement IDL OD_Get_AID() method */
	public int OD_Get_AID_Status(final boolean ewayFlag) {
		int retval = 3;
		try {
			log.info("OD_Get_AID_Status:" + ewayFlag);
			// update GUI
			// TiHubUserInterface.setOICtrlSysTime(TiHubUserInterface.OI_AID_REQ,
			// System.currentTimeMillis());
			if (TiHubCommon.isSendInferenceFlag()) {
				if (TiHubCommonCorba.getTEMServer() == null) { // get TEM CORBA
																// Server not
																// success
					// log.info("get TEM CORBA Server not success");
					log.warn("get TEM CORBA Server not success");
					updateTEMCorbaStatus(false);
				} else { // get TEM CORBA Server success
					try {
						log.info("start DI_Get_AID_Status");
						// ST: AID is not used anymore
						// return default value (1 = status off)
						// retval =
						// TiHubCommonCorba.getTEMServer().DI_Get_AID_Status(ewayFlag);
						retval = 1;
						log.info("end DI_Get_AID_Status");
						// TiHubUserInterface.setInfoConTEMTime(TiHubUserInterface.AID_TEM,
						// System.currentTimeMillis());
						updateTEMCorbaStatus(true);
					} catch (final Exception ce) {
						retval = 3;
						// ce.printStackTrace();
						log.error(ce);
						TiHubCommonCorba.setTEMServer(null);
						updateTEMCorbaStatus(false);
						// log.info("OIE_DEMImpl.OD_Get_AID_Status (send to TEM) "
						// +
						// ce.toString());
					}
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_SystemStatus "+e.toString());
		}
		// log.info("OD Get_AID ewayFlag is: "+ewayFlag+" return value: "+retval);
		log.info("OD_Get_AID_Status end");
		return retval;
	}

	/** implement IDL OD_Set_AID_Status() method */
	public int OD_Set_AID_Status(final boolean ewayFlag, final boolean status) {
		int retval = 3;
		try {
			log.info("OD_Set_AID_Status:" + ewayFlag + "," + status);
			// update GUI
			TiHubUserInterface.setOICtrlSysTime(TiHubUserInterface.OI_AID_SET, System.currentTimeMillis());
			if (TiHubCommon.isSendInferenceFlag()) {
				if (TiHubCommonCorba.getTEMServer() == null) { // get TEM CORBA
																// Server not
																// success
					// log.info("get TEM CORBA Server not success");
					log.warn("get TEM CORBA Server not success");
					updateTEMCorbaStatus(false);
				} else { // get TEM CORBA Server success
					try {
						log.info("start DI_Set_AID_Status");
						// ST: AID not used anymore
						// set the default value to 2 (no change)
						// retval =
						// TiHubCommonCorba.getTEMServer().DI_Set_AID_Status(ewayFlag,
						// status);
						retval = 2;
						log.info("end DI_Set_AID_Status");
						if (retval == 0) { // set success
							if (ewayFlag) {
								TiHubUserInterface.setEAIDStatus(status);
								TiHubUserInterface.setInfoConTEMTime(TiHubUserInterface.EAID_TEM,
										System.currentTimeMillis());
							} else {
								TiHubUserInterface.setAAIDStatus(status);
								TiHubUserInterface.setInfoConTEMTime(TiHubUserInterface.AAID_TEM,
										System.currentTimeMillis());
							}
						}
						updateTEMCorbaStatus(true);
					} catch (final Exception ce) {
						retval = 3;
						// ce.printStackTrace();
						log.error(ce);
						TiHubCommonCorba.setTEMServer(null);
						updateTEMCorbaStatus(false);
						// log.info("OIE_DEMImpl.OD_Set_AID_Status (send to TEM) "
						// +
						// ce.toString());
					}
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_SystemStatus "+e.toString());
		}
		// log.info("OD Set AID ewayFlag is: "+ewayFlag+" status: "+status+
		// "return value: "+retval);
		log.info("OD_Set_AID_Status end");
		return retval;
	}

	/**
	 * implement IDL OD_SystemStatus() method for KPE currently
	 */
	public boolean OD_SystemStatus(final String sys_id, final boolean flag) {
		try {
			log.info("OD_SystemStatus, system: " + sys_id + " status: " + flag);
			if (sys_id.equalsIgnoreCase("KPE/MCE") || sys_id.equalsIgnoreCase("KPEI/MCEI")) {
				setKPEStatus_(flag);
				// update GUI
				TiHubUserInterface.setOICtrlSysTime(TiHubUserInterface.OI_EXTSTATUS, System.currentTimeMillis());
				new TiHubSendingStatusThread(sys_id, flag).start();
			}
		} catch (final Exception e) {
			log.error("OIE_DEMImpl.OD_SystemStatus", e);
		}
		log.info("OD_SystemStatus end");
		return true;
	}

	/** implement IDL OD_Ping() method */
	public int OD_Ping() {
		if (!TiHubUserInterface.isTemCorbaStatus() && !TiHubUserInterface.isSimCorbaStatus()) {
			return 0;
		} else if (!TiHubUserInterface.isTemCorbaStatus() && TiHubUserInterface.isSimCorbaStatus()) {
			return 1;
		} else if (TiHubUserInterface.isTemCorbaStatus() && !TiHubUserInterface.isSimCorbaStatus()) {
			return 2;
		} else {
			return 3;
		}
	}

	/** implement IDL OD_IP_Manual() method */
	public int OD_IP_Manual(final boolean manual, final int irID) {
		int ret = -1;
		try {
			// log.info("IP Manual: "+ irID);
			log.info("OD_IP_Manual:" + manual + "," + irID);
			if (TiHubCommon.isSendInferenceFlag()) {
				if (TiHubCommonCorba.getTEMServer() == null) { // get TEM CORBA
																// Server not
																// success
					// log.info("get TEM CORBA Server not success");
					log.warn("get TEM CORBA Server not success");
					updateTEMCorbaStatus(false);
				} else { // get TEM CORBA Server success
					try {
						log.info("start DI_IP_Manual:" + manual + "," + irID);
						ret = TiHubCommonCorba.getTEMServer().DI_IP_Manual(manual, irID);
						log.info("end DI_IP_Manual:" + manual + "," + irID);
						updateTEMCorbaStatus(true);
					} catch (final Exception ce) {
						ret = -1;
						// ce.printStackTrace();
						log.error(ce);
						TiHubCommonCorba.setTEMServer(null);
						updateTEMCorbaStatus(false);
						// log.info("OIE_DEMImpl.OD_SystemStatus (send to TEM) "
						// +
						// ce.toString());
					}
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_SystemStatus "+e.toString());
		}
		log.info("OD_IP_Manual end");
		return ret;
	}

	public boolean OD_Delete_IR(final int ir_id) {
		try {
			log.info("OD_Delete_IR:" + ir_id);
			new TiHubDeleteIRThread(ir_id).start();
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_Partial_IR_New "+e.toString());
		}
		log.info("OD_Delete_IR end ID:" + ir_id);
		return true;
	}

	/** process IR based on the flag */
	private boolean updateIncidentAux(final structPartialIR inc, final boolean flag) {
		boolean flag1 = true;
		try {
			// log.info("ir ID: "+inc.id+" ir Type: "+inc.type+" road Name: "+inc.road_name+" Dir: "+inc.dir+" up Point: "+inc.up_point+" dn Point: "+inc.dn_point+" congt Status: "+inc.congt_status+" q End: "+inc.q_end_point);
			// log.info("IP REQ Status:"+TiHubUserInterface.IP_REQ_status_);
			log.info("ir ID:" + inc.id + " IP_REQ_Status: " + TiHubUserInterface.isIpReqStatus()
											+ " req_ip: " + inc.req_ip + " simulated_flag: " + inc.simulate_flag
											+ " verification_status: " + inc.veri_state);
			if (TiHubUserInterface.isIpReqStatus() && (inc.veri_state != 0) && inc.req_ip
				&& TiHubCommon.isSendInferenceFlag()) // amended
			// on
			// 20090506
			// for
			// only
			// not
			// notified
			// IR
			// will
			// sent
			// to
			// TEM,
			// MJR
			// #134
			{ // need send this incident to TEM
				structTEMIR tem_ir = null;
				// for KPE entrance/exit, the road name must change to
				// i-transport road name (stored in up_node_desc
				// field) for TEM
				if (inc.road_name.equalsIgnoreCase("KPE") && (inc.loc_code != TiHubVars.CARRIAGEWAY)
					&& (inc.up_node_desc.length() > 0)) {
					tem_ir = new structTEMIR(	inc.id,
												inc.type,
												inc.sdt_date,
												inc.edt_date,
												inc.dir,
												inc.up_node_desc,
												inc.up_point,
												inc.dn_point,
												inc.up_node_id,
												inc.dn_node_id,
												inc.up_site_id,
												inc.dn_site_id,
												inc.loc_type,
												inc.loc_code,
												inc.loc_detail,
												inc.veri_state,
												inc.lane_blockage,
												inc.cause,
												inc.congt_status,
												inc.congt_sdt_date,
												inc.congt_end_date,
												inc.q_end_point,
												inc.time_of_removal,
												inc.type_detail,
												inc.display_link_id,
												inc.nb_of_veh,
												inc.important);
				} else {
					tem_ir = new structTEMIR(	inc.id,
												inc.type,
												inc.sdt_date,
												inc.edt_date,
												inc.dir,
												inc.road_name,
												inc.up_point,
												inc.dn_point,
												inc.up_node_id,
												inc.dn_node_id,
												inc.up_site_id,
												inc.dn_site_id,
												inc.loc_type,
												inc.loc_code,
												inc.loc_detail,
												inc.veri_state,
												inc.lane_blockage,
												inc.cause,
												inc.congt_status,
												inc.congt_sdt_date,
												inc.congt_end_date,
												inc.q_end_point,
												inc.time_of_removal,
												inc.type_detail,
												inc.display_link_id,
												inc.nb_of_veh,
												inc.important);
				}
				flag1 = sendTEMIncident(tem_ir, flag);
			}
			// new TiHubSendIncidentThread(inc,flag).start();
			if (inc.veri_state != 4) {// incident is not over
				TiHubCommon.getSendIncidentList().put(new TiHubSendIncidentObject(inc, flag));
			} else {// incident is over
				if (!(TiHubCommon.getIrIdTable().containsKey(new Integer(inc.id)))) {// first
																						// time
																						// over
					TiHubCommon.getIrIdTable().put(new Integer(inc.id), new Integer(0));
					TiHubCommon.getSendIncidentList().put(new TiHubSendIncidentObject(inc, flag));
				}
			}
			// if (inc.veri_state!=4)
			// {//incident is not over
			// TiHubApp._IR_ID_Table.put(new Integer(inc.id),new Integer(0));
			// TiHubCommon.getSendIncidentList().put(new
			// TiHubSendIncidentObject(inc, flag));
			// }
			// else
			// {//incident is over
			// if (TiHubApp._IR_ID_Table.containsKey(new Integer(inc.id)))
			// {//first time over
			// TiHubApp._IR_ID_Table.remove(new Integer(inc.id));
			// TiHubCommon.getSendIncidentList().put(new
			// TiHubSendIncidentObject(inc, flag));
			// }
			// }
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.updateIncidentAux "+e.toString());
		}
		return flag1;
	}

	/** process junctions IR */
	private boolean updateIncidentAux(final structPartialIR[] inc, final boolean flag) {
		boolean flag1 = true;
		ArrayList temList = new ArrayList();
		Vector irList = new Vector();

		try {
			log.info("Received JUNCTION IR");

			for (int i = 0; i < inc.length; i++) {
				structPartialIR incident = inc[i];
				log.info("IR ID:" + incident.id + " IP_REQ_Status: "
												+ TiHubUserInterface.isIpReqStatus() + " req_ip: " + incident.req_ip
												+ " simulated_flag: " + incident.simulate_flag
												+ " verification_status: " + incident.veri_state);

				if (TiHubUserInterface.isIpReqStatus() && (incident.veri_state != 0) && incident.req_ip
					&& TiHubCommon.isSendInferenceFlag()) { // need send this
															// incident to TEM
					structTEMIR tem_ir = null;
					// for KPE entrance/exit, the road name must change to
					// i-transport road name (stored in up_node_desc
					// field) for TEM
					if (incident.road_name.equalsIgnoreCase("KPE") && (incident.loc_code != TiHubVars.CARRIAGEWAY)
						&& (incident.up_node_desc.length() > 0)) {
						tem_ir = new structTEMIR(	incident.id,
													incident.type,
													incident.sdt_date,
													incident.edt_date,
													incident.dir,
													incident.up_node_desc,
													incident.up_point,
													incident.dn_point,
													incident.up_node_id,
													incident.dn_node_id,
													incident.up_site_id,
													incident.dn_site_id,
													incident.loc_type,
													incident.loc_code,
													incident.loc_detail,
													incident.veri_state,
													incident.lane_blockage,
													incident.cause,
													incident.congt_status,
													incident.congt_sdt_date,
													incident.congt_end_date,
													incident.q_end_point,
													incident.time_of_removal,
													incident.type_detail,
													incident.display_link_id,
													incident.nb_of_veh,
													incident.important);
					} else {
						tem_ir = new structTEMIR(	incident.id,
													incident.type,
													incident.sdt_date,
													incident.edt_date,
													incident.dir,
													incident.road_name,
													incident.up_point,
													incident.dn_point,
													incident.up_node_id,
													incident.dn_node_id,
													incident.up_site_id,
													incident.dn_site_id,
													incident.loc_type,
													incident.loc_code,
													incident.loc_detail,
													incident.veri_state,
													incident.lane_blockage,
													incident.cause,
													incident.congt_status,
													incident.congt_sdt_date,
													incident.congt_end_date,
													incident.q_end_point,
													incident.time_of_removal,
													incident.type_detail,
													incident.display_link_id,
													incident.nb_of_veh,
													incident.important);
					}

					temList.add(tem_ir);

				}
				// new TiHubSendIncidentThread(inc,flag).start();
				if (incident.veri_state != 4) {// incident is not over
					// synchronized (TiHubCommon.getSendIncidentJctList()) {
					// TiHubCommon.getSendIncidentJctList().add(new
					// TiHubSendIncidentObject(incident, flag));

					// }
				} else {// incident is over
					if (!(TiHubCommon.getIrIdTable().containsKey(new Integer(incident.id)))) {// first
																								// time
																								// over
						TiHubCommon.getIrIdTable().put(new Integer(incident.id), new Integer(0));
						// TiHubCommon.getSendIncidentJctList().add(new
						// TiHubSendIncidentObject(incident, flag));

					}
				}

				irList.add(new TiHubSendIncidentObject(incident, flag));

			}

			synchronized (TiHubCommon.getSendIncidentJctList()) {
				TiHubCommon.getSendIncidentJctList().addAll(irList);

			}

			flag1 = sendTEMIncident((structTEMIR[]) temList.toArray(new structTEMIR[0]), flag);

		} catch (final Exception e) {
			log.error(e);
		}
		return flag1;
	}

	/** check if EMAS trafic measure is on the five minute interval */
	private boolean checkEMASTime(final long m_time) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date(m_time));
		if ((cal.get(Calendar.MINUTE) % TiHubConstant.getEMASDataStoreInterval()) == 0) {
			cal = null;
			return true;
		} else {
			cal = null;
			return false;
		}
	}

	/** send GLIDE DS to TEM */
	private void sendTEMGlideDS(final long time, final String region_name, final int[] saNo, final int[] saDs) {

		if (TiHubCommonCorba.getTEMServer() == null) { // get TEM CORBA Server
														// not success
			log.warn("Get TEM CORBA Server not success");
			updateTEMCorbaStatus(false);
		} else { // get TEM CORBA Server success
			try {
				log.info("start DI_GLIDE_DS region name:" + region_name);
				TiHubCommonCorba.getTEMServer().DI_GLIDE_DS(time, region_name, saNo, saDs);
				log.info("end DI_GLIDE_DS region name:" + region_name);
				TiHubUserInterface.setInfoConTime(TiHubUserInterface.INF_TRF_DATA, System.currentTimeMillis());
				updateTEMCorbaStatus(true);
			} catch (final Exception cf) {
				// cf.printStackTrace();
				log.error(cf);
				TiHubCommonCorba.setTEMServer(null);
				updateTEMCorbaStatus(false);
				// log.info("OIE_DEMImpl.sendTEMGlideSMD "
				// + cf.toString());
			}
		}
	}

	/** send incident to TEM */
	private boolean sendTEMIncident(final structTEMIR ir, final boolean flag) {
		boolean send_flag = true;
		if (TiHubCommonCorba.getTEMServer() == null) { // get TEM CORBA Server
														// not success
			send_flag = false;
			// log.info("get TEM CORBA Server not success");
			log.warn("Get TEM CORBA Server not success");
			updateTEMCorbaStatus(false);
		} else { // get TEM CORBA Server success
			try {
				// log.info("start sending IR to TEM: "+ir.id);
				if (flag) { // new incident
					log.info("start DI_IR_New:" + ir.id);
					printIRDetails(ir);
					TiHubCommonCorba.getTEMServer().DI_IR_New(ir);
					log.info("end DI_IR_New:" + ir.id);
				} else {
					log.info("start DI_IR_Update:" + ir.id);
					printIRDetails(ir);
					TiHubCommonCorba.getTEMServer().DI_IR_Update(ir);
					log.info("end DI_IR_Update:" + ir.id);
				}
				// log.info("finished sending ir ID:"+ir.id+" to TEM");
				// log.info("finished sending ir ID:"+ir.id+" to TEM");
				// update GUI
				TiHubUserInterface.setInfoConIncTime(TiHubUserInterface.TEMINC, System.currentTimeMillis());
				updateTEMCorbaStatus(true);
			} catch (final Exception cf) {
				send_flag = false;
				// cf.printStackTrace();
				log.error(cf);
				TiHubCommonCorba.setTEMServer(null);
				updateTEMCorbaStatus(false);
				// log.info("OIE_DEMImpl.sendTEMIncident "
				// + cf.toString());
			}
		}
		return send_flag;
	}

	private void printIRDetails(final structPartialIR ir) {

		StringBuffer strbuf = new StringBuffer();
		strbuf.append("\nstructPartialIR {");
		strbuf.append("\nIR ID=" + ir.id);
		strbuf.append(",\nTYPE =" + ir.type);
		strbuf.append(",\nTYPE DETAIL=" + ir.type_detail);
		strbuf.append(",\nVERI STATE=" + ir.veri_state);
		strbuf.append(",\nROAD NAME=" + ir.road_name);
		strbuf.append(",\nDIR=" + ir.dir);
		strbuf.append(",\nLANE BLOCKAGE=" + ir.lane_blockage);
		strbuf.append(",\nLOC CODE=" + ir.loc_code);
		strbuf.append(",\nLOC TYPE=" + ir.loc_type);
		strbuf.append(",\nDN POINT=" + ir.dn_point);
		strbuf.append(",\nUP POINT=" + ir.up_point);
		strbuf.append(",\nSDT DATE=" + ir.sdt_date);
		strbuf.append(",\nEDT DATE=" + ir.edt_date);
		strbuf.append(",\nDN NODE ID=" + ir.dn_node_id);
		strbuf.append(",\nUP NODE ID=" + ir.up_node_id);
		strbuf.append(",\nDN NODE DESC=" + ir.dn_node_desc);
		strbuf.append(",\nUP NODE DESC=" + ir.up_node_desc);
		strbuf.append(",\nDN SITE ID=" + ir.dn_site_id);
		strbuf.append(",\nUP SITE ID=" + ir.up_site_id);
		strbuf.append(",\nCONGT_STATUS=" + ir.congt_status);
		strbuf.append(",\nQ END POINT=" + ir.q_end_point);
		strbuf.append(",\nQ END X COOR=" + ir.q_end_x_coor);
		strbuf.append(",\nQ END Y COOR=" + ir.q_end_y_coor);
		strbuf.append(",\nCONGT_SDT_DATE=" + ir.congt_sdt_date);
		strbuf.append(",\nCONGT_EDT_DATE=" + ir.congt_end_date);
		strbuf.append(",\nSTART X COOR=" + ir.start_x_coor);
		strbuf.append(",\nSTART Y COOR=" + ir.start_y_coor);
		strbuf.append(",\nEND X COOR=" + ir.end_x_coor);
		strbuf.append(",\nEND Y COOR=" + ir.end_y_coor);

		strbuf.append(",\nDISPLAY_LINK_ID=" + ir.display_link_id);
		strbuf.append(",\nIMPORTANT=" + ir.important);
		strbuf.append(",\nNB OF VEH=" + ir.nb_of_veh);
		strbuf.append(",\nTIME OF REMOVAL=" + ir.time_of_removal);
		strbuf.append(",\nCOMMENTS=" + ir.comments);
		strbuf.append(",\nDIST TO LINK UPNODE=" + ir.dist_to_link_upnode);
		strbuf.append(",\nDIST TO UPNODE=" + ir.dist_to_upnode);
		strbuf.append(",\nUP LINK ID=" + ir.up_link_id);
		strbuf.append(",\nFATAL_NO=" + ir.fatal_no);
		strbuf.append(",\nSERIOUS_NO=" + ir.serious_no);
		strbuf.append(",\nSLIGHT_NO=" + ir.slight_no);
		strbuf.append(",\nVISIBILITY=" + ir.visibility);
		strbuf.append(",\nSOURCE=" + ir.source);
		strbuf.append(",\nZONE ID=" + ir.zone_id);
		strbuf.append(",\nREQ IP=" + ir.req_ip);
		strbuf.append(",\nSIMULATE FLAG=" + ir.simulate_flag);
		strbuf.append(",\nDISPATCH_LTM_TIME=" + ir.dispatch_ltm_time);
		strbuf.append(",\nDISPATCH_VRS_TIME=" + ir.dispatch_vrs_time);
		
		// for LTOC C3
		strbuf.append(",\nOTHER SOURCE=" + ir.other_source);
		strbuf.append(",\nCAM ID=" + ir.cam_id);
		strbuf.append(",\nMAX Q LENGTH=" + ir.max_q_length);
		strbuf.append(",\nTUNNEL X=" + ir.tunnel_x);
		strbuf.append(",\nTUNNEL Y=" + ir.tunnel_y);
		strbuf.append(",\nFAX COMMENTS=" + ir.fax_comments);
		
		strbuf.append("\n}");
		log.debug(strbuf.toString());

	}

	private void printIRDetails(final structTEMIR ir) {

		StringBuffer strbuf = new StringBuffer();
		strbuf.append("\nstructTEMIR {");
		strbuf.append("\nIR ID=" + ir.id);
		strbuf.append(",\nTYPE =" + ir.type);
		strbuf.append(",\nTYPE DETAIL=" + ir.type_detail);
		strbuf.append(",\nVERI STATE=" + ir.veri_state);
		strbuf.append(",\nROAD NAME=" + ir.road_name);
		strbuf.append(",\nDIR=" + ir.dir);
		strbuf.append(",\nLANE BLOCKAGE=" + ir.lane_blockage);
		strbuf.append(",\nLOC CODE=" + ir.loc_code);
		strbuf.append(",\nLOC TYPE=" + ir.loc_type);
		strbuf.append(",\nDN POINT=" + ir.dn_point);
		strbuf.append(",\nUP POINT=" + ir.up_point);
		strbuf.append(",\nSDT DATE=" + ir.sdt_date);
		strbuf.append(",\nEDT DATE=" + ir.edt_date);
		strbuf.append(",\nDN NODE ID=" + ir.dn_node_id);
		strbuf.append(",\nUP NODE ID=" + ir.up_node_id);
		strbuf.append(",\nDN SITE ID=" + ir.dn_site_id);
		strbuf.append(",\nUP SITE ID=" + ir.up_site_id);
		strbuf.append(",\nCONGT_STATUS=" + ir.congt_status);
		strbuf.append(",\nQ END POINT=" + ir.q_end_point);
		strbuf.append(",\nCONGT_SDT_DATE=" + ir.congt_sdt_date);
		strbuf.append(",\nDISPLAY_LINK_ID=" + ir.display_link_id);
		strbuf.append(",\nIMPORTANT=" + ir.important);
		strbuf.append(",\nNB OF VEH=" + ir.nb_of_veh);
		strbuf.append(",\nTIME OF REMOVAL=" + ir.time_of_removal);
		strbuf.append("\n}");
		log.debug(strbuf.toString());

	}

	/** send incident to TEM */
	private boolean sendTEMIncident(final structTEMIR[] ir, final boolean flag) {
		boolean send_flag = true;
		if (TiHubCommonCorba.getTEMServer() == null) { // get TEM CORBA Server
														// not success
			send_flag = false;
			log.warn("Get TEM CORBA Server not success");
			updateTEMCorbaStatus(false);
		} else { // get TEM CORBA Server success
			try {

				if (flag) { // new incident
					log.info("start DI_IRList_New size:" + ir.length);
					TiHubCommonCorba.getTEMServer().DI_IRList_New(ir);
					log.info("end DI_IRList_New");
				} else {
					log.info("start DI_IRList_Update:" + ir.length);
					TiHubCommonCorba.getTEMServer().DI_IRList_Update(ir);
					log.info("end DI_IRList_Update");
				}

				TiHubUserInterface.setInfoConIncTime(TiHubUserInterface.TEMINC, System.currentTimeMillis());
				updateTEMCorbaStatus(true);
			} catch (final Exception cf) {
				send_flag = false;
				// cf.printStackTrace();
				log.error(cf);
				TiHubCommonCorba.setTEMServer(null);
				updateTEMCorbaStatus(false);

			}
		}
		return send_flag;
	}

	/** send IR finish to TEM */
	private void sendTEMIRFinish(final int id) {
		if (TiHubCommonCorba.getTEMServer() == null) { // get TEM CORBA Server
														// not success
			// log.info("get TEM CORBA Server not success");
			log.warn("get TEM CORBA Server not success");
			updateTEMCorbaStatus(false);
		} else { // get TEM CORBA Server success
			try {
				log.info("start DI_IR_Finish:" + id);
				TiHubCommonCorba.getTEMServer().DI_IR_Finish(id);
				log.info("end DI_IR_Finish:" + id);
				updateTEMCorbaStatus(true);
			} catch (final Exception cf) {
				// cf.printStackTrace();
				log.error(cf);
				TiHubCommonCorba.setTEMServer(null);
				updateTEMCorbaStatus(false);
				// log.info("OIE_DEMImpl.sendTEMIRFinish "
				// + cf.toString());
			}
		}
	}

	/** send IR finish to SIM */
	// private void sendSIMIRFinish(int id)
	// {
	// if (TiHubCommonCorba.getSIMServer() == null)
	// {
	// log.info("get SIM CORBA Server not success");
	// updateSIMCorbaStatus(false);
	// }
	// else
	// { //get TEM CORBA Server success
	// try
	// {
	// log.info("start DS_IR_Finish:"+id);
	// TiHubCommonCorba.getSIMServer().DS_IR_Finish(id);
	// log.info("end DS_IR_Finish:"+id);
	// updateSIMCorbaStatus(true);
	// }
	// catch (Exception cf)
	// {
	// log.info(cf);
	// TiHubCommonCorba.getSIMServer() = null;
	// updateSIMCorbaStatus(false);
	// }
	// }
	// }

	/** convert time to day in integer format "YYYYMMDD" */
	private int getDate(final long time) {
		if (time == 0) {
			return 0;
		}
		final SimpleDateFormat simpleDate = new SimpleDateFormat("yyyyMMdd");
		final String str = simpleDate.format(new Date(time));
		final int ymd = Integer.parseInt(str);
		return ymd;
	}

	/** convert time to hour and minutes in intetger format "HHMM" */
	private int getTime(final long time) {
		if (time == 0) {
			return 0;
		}
		final SimpleDateFormat simpleDate = new SimpleDateFormat("HHmm");
		final String str = simpleDate.format(new Date(time));
		final int hm = Integer.parseInt(str);
		return hm;
	}

	/** update TEM Corba stauts on TI-Hub GUI */
	public static void updateTEMCorbaStatus(final boolean flag) {
		// TEM corba status changed, inform OI Engine
		if (TiHubUserInterface.isTemCorbaStatus() != flag) {
			TiHubUserInterface.setTemCorbaStatus(flag);
			TiHubUserInterface.setInfoConOITime(TiHubUserInterface.TEM_OI, System.currentTimeMillis());
		}
	}

	/** update SIM Corba status on TI-Hub GUI */
	public static void updateSIMCorbaStatus(final boolean flag) {
		// TEM corba status changed, inform OI Engine
		if (TiHubUserInterface.isSimCorbaStatus() != flag) {
			TiHubUserInterface.setSimCorbaStatus(flag);
			TiHubUserInterface.setInfoConOITime(TiHubUserInterface.SIM_OI, System.currentTimeMillis());
		}
	}

	/** re-send TEM Corba status to OIE */
	public static void resendTEMStatus() {
		if (TiHubCommonCorba.getOIEServer() != null) {
			try {
				log.info("start DO_TEMStatus:" + TiHubUserInterface.isTemCorbaStatus());
				TiHubCommonCorba.getOIEServer().DO_TEMStatus(TiHubUserInterface.isTemCorbaStatus());
				log.info("end DO_TEMStatus:" + TiHubUserInterface.isTemCorbaStatus());
			} catch (final Exception e) {
				// e.printStackTrace();
				log.error(e);
				TiHubCommonCorba.setOIEServer(null);
				updateOIECorbaStatus(false);
				// log.info("OIE_DEMImpl.resendTEMStatus "
				// + e.toString());
			}
		}
	}

	/** re-send SIM Corba status to OIE */
	public static void resendSIMStatus() {
		if (TiHubCommonCorba.getOIEServer() != null) {
			try {
				log.info("start DO_SIMStatus:" + TiHubUserInterface.isSimCorbaStatus());
				TiHubCommonCorba.getOIEServer().DO_SIMStatus(TiHubUserInterface.isSimCorbaStatus());
				log.info("end DO_SIMStatus:" + TiHubUserInterface.isSimCorbaStatus());
			} catch (final Exception e) {
				// e.printStackTrace();
				log.error(e);
				TiHubCommonCorba.setOIEServer(null);
				updateOIECorbaStatus(false);
				// log.info("OIE_DEMImpl.resendSIMStatus "
				// + e.toString());
			}
		}
	}

	/** update OIE Corba status on TI-Hub GUI */
	public static void updateOIECorbaStatus(final boolean flag) {
		if (TiHubUserInterface.isOieCorbaStatus() != flag) {
			TiHubUserInterface.setOieCorbaStatus(flag);
			TiHubUserInterface.setInfoConOITime(TiHubUserInterface.OI_OI, System.currentTimeMillis());
		}
	}

	/**
	 * update Dissem Corba status on TI-Hub GUI added by Wang Dongyun on
	 * 26/04/2005 for KPE
	 */
	public static void updateDissemCorbaStatus(final boolean flag) {
		if (TiHubUserInterface.isDissemCorbaStatus() != flag) {
			TiHubUserInterface.setDissemCorbaStatus(flag);
			TiHubUserInterface.setInfoConOITime(TiHubUserInterface.DISSEM_OI, System.currentTimeMillis());
		}
	}

	/** update Map Servlet Corba status on TI-Hub GUI */
	public static void updateWEBCorbaStatus(final boolean flag) {
		if (TiHubUserInterface.isWebCorbaStatus() != flag) {
			TiHubUserInterface.setWebCorbaStatus(flag);
			TiHubUserInterface.setInfoConOITime(TiHubUserInterface.WEB_OI, System.currentTimeMillis());
		}
	}

	/** get KPE statu from i-transport operational database */
	private void getKPEStatusFromDB() {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		int tempStatus1 = 1, tempStatus2 = 1;

		try {
			con = TiHubDBAccess.getOpeConnecton();
			ps = con.prepareStatement("select STATUS from gisdbo.GIS_SYS_HEALTH_CONN where upper(CONN_ID)='KPE/MCE'");
			rs = ps.executeQuery();
			rs.next();
			tempStatus1 = rs.getInt(1);
			ps = con.prepareStatement("select STATUS from gisdbo.GIS_SYS_HEALTH_CONN where upper(CONN_ID)='KPEI/MCEI'");
			rs = ps.executeQuery();
			rs.next();
			tempStatus2 = rs.getInt(1);
			if ((tempStatus1 != 0) || (tempStatus2 != 0)) {// OK
				setKPEStatus_(false);
			} else {
				setKPEStatus_(true);
			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			rs = null;
			ps = null;
			try {
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				log.error("Couldn't close GISDBO database", e);
			}

			con = null;
		}
	}

	public static void setKPEStatus_(final boolean kPEStatus_) {
		KPEStatus_ = kPEStatus_;
	}

	public static boolean isKPEStatus_() {
		return KPEStatus_;
	}

	/** implement IDL OD_EA_Traffic_Measure() method */
	public boolean OD_EA_Traffic_Measure(final EATrafficMeasure[] traffic) {
		try {
			log.info("OD_EA_Traffic_Measure size:" + traffic.length);
			if (traffic.length > 0) {
				TiHubUserInterface.setExtSysTime(TiHubUserInterface.EMAS_ARTERIAL, System.currentTimeMillis());
				TiHubCurrTrafficInfo.fuseEaData(traffic);

				for (int i = 0; i < traffic.length; i++) {
					log.info("EA: detTime=" + new Date(traffic[i].detTime).toString()
													+ ", linkId=" + traffic[i].linkId + ", speed="
													+ traffic[i].averageSpeed + ", occupancy="
													+ traffic[i].averageOccupancy + ", volume=" + traffic[i].volume);
				}

			}
		} catch (final Exception e) {
			log.error(e);

		}
		log.info("OD_EA_Traffic_Measure end");
		return true;
	}

	/** implement IDL OD_EA_Adjusted_Speed() method */
	public boolean OD_EA_Adjusted_Speed(final EAAdjustedSpeedData[] traffic) {
		try {
			// fuse adjusted speed if EA_FUSED_SPEED_TYPE is 2 (2=use adjusted
			// speed)
			if (TiHubConstant.getEaFusedSpeedType() == 2) {
				log.info("OD_EA_Adjusted_Speed size:" + traffic.length);
				if (traffic.length > 0) {
					for (int i = 0; i < traffic.length; i++) {
						log.info("EA Adjusted Speed: time="
														+ new Date(traffic[i].timestamp).toString() + ", linkId="
														+ traffic[i].linkId + ", speed =" + traffic[i].adjustedSpeed
														+ ", measureType=" + traffic[i].measureType);
					}
					TiHubUserInterface.setExtSysTime(TiHubUserInterface.EMAS_ARTERIAL, System.currentTimeMillis());
					TiHubCurrTrafficInfo.fuseEaAdjustedSpeed(traffic);
				}
			} else {
				log.info("Adjusted speed received but not fused. Fusion engine is configured to fuse spot speed value. Please check the configuration in the properties file.");
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);

		}
		log.info("OD_EA_Adjusted_Speed end");
		return true;
	}

	/** implement IDL OD_EA_VMS_Message() method */
	public boolean OD_EA_VMS_Message(final String eqt_id, final String msg) {
		try {
			// log.info("EQT: "+eqt_id+" ATTR: "+attr+" MSG: "+msg);
			log.info("OD_EA_VMS_Message EQT: " + eqt_id + " MSG: " + msg);
			TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.EMAS_ARTERIAL_VMS, System.currentTimeMillis());
			final TiHubEaVMSMsg temp_vms = new TiHubEaVMSMsg(System.currentTimeMillis(), eqt_id, msg);
			if (TiHubCommon.isSendDisseminationFlag()) {
				TiHubCurrTrafficInfo.getDissEaVMSList().put(eqt_id, temp_vms);
			}

		} catch (final Exception e) {
			log.error(e);
		}
		log.info("OD_EA_VMS_Message end");
		return true;
	}

	public boolean OD_CMS(CMSInfo[] list) {
		CMSInfo cmsInfo = null;
		PGSInfoData pgsInfo = null;
		String areaAndNameAndLinkId = "";
		String area = "";
		String name = "";
		String[] strTok = null;
		int linkId = -1;
		int numTokens = -1;
		String linkIdStr = "";

		try {

			for (int i = 0; i < list.length; i++) {
				cmsInfo = list[i];
				areaAndNameAndLinkId = (String) TiHubCommon.getPgsArea().get(cmsInfo.cmsID);

				if (areaAndNameAndLinkId != null) {
					strTok = areaAndNameAndLinkId.split(";");
					numTokens = strTok.length;
				}

				if (numTokens == 3) {
					area = strTok[0];
					name = strTok[1];
					linkIdStr = strTok[2];
					if (linkIdStr != null) {
						try {
							linkId = Integer.parseInt(linkIdStr);
						} catch (NumberFormatException nbExc) {
							log.debug("Couldn't convert the linkId " + linkIdStr
															+ " into a valid linkId number");
							linkId = -1;
						}
					}
				} else {
					log.error("Information missing (area, location description or linkID) for PGS Equipment " + cmsInfo.cmsID);
				}

				pgsInfo = new PGSInfoData(	cmsInfo.cmsID,
											linkId,
											area,
											name,
											cmsInfo.capacity,
											cmsInfo.avaiLots,
											cmsInfo.detTime);

				log.info("OD_CMS: cmsId=" + pgsInfo.cmsID + ", linkID = " + pgsInfo.linkId
												+ ", area = " + pgsInfo.area + ", name = " + pgsInfo.locationDesc
												+ ", capacity= " + pgsInfo.capacity + ", available lots= "
												+ pgsInfo.avaiLots);

				TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.PGS_VMS, System.currentTimeMillis());

				if (TiHubCommon.isSendDisseminationFlag() && TiHubConstant.getSendPGSInfoToDissem().equals("Y")) {
					TiHubCurrTrafficInfo.getDissCMSList().put(pgsInfo.cmsID, pgsInfo);
				}
			}

		} catch (final Exception e) {
			log.error(e);
		}
		log.info("OD_CMS end");
		return true;

	}

	public boolean OD_Partial_IRList_Finish(structPartialIR[] inc) {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean OD_Partial_IRList_New(structPartialIR[] inc) {
		boolean flag = false;
		try {
			log.info("OD_Partial_IRList_New ID size:" + inc.length);
			for (int i = 0; i < inc.length; i++) {
				printIRDetails(inc[i]);
			}
			TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.INC, System.currentTimeMillis());
			flag = updateIncidentAux(inc, true);
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_Partial_IR_New "+e.toString());
		}
		log.info("OD_Partial_IR_New end ID size:" + inc.length);
		return flag;
	}

	public boolean OD_Partial_IRList_Update(structPartialIR[] inc) {
		boolean flag = false;
		try {
			log.info("OD_Partial_IR_Update size:" + inc.length);
			for (int i = 0; i < inc.length; i++) {
				printIRDetails(inc[i]);
			}
			TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.INC, System.currentTimeMillis());
			flag = updateIncidentAux(inc, false);
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_Partial_IR_Update "+e.toString());
		}
		log.info("OD_Partial_IR_Update end size:" + inc.length);
		return flag;
	}

	public boolean OD_EA_TT(TravelTime[] ttList) {
		// translate the travel time data into travel time for dissem

		synchronized (TiHubTTCalculation.travelTimeFromEA) {
			TiHubTTCalculation.travelTimeFromEA.add(ttList);
		}
		return true;
	}

	public boolean OD_FG_VMS_BITMAP(FgVmsBitmap[] images) {
		try {
			log.info("OD_FG_VMS_BITMAP: size=" + images.length);
			TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.VMS, System.currentTimeMillis());
			if (TiHubCommon.isSendDisseminationFlag()) {
				synchronized (TiHubCurrTrafficInfo.getDissFgVmsList()) {
					for (FgVmsBitmap image : images) {
						TiHubCurrTrafficInfo.getDissFgVmsList().put(image.equipId, image);
					}
				}
			} else {
				log.info("OD_FG_VMS_BITMAP: Not required to send to Dissem");
			}
		} catch (final Exception e) {
			log.error(e);
		}
		log.info("OD_FG_VMS_BITMAP: end");
		return true;
	}

	@Override
	public boolean OD_TCS_Traffic_Measure(TCSTrafficMeasure[] tcs_list) {
		try {
			log.info("OD_TCS_Traffic_Measure size:" + tcs_list.length);
			if (tcs_list.length > 0) {
				TiHubCurrTrafficInfo.fuseTcsData(tcs_list);

				for (int i = 0; i < tcs_list.length; i++) {
					log.info("TCS: detTime=" + new Date(tcs_list[i].dateTime).toString()
													+ ", linkId=" + tcs_list[i].linkId + ", speed="
													+ tcs_list[i].averageSpeed + ", occupancy="
													+ tcs_list[i].averageOccupancy + ", volume=" + tcs_list[i].volume);
				}

			}
		} catch (final Exception e) {
			log.error(e);

		}
		log.info("OD_TCS_Traffic_Measure end");
		return true;
	}

	@Override
	public int OD_Restart_Visinotify() {
		int ret = -1;
		try {
			log.info("OD_Restart_Visinotify start");

			int scriptReturnValue = new ProcessBuilder(TiHubConstant.getVisinotifyRestartScript()).start().waitFor();
			log.info("scriptReturnValue=" + scriptReturnValue);

			ret = 0;
		} catch (final Exception e) {
			log.error("Error in OD_Restart_Visinotify", e);
			ret = -1;
		}

		log.info("OD_Restart_Visinotify end");
		return ret;
	}

	@Override
	public boolean OD_RIMS_RW_RealTime(structroadworkreal[] inc_list) {
		String[] msg = null;
		try {
			log.info("OD_RIMS_RW_RealTime size:" + inc_list.length);
			// update GUI
			TiHubUserInterface.setExtSysOtherTime(TiHubUserInterface.RIMS, System.currentTimeMillis());
			msg = new String[1];
			msg[0]="Real Time Road Works Information @ " + Calendar.getInstance().toString();

			// start a new thread and send the road opening to the Dissemination
			// Server
			if (TiHubCommon.isSendDisseminationFlag() && TiHubConstant.getSendROToDissem().equals("Y")) {
				// log.info("will start road opening thread");
				final TiHubSendDissRoadRealTimeThread t = new TiHubSendDissRoadRealTimeThread(inc_list, msg, true);
				t.start();
			} else {
				if (TiHubConstant.getSendROToDissem().equals("N")) {
					log.info("SEND_RO_TO_DISSEM is disabled, not sending to Dissem");
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("OIE_DEMImpl.OD_RIMS_RO_Planned "+e.toString());
			return false;
		}
		return true;
	}
	
	@Override
	public int OD_SMS_Request(String SMSNumber, String SMSContent) {
		int ret = 0;
		
		try {
			String encodedMsg = URLEncoder.encode(SMSContent, "UTF-8");
			StringBuffer sendUrlbf = new StringBuffer(
					TiHubConstant.getSMSClientSendSMSURL());
			sendUrlbf.append("?tar_num=").append(SMSNumber);
			sendUrlbf.append("&tar_msg=").append(encodedMsg);
			
			String sendUrl = sendUrlbf.toString();

			log.info("Sending url is: " + sendUrl);
			
			URL url = new URL(sendUrl);

			HttpURLConnection urlConn = (HttpURLConnection) url
					.openConnection();

			if (urlConn.getResponseCode() != 200) {
				log.error("Respond code from SMS Client is: "
						+ urlConn.getResponseCode());
				
				ret = -1;
			}
		} catch (Exception ex) {
			ret = -1;
			log.error("Exception while sending", ex);
		}

		return ret;
	}

	@Override
	public int OD_SMS_Link_Status() {
		int ret = 0;
		
		try {
			String pingUrl = TiHubConstant.getSMSClientPingURL();

			log.info("Check SMS Client link status start");
			
			URL url = new URL(pingUrl);

			HttpURLConnection urlConn = (HttpURLConnection) url
					.openConnection();

			if (urlConn.getResponseCode() != 200) {
				log.error("Ping response code from SMS Client is: "
						+ urlConn.getResponseCode());
				
				ret = -1;
			}
		} catch (Exception ex) {
			ret = -1;
			log.error("Exception while sending", ex);
		}

		return ret;
	}
}
