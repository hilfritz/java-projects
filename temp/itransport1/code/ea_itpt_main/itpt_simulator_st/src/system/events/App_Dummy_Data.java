package system.events;

import java.sql.*;
import java.util.*;
import java.util.Date;
import org.omg.CORBA.*;
import itransportITPMS.*;
import system.data.Logger;
import system.globals.Globals;
import org.omg.CORBA.portable.*;

public class App_Dummy_Data extends Logger{

	public static int random_generated_numbers(){
		Random random = new Random();
		return random.nextInt(10);
	}
	
	
	/***
	 *	Dummy data for testing the Structure Only. 
	 */
	public static EquipStatusData dummy_eqt_status(){
		
		EquipStatusData arg0 = new EquipStatusData();

		arg0.detTime = (new Date().getTime());
		arg0.equipID = "AVMS_01_00501";
		arg0.equipType = "AVMS";
		arg0.statusCode = "1";
		
		itransportITPMS.AVMSMsgPageData arg11 = new itransportITPMS.AVMSMsgPageData();
		arg11.msgType = "T";
		arg11.msg = "line 1 | line 2 | line 3";
		arg11.flashing = true;
		arg11.duration = (short) 3;
		
		Any anyMsgPage = ORB.init().create_any();
		itransportITPMS.AVMSMsgPageDataHelper.insert(anyMsgPage, arg11);
		
				
		itransportITPMS.stAVMS_CurrDimLvl arg1 = new itransportITPMS.stAVMS_CurrDimLvl();
		arg1.dimLevel = (short) random_generated_numbers();
		arg1.dimMode = (byte) random_generated_numbers();
		
		Any anyPage = ORB.init().create_any();
		itransportITPMS.stAVMS_CurrDimLvlHelper.insert(anyPage, arg1);
		
		arg0.statusValue = anyMsgPage;
		
		return arg0;
	}
	
	public static EquipStatusData[] dummy_all_eqt_status(){
		
		EquipStatusData[] arg0 = null;
		
		EquipStatusData arg1 = new EquipStatusData();
		
		arg1.detTime = (new Date().getTime());
		arg1.equipID = "AVMS_01_00501";
		arg1.equipType = "AVMS";
		arg1.statusCode = "1";
		
		itransportITPMS.AVMSMsgPageData arg11 = new itransportITPMS.AVMSMsgPageData();
		arg11.msgType = "T";
		arg11.msg = "line 1 | line 2 | line 3";
		arg11.flashing = true;
		arg11.duration = (short) 3;
		
		
		Any anyMsgPage = ORB.init().create_any();
		itransportITPMS.AVMSMsgPageDataHelper.insert(anyMsgPage, arg11);
		
		arg1.statusValue = anyMsgPage;
		
		
		EquipStatusData arg2 = new EquipStatusData();
		
		arg2.detTime = (new Date().getTime());
		arg2.equipID = "AVMS_01_00501";
		arg2.equipType = "AVMS";
		arg2.statusCode = "1";

		itransportITPMS.stAVMS_CurrDimLvl arg12 = new itransportITPMS.stAVMS_CurrDimLvl();
		arg12.dimLevel = (short) random_generated_numbers();
		arg12.dimMode = (byte) random_generated_numbers();
		
		Any anyPage = ORB.init().create_any();
		itransportITPMS.stAVMS_CurrDimLvlHelper.insert(anyPage, arg12);
		
		arg2.statusValue = anyPage;
		
		List<IDLEntity> getEquipStatusData = new LinkedList<IDLEntity>();
		
		getEquipStatusData.add(arg1);
		getEquipStatusData.add(arg2);
		
		arg0 =  ((EquipStatusData[])getEquipStatusData.toArray((new EquipStatusData[0])));
		
		return arg0;
	}
	
	
	public static PartnerData dummy_partner_data(){
		
		PartnerData arg0 = new PartnerData();
		
		arg0.notifyDateTime = (new Date().getTime());
		arg0.arrivalDateTime = (new Date().getTime());
		arg0.departDateTime = (new Date().getTime());
		arg0.officerName = "Barney";
		arg0.vehicleNo = "123";
		arg0.partnerType = (byte) random_generated_numbers();
		
		return arg0;
	}
	
	public static TowingData dummy_towing_data(){
		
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
	
	
	public static IncidentData  dummy_incident_data(){
		
		IncidentData arg0 = new IncidentData();
		
		arg0.incidentID = 33443;
		arg0.stIncidentID = 33455;
		arg0.incidentType = 1;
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
		
		getPartnerListData.add(dummy_partner_data());
		getTowingListData.add(dummy_towing_data());
		
		arg0.partner = ((PartnerData[])getPartnerListData.toArray((new PartnerData[0])));
		arg0.towing = ((TowingData[])getTowingListData.toArray((new TowingData[0])));
		
		return arg0;
	}
	
	public static PPCmdData[] dummy_ppcmd_data(){
		
		PPCmdData[] arg0 = new PPCmdData[2];
		
		PPCmdData arg1 = new PPCmdData();
		arg1.cmdID = 003;
		arg1.sysID = "FCT";
		arg1.ctrl = dummy_remotectrldata();
		
		arg0[0] = arg1;
		arg0[1] = arg1;
		
		return arg0;
	}
	
	public static PredefPlanData dummy_predefplandata(){
		
		PredefPlanData arg0 = new PredefPlanData();
		
		arg0.ppID = 2345;
		arg0.ppDesc = "FCT";
		arg0.ppType = 2;
		arg0.externalID = 183;
		arg0.inhibition = 0;
		arg0.fireMode = 0;
		arg0.deactivation = 0;
		arg0.cmdList = dummy_ppcmd_data();
		
		return arg0;
		
	}
	
	public static PredefPlanData[] dummy_all_predefplandata(){
		
		PredefPlanData[] arg0 = new PredefPlanData[4];
		
		PredefPlanData arg1 = new PredefPlanData();
		
		arg1.ppID = 2345;
		arg1.ppDesc = "Zone_442_Plant_Fire_Plan - Activation Scenario";
		arg1.ppType = 3;
		arg1.externalID = 183;
		arg1.inhibition = 0;
		arg1.fireMode = 1;
		arg1.deactivation = 0;
		arg1.cmdList = dummy_ppcmd_data();
		
		PredefPlanData arg2 = new PredefPlanData();
		
		arg2.ppID = 2346;
		arg2.ppDesc = "Tunnel Fire Plan Exit Clem Ave Merchant  - Seek SOE approval bef";
		arg2.ppType = 3;
		arg2.externalID = 184;
		arg2.inhibition = 0;
		arg2.fireMode = 1;
		arg2.deactivation = 0;
		arg2.cmdList = dummy_ppcmd_data();
		
		PredefPlanData arg3 = new PredefPlanData();
		
		arg3.ppID = 2347;
		arg3.ppDesc = "South_Tunnel_Pedestrian_Door_Plan_2 - Deactivation Scenario";
		arg3.ppType = 3;
		arg3.externalID = 185;
		arg3.inhibition = 0;
		arg3.fireMode = 0;
		arg3.deactivation = 1;
		arg3.cmdList = dummy_ppcmd_data();
		
		PredefPlanData arg4 = new PredefPlanData();
		
		arg4.ppID = 2348;
		arg4.ppDesc = "ITPMS";
		arg4.ppType = 3;
		arg4.externalID = 186;
		arg4.inhibition = 0;
		arg4.fireMode = 0;
		arg4.deactivation = 0;
		arg4.cmdList = dummy_ppcmd_data();
		
		arg0[0] = arg1;
		arg0[1] = arg2;
		arg0[2] = arg3;
		arg0[3] = arg4;
		
		return arg0;
		
	}
	
	
	public static RemoteCtrlData dummy_remotectrldata(){
		
		RemoteCtrlData arg0 = new RemoteCtrlData();
		
		arg0.equipType = "AVMS";
		arg0.equipID = "AVMS_01_00501";
		arg0.cmdCode = "DISP_AH_MSG";

		AVMSMsgPageData[] arg1 = new AVMSMsgPageData[1];
		arg1[0] = dummy_avmsmsg_page_data("T", "test 1|test 3|test 5", "0");
		
		Any anyPage = ORB.init().create_any();
		
		AVMSMsgPageDataSeqHelper.insert(anyPage,arg1);
		
		arg0.cmdValue = anyPage;
		
		/* Passed the data for processing */
		Logger.read_buffered_data(arg1);
		
		return arg0;
		
	}
	
	public static AVMSMsgPageData dummy_avmsmsg_page_data(String strMsgType, String strMsg, String strFlashing){
		
		AVMSMsgPageData arg0 = new AVMSMsgPageData();
		
		arg0.msgType = strMsgType;
		arg0.msg = strMsg;
		arg0.flashing = Boolean.parseBoolean(strFlashing);
		arg0.duration = 3;
		
		return arg0;
	}
	
	public static EVMSMsgPageData dummy_evmsmsg_page_data(String strMsgType, String strMsg, String strFlashing){
		
		EVMSMsgPageData arg0 = new EVMSMsgPageData();
		
		arg0.msgType = strMsgType;
		arg0.msg = strMsg;
		arg0.flashing = Boolean.parseBoolean(strFlashing);
		arg0.duration = 2;
		
		return arg0;
	}
	
	public static TMDMsgPageData dummy_tmdmsg_page_data(String strMsgType, String strMsg, String strFlashing){
		
		TMDMsgPageData arg0 = new TMDMsgPageData();
		
		arg0.msgType = strMsgType;
		arg0.msg = strMsg;
		arg0.flashing = Boolean.parseBoolean(strFlashing);
		arg0.duration = 2;

		return arg0;
	}
	
	/*public static TSDMsgPageData dummy_tsdmsg_page_data(String picCode, String strFlashing){
		
		TSDMsgPageData arg0 = new TSDMsgPageData();
		
		arg0.picCode = picCode;
		arg0.flashing = Boolean.parseBoolean(strFlashing);
		arg0.duration = 3;
		
		return arg0;
		
	}*/
	
	public static VMSMsgData dummy_vmsmsg_page_data(){
		
		VMSMsgData arg0 = new VMSMsgData();
		
		arg0.categoryID = "CatID_56";
		arg0.equipType = "tvs";
		arg0.expresswayCode = "AVMS";
		arg0.inhibition = true;
		
		Any anyPage = ORB.init().create_any();
		//AVMSMsgPageDataHelper.insert(anyPage,dummy_avmsmsg_page_data());
		
		arg0.pages = anyPage;
		
		return arg0;
		
	}
	
	public static VMSMsgData[] dummy_all_vmsmsg_page_data(String shrtcategoryID, String strequipType, String strEwayCode) throws SQLException{
		
		VMSMsgData[] arg0 = null;
		
		String strQueryCommands = null;
		
		List<IDLEntity> getVMSMsgData = new ArrayList<IDLEntity>();
		
	   /* No need to commit since it sends query */
	   Globals.DB_CONNECTION.setAutoCommit(false);
       
		/* Initialize the statement object */
       Statement objStatement = Globals.DB_CONNECTION.createStatement();
       
       if (strequipType.contains("AVMS")){
    	   strQueryCommands =   "select page_flag, page_msg, flash_mode "+"from sim_st_avms_library where expressway_code='"+strEwayCode+
    	   						"' and category_label='"+shrtcategoryID+"' and inhibition='0'";
       }else if (strequipType.contains("TMD")){
    	   strQueryCommands =   "select page_flag, page_msg, flash_mode "+"from sim_st_tmd_library where expressway_code='"+strEwayCode+
				"' and category_label='"+shrtcategoryID+"' and inhibition='0'";  
       }else if (strequipType.contains("EVMS")){
    	   strQueryCommands =   "select page_flag, page_msg, flash_mode "+"from sim_st_evms_library where expressway_code='"+strEwayCode+
			"' and category_label='"+shrtcategoryID+"' and inhibition='0'"; 
       }else if (strequipType.contains("TSD")){
    	   strQueryCommands =   "select pic_code, flash_mode "+"from sim_st_tsd_library where expressway_code='"+strEwayCode+
			"' and category_label='"+shrtcategoryID+"' and inhibition='0'";
       }
       
       /* Execute the statement based from the query string */
       ResultSet objResults = objStatement.executeQuery(strQueryCommands);
       
	   /* Retrieve the data inside by adding to the list */
	   while (objResults.next()) {
		   
			VMSMsgData arg1 = new VMSMsgData();
			
			arg1.categoryID = shrtcategoryID;
			arg1.equipType = strequipType;
			arg1.expresswayCode = strEwayCode;
			arg1.inhibition = true;
			
			Any anyPage = ORB.init().create_any();
			
			if (arg1.equipType.contains("AVMS")){
				
				List<IDLEntity> getAVMSMsgData = new ArrayList<IDLEntity>();
				
				AVMSMsgPageData eachArg = new AVMSMsgPageData();
				
				eachArg = dummy_avmsmsg_page_data(objResults.getString("page_flag"), 
						 objResults.getString("page_msg"), 
						 objResults.getString("flash_mode"));
				
				getAVMSMsgData.add(eachArg);
				
				AVMSMsgPageData[] getAllAVMSData =  ((AVMSMsgPageData[])getAVMSMsgData.toArray((new AVMSMsgPageData[getAVMSMsgData.size()])));
				AVMSMsgPageDataSeqHelper.insert(anyPage,getAllAVMSData);
				
			}else if (arg1.equipType.contains("EVMS")){
				
				List<IDLEntity> getAVMSMsgData = new ArrayList<IDLEntity>();
				
				EVMSMsgPageData eachArg = new EVMSMsgPageData();
				
				eachArg = dummy_evmsmsg_page_data(objResults.getString("page_flag"), 
						 objResults.getString("page_msg"), 
						 objResults.getString("flash_mode"));
				
				getAVMSMsgData.add(eachArg);

				EVMSMsgPageData[] getAllAVMSData =  ((EVMSMsgPageData[])getAVMSMsgData.toArray((new EVMSMsgPageData[getAVMSMsgData.size()])));
				EVMSMsgPageDataSeqHelper.insert(anyPage,getAllAVMSData);

			}else if (arg1.equipType.contains("TMD")){
				List<IDLEntity> getAVMSMsgData = new ArrayList<IDLEntity>();
				
				TMDMsgPageData eachArg = new TMDMsgPageData();
				
				eachArg = dummy_tmdmsg_page_data(objResults.getString("page_flag"), 
						 objResults.getString("page_msg"), 
						 objResults.getString("flash_mode"));
				
				getAVMSMsgData.add(eachArg);
				
				TMDMsgPageData[] getAllAVMSData =  ((TMDMsgPageData[])getAVMSMsgData.toArray((new TMDMsgPageData[getAVMSMsgData.size()])));
				TMDMsgPageDataSeqHelper.insert(anyPage,getAllAVMSData);
			
			}
			/*else if (arg1.equipType.contains("TSD")){
				
				List<IDLEntity> getAVMSMsgData = new ArrayList<IDLEntity>();
				
				TSDMsgPageData eachArg = new TSDMsgPageData();
				
				eachArg = dummy_tsdmsg_page_data(objResults.getString("pic_code"), 
						 objResults.getString("flash_mode"));
				
				getAVMSMsgData.add(eachArg);
				
				TSDMsgPageData[] getAllAVMSData =  ((TSDMsgPageData[])getAVMSMsgData.toArray((new TSDMsgPageData[getAVMSMsgData.size()])));
				TSDMsgPageDataSeqHelper.insert(anyPage,getAllAVMSData);
			}*/
			
			arg1.pages = anyPage;

			getVMSMsgData.add(arg1);
		   
       }
        
       /* Terminates the Session */
       objStatement.close();
		
		
	   arg0 = ((VMSMsgData[])getVMSMsgData.toArray((new VMSMsgData[0])));
		
	   return arg0;
		
	}
	
	
	public static TechAlarmData dummy_tech_alarm_data(){
		
		TechAlarmData arg0 = new TechAlarmData();
		
		arg0.equipID = "AVMS_xxx_yyy";
		arg0.failureClass  = "AVMS";
		arg0.alarmCode = "AVM_xxx";
		arg0.detTime = (new Date().getTime());
		arg0.status = 1;

		return arg0;
	}
	
	public static TechAlarmData[] dummy_all_tech_alarm_data(){
		
		TechAlarmData[] arg0 = null;
		
		TechAlarmData arg1 = new TechAlarmData();
		
		arg1.equipID = "AVMS_xxx_yyy";
		arg1.failureClass  = "AVMS";
		arg1.alarmCode = "AVM_xxx";
		arg1.detTime = (new Date().getTime());
		arg1.status = 1;
		
		List<IDLEntity> getTechAlarmData = new LinkedList<IDLEntity>();
		
		getTechAlarmData.add(arg1);
		
		arg0 =  ((TechAlarmData[])getTechAlarmData.toArray((new TechAlarmData[0])));
		
		return arg0;
	}
	
	
	public static ReadingAlarmData  dummy_reading_alarm_data(){
		
		ReadingAlarmData arg0 = new ReadingAlarmData ();
		
		arg0.equipID = "AlarmID_xxx_yyyy";
		arg0.failureClass = "1";
		arg0.alarmCode = "12";
		arg0.detTime = (new Date().getTime());
		arg0.status = 1;

		return arg0;
	}
	
	public static ReadingAlarmData[]  dummy_all_reading_alarm_data(){
		
		ReadingAlarmData[] arg0 = null;
		
		ReadingAlarmData arg1 = new ReadingAlarmData ();
		
		arg1.equipID = "AlarmID_xxx_yyyy";
		arg1.failureClass = "1";
		arg1.alarmCode = "12";
		arg1.detTime = (new Date().getTime());
		arg1.status = 1;
		
		List<IDLEntity> getReadingAlarmData = new LinkedList<IDLEntity>();
		
		getReadingAlarmData.add(arg1);
		
		arg0 =  ((ReadingAlarmData[])getReadingAlarmData.toArray((new ReadingAlarmData[0])));
		
		return arg0;
	}
	
	public static TrafficMeasureData  dummy_traffic_measure_data(){
		
		TrafficMeasureData arg0 = new TrafficMeasureData ();
		
		arg0.equipID = "TrafficID_xxx_yyy";
		arg0.detTime = (new Date().getTime());
		arg0.laneID = 2;
		arg0.averageSpeed = (short) random_generated_numbers();
		arg0.averageOccupancy = (short) random_generated_numbers();
		arg0.averageHeadway = (short) random_generated_numbers();
		arg0.totalVolume = (short) random_generated_numbers();
		arg0.class1Volume = (short) random_generated_numbers();
		arg0.class2Volume = (short) random_generated_numbers();
		arg0.class3Volume = (short) random_generated_numbers();
		arg0.class4Volume = (short) random_generated_numbers();
		arg0.class5Volume = (short) random_generated_numbers();
		
		return arg0;
	}
	
	public static TrafficMeasureData[]  dummy_all_traffic_measure_data(){
		
		TrafficMeasureData[] arg0 = null;
		
		TrafficMeasureData arg1 = new TrafficMeasureData ();
		
		arg1.equipID = "DET_00_20601";
		arg1.detTime = (new Date().getTime());
		arg1.laneID = 2;
		arg1.averageSpeed = (short) random_generated_numbers();
		arg1.averageOccupancy = (short) random_generated_numbers();
		arg1.averageHeadway = (short) random_generated_numbers();
		arg1.totalVolume = (short) random_generated_numbers();
		arg1.class1Volume = (short) random_generated_numbers();
		arg1.class2Volume = (short) random_generated_numbers();
		arg1.class3Volume = (short) random_generated_numbers();
		arg1.class4Volume = (short) random_generated_numbers();
		arg1.class5Volume = (short) random_generated_numbers();
		
		List<IDLEntity> getTrafficMeasureData = new LinkedList<IDLEntity>();
		
		getTrafficMeasureData.add(arg1);
		
		arg0 =  ((TrafficMeasureData[])getTrafficMeasureData.toArray((new TrafficMeasureData[0])));
		
		return arg0;
	}
	
	public static TrafficAlertData dummy_traffic_alert(){
		
		TrafficAlertData arg0 = new TrafficAlertData ();
		
		arg0.alertID = "TrafficAlertID_xxx_yyyy";
		arg0.detTime = (new Date().getTime());
		arg0.equipID = "tvs_xxx_yyy";
		arg0.laneAffected = 2;
		arg0.incidentType = "heavy_traffic";
		
		return arg0;
	}
	
	public static TrafficAlertData[] dummy_all_traffic_alert(){
		
		TrafficAlertData[] arg0 = null;
		
		TrafficAlertData arg1 = new TrafficAlertData ();
		
		arg1.alertID = "TrafficAlertID_xxx_yyyy";
		arg1.detTime = (new Date().getTime());
		arg1.equipID = "tvs_xxx_yyy";
		arg1.laneAffected = 2;
		arg1.incidentType = "heavy_traffic";
		
		List<IDLEntity> getTrafficAlertData = new LinkedList<IDLEntity>();
		
		getTrafficAlertData.add(arg1);
		
		arg0 =  ((TrafficAlertData[])getTrafficAlertData.toArray((new TrafficAlertData[0])));
		
		return arg0;
	}
	
	public static PlantReadingData  dummy_plant_reading_data(){
		
		PlantReadingData arg0 = new PlantReadingData();
		
		arg0.equipType = "AVMS";
		arg0.equipID = "AVMS_01_00501";
		arg0.detTime = (new Date().getTime());
		arg0.readingCode = "69";
		arg0.readingValue = Any.class.cast(arg0.equipID);

		return arg0;
	}
	
	public static PlantReadingData[] dummy_all_plant_reading_data(){
		
		Any anyPage = ORB.init().create_any();
		String[] stringS = {"19.0"};
		StringSeqHelper.insert(anyPage, stringS);
		
		PlantReadingData[] arg0 = null;
		
		PlantReadingData arg1 = new PlantReadingData();
		
		arg1.equipType = "AVMS";
		arg1.equipID = "AVMS_01_00501";
		arg1.detTime = (new Date().getTime());
		arg1.readingCode = "69";
		arg1.readingValue = anyPage;

		PlantReadingData arg2 = new PlantReadingData();
		
		arg2.equipType = "AVMS";
		arg2.equipID = "AVMS_01_00502";
		arg2.detTime = (new Date().getTime());
		arg2.readingCode = "69";
		arg2.readingValue = anyPage;
	
		PlantReadingData[] getPlantReading = new PlantReadingData[2]; 
		                 
		getPlantReading[0] = arg1;
		
		getPlantReading[1] = arg2;
		
		arg0 =  getPlantReading;
		
		return arg0;
	}
	
	public static ActionPlanData  dummy_plant_action_data(String stIncidentID){
		
		ActionPlanData arg0 = new ActionPlanData();
		
		arg0.stIncidentID = stIncidentID;
		arg0.planID = 55;
		
		List<IDLEntity> getRemoteCtrlData = new LinkedList<IDLEntity>();
		
		getRemoteCtrlData.add(dummy_remotectrldata());
		
		arg0.cmdList =  ((RemoteCtrlData[])getRemoteCtrlData.toArray((new RemoteCtrlData[0])));

		return arg0;
	}
	
}