/**
 * 
 */
package system.data;

import java.sql.*;
import java.util.*;
import java.util.Date;
import org.omg.CORBA.*;

import system.gui.Boxes;
import itransportITPMS.*;
import system.globals.Globals;
import java.lang.reflect.Field;
import system.database.DB_Queries;
import org.omg.CORBA.portable.IDLEntity;

/**
 * @author anx1818
 *
 */
public class Data_Arrays extends Struct_Container{

	public static List<IDLEntity> lst_tech_alarm = new ArrayList<IDLEntity>();
	public static List<IDLEntity> lst_reading_alarm = new ArrayList<IDLEntity>();
	public static List<IDLEntity> lst_plant_reading = new ArrayList<IDLEntity>();
	public static List<IDLEntity> lst_traffic_alert = new ArrayList<IDLEntity>();
	public static List<IDLEntity> lst_traffic_measure = new ArrayList<IDLEntity>();
	public static List<IDLEntity> lst_equipment_status = new ArrayList<IDLEntity>();

	public static String[] msgType = {"G","T","C"};
	
	public static int random_generated_numbers(int n){
		Random random = new Random();
		return random.nextInt(n);
	}

	public static int random_generated_numbers(){
		Random random = new Random();
		return random.nextInt(10);
	}
	
	
	public static RemoteCtrlData[] insert_array_remote_ctrl_data(){
		
		RemoteCtrlData[] arg0 = new RemoteCtrlData[5];
		
		
		
		return arg0;
		
	}
	
	/**
	 * Insert the arrays of technical alarm data from the database 
	 */
	public static TechAlarmData[] insert_array_tech_alarm_data() throws SQLException{
		
		/* No need to commit since it sends query */
		Globals.DB_CONNECTION.setAutoCommit(false);
       
		/* Initialize the statement object */
       Statement objStatement = Globals.DB_CONNECTION.createStatement();
       
       /* Execute the statement based from the query string */
       ResultSet objResults = objStatement.executeQuery(DB_Queries.query_tech_alarm());
       
	   List<TechAlarmData> fetchLists = new ArrayList<TechAlarmData>();
        
	   /* Retrieve the data inside by adding to the list */
	   while (objResults.next()) {
		   
		   TechAlarmData arg0 = new TechAlarmData();
		   
		   arg0.alarmCode = objResults.getString("alarm_code");
		   
		   arg0.equipID = objResults.getString("equip_id");
		   
		   arg0.failureClass = objResults.getString("failure_class");
		   
		   arg0.status = Short.parseShort(objResults.getString("status"));
		   
		   arg0.detTime = new Date().getTime();
		   
		   fetchLists.add(arg0);
       }
        
	   /* Storing inside the Array String */
	   TechAlarmData[] arrString = (TechAlarmData[])fetchLists.toArray(new TechAlarmData[fetchLists.size()]);
        
       /* Terminates the Session */
       objStatement.close();
       
		return arrString;
	}
	
	/**
	 * Insert the arrays of Reading Alarms
	 */
	public static ReadingAlarmData[] insert_array_reading_alarm_data() throws SQLException{

		/* No need to commit since it sends query */
		Globals.DB_CONNECTION.setAutoCommit(false);
       
		/* Initialize the statement object */
       Statement objStatement = Globals.DB_CONNECTION.createStatement();
       
       /* Execute the statement based from the query string */
       ResultSet objResults = objStatement.executeQuery(DB_Queries.query_tech_alarm());
       
	   List<ReadingAlarmData> fetchLists = new ArrayList<ReadingAlarmData>();
        
	   /* Retrieve the data inside by adding to the list */
	   while (objResults.next()) {
		   
		   ReadingAlarmData arg0 = new ReadingAlarmData();
		   
		   arg0.alarmCode = objResults.getString("alarm_code");
		   
		   arg0.equipID = objResults.getString("equip_id");
		   
		   arg0.failureClass = objResults.getString("failure_class");
		   
		   arg0.status = Short.parseShort(objResults.getString("status"));
		   
		   arg0.detTime = new Date().getTime();
		   
		   fetchLists.add(arg0);
       }
        
	   /* Storing inside the Array String */
	   ReadingAlarmData[] arrString = (ReadingAlarmData[])fetchLists.toArray(new ReadingAlarmData[fetchLists.size()]);
        
       /* Terminates the Session */
       objStatement.close();
       
	   return arrString;
	}
	
	/**
	 * Insert the arrays of Traffic Alert
	 */
	public static TrafficAlertData[] insert_array_traffic_alert_data() throws SQLException{

		/* No need to commit since it sends query */
		Globals.DB_CONNECTION.setAutoCommit(false);
       
		/* Initialize the statement object */
       Statement objStatement = Globals.DB_CONNECTION.createStatement();
       
       /* Execute the statement based from the query string */
       ResultSet objResults = objStatement.executeQuery(DB_Queries.query_traffic_alert());
       
	   List<TrafficAlertData> fetchLists = new ArrayList<TrafficAlertData>();
        
	   /* Retrieve the data inside by adding to the list */
	   while (objResults.next()) {
		   
		   TrafficAlertData arg0 = new TrafficAlertData();
		   
		   arg0.alertID = objResults.getString("alert_ID");
		   
		   arg0.equipID = objResults.getString("equip_id");
		   
		   arg0.incidentType = objResults.getString("incident_type");
		   
		   arg0.laneAffected = Short.parseShort(objResults.getString("lane_Affected"));
		   
		   arg0.detTime = new Date().getTime();
		   
		   fetchLists.add(arg0);
       }
        
	   /* Storing inside the Array String */
	   TrafficAlertData[] arrString = (TrafficAlertData[])fetchLists.toArray(new TrafficAlertData[fetchLists.size()]);
        
       /* Terminates the Session */
       objStatement.close();
       
		return arrString;
	}
	
	/**
	 * Insert the arrays of the Traffic Measure 
	 */
	public static TrafficMeasureData[] insert_array_traffic_measure_data(){
		
		String[] equipId = {"DET_00_20601","DET_00_20602","DET_00_20603","DET_00_20605"};
		       
		TrafficMeasureData[] arg0 = new TrafficMeasureData[equipId.length];
		
		for(int x = 0; x < equipId.length; x++){
			
			TrafficMeasureData arg1 = new TrafficMeasureData ();
			
			arg1.equipID = "DET_00_20601";
			arg1.detTime = (new Date().getTime());
			arg1.laneID = (short) random_generated_numbers();
			arg1.averageSpeed = (short) random_generated_numbers();
			arg1.averageOccupancy = (short) random_generated_numbers();
			arg1.averageHeadway = (short) random_generated_numbers();
			arg1.totalVolume = (short) random_generated_numbers();
			arg1.class1Volume = (short) random_generated_numbers();
			arg1.class2Volume = (short) random_generated_numbers();
			arg1.class3Volume = (short) random_generated_numbers();
			arg1.class4Volume = (short) random_generated_numbers();
			arg1.class5Volume = (short) random_generated_numbers();
			
			arg0[x] = arg1;
			
		}

		return arg0;
	}
	
	public static String get_msg_type(String msgType){
	   if (msgType.contains("G")){
		   return "Beware.bmp"; 
			   
	   }else if (msgType.contains("T")){
		   return "test 1 | test 2 | test 3";   
		   
	   }else if (msgType.contains("C")){
		   return "Beware.bmp | test 1 | test 2 | test 3"; 
	   }
	   return null;
	}
	
	public static EquipStatusData[] insert_array_equip_status_data() throws SQLException{
		
		/* No need to commit since it sends query */
		Globals.DB_CONNECTION.setAutoCommit(false);
       
		/* Initialize the statement object */
       Statement objStatement = Globals.DB_CONNECTION.createStatement();
       
       /* Execute the statement based from the query string */
       ResultSet objResults = objStatement.executeQuery(DB_Queries.query_eqpt_status());
        
       List<EquipStatusData> fetchLists = new ArrayList<EquipStatusData>();
       
	   /* Retrieve the data inside by adding to the list */
	   while (objResults.next()) {
		   
		   EquipStatusData arg0 = new EquipStatusData();
		   
		   arg0.detTime = new Date().getTime();
		   
		   arg0.equipID = (String) objResults.getObject("eqpt_code");
		   
		   arg0.equipType = (String) objResults.getObject("eqpt_typ");
		   
		   Any anyValue = ORB.init().create_any();
		   
		   if (arg0.equipType.contains("AVMS") || arg0.equipType.contains("EVMS")  || arg0.equipType.contains("TMD")  || arg0.equipType.contains("TSD")){
			   
			   arg0.statusCode = "GET_DISP_MSG";
			   
			   if (arg0.equipType.contains("AVMS")){
				   itransportITPMS.AVMSMsgPageData obj0 = new itransportITPMS.AVMSMsgPageData();
				   obj0.msgType = msgType[random_generated_numbers(2)];
				   obj0.msg = get_msg_type(obj0.msgType);
				   obj0.flashing = true; //(Boolean) boolType[random_generated_numbers(2)];
				   obj0.duration = (short) random_generated_numbers(4);
				   AVMSMsgPageDataHelper.insert(anyValue, obj0);
				   arg0.statusValue = anyValue;
				   
			   }else if (arg0.equipType.contains("EVMS")){
				   itransportITPMS.EVMSMsgPageData obj0 = new itransportITPMS.EVMSMsgPageData();
				   obj0.msgType = msgType[random_generated_numbers(3)];  
				   obj0.msg = get_msg_type(obj0.msgType);
				   obj0.flashing = true; //(Boolean) boolType[random_generated_numbers(2)];
				   obj0.duration = (short) random_generated_numbers(4);
				   EVMSMsgPageDataHelper.insert(anyValue, obj0);
				   arg0.statusValue = anyValue;
				   
			   }else if (arg0.equipType.contains("TMD")){
				   itransportITPMS.TMDMsgPageData obj0 = new itransportITPMS.TMDMsgPageData();
				   obj0.msgType = msgType[random_generated_numbers(3)];  
				   obj0.msg = get_msg_type(obj0.msgType);
				   obj0.flashing = true; //(Boolean) boolType[random_generated_numbers(2)];
				   obj0.duration = (short) random_generated_numbers(4);
				   TMDMsgPageDataHelper.insert(anyValue, obj0);
				   arg0.statusValue = anyValue;
			   }
			   /*else if (arg0.equipType.contains("TSD")){
				   itransportITPMS.TSDMsgPageData obj0 = new itransportITPMS.TSDMsgPageData();
				   obj0.duration = 2; 
				   obj0.flashing = true;
				   obj0.picCode = "53";
				   TSDMsgPageDataHelper.insert(anyValue, obj0);
				   arg0.statusValue = anyValue;
			   }*/

			   fetchLists.add(arg0);
			   
			   
		   }else if (arg0.equipType.contains("LUS")){
			   arg0.statusCode = "DISP_ASP";
			   anyValue.insert_short((short) 53);
			   arg0.statusValue = anyValue;
			   
		   }else {
			   arg0.statusCode = "STATE";
			   anyValue.insert_string("1");
			   arg0.statusValue = anyValue;
			   fetchLists.add(arg0);
		   }
		    
       }
        
       /* Terminates the Session */
       objStatement.close();
       
		return (EquipStatusData[])fetchLists.toArray(new EquipStatusData[fetchLists.size()]);
	}
	
	public static void insert_array_ir_data(IncidentData arg0){
		Globals.INCIDENT_SEQ_HOLDER.add(arg0);
	}
	
	public static void insert_array_predefplan_data(PredefPlanData arg0){
		Globals.PREDEFPLAN_SEQ_HOLDER.add(arg0);
	}
	
	public static void insert_array_vmsmsg_data(VMSMsgData arg0){
		Globals.VMSMSGDATA_SEQ_HOLDER.add(arg0);
	}
	
	public static PlantReadingData[] insert_all_plant_reading_data(){
		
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
	
	public static PlantReadingData[] insert_array_plant_reading_data(){
		return (PlantReadingData[])lst_plant_reading.toArray(new PlantReadingData[lst_plant_reading.size()]);
	}
	
	
	public static void IDLDataUpdate(String arg0){
		
		IDLEntity struct = null;
		
		struct = map_idl_entities(arg0);
		
		Globals.LST_STRINGS.clear();
		
		for(Field mt:struct.getClass().getDeclaredFields())
		{
			try 
			{ 
				if (!((mt.getName() == "_printMap") || (mt.getName() == "_cmpMap")))
				{
					Globals.LST_STRINGS.add(mt.getName());
				}
				
			} catch (Exception ex) {
			}
		}
		
		String[] lstStrings = (String[]) Globals.LST_STRINGS.toArray(new String[Globals.LST_STRINGS.size()]);
		
		Globals.MAP_DATA_FIELDS.put(struct.getClass().getSimpleName(), lstStrings);
		
	}
	
	public static IDLEntity update_textfield_values(String arg0) throws SecurityException, NoSuchFieldException, IllegalArgumentException, IllegalAccessException{
		
		int x = 0;
		int y = 0;
		
		boolean boolInt = true;
		
		IDLEntity struct = null;

		struct = map_idl_entities(arg0);
		
		Class<? extends IDLEntity> cls = struct.getClass();
		
		for(Field mt:struct.getClass().getDeclaredFields())
		{
			cls.getDeclaredField(mt.getName()).setAccessible(true);
			
			if (!((mt.getName() == "_printMap") || (mt.getName() == "_cmpMap")))
			{
				if (mt.getType().toString().contains("long")){
					try{
						mt.set(struct, Long.parseLong(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
					}catch(Exception ex){
						if (Globals.EXCEPTION_LOGS){
					    	seq_catch_exception_string(ex);
						}else{
							seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
						}
					}
				}else if (mt.getType().toString().contains("String") ||
						  mt.getType().toString().contains("short") ||
						  mt.getType().toString().contains("boolean")||
						  mt.getType().toString().contains("float") ||
						  mt.getType().toString().contains("int") ||
						  mt.getType().toString().contains("byte")){
					
					if (mt.getType().toString().contains("String")){
						if (mt.getName().contains("statusValue")){
							
						}else{
							if (mt.getName().contains("equipType") || mt.getName().contains("equipID") 
									|| mt.getName().contains("failureClass") || mt.getName().contains("statusCode")|| mt.getName().contains("alarmCode")){
								Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), (String) Boxes.lstComboBox.get(y).getSelectedItem());
								boolInt = false;
							}else{
								Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstTextField.get(x).getText());
							}
							
							mt.set(struct, Globals.STRING_MAP_FIELDS.get(arg0+mt.getName()));
						}
					}else if (mt.getType().toString().contains("short")){
						try{
							Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstTextField.get(x).getText());
							mt.set(struct, Short.parseShort(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
						}catch(Exception ex){
							if (Globals.EXCEPTION_LOGS){
						    	seq_catch_exception_string(ex);
							}else{
								seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
							}
						}
					}else if (mt.getType().toString().contains("boolean")){
						try{
							Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstTextField.get(x).getText());
							mt.set(struct, Boolean.parseBoolean(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
						}catch(Exception ex){
							if (Globals.EXCEPTION_LOGS){
						    	seq_catch_exception_string(ex);
							}else{
								seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
							}
						}
					}else if (mt.getType().toString().contains("int")){
						try{
							Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstTextField.get(x).getText());
							mt.set(struct, Integer.parseInt(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
						}catch(Exception ex){
							if (Globals.EXCEPTION_LOGS){
						    	seq_catch_exception_string(ex);
							}else{
								seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
							}
						}
					}else if (mt.getType().toString().contains("float")){
						try{
							Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstTextField.get(x).getText());
							mt.set(struct, Float.parseFloat(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
						}catch(Exception ex){
							if (Globals.EXCEPTION_LOGS){
						    	seq_catch_exception_string(ex);
							}else{
								seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
							}
						}
					}else if (mt.getType().toString().contains("byte")){
						try{
							Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstTextField.get(x).getText());
							mt.set(struct, Byte.parseByte(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
						}catch(Exception ex){
							if (Globals.EXCEPTION_LOGS){
						    	seq_catch_exception_string(ex);
							}else{
								seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
							}
						}
					}else{
						try{
							Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstTextField.get(x).getText());
							mt.set(struct, String.valueOf(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
						}catch(Exception ex){
							if (Globals.EXCEPTION_LOGS){
						    	seq_catch_exception_string(ex);
							}else{
								seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
							}
						}
					}
					List<Integer> getVar = increment_variables(boolInt, x, y);
					x = getVar.get(0);
					y = getVar.get(1);
					boolInt = true;
				}else if (mt.getType().toString().contains("Any")){
					if (mt.getName().contains("statusValue")){
						Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstComboBox.get(2).getSelectedItem().toString());
					}
				}
				
			}
		}
		
		return struct;
	}
	
	public static IDLEntity update_sub_textfield_values(String arg0) throws SecurityException, NoSuchFieldException, IllegalArgumentException, IllegalAccessException{
		
		int x = 0;
		int y = 0;
		
		boolean boolInt = true;
		
		IDLEntity struct = null;

		struct = map_idl_entities(arg0);
		
		Class<? extends IDLEntity> cls = struct.getClass();
		
		for(Field mt:struct.getClass().getDeclaredFields())
		{
			cls.getDeclaredField(mt.getName()).setAccessible(true);
			
			if (!((mt.getName() == "_printMap") || (mt.getName() == "_cmpMap")))
			{
				if (mt.getType().toString().contains("long")){
					try{
						mt.set(struct, Long.parseLong(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
					}catch(Exception ex){
						if (Globals.EXCEPTION_LOGS){
					    	seq_catch_exception_string(ex);
						}else{
							seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
						}
					}
				}else if (mt.getType().toString().contains("String") ||
						  mt.getType().toString().contains("short") ||
						  mt.getType().toString().contains("boolean")||
						  mt.getType().toString().contains("float") ||
						  mt.getType().toString().contains("int") ||
						  mt.getType().toString().contains("byte")){
					
					if (mt.getType().toString().contains("String")){
						if (mt.getName().contains("statusValue")){
							
						}else{
							Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstSubTextField.get(x).getText());
							
							mt.set(struct, Globals.STRING_MAP_FIELDS.get(arg0+mt.getName()));
						}
					}else if (mt.getType().toString().contains("short")){
						try{
							Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstSubTextField.get(x).getText());
							mt.set(struct, Short.parseShort(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
						}catch(Exception ex){
							if (Globals.EXCEPTION_LOGS){
						    	seq_catch_exception_string(ex);
							}else{
								seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
							}
						}
					}else if (mt.getType().toString().contains("boolean")){
						try{
							Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstSubTextField.get(x).getText());
							mt.set(struct, Boolean.parseBoolean(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
						}catch(Exception ex){
							if (Globals.EXCEPTION_LOGS){
						    	seq_catch_exception_string(ex);
							}else{
								seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
							}
						}
					}else if (mt.getType().toString().contains("int")){
						try{
							Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstSubTextField.get(x).getText());
							mt.set(struct, Integer.parseInt(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
						}catch(Exception ex){
							if (Globals.EXCEPTION_LOGS){
						    	seq_catch_exception_string(ex);
							}else{
								seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
							}
						}
					}else if (mt.getType().toString().contains("float")){
						try{
							Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstSubTextField.get(x).getText());
							mt.set(struct, Float.parseFloat(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
						}catch(Exception ex){
							if (Globals.EXCEPTION_LOGS){
						    	seq_catch_exception_string(ex);
							}else{
								seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
							}
						}
					}else if (mt.getType().toString().contains("byte")){
						try{
							Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstSubTextField.get(x).getText());
							mt.set(struct, Byte.parseByte(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
						}catch(Exception ex){
							if (Globals.EXCEPTION_LOGS){
						    	seq_catch_exception_string(ex);
							}else{
								seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
							}
						}
					}else{
						try{
							Globals.STRING_MAP_FIELDS.put(arg0+mt.getName(), Boxes.lstSubTextField.get(x).getText());
							mt.set(struct, String.valueOf(Globals.STRING_MAP_FIELDS.get(arg0+mt.getName())));
						}catch(Exception ex){
							if (Globals.EXCEPTION_LOGS){
						    	seq_catch_exception_string(ex);
							}else{
								seq_append_log("FAILED: Class=App_Data Method=update_textfield_values");
							}
						}
					}
					List<Integer> getVar = increment_variables(boolInt, x, y);
					x = getVar.get(0);
					y = getVar.get(1);
					boolInt = true;
				}
				
			}
		}
		
		return struct;
	}
	
	protected static List<Integer> increment_variables(boolean arg0, int arg1, int arg2){
		List<Integer> intLst = new ArrayList<Integer>();
		if(arg0){
			arg1 = arg1+1;
		}else{
			arg2 = arg2+1;
		}
		intLst.add(arg1);
		intLst.add(arg2);
		return intLst;
	}
	
	public static IDLEntity map_idl_entities(String arg0){
		
		IDLEntity struct = null;
		
		if (arg0.contains("EVMSMsgPageData")){
			struct = new EVMSMsgPageData();
		
		}else if (arg0.contains("TMDMsgPageData")){
			struct = new TMDMsgPageData();
		
		}else if (arg0.contains("PPCmdData")){
			struct = new PPCmdData();
		
		}else if (arg0.contains("AVMSMsgPageData")){
			struct = new AVMSMsgPageData();
		
		}else if (arg0.contains("PredefPlanData")){
			struct = new PredefPlanData();
		
		//}else if (arg0.contains("TSDMsgPageData")){
		//	struct = new TSDMsgPageData();
		
		}else if (arg0.contains("VMSMsgData")){
			struct = new VMSMsgData();
		
		}else if (arg0.contains("EquipStatusData")){
			struct = new EquipStatusData();
		
		}else if (arg0.contains("stRBBI_CurrMsg")){
			struct = new stRBBI_CurrMsg();
		
		}else if (arg0.contains("stRBIW_CurrMsg")){
			struct = new stRBIW_CurrMsg();
		
		}else if (arg0.contains("stAVMS_CurrDimLvl")){
			struct = new stAVMS_CurrDimLvl();
		
		}else if (arg0.contains("stEVMS_CurrDimLvl")){
			struct = new stEVMS_CurrDimLvl();
		
		}else if (arg0.contains("stTMD_CurrDimLvl")){
			struct = new stTMD_CurrDimLvl();
		
		//}else if (arg0.contains("stTSD_CurrDimLvl")){
		//	struct = new stTSD_CurrDimLvl();
		
		}else if (arg0.contains("stLUS_CurrDimLvl")){
			struct = new stLUS_CurrDimLvl();
		
		}else if (arg0.contains("cvAVMS_LoadGraphic")){
			struct = new cvAVMS_LoadGraphic();
		
		}else if (arg0.contains("cvAVMS_DispText")){
			struct = new cvAVMS_DispText();
		
		}else if (arg0.contains("cvAVMS_SetDimLvl")){
			struct = new cvAVMS_SetDimLvl();
		
		}else if (arg0.contains("cvEVMS_LoadGraphic")){
			struct = new cvEVMS_LoadGraphic();
		
		}else if (arg0.contains("cvEVMS_DispText")){
			struct = new cvEVMS_DispText();
		
		}else if (arg0.contains("cvEVMS_SetDimLvl")){
			struct = new cvEVMS_SetDimLvl();
		
		}else if (arg0.contains("cvTMD_LoadGraphic")){
			struct = new cvTMD_LoadGraphic();
		
		}else if (arg0.contains("cvTMD_DispText")){
			struct = new cvTMD_DispText();
		
		}else if (arg0.contains("cvTMD_SetDimLvl")){
			struct = new cvTMD_SetDimLvl();
		
		/*}else if (arg0.contains("cvTSD_LoadGraphic")){
			struct = new cvTSD_LoadGraphic();
		
		}else if (arg0.contains("cvTSD_SetDimLvl")){
			struct = new cvTSD_SetDimLvl();
		*/
			
		}else if (arg0.contains("cvLUS_SetDimLvl")){
			struct = new cvLUS_SetDimLvl();
		
		}else if (arg0.contains("cvRBBI_RecMsg")){
			struct = new cvRBBI_RecMsg();
		
		}else if (arg0.contains("cvRBBI_PlayMsg")){
			struct = new cvRBBI_PlayMsg();
		
		}else if (arg0.contains("cvRBIW_PlayMsg")){
			struct = new cvRBIW_PlayMsg();
		
		}else if (arg0.contains("TechAlarmData")){
			struct = new TechAlarmData();
		
		}else if (arg0.contains("ReadingAlarmData")){
			struct = new ReadingAlarmData();
		
		}else if (arg0.contains("TrafficMeasureData")){
			struct = new TrafficMeasureData();
		
		}else if (arg0.contains("TrafficAlertData")){
			struct = new TrafficAlertData();
		
		}else if (arg0.contains("PlantReadingData")){
			struct = new PlantReadingData();
		
		}else if (arg0.contains("ActionPlanData")){
			struct = new ActionPlanData();
		
		}
		
		return struct;
	}
}
