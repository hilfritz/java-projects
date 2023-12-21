package itransport.oim.oie.corba.server;

import java.util.Date;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.OctetListHolder;
import itransport.structIPCmd;
import itransport.ea.FusedLinkSpeed;
import itransport.oim.oie.alert.TrafficAlertHandling;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.DEM_OIE;
import itransport.oim.oie.corba.DEM_OIEHelper;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientKPE;
import itransport.oim.oie.intf.rims.RIMSGIS_Server;
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.rtattr.RTAttributeHandling;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.SystemTimeoutHandling;
import itransport.oim.oie.util.sys.System_ID;
import itransport.utils.FileUtil;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of dem_oi CORBA server
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class CorbaServerDEM extends itransport.oim.oie.corba.DEM_OIEPOA {

	private static Logger log = Logger.getLogger(CorbaServerDEM.class);

	/**
	 * Call this function to initialize CORBA server for DEM
	 * 
	 * @throws Exception
	 * @return boolean
	 */
	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();
		CorbaServerDEM servant = new CorbaServerDEM();

		byte[] ap_id = my_poa.activate_object(servant);
		DEM_OIE ap = DEM_OIEHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		// start----for faster speed, we bind object in one step
		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getDEM_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	@Override
	public boolean DO_GIS_Post_Compress(boolean success) {
		// gis compression end
		log.info("DO_GIS_Post_Compress(), success=" + success);
		return RTAttributeHandling.compressEnd(success);
	}

	@Override
	public boolean DO_GIS_Pre_Compress(java.lang.String[] tableList) {
		// when gis begin to compress db, it sends table names that be affected
		log.info("DO_GIS_Pre_Compress(), tableList.length=" + tableList.length);
//		StringBuffer sb = new StringBuffer();
//		for (int i = 0; i < tableList.length; i++) {
//			sb.append(tableList[i] + '\n');
//		}
//		log.debug(sb.toString()); // todo remove after debug

		return RTAttributeHandling.compressBegin(tableList);
	}

	public boolean DO_AID_Traffic_Alert(itransport.structAIDTrafficAlert[] alert_list) {
		log.info("DO_AID_Traffic_Alert(), alert_list.length=" + alert_list.length);
//		StringBuffer sb = new StringBuffer();
//		for (int i = 0; i < alert_list.length; i++) {
//			sb.append(alert_list[i].toString() + '\n');
//		}
//		log.debug(sb.toString()); // todo remove after debug

		TrafficAlertHandling.handleNew(alert_list);
		return true;
	}

	@Override
	public boolean DO_IP(int ir_id, int ip_id, structIPCmd[] cmds, int glideRelatedIPFlag) {
		try {
			// 8.5.2.11 OI engine receives a new inference plan from DEM
			log.info("DO_IP() Start, ir_id=" + ir_id + ", ip_id=" + ip_id + ", GlideRelatedIPFlag=" + glideRelatedIPFlag
					+ ", cmds.length=" + cmds.length);
			boolean ret = IPHandling.handleIPFromDEM(ir_id, ip_id, cmds, glideRelatedIPFlag);
			log.info("DO_IP() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			log.error("DO_IP error", e);
		}

		return false;
	}

	@Override
	public boolean DO_RIMS_Map_Upload_Adhoc_Req(itransport.structPoint[] points, java.lang.String[] layer_name,
			java.lang.String upload_date) {
		// OI engine passes the map uploading request to RIMS GIS Interface
		// todo--pending
		log.info("DO_RIMS_Map_Upload_Adhoc_Req(), points.length=" + points.length + ", layer_name.length="
				+ layer_name.length + ", upload_date=" + upload_date);
//		StringBuffer sb = new StringBuffer();
//		sb.append("\npoints=\n");
//		for (int i = 0; i < points.length; i++) {
//			sb.append(points[i].toString() + '\n');
//		}
//		sb.append("\nlayer name=\n");
//		for (int i = 0; i < layer_name.length; i++) {
//			sb.append(layer_name[i] + '\n');
//		}
//		sb.append("\nupdate date=\n");
//		sb.append(upload_date + '\n');
//		log.debug(sb.toString()); // todo remove after implement
		return RIMSGIS_Server.ToRIMS_UploadReq(points, layer_name, upload_date);
	}

	@Override
	public boolean DO_RIMS_Map_Upload_Ack(int msg_type, int mode, int status) {
		// OI engine passes the acknowledgement of receiving RIMS layer files to
		// RIM GIS Interface
		log.info("DO_RIMS_Map_Upload_Ack(), msg_type=" + msg_type + ", mode=" + mode + ", status=" + status);
		return RIMSGIS_Server.ToRIMS_UploadAck(msg_type, mode, status);
	}

	@Override
	@Deprecated
	public boolean DO_JE3_Map_Upload_Ack(byte retrieval_result) {
		// DEM calls this function to inform OI engine of the result of J-Eyes
		// III shapefile retrieva
		// todo--pending
		log.info("DO_JE3_Map_Upload_Ack(), retrieval result=" + retrieval_result);
		return true;
	}

	@Override
	@Deprecated
	public boolean DO_Map_Update(int no_layers, java.lang.String[] layer_names) {
		// When i-transport map is updated (and shapefiles are ready in staging
		// server if J-Eyes III map is affected by
		// the update)
		// todo--pending
		log.info("DO_Map_Update(), no_layers=" + no_layers + ", layer_names.length=" + layer_names.length);
//		StringBuffer sb = new StringBuffer();
//		for (int i = 0; i < layer_names.length; i++) {
//			sb.append(layer_names[i] + '\n');
//		}
//		log.debug(sb.toString()); // todo remove after implement
		log.info("DO_Map_Update() End");
		return true;
	}

	@Override
	public boolean DO_SIMStatus(boolean status) {
		log.info("DO_SIMStatus() Start, Status=" + status);
		// be called when the link between TI-HUB and Simulation module changed
		// (false: broken)
		if (status) {
			SystemStatusHandling.SimulateLinkup();
			log.info("DO_SIMStatus() End, SIM link is UP");
		} else {
			SystemStatusHandling.SimulateLinkDown();
			log.warn("DO_SIMStatus() End, SIM link is DOWN");
		}
		return true;
	}

	@Override
	public boolean DO_Traffic_Measure_Fused_Notify() {
		log.info("DO_Traffic_Measure_Fused_Notify() Start");
		// dem will call this function less than 2 min (default)
		long time = System.currentTimeMillis() + (1000 * Configs.getDEM_Traffic_Measure_Fused_Timeout());
		SystemTimeoutHandling.msgReceived(System_ID.DEM, time);

		// when trafffic measure stored into current db, TI-HUB will call this
		// fucntion
		// OI engine broadcasts this message to all CCM via Event Channel
		// LTA said the the traffic measure do not need be so frequent, so for
		// every 2 min
		// oi send one to IWs
		CorbaEventChannel.traffic_Measure_Fused();
		log.info("DO_Traffic_Measure_Fused_Notify() End, time=" + new Date(time));
		return true;
	}

	/**
	 * 
	 * @param ewayFlag true, expressway; false, arterial road
	 * @param status   0, AID on; 1, AID off; 2, AID false--user not allowed to
	 *                 modify
	 * @return boolean: true success, else false
	 */
	public boolean DO_AID_Status(boolean ewayFlag, int status) {
		log.info("CorbaServer.DO_AID_Status() Start, ewayFlag=" + ewayFlag + ", Status=" + status);
		CorbaEventChannel.notifyAIDStatusChanged(ewayFlag, status);
		log.info("CorbaServer.DO_AID_Status() End");
		return true;
	}

	@Override
	public boolean DO_KPE_MCE_Fused_Data(long dateTime, ITransportKPE.TrafficData[] data) {
		log.info("DO_KPE_Fused_Data() Start, dateTime=" + new Date(dateTime) + ", size=" + data.length);
		CorbaClientKPE.OK_FusedTrafficData(dateTime, data);
		log.info("DO_KPE_Fused_Data() End");
		return true;
	}

	@Override
	public boolean DO_Travel_Time(long dateTime, ITransportKPE.TravelTimeData[] data) {
		log.info("DO_TravelTime() Start, dateTime=" + new Date(dateTime) + ", size=" + data.length);
		CorbaClientKPE.OK_TravelTime(dateTime, data);
		log.info("DO_TravelTime() End");
		return true;
	}

	@Deprecated
	public boolean DO_Reload_Property_File() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean DO_TEMStatus(boolean status) {
		// called when link between TI-HUB and Traffic Expert module changed
		// (false: broken)
		log.info("DO_TEMStatus() Start, Status=" + status);

		if (status) {
			log.info("DO_TEMStatus(), TEM link is UP");
			SystemStatusHandling.TEMLinkup();
		} else {
			log.warn("DO_TEMStatus(), TEM link is DOWN");
			SystemStatusHandling.TEMLinkDown();
		}
		return true;
	}

	@Override
	public boolean DO_Fused_Speed(FusedLinkSpeed[] fusedSpeedList) {
		log.info("DO_Fused_Speed() Start, size=" + fusedSpeedList.length);
		/**
		 * TO DO change itransport.ea.FusedLinkSpeed[] to itransportEA.FusedLinkSpeed[]
		 */
		itransportEA.FusedLinkSpeedData[] fusedLinkSpeedDataList;
		java.util.Vector<itransportEA.FusedLinkSpeedData> vtr = new java.util.Vector<itransportEA.FusedLinkSpeedData>();

		for (itransport.ea.FusedLinkSpeed data : fusedSpeedList) {
			itransportEA.FusedLinkSpeedData _data = new itransportEA.FusedLinkSpeedData();
			_data.fusedSpeed = data.fusedSpeed;
			_data.linkID = data.linkID;
			_data.timeStamp = data.timeStamp;

			vtr.add(_data);
		}

		if (vtr.size() != 0) {
			fusedLinkSpeedDataList = vtr.toArray(new itransportEA.FusedLinkSpeedData[0]);
		} else {
			fusedLinkSpeedDataList = new itransportEA.FusedLinkSpeedData[0];
		}

		CorbaClientEA.OI_EA_FusedLinkSpeed_Set(fusedLinkSpeedDataList);
		log.info("DO_Fused_Speed() End");
		return true;
	}

	@Override
	public boolean DO_AppUpgrade(String destination, byte[] appFile) {
		boolean result;
		try {
			log.info("DO_AppUpgrade() Start, destination=" + destination + ", appFile.length=" + appFile.length);
			FileUtil.saveFileToDisc(destination, appFile);
			result = true;
		} catch (Exception e) {
			log.error("Error in DO_AppUpgrade()", e);
			result = false;
		}

		log.info("DO_AppUpgrade() End");
		return result;
	}

	@Override
	public boolean DO_Get_PptyFile(String fileName, OctetListHolder pptyFile) {
		boolean result;
		try {
			log.info("DO_Get_PptyFile() Start, fileName=" + fileName);
			pptyFile.value = FileUtil.getFile(fileName);
			result = true;
		} catch (Exception e) {
			log.error("Error in DO_Get_PptyFile()", e);
			result = false;
		}

		log.info("DO_Get_PptyFile End(), pptyFile.length=" + pptyFile.value.length);
		return result;
	}

	@Override
	public boolean DO_Reload_PptyFile(String fileName, byte[] pptyFile) {
		boolean result;
		try {
			log.info("DO_Reload_PptyFile() Start, fileName=" + fileName + ", pptyFile.length=" + pptyFile.length);
			// FileUtil.saveFileToDisc(PropertiesUtil.getPropertiesFilePath(), pptyFile);
			Configs.reloadProperties();
			result = true;
		} catch (Exception e) {
			log.error("Error in DO_Reload_PptyFile()", e);
			result = false;
		}

		log.info("DO_Reload_PptyFile() End");
		return result;
	}
}
