package system.sequencers;

import java.io.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

import itransportEA.*;

import org.omg.CORBA.*;
import org.apache.log4j.Logger;
import java.lang.reflect.Field;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPathExpressionException;

import org.omg.CORBA.portable.IDLEntity;
import org.xml.sax.SAXException;

import system.properties.DBConnection;


public class IDLImplementation
{

	/* Initialize log for this package */
	static Logger logger = Logger.getLogger(IDLImplementation.class);

	public static boolean xChange = true;
	
	public static IDLEntity IDLDataUpdate(String structData, IDLEntity struct){
		
		int intIncVal = 0;
		String[] splitStr = structData.split(";");
		int intStrLength = (splitStr.length-1);

		Class<? extends IDLEntity> cls = struct.getClass();

		for(Field mt:struct.getClass().getDeclaredFields())
		{
			try 
			{ 
				cls.getDeclaredField(mt.getName()).setAccessible(true);
				
				if (!((mt.getName() == "_printMap") || (mt.getName() == "_cmpMap")))
				{
					if (mt.getType().toString().contains("String"))
					{
						mt.set(struct, splitStr[intStrLength - (intStrLength - intIncVal)]);
					}
					else if (mt.getType().toString().contains("int"))
					{
						mt.set(struct, Integer.parseInt(splitStr[intStrLength - (intStrLength - intIncVal)]));
					}
					else if (mt.getType().toString().contains("short"))
					{
						mt.set(struct, Short.parseShort(splitStr[intStrLength - (intStrLength - intIncVal)]));
					}
					else if (mt.getType().toString().contains("byte"))
					{
						mt.set(struct, Byte.parseByte(splitStr[intStrLength - (intStrLength - intIncVal)]));
					}
					else if (mt.getType().toString().contains("float"))
					{
						mt.set(struct, Float.parseFloat(splitStr[intStrLength - (intStrLength - intIncVal)]));
					}
					else if (mt.getType().toString().contains("boolean"))
					{
						mt.set(struct, Boolean.parseBoolean(splitStr[intStrLength - (intStrLength - intIncVal)]));
					}
					else if (mt.getType().toString().contains("long"))
					{
						if (mt.getName().contains("endDateTime")){}
						else{
						mt.set(struct, (new Date().getTime()));
						}
					}

					if((intIncVal < intStrLength) && (!(mt.getType().toString().contains("long")))){
						intIncVal++;
					}
				}
				
			} catch (Exception ex) {
				logger.debug("Error in DataFields "+ex.getMessage());
			}
		}
		return struct;
	}
	
	/**
	 * 
	 * @param arg1
	 * @throws IOException 
	 * @throws SAXException 
	 * @throws ParserConfigurationException 
	 * @throws SecurityException 
	 * @throws XPathExpressionException 
	 */
	public static void DisplayDataInformation(IDLEntity arg0) 
		throws XPathExpressionException, SecurityException,
		ParserConfigurationException, SAXException, IOException{
		
		if(XMLImplementation.QueryConfiguration("DisplayInformation").contains("true")){
			logger.info("######## Start of "+arg0.getClass().getCanonicalName()+" Data #######");
			Class<? extends IDLEntity> cls = arg0.getClass();
			
			logger.info("---------------------------------");
			
			for(Field mt:arg0.getClass().getDeclaredFields()){
				try{ 
					cls.getDeclaredField(mt.getName()).setAccessible(true);
					if (!((mt.getName() == "_printMap") || (mt.getName() == "_cmpMap")))
						logger.info(mt.getName()+" = "+cls.getDeclaredField(mt.getName()).get(arg0));
				} catch (Exception ex) {
					logger.debug("Error in DataFields "+ex.getMessage());
				}
			}
			logger.info("######## End of "+arg0.getClass().getName()+" Data #######");
		}
	}
	
	public static void DisplayAllDataInformation(IDLEntity[] arg1) 
		throws XPathExpressionException, ParserConfigurationException, 
		SAXException, IOException{
		
		if(XMLImplementation.QueryConfiguration("DisplayAllInformation").contains("true")){
			
			logger.info("######## Start of "+arg1.getClass().getCanonicalName()+" Data = "+arg1.length+" #######");
			
			for(IDLEntity arg0:arg1){
				Class<? extends IDLEntity> cls = arg0.getClass();
				
				logger.info("---------------------------------");
				
				for(Field mt:arg0.getClass().getDeclaredFields()){
					try{ 
						cls.getDeclaredField(mt.getName()).setAccessible(true);
						if (!((mt.getName() == "_printMap") || (mt.getName() == "_cmpMap")))
							logger.info(mt.getName()+" = "+cls.getDeclaredField(mt.getName()).get(arg0));
					} catch (Exception ex) {
						logger.debug("Error in DataFields "+ex.getMessage());
					}
				}
			}
			logger.info("######## End of "+arg1.getClass().getName()+" Data #######");
		}
	}
	
	/**
	 * @title  getAllTrafficAlertData
	 * @desc   Get all traffic alert data
	 * @return List of Arrayed Traffic Alerts
	 */
	public static TrafficAlertData GetTrafficAlertData() throws XPathExpressionException, 
									ParserConfigurationException, SAXException, IOException{
		
		itransportEA.TrafficAlertData trafficAlertData = new itransportEA.TrafficAlertData();
		
		for (String str:XMLImplementation.QueryXML("TrafficAlertData", 4)){
			trafficAlertData = (TrafficAlertData) IDLDataUpdate(str, (
								new itransportEA.TrafficAlertData()));
			break;
		}
		
		DisplayDataInformation(trafficAlertData);
		
		return trafficAlertData;
	}
	
	/**
	 * @title  getAllTrafficAlertData
	 * @desc   Get all traffic alert data
	 * @return List of Arrayed Traffic Alerts
	 * @throws SQLException 
	 */
	public static TrafficAlertData[] GetAllTrafficAlertData() throws XPathExpressionException, 
									ParserConfigurationException, SAXException, IOException, SQLException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("TrafficAlertData", 4)){
			getListData.add((TrafficAlertData) IDLDataUpdate(str, (new itransportEA.TrafficAlertData())));
		}
        
		itransportEA.TrafficAlertData[] arrayTrafficAlertData = 
			((itransportEA.TrafficAlertData[])getListData.toArray(
					(new itransportEA.TrafficAlertData[0])));
		
		DisplayAllDataInformation(arrayTrafficAlertData);
		
		return arrayTrafficAlertData;
	}
	
	/**
	 * @title  getAllTrafficAlertData
	 * @desc   Get all traffic alert data
	 * @return List of Arrayed Traffic Alerts
	 */
	public static EquipStatusData[] GetAllEquipStatusData(String SystemID) throws XPathExpressionException, 
									ParserConfigurationException, SAXException, IOException{
		
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML(SystemID+"EquipStatusData", 4)){
			getListData.add(IDLDataUpdate(str, (new itransportEA.EquipStatusData())));
		}
		
		itransportEA.EquipStatusData[] arrayEquipStatusData = 
			((itransportEA.EquipStatusData[])getListData.toArray(
					(new itransportEA.EquipStatusData[0])));
		
		DisplayAllDataInformation(arrayEquipStatusData);
		
		return arrayEquipStatusData;
	}
	

	public static TechAlarmData[] GetAllTechAlarmData() throws XPathExpressionException, 
							ParserConfigurationException, SAXException, IOException, SQLException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
	    DBConnection.con.setAutoCommit(false);
	    
        Statement stmt = DBConnection.con.createStatement();
        ResultSet result = 
            stmt.executeQuery(DBStatements.queryTechAlarm());
        
		while (result.next()){
		      itransportEA.TechAlarmData struct = new itransportEA.TechAlarmData();
		      struct.alarmID = result.getString(1);
		      struct.equipID = result.getString(2);
		      struct.failureClass = result.getString(3);
		      struct.alarmCode = Integer.parseInt(result.getString(4));
		      struct.status = Short.parseShort(result.getString(5));
		      struct.detTime = (new Date().getTime());
		      getListData.add(struct);
		}
		
        stmt.close();

		itransportEA.TechAlarmData[] arrayTechAlarmData = 
			((itransportEA.TechAlarmData[])getListData.toArray(
					(new itransportEA.TechAlarmData[0])));
		
		DisplayAllDataInformation(arrayTechAlarmData);
		
		return arrayTechAlarmData;
	}

	public static TrafficMeasureData[] GetAllTrafficMeasureData() throws XPathExpressionException, 
			ParserConfigurationException, SAXException, IOException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("TrafficMeasureData", 13)){
		getListData.add(IDLDataUpdate(str, (new itransportEA.TrafficMeasureData())));
		}
		
		itransportEA.TrafficMeasureData[] arrayTrafficMeasureData = 
			((itransportEA.TrafficMeasureData[])getListData.toArray(
					(new itransportEA.TrafficMeasureData[0])));
		
		DisplayAllDataInformation(arrayTrafficMeasureData);
		
		return arrayTrafficMeasureData;
	}
	
	public static CMSInfoData[] GetAllCMSInfoData() throws XPathExpressionException, 
			ParserConfigurationException, SAXException, IOException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("CMSInfoData", 3)){
			getListData.add(IDLDataUpdate(str, (new itransportEA.CMSInfoData())));
		}
		
		itransportEA.CMSInfoData[] arrayCMSInfoData = 
			((itransportEA.CMSInfoData[])getListData.toArray(
					(new itransportEA.CMSInfoData[0])));
		
		DisplayAllDataInformation(arrayCMSInfoData);
		
		return arrayCMSInfoData;
	}
	
	public static TravelTimeData[] GetAllTravelTimeData() throws XPathExpressionException, 
			ParserConfigurationException, SAXException, IOException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("TravelTimeData", 4)){
			getListData.add(IDLDataUpdate(str, (new itransportEA.TravelTimeData())));
		}
		
		itransportEA.TravelTimeData[] arrayTravelTimeData = 
			((itransportEA.TravelTimeData[])getListData.toArray(
					(new itransportEA.TravelTimeData[0])));
		
		DisplayAllDataInformation(arrayTravelTimeData);
		
		return arrayTravelTimeData;
	}

	public static AdjustedSpeedData[] GetAllAdjustedSpeedData() throws XPathExpressionException, 
			ParserConfigurationException, SAXException, IOException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
				
		for (String str:XMLImplementation.QueryXML("AdjustedSpeedData", 3)){
			getListData.add(IDLDataUpdate(str, (new itransportEA.AdjustedSpeedData())));
		}
		
		itransportEA.AdjustedSpeedData[] arrayAdjustedSpeedData = 
			((itransportEA.AdjustedSpeedData[])getListData.toArray(
					(new itransportEA.AdjustedSpeedData[0])));
		
		DisplayAllDataInformation(arrayAdjustedSpeedData);
		
		return arrayAdjustedSpeedData;
	}
	
	public static LOSData[] GetAllLOSData() throws XPathExpressionException, 
			ParserConfigurationException, SAXException, IOException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("LOSData", 4)){
			getListData.add(IDLDataUpdate(str, (new itransportEA.LOSData())));
		}
		
		itransportEA.LOSData[] arrayLOSData = 
			((itransportEA.LOSData[])getListData.toArray(
					(new itransportEA.LOSData[0])));
		
		DisplayAllDataInformation(arrayLOSData);
		
		return arrayLOSData;
	}

	public static LineTextData[] GetAllLineTextData(String SystemID) throws XPathExpressionException, 
		ParserConfigurationException, SAXException, IOException{
	
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("LineTextData", 2)){
			String[] split = str.split(";");
			if ((split[0].length() <= 1) && (SystemID.contains("PGS"))){
				getListData.add(IDLDataUpdate(str, (new itransportEA.LineTextData())));
			}else if ((split[0].length() > 1) && (SystemID.contains("EA"))){
				getListData.add(IDLDataUpdate(str, (new itransportEA.LineTextData())));
			}
		}
		
		itransportEA.LineTextData[] arrayLineTextData = 
			((itransportEA.LineTextData[])getListData.toArray(
					(new itransportEA.LineTextData[0])));
		
		DisplayAllDataInformation(arrayLineTextData);
		
		return arrayLineTextData;
	}
	
	public static EAPageData[] GetAllEAPageData() throws XPathExpressionException, 
			ParserConfigurationException, SAXException, IOException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("EAPageData", 4)){
			getListData.add(IDLDataUpdate(str, (new itransportEA.EAPageData())));
		}
		
		itransportEA.EAPageData[] arrayEAPageData = 
			((itransportEA.EAPageData[])getListData.toArray(
					(new itransportEA.EAPageData[0])));
		
		for(itransportEA.EAPageData eaPageData: arrayEAPageData){
			eaPageData.graphicContents = new byte[]{(byte) 801};
			eaPageData.pictoID = new short[]{105,0,0,0,330};
			eaPageData.lineSeq = GetAllLineTextData("EA");
		}
		
		DisplayAllDataInformation(arrayEAPageData);
		
		return arrayEAPageData;
	}
	
	public static EAMsgPageData GetAllEAMsgPageData() throws XPathExpressionException, 
		ParserConfigurationException, SAXException, IOException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("EAMsgPageData", 2)){
			getListData.add(IDLDataUpdate(str, (new itransportEA.EAMsgPageData())));
		}
		
		itransportEA.EAMsgPageData[] arrayEAMsgPageData = 
			((itransportEA.EAMsgPageData[])getListData.toArray(
					(new itransportEA.EAMsgPageData[0])));
		
		for (itransportEA.EAMsgPageData eaMsgPageData:arrayEAMsgPageData){
			eaMsgPageData.eaPageDatSeq = GetAllEAPageData();
		}
		
		itransportEA.EAMsgPageData eaMsgPageData = arrayEAMsgPageData[0];
		
		DisplayDataInformation(eaMsgPageData);
		
		return eaMsgPageData;
	}
	
	public static PGSPageData[] GetAllPGSPageData() throws XPathExpressionException, 
		ParserConfigurationException, SAXException, IOException{
	
		List<PGSPageData> getListData = new LinkedList<PGSPageData>();
		
		for(int i=0; i<GetAllLineTextData("PGS").length; i++){
			PGSPageData struct = new PGSPageData();
			struct.lineSeq = GetAllLineTextData("PGS");
			getListData.add(struct);
		}
		
		
		itransportEA.PGSPageData[] arrayPGStData = 
			((itransportEA.PGSPageData[])getListData.toArray(
					(new itransportEA.PGSPageData[0])));
		
		DisplayAllDataInformation(arrayPGStData);
		
		return arrayPGStData;
	}

	public static PGSMsgPageData GetAllPGSMsgPageData() throws XPathExpressionException, 
		ParserConfigurationException, SAXException, IOException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("PGSMsgPageData", 5)){
			getListData.add(IDLDataUpdate(str, (new itransportEA.PGSMsgPageData())));
		}
		
		itransportEA.PGSMsgPageData[] arrayPGSMsgPageData = 
			((itransportEA.PGSMsgPageData[])getListData.toArray(
					(new itransportEA.PGSMsgPageData[0])));
		
		for (itransportEA.PGSMsgPageData pgsPageDatSeq:arrayPGSMsgPageData){
			pgsPageDatSeq.pgsPageSeq = GetAllPGSPageData();
		}
		
		itransportEA.PGSMsgPageData pgsPageDatSeq = arrayPGSMsgPageData[0];
		
		DisplayDataInformation(pgsPageDatSeq);
		
		return pgsPageDatSeq;
	}
	
	public static VMSMsgData[] GetAllVMSMsgData(String SystemID) throws XPathExpressionException, 
		ParserConfigurationException, SAXException, IOException{
		
		boolean isPGSData = false;
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("VMSMsgData", 5)){
			if(((str.contains("RVMS")) || (str.contains("CVMS"))) && SystemID.contains("EA")){
				isPGSData = false;
				getListData.add(IDLDataUpdate(str, (new itransportEA.VMSMsgData())));
			}
		}
		
		itransportEA.VMSMsgData[] arrayVMSMsgData = 
			((itransportEA.VMSMsgData[])getListData.toArray(
					(new itransportEA.VMSMsgData[0])));

		Any anyPage = ORB.init().create_any();
		
		for(itransportEA.VMSMsgData vmsMsgData: arrayVMSMsgData){
			itransportEA.EAMsgPageDataHelper.insert(anyPage, GetAllEAMsgPageData());
			vmsMsgData.page = anyPage;
		}
		
		DisplayAllDataInformation(arrayVMSMsgData);
		
		return arrayVMSMsgData;
	}

	public static IncidentData[] GetAllIncidentData() throws XPathExpressionException, 
			ParserConfigurationException, SAXException, IOException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("IncidentData", 49)){
		getListData.add(IDLDataUpdate(str, (new itransportEA.IncidentData())));
		}
		
		itransportEA.IncidentData[] arrayIncidentData = 
			((itransportEA.IncidentData[])getListData.toArray(
					(new itransportEA.IncidentData[0])));
		
		for(itransportEA.IncidentData incidentData: arrayIncidentData){
			incidentData.partner = GetAllParntnerData();
			incidentData.towing = GetAllTowingData();
		}
		
		DisplayAllDataInformation(arrayIncidentData);
		
		return arrayIncidentData;
	}
	
	public static TowingData[] GetAllTowingData() throws XPathExpressionException, 
			ParserConfigurationException, SAXException, IOException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("TowingData", 9)){
		getListData.add(IDLDataUpdate(str, (new itransportEA.TowingData())));
		}
		
		itransportEA.TowingData[] arrayTowingData = 
			((itransportEA.TowingData[])getListData.toArray(
					(new itransportEA.TowingData[0])));
		
		DisplayAllDataInformation(arrayTowingData);
		
		return arrayTowingData;
	}
	
	public static PartnerData[] GetAllParntnerData() throws XPathExpressionException, 
			ParserConfigurationException, SAXException, IOException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("ParntnerData", 3)){
		getListData.add(IDLDataUpdate(str, (new itransportEA.PartnerData())));
		}
		
		itransportEA.PartnerData[] arrayPartnerData = 
			((itransportEA.PartnerData[])getListData.toArray(
					(new itransportEA.PartnerData[0])));
		
		DisplayAllDataInformation(arrayPartnerData);
		
		return arrayPartnerData;
	}
	
	public static PredefPlanData[] GetAllPredefPlanData() throws XPathExpressionException, 
			ParserConfigurationException, SAXException, IOException{
		
		List<IDLEntity> getListData = new LinkedList<IDLEntity>();
		
		for (String str:XMLImplementation.QueryXML("PredefPlanData", 7)){
		getListData.add(IDLDataUpdate(str, (new itransportEA.PredefPlanData())));
		}
		
		itransportEA.PredefPlanData[] arrayPredefPlanData = 
			((itransportEA.PredefPlanData[])getListData.toArray(
					(new itransportEA.PredefPlanData[0])));
		
		for(itransportEA.PredefPlanData predefPlanData: arrayPredefPlanData){
			if (predefPlanData.ppType == 4){
				predefPlanData.cmdList = GetAllPPCmdData(0);
			}else if (predefPlanData.ppType == 5){
				predefPlanData.cmdList = GetAllPPCmdData(1);
			}else if (predefPlanData.ppType == 2){
				predefPlanData.cmdList = GetAllPPCmdData(2);
			}
			
		}
		
		DisplayAllDataInformation(arrayPredefPlanData);
		
		return arrayPredefPlanData;
	}
	
	public static PPCmdData[] GetAllPPCmdData(int cmdType) throws XPathExpressionException, 
			ParserConfigurationException, SAXException, IOException{

		int cmdID = 0;
		
		Random random = new Random();
		
		List<PPCmdData> getListData = new LinkedList<PPCmdData>();
		
		Any anyRemotePage = ORB.init().create_any();
		Any anyRemoteDim = ORB.init().create_any();
		
		Any anyPGSRemotePage = ORB.init().create_any();
		Any anyPGSRemoteDim = ORB.init().create_any();
		
		RemoteCtrlData rmtEATxtMsg = new RemoteCtrlData();
  		RemoteCtrlData rmtEADimLvl = new RemoteCtrlData (); 
		RemoteCtrlData rmtPGSTxtMsg = new RemoteCtrlData();
  		RemoteCtrlData rmtPGSDimLvl = new RemoteCtrlData ();
		
		PPCmdData ppCmdEATxtMsg = new PPCmdData();
		PPCmdData ppCmdEADimLvl = new PPCmdData();
		PPCmdData ppCmdPGSTxtMsg = new PPCmdData();
		PPCmdData ppCmdPGSDimLvl = new PPCmdData();
		
		DimLvl dimLvlEA = new DimLvl();
  		DimLvl dimLvlPGS = new DimLvl();

  		switch(cmdType){
		case 0:

			itransportEA.EAMsgPageDataHelper.insert(anyRemotePage, GetAllEAMsgPageData());
			

			rmtEATxtMsg.equipType = "RVMS";
			rmtEATxtMsg.equipID = "RVMS_501001";
			rmtEATxtMsg.cmdCode = "DISP_TXT_MSG";
			rmtEATxtMsg.cmdvalue = anyRemotePage;
	  		

			cmdID = random.nextInt(300) + 100;
			ppCmdEATxtMsg.cmdID = cmdID;
			ppCmdEATxtMsg.sysID = "EA";
			ppCmdEATxtMsg.ctrl = rmtEATxtMsg;
			
	  		getListData.add(ppCmdEATxtMsg);


	  		dimLvlEA.dimLevel = Short.parseShort(String.valueOf(random.nextInt(7) + 2));
	  		dimLvlEA.dimMode = Byte.parseByte(String.valueOf(random.nextInt(3) + 0));
	  		DimLvlHelper.insert(anyRemoteDim, dimLvlEA);
	  		

	  		rmtEADimLvl.equipType = "RVMS";
	  		rmtEADimLvl.equipID = "RVMS_501001";
	  		rmtEADimLvl.cmdCode = "SET_DIM_LVL";
	  		rmtEADimLvl.cmdvalue = anyRemoteDim;

			ppCmdEADimLvl.cmdID = cmdID;
			ppCmdEADimLvl.sysID = "EA";
			ppCmdEADimLvl.ctrl = rmtEADimLvl;
	  		
	  		getListData.add(ppCmdEADimLvl);
	  		
			break;
		case 1:
			
			itransportEA.PGSMsgPageDataHelper.insert(anyPGSRemotePage, GetAllPGSMsgPageData());
			
			rmtPGSTxtMsg.equipType = "VMS1";
			rmtPGSTxtMsg.equipID = "VMS1_001";
			rmtPGSTxtMsg.cmdCode = "DISP_TXT_MSG";
			rmtPGSTxtMsg.cmdvalue = anyPGSRemotePage;
	  		
			cmdID = random.nextInt(300) + 100;
			ppCmdPGSTxtMsg.cmdID = cmdID;
			ppCmdPGSTxtMsg.sysID = "PGS";
			ppCmdPGSTxtMsg.ctrl = rmtPGSTxtMsg;
			
	  		getListData.add(ppCmdPGSTxtMsg);

	  		dimLvlPGS.dimLevel = Short.parseShort(String.valueOf(random.nextInt(7) + 2));
	  		dimLvlPGS.dimMode = Byte.parseByte(String.valueOf(random.nextInt(3) + 0));
	  		DimLvlHelper.insert(anyPGSRemoteDim, dimLvlPGS);
	  		
	  		rmtPGSDimLvl.equipType = "VMS1";
	  		rmtPGSDimLvl.equipID = "VMS1_001";
	  		rmtPGSDimLvl.cmdCode = "SET_DIM_LVL";
	  		rmtPGSDimLvl.cmdvalue = anyPGSRemoteDim;
	  		
			ppCmdPGSDimLvl.cmdID = cmdID;
			ppCmdPGSDimLvl.sysID = "PGS";
			ppCmdPGSDimLvl.ctrl = rmtPGSDimLvl;
	  		
	  		getListData.add(ppCmdPGSDimLvl);
	  		
			break;
		case 2:
			
			itransportEA.EAMsgPageDataHelper.insert(anyRemotePage, GetAllEAMsgPageData());
			
			rmtEATxtMsg.equipType = "RVMS";
			rmtEATxtMsg.equipID = "RVMS_501001";
			rmtEATxtMsg.cmdCode = "DISP_TXT_MSG";
			rmtEATxtMsg.cmdvalue = anyRemotePage;
	  		
			cmdID = random.nextInt(300) + 100;
			ppCmdEATxtMsg.cmdID = cmdID;
			ppCmdEATxtMsg.sysID = "EA";
			ppCmdEATxtMsg.ctrl = rmtEATxtMsg;
			
	  		getListData.add(ppCmdEATxtMsg);

	  		dimLvlEA.dimLevel = Short.parseShort(String.valueOf(random.nextInt(7) + 2));
	  		dimLvlEA.dimMode = Byte.parseByte(String.valueOf(random.nextInt(3) + 0));
	  		DimLvlHelper.insert(anyRemoteDim, dimLvlEA);
	  		
	  		rmtEADimLvl.equipType = "RVMS";
	  		rmtEADimLvl.equipID = "RVMS_501001";
	  		rmtEADimLvl.cmdCode = "SET_DIM_LVL";
	  		rmtEADimLvl.cmdvalue = anyRemoteDim;
	  		
			ppCmdEADimLvl.cmdID = cmdID;
			ppCmdEADimLvl.sysID = "EA";
			ppCmdEADimLvl.ctrl = rmtEADimLvl;
	  		
	  		getListData.add(ppCmdEADimLvl);
	  		
			itransportEA.PGSMsgPageDataHelper.insert(anyPGSRemotePage, GetAllPGSMsgPageData());
			
			rmtPGSTxtMsg.equipType = "VMS1";
			rmtPGSTxtMsg.equipID = "VMS1_001";
			rmtPGSTxtMsg.cmdCode = "DISP_TXT_MSG";
			rmtPGSTxtMsg.cmdvalue = anyPGSRemotePage;
	  		
			cmdID = random.nextInt(300) + 100;
			ppCmdPGSTxtMsg.cmdID = cmdID;
			ppCmdPGSTxtMsg.sysID = "PGS";
			ppCmdPGSTxtMsg.ctrl = rmtPGSTxtMsg;
			
	  		getListData.add(ppCmdPGSTxtMsg);

	  		dimLvlPGS.dimLevel = Short.parseShort(String.valueOf(random.nextInt(7) + 2));
	  		dimLvlPGS.dimMode = Byte.parseByte(String.valueOf(random.nextInt(3) + 0));
	  		DimLvlHelper.insert(anyPGSRemoteDim, dimLvlPGS);
	  		
	  		rmtPGSDimLvl.equipType = "VMS1";
	  		rmtPGSDimLvl.equipID = "VMS1_001";
	  		rmtPGSDimLvl.cmdCode = "SET_DIM_LVL";
	  		rmtPGSDimLvl.cmdvalue = anyPGSRemoteDim;
	  		
			ppCmdPGSDimLvl.cmdID = cmdID;
			ppCmdPGSDimLvl.sysID = "PGS";
			ppCmdPGSDimLvl.ctrl = rmtPGSDimLvl;
	  		
	  		getListData.add(ppCmdPGSDimLvl);
			break;
		}

  		itransportEA.PPCmdData[] arrayPPCmdData = 
			((itransportEA.PPCmdData[])getListData.toArray(
					(new itransportEA.PPCmdData[0])));
		
		DisplayAllDataInformation(arrayPPCmdData);
		
		return arrayPPCmdData;
	}
	
	
	
}