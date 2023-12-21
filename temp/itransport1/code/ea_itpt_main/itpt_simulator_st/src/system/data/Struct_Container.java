/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2010 
 * 
 * PACKAGE:    	SYSTEM.DATA
 * CLASS:		APP_DATA_CONTAINER
 * VERSION:     2.1
 * DESCRIPTION: ITRANSPORT ITPMS DATA STRUCTURES
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		31 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/31/2011       Initialization
 *
 ***************************************************************************/

package system.data;

import java.io.*;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import org.omg.CORBA.*;

import itransportITPMS.*;

import org.omg.CORBA.portable.IDLEntity;
import system.properties.App_Properties;

public class Struct_Container extends Logger{

	/**
	 * Technical Alarm Data Container
	 */
	public static TechAlarmData insert_tech_alarm_data(){
		
		TechAlarmData arg0 = new TechAlarmData();
		
		arg0.alarmCode = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"alarmCode");
		
		arg0.equipID = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"equipID");
		
		arg0.failureClass = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"failureClass");
		
		arg0.status = Short.parseShort( STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"status"));
		
		arg0.detTime = Long.parseLong(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"detTime"));
		
		return arg0;
	}
	
	/**
	 * Reading Alarm Data Container
	 */
	public static ReadingAlarmData insert_reading_alarm_data(){
		
		ReadingAlarmData arg0 = new ReadingAlarmData();
		
		arg0.alarmCode = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"alarmCode");
		
		arg0.equipID = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"equipID");
		
		arg0.failureClass = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"failureClass");
		
		arg0.status = Short.parseShort( STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"status"));
		
		arg0.detTime = Long.parseLong(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"detTime"));
		
		return arg0;
	}
	
	/**
	 * Traffic Alert Data Container
	 */
	public static TrafficAlertData insert_traffic_alert_data(){
		
		TrafficAlertData arg0 = new TrafficAlertData();
		
		arg0.alertID = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"alertID");
		
		arg0.equipID = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"equipID");
		
		arg0.incidentType = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"incidentType");
		
		arg0.laneAffected = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"laneAffected"));
		
		arg0.detTime = Long.parseLong(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"detTime"));
		
		return arg0;
	}
	
	/**
	 * Remote Control Data Container 
	 */
	public static RemoteCtrlData insert_remote_control_data(IDLEntity arg1){
		
		Any anyData = ORB.init().create_any();
		
		RemoteCtrlData arg0 = new RemoteCtrlData();
		
		arg0.equipID = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"equipID");
		
		arg0.equipType = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"equipType");
		
		arg0.cmdCode = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"cmdCode");
		
		IDLTypeHelper.insert(anyData,(IDLType) arg1);
		
		arg0.cmdValue = anyData;
		
		return arg0;
		
	}
	
	/**
	 * Action Plan Data Container
	 */
	public static ActionPlanData insert_action_plan_data(RemoteCtrlData[] cmdList){
		
		ActionPlanData arg0 = new ActionPlanData();
		
		arg0.stIncidentID = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"stIncidentID");
		
		arg0.planID = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"planID"));
		
		arg0.cmdList = cmdList;
		
		return arg0;
	}
	
	/**
	 * Traffic Measure Data Container
	 */
	public static TrafficMeasureData insert_traffic_measure_data(){
		
		TrafficMeasureData arg0 = new TrafficMeasureData();
		
		arg0.detTime = Long.parseLong(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"detTime"));
		
		arg0.equipID = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"equipID");
		
		arg0.laneID = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"laneID"));
		
		arg0.averageHeadway = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"averageHeadway"));
		
		arg0.averageOccupancy = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"averageOccupancy"));
		
		arg0.averageSpeed = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"averageSpeed"));
		
		arg0.totalVolume = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"totalVolume"));
		
		arg0.class1Volume = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"class1Volume"));
		
		arg0.class2Volume = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"class2Volume"));
		
		arg0.class3Volume = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"class3Volume"));
		
		arg0.class4Volume = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"class4Volume"));
		
		arg0.class5Volume = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"class5Volume"));
		
		return arg0;
	}
	
	/**
	 * Equip Status Data Container
	 */
	public static EquipStatusData insert_equip_status_data(){
		
		EquipStatusData arg0 = new EquipStatusData();
		
		arg0.detTime = Long.parseLong(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"detTime"));
		
		arg0.equipType = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"equipType");
		
		arg0.equipID = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"equipID");
		
		arg0.statusCode = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"statusCode");
		
		Any anyValue = ORB.init().create_any();
		
		if (arg0.statusCode.contains("GET_DISP_MSG") && arg0.equipType.contains("AVMS")){
			AVMSMsgPageDataHelper.insert(anyValue, insert_avms_msg_page_data());
			arg0.statusValue = anyValue;
		
		}else if (arg0.statusCode.contains("GET_DIM_LVL") && arg0.equipType.contains("AVMS")){
			stAVMS_CurrDimLvlHelper.insert(anyValue, insert_avms_curr_dimlvl());
			arg0.statusValue = anyValue;
		
		}else if (arg0.statusCode.contains("GET_DISP_MSG") && arg0.equipType.contains("EVMS")){
			EVMSMsgPageDataHelper.insert(anyValue, insert_evms_msg_page_data());
			arg0.statusValue = anyValue;
		
		}else if (arg0.statusCode.contains("GET_DIM_LVL") && arg0.equipType.contains("EVMS")){
			stEVMS_CurrDimLvlHelper.insert(anyValue, insert_evms_curr_dimlvl());
			arg0.statusValue = anyValue;
		
		}else if (arg0.statusCode.contains("GET_DISP_MSG") && arg0.equipType.contains("TMD")){
			TMDMsgPageDataHelper.insert(anyValue, insert_tmd_msg_page_data());
			arg0.statusValue = anyValue;
		
		}else if (arg0.statusCode.contains("GET_DIM_LVL") && arg0.equipType.contains("TMD")){
			stTMD_CurrDimLvlHelper.insert(anyValue, insert_tmd_curr_dimlvl());
			arg0.statusValue = anyValue;
		
		/*}else if (arg0.statusCode.contains("GET_DISP_MSG") && arg0.equipType.contains("TSD")){
			TSDMsgPageDataHelper.insert(anyValue, insert_tsd_msg_page_data());
			arg0.statusValue = anyValue;
		
		}else if (arg0.statusCode.contains("GET_DIM_LVL") && arg0.equipType.contains("TSD")){
			stTSD_CurrDimLvlHelper.insert(anyValue, insert_tsd_curr_dimlvl());
			arg0.statusValue = anyValue;*/
		
		}else if (arg0.statusCode.contains("DISP_ASP") && arg0.equipType.contains("LUS")){
			anyValue.insert_short(Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"statusValue")));
			arg0.statusValue = anyValue;
		
		}else if (arg0.statusCode.contains("GET_DIM_LVL") && arg0.equipType.contains("LUS")){
			stLUS_CurrDimLvlHelper.insert(anyValue, insert_lus_curr_dimlvl());
			arg0.statusValue = anyValue;
		
		}else if (arg0.statusCode.contains("MSG_LIST") && arg0.equipType.contains("RBIW")){
			stRBIW_CurrMsgHelper.insert(anyValue, insert_rbiw_curr_msg());
			arg0.statusValue = anyValue;
		
		}else if (arg0.statusCode.contains("MSG_LIST") && arg0.equipType.contains("RBBI")){
			stRBBI_CurrMsgHelper.insert(anyValue, insert_rbbi_curr_msg());
			arg0.statusValue = anyValue;
		
		}else if (arg0.statusCode.contains("PLC")){
			anyValue.insert_string(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"statusValue"));
			arg0.statusValue = anyValue;
		
		}
		
		return arg0;
	}
	
	/**
	 * Plant Reading Data Container
	 */
	public static PlantReadingData insert_plant_reading_data(){
		
		PlantReadingData arg0 = new PlantReadingData();
		
		arg0.equipType = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"equipType");
		
		arg0.equipID = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"equipID");
		
		arg0.detTime = Long.parseLong(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"detTime"));
		
		arg0.readingCode = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"readingCode");
		
		arg0.readingValue = Any.class.cast(arg0.equipID);
		
		return arg0;
	}
	
	/**
	 * AVMS Message Page Data Container
	 */
	public static AVMSMsgPageData insert_avms_msg_page_data(){
		
		AVMSMsgPageData arg0 = new AVMSMsgPageData();
		
		arg0.msgType = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgType");
		
		arg0.msg = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msg");
		
		arg0.flashing = Boolean.parseBoolean(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"flashing"));
		
		arg0.duration = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"duration"));
		
		return arg0;
	}
	
	/**
	 * TMD Message Page Data Container
	 */
	public static TMDMsgPageData insert_tmd_msg_page_data(){
		
		TMDMsgPageData arg0 = new TMDMsgPageData();
		
		arg0.msgType = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgType");
		
		arg0.msg = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msg");
		
		arg0.flashing = Boolean.parseBoolean(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"flashing"));
		
		arg0.duration = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"duration"));
		
		return arg0;
	}
	
	/**
	 * EVMS Message Page Data Container
	 */
	public static EVMSMsgPageData insert_evms_msg_page_data(){
		
		EVMSMsgPageData arg0 = new EVMSMsgPageData();
		
		arg0.msgType = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgType");
		
		arg0.msg = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msg");
		
		arg0.flashing = Boolean.parseBoolean(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"flashing"));
		
		arg0.duration = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"duration"));
		
		return arg0;
	}
	
	/**
	 * TSD Message Page Data Container
	 
	public static TSDMsgPageData insert_tsd_msg_page_data(){
		
		TSDMsgPageData arg0 = new TSDMsgPageData();
		
		arg0.picCode = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"picCode");
		
		arg0.flashing = Boolean.parseBoolean(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"detTime"));
		
		arg0.duration = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"readingCode"));
		
		return arg0;
	}*/
	
	/**
	 * VMS Message Page Data Container
	 */
	public static VMSMsgData insert_vms_msg_page_data(Any pagesValue){
		
		VMSMsgData arg0 = new VMSMsgData();
		
		arg0.categoryID = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"categoryID");
		
		arg0.equipType = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"equipType");
		
		arg0.expresswayCode = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"expresswayCode");
		
		arg0.inhibition = Boolean.parseBoolean(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"inhibition"));
		
		arg0.pages = pagesValue;
		
		return arg0;
	}
	
	
	/**
	 * RBI Current Message Data Container
	 */
	public static stRBBI_CurrMsg insert_rbbi_curr_msg(){
		
		stRBBI_CurrMsg arg0 = new stRBBI_CurrMsg();
		
		arg0.msgID = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.channel = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"channel"));
		
		return arg0;
	}
	
	/**
	 * RBIW Current Message Data Container
	 */
	public static stRBIW_CurrMsg insert_rbiw_curr_msg(){
		
		stRBIW_CurrMsg arg0 = new stRBIW_CurrMsg();
		
		arg0.msgID = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.channel = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"channel"));
		
		return arg0;
	}
	
	/**
	 * AVMS Current Dim Level Data Container
	 */
	public static stAVMS_CurrDimLvl insert_avms_curr_dimlvl(){
		
		stAVMS_CurrDimLvl arg0 = new stAVMS_CurrDimLvl();
		
		arg0.dimLevel = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.dimMode = Byte.parseByte(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"channel"));
		
		return arg0;
	}
	
	/**
	 * EVMS Current Dim Level Data Container
	 */
	public static stEVMS_CurrDimLvl insert_evms_curr_dimlvl(){
		
		stEVMS_CurrDimLvl arg0 = new stEVMS_CurrDimLvl();
		
		arg0.dimLevel = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.dimMode = Byte.parseByte(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"channel"));
		
		return arg0;
	}
	
	/**
	 * TMD Current Dim Level Data Container
	 */
	public static stTMD_CurrDimLvl insert_tmd_curr_dimlvl(){
		
		stTMD_CurrDimLvl arg0 = new stTMD_CurrDimLvl();
		
		arg0.dimLevel = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.dimMode = Byte.parseByte(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"channel"));
		
		return arg0;
	}
	
	/**
	 * TSD Current Dim Level Data Container
	public static stTSD_CurrDimLvl insert_tsd_curr_dimlvl(){
		
		stTSD_CurrDimLvl arg0 = new stTSD_CurrDimLvl();
		
		arg0.dimLevel = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.dimMode = Byte.parseByte(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"channel"));
		
		return arg0;
	} */
	
	/**
	 * LUS Current Dim Level Data Container
	 */
	public static stLUS_CurrDimLvl insert_lus_curr_dimlvl(){
		
		stLUS_CurrDimLvl arg0 = new stLUS_CurrDimLvl();
		
		arg0.dimLevel = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.dimMode = Byte.parseByte(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"channel"));
		
		return arg0;
	}
	
	/**
	 * CV AVMS Set Dim Level Data Container
	 */
	public static cvAVMS_SetDimLvl insert_cv_avms_set_dimlvl(){
		
		cvAVMS_SetDimLvl arg0 = new cvAVMS_SetDimLvl();
		
		arg0.dimLevel = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.dimMode = Byte.parseByte(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"channel"));
		
		return arg0;
	}
	
	/**
	 * CV EVMS Set Dim Level Data Container
	 */
	public static cvEVMS_SetDimLvl insert_cv_evms_set_dimlvl(){
		
		cvEVMS_SetDimLvl arg0 = new cvEVMS_SetDimLvl();
		
		arg0.dimLevel = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.dimMode = Byte.parseByte(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"channel"));
		
		return arg0;
	}
	
	/**
	 * CV TMD Set Dim Level Data Container
	 */
	public static cvTMD_SetDimLvl insert_cv_tmd_set_dimlvl(){
		
		cvTMD_SetDimLvl arg0 = new cvTMD_SetDimLvl();
		
		arg0.dimLevel = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.dimMode = Byte.parseByte(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"channel"));
		
		return arg0;
	}
	
	/**
	 * CV TSD Set Dim Level Data Container
	 
	public static cvTSD_SetDimLvl insert_cv_tsd_set_dimlvl(){
		
		cvTSD_SetDimLvl arg0 = new cvTSD_SetDimLvl();
		
		arg0.dimLevel = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.dimMode = Byte.parseByte(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"channel"));
		
		return arg0;
	}*/
	
	/**
	 * CV LUS Set Dim Level Data Container
	 */
	public static cvLUS_SetDimLvl insert_cv_lus_set_dimlvl(){
		
		cvLUS_SetDimLvl arg0 = new cvLUS_SetDimLvl();
		
		arg0.dimLevel = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.dimMode = Byte.parseByte(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"channel"));
		
		return arg0;
	}
	
	/**
	 * CV AVMS Load Graphic Data Container
	 * @throws IOException 
	 */
	public static cvAVMS_LoadGraphic insert_cv_avms_load_graphic() throws IOException{
		
		cvAVMS_LoadGraphic arg0 = new cvAVMS_LoadGraphic();
		
		arg0.slotID = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.bitmap = App_Properties.getBytesFromFile(new File(App_Properties.getValue("AVMS_LoadGraphic")));
		
		return arg0;
	}
	
	/**
	 * CV EVMS Load Graphic Data Container
	 */
	public static cvEVMS_LoadGraphic insert_cv_evms_load_graphic() throws IOException{
		
		cvEVMS_LoadGraphic arg0 = new cvEVMS_LoadGraphic();
		
		arg0.slotID = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.bitmap = App_Properties.getBytesFromFile(new File(App_Properties.getValue("EVMS_LoadGraphic")));
		
		return arg0;
	}
	
	/**
	 * CV TMD Load Graphic Data Container
	 */
	public static cvTMD_LoadGraphic insert_cv_tmd_load_graphic() throws IOException{
		
		cvTMD_LoadGraphic arg0 = new cvTMD_LoadGraphic();
		
		arg0.slotID = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.bitmap = App_Properties.getBytesFromFile(new File(App_Properties.getValue("TMD_LoadGraphic")));
		
		return arg0;
	}
	
	
	/**
	 * CV TSD Load Graphic Data Container
	 
	public static cvTSD_LoadGraphic insert_cv_tsd_load_graphic() throws IOException{
		
		cvTSD_LoadGraphic arg0 = new cvTSD_LoadGraphic();
		
		arg0.slotID = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.bitmap = App_Properties.getBytesFromFile(new File(App_Properties.getValue("TSD_LoadGraphic")));
		
		return arg0;
	}*/
	
	/**
	 * CV AVMS Display Text Data Container
	 */
	public static cvAVMS_DispText insert_cv_avms_disp_text(){
		
		cvAVMS_DispText arg0 = new cvAVMS_DispText();
		
		arg0.line1 = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"line1");
		
		arg0.line2 = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"line2");
		
		arg0.line3 = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"line3");
		
		return arg0;
	}
	
	/**
	 * CV EVMS Display Text Data Container
	 */
	public static cvEVMS_DispText insert_cv_evms_disp_text(){
		
		cvEVMS_DispText arg0 = new cvEVMS_DispText();
		
		arg0.line1 = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"line1");
		
		arg0.line2 = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"line2");
		
		arg0.line3 = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"line3");
		
		return arg0;
	}
	
	/**
	 * CV TMD Display Text Data Container
	 */
	public static cvTMD_DispText insert_cv_tmd_disp_text(){
		
		cvTMD_DispText arg0 = new cvTMD_DispText();
		
		arg0.line1 = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"line1");
		
		arg0.line2 = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"line2");
		
		arg0.line3 = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"line3");
		
		return arg0;
	}
	
	/**
	 * RBBI Record Message Data Container
	 */
	public static cvRBBI_RecMsg insert_cv_rbbi_rec_msg(){
		
		cvRBBI_RecMsg arg0 = new cvRBBI_RecMsg();
		
		arg0.msgID = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"msgID"));
		
		arg0.title = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"title");
		
		arg0.descText = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"descText");
		
		arg0.zone = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"zone"));
		
		arg0.filename = STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"filename");
		
		return arg0;
	}
	
	/**
	 * RBBI Play Message Data Container
	 */
	public static cvRBBI_PlayMsg insert_cv_rbbi_play_msg(stRBBI_CurrMsg[] msgs){
		
		cvRBBI_PlayMsg arg0 = new cvRBBI_PlayMsg();
		
		arg0.msgs = msgs;
		
		arg0.loopMsg = Byte.parseByte(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"loopMsg"));
		
		arg0.loopInterval = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"loopInterval"));
		
		return arg0;
	}
	
	/**
	 * RBIW Play Message Data Container
	 */
	public static cvRBIW_PlayMsg insert_cv_rbiw_play_msg(stRBIW_CurrMsg[] msgs){
		
		cvRBIW_PlayMsg arg0 = new cvRBIW_PlayMsg();
		
		arg0.msgs = msgs;
		
		arg0.loopMsg = Byte.parseByte(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"loopMsg"));
		
		arg0.loopInterval = Short.parseShort(STRING_MAP_FIELDS.get(arg0.getClass().getSimpleName()+"loopInterval"));
		
		return arg0;
	}
	
	/**
	 * Creates a random generated number from 1 to 10
	 */
	public static int random_generated_numbers(){
		Random random = new Random();
		return random.nextInt(10);
	}

	/**
	 * Creates a dummy partner data
	 */
	public static PartnerData insert_partner_data(){
		
		PartnerData arg0 = new PartnerData();
		
		arg0.notifyDateTime = (new Date().getTime());
		arg0.arrivalDateTime = (new Date().getTime());
		arg0.departDateTime = (new Date().getTime());
		arg0.officerName = "Barney";
		arg0.vehicleNo = "123";
		arg0.partnerType = (byte) random_generated_numbers();
		
		return arg0;
	}
	
	/**
	 * Creates a dummy towing data
	 */
	public static TowingData insert_towing_data(){
		
		TowingData arg0 = new TowingData ();
		
		arg0.notifyDateTime = (new Date().getTime());
		arg0.arrivalDateTime = (new Date().getTime()); 
		arg0.departDateTime = (new Date().getTime()); 
		arg0.officerName= "Barney";
		arg0.towedVehicleNo = "123";
		arg0.towingVehicleNo = "312";
		arg0.towedVehicleCat = (byte) random_generated_numbers();
		arg0.towingVehicleCat = (byte) random_generated_numbers();
		arg0.towingCompany = "Barney Pte Ltd Co.";
		arg0.reportNo = "3";
		arg0.carParkNo = "4";
		arg0.towingType = (byte) random_generated_numbers();   

		return arg0;
	}
	
	/**
	 * Creates a incident data
	 */
	public static IncidentData[]  insert_incident_data(){
		
		byte[] seqByte = {1, 3, 4, 5, 7, 8, 14};
		
		IncidentData[] obj0 = new IncidentData[seqByte.length];
		
		for(int x = 0; x<seqByte.length; x++){
			
			IncidentData arg0 = new IncidentData();
			
			arg0.incidentID = 33443;
			arg0.stIncidentID = 33455;
			arg0.incidentType = seqByte[x];
			arg0.state = 1;
			arg0.startDateTime = (new Date().getTime()); 
			arg0.endDateTime = (new Date().getTime()); 
			arg0.congStatus = true;
			arg0.roadName = "FCT";
			arg0.direction = 1;
			arg0.upPoint = (float) 0.45;
			arg0.dnPoint = (float) 0.45;
			arg0.laneBlockage = "19999991211";
			arg0.cameraID = "";
			arg0.cause = 0;
			arg0.source = 12;
			arg0.sourceOther = "0";
			arg0.locationType = 1;
			arg0.locationCode = 0;
			arg0.locationDetail = "";
			arg0.congStartDateTime = (new Date().getTime()); 
			arg0.congEndDateTime = (new Date().getTime()); 
			arg0.congEndPointKm = 99;
			arg0.accidentType = 7;
			arg0.accidentTypeOther = "99";
			arg0.roadState = 0;
			arg0.fatalNo = 0;
			arg0.seriousNo = 0;
			arg0.slightNo = 9;
			arg0.timeOfRemoval = (new Date().getTime()); 
			arg0.damage = "0";
			arg0.dangerType = 0;
			arg0.dangerTypeOther = "8";
			arg0.workPermitNo = "22";
			arg0.contractCompany = "Barney Pte Ltd Co";
			arg0.supervisorName = "Barney";
			arg0.supervisorContactNo = "65789988";
			arg0.roadWorkType = 3;
			arg0.roadWorkTypeOther = "";
			arg0.valuable = "None";
			arg0.clearByTP = false;
			arg0.clearTPOfficer = "Barney";
			arg0.unattendedVehicleOther = "2";
			arg0.breakDownType = 8;
			arg0.breakDownTypeOther = "0";
			arg0.obstacleType = 9;
			arg0.obstacleTypeOther = "7";
			arg0.trafficState = 6;
			arg0.weatherEvent = 3;
			arg0.weatherDetail = 2;
			arg0.opinion = 1;
			arg0.visibility = 1;
			arg0.comments = "test";
		
			List<IDLEntity> getPartnerListData = new LinkedList<IDLEntity>();
			List<IDLEntity> getTowingListData = new LinkedList<IDLEntity>();
			
			getPartnerListData.add(insert_partner_data());
			getTowingListData.add(insert_towing_data());
			
			arg0.partner = ((PartnerData[])getPartnerListData.toArray((new PartnerData[0])));
			arg0.towing = ((TowingData[])getTowingListData.toArray((new TowingData[0])));
			
			obj0[x] = arg0;
		}
		
		return obj0;
	}
	
	
}
