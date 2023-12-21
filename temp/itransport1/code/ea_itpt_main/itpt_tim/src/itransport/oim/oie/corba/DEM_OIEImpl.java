package itransport.oim.oie.corba;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to implement TEM_DEM interface.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang DongYun
 * @version 1.0
 */

import itransport.OctetListHolder;
import itransport.structAIDTrafficAlert;
import itransport.structIPCmd;
import itransport.structPoint;
import itransport.ea.FusedLinkSpeed;

import org.apache.log4j.Logger;

public class DEM_OIEImpl extends DEM_OIEPOA {
	private static final Logger log = Logger.getLogger(DEM_OIEImpl.class);
	
	public boolean DO_GLIDE_AL_Update(final String regionname, final int actionlistnumber, final String cmd_lsit) {
		return true;
	}

	public boolean DO_GLIDE_AL_New(final String regionname, final int actionlistnumber, final String cmd_list) {
		log.info("GLIDE Alarm new received"); 
		return true;
	}

	public boolean DO_AID_Traffic_Alert(final structAIDTrafficAlert[] alert_list) {
		log.info("receive DO_AID_Traffic_Alert from DEM: ");
		for (int i = 0; i < alert_list.length; i++) {
			log.info("seg ID: " + alert_list[i].aid_segment_id + " Duration: " + alert_list[i].duration
					+ " end KM: " + alert_list[i].end_km + " end Poit: " + alert_list[i].end_point);
		}
		return true;
	}

	public boolean DO_IP(final int ir_id, final int ip_id, final structIPCmd[] cmd_list, final int glideRelatedIPFlag) {
		log.info("receive DO_IP from DEM: ");
		log.info("ir ID: " + ir_id + " ip ID: " + ip_id);
		for (int i = 0; i < cmd_list.length; i++) {
			log.info("ID: " + cmd_list[i].cmd_id + " Parameter: " + cmd_list[i].cmd_parameter_list
					+ " Status: " + cmd_list[i].cmd_status + " Ope Status: " + cmd_list[i].eqt_ope_status
					+ " ctrl Type: " + cmd_list[i].eqt_ctrl_type + " eqt ID: " + cmd_list[i].eqt_site_id);
		}
		return true;
	}

	public boolean DO_AID_Status(final boolean ewayFlag, final int status) {
		return true;
	}

	public boolean DO_RIMS_Map_Upload_Adhoc_Req(final structPoint[] points, final String[] layer_name,
			final String upload_date) {
		log.info("received DO_RIMS_Map_Upload_Adhoc_Req from DEM:");
		for (int i = 0; i < points.length; i++) {
			log.info(points[i]);
		}
		for (int i = 0; i < layer_name.length; i++) {
			log.info(layer_name[i]);
		}
		log.info(upload_date);
		return true;
	}

	public boolean DO_RIMS_Map_Upload_Ack(final int msg_type, final int mode, final int status) {
		log.info("received DO_RIMS_Map_Upload_Ack from DEM:");
		log.info("msg type: " + msg_type + " mode: " + mode + " status: " + status);
		return true;
	}

	public boolean DO_JE3_Map_Upload_Ack(final byte retrieval_result) {
		return true;
	}

	public boolean DO_Map_Update(final int update_type, final String[] file_names) {
		log.info("recieve DO_Map_Update from DEM: ");
		log.info("update type: " + update_type);
		for (int i = 0; i < file_names.length; i++) {
			log.info(file_names[i]);
		}
		return true;
	}

	public boolean DO_TEMStatus(final boolean status) {
		log.info("receive DO_TEMStatus from DEM: " + status);
		return true;
	}

	public boolean DO_SIMStatus(final boolean status) {
		log.info("receive DO_SIMStatus from DEM: " + status);
		return true;
	}

	public boolean DO_Traffic_Measure_Fused_Notify() {
		log.info("receive DO_Traffic_Measure_Fused_Notify from DEM");
		return true;
	}

	public boolean DO_GIS_Pre_Compress(final String[] tableList) {
		log.info("receive DO_GIS_Pre_Compress from DEM: ");
		for (int i = 0; i < tableList.length; i++) {
			log.info(tableList[i]);
		}
		return true;
	}

	public boolean DO_GIS_Post_Compress(final boolean flag) {
		log.info("receive DO_GIS_Post_Compress from DEM: " + flag);
		return true;
	}

	public boolean DO_Travel_Time(final long dateTime, final ITransportKPE.TravelTimeData[] ttlist) {
		log.info("receive DO_Travel_Time, size=" + ttlist.length);
		return true;
	}

	public boolean DO_KPE_MCE_Fused_Data(final long dateTime, final ITransportKPE.TrafficData[] datalist) {
		log.info("receive DO_KPE_Fused_Data, size=" + datalist.length);
		return true;
	}

	public boolean DO_Reload_Property_File() {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean DO_AppUpgrade(String destination, byte[] appFile) {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean DO_Reload_PptyFile(String fileName, byte[] pptyFile) {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean DO_Get_PptyFile(String fileName, OctetListHolder pptyFile) {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean DO_Fused_Speed(FusedLinkSpeed[] fusedSpeedList) {
		log.info("receive DO_Fused_Speed, size=" + fusedSpeedList.length);
		return false;
	}

}