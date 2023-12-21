package itransport.oim.oie.ir;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.IR_Accident;
import itransport.IR_AccidentHelper;
import itransport.IR_Diversion;
import itransport.IR_DiversionHelper;
import itransport.IR_Fire;
import itransport.IR_FireHelper;
import itransport.IR_Main;
import itransport.IR_Miscellaneous;
import itransport.IR_MiscellaneousHelper;
import itransport.IR_Obstacle;
import itransport.IR_ObstacleHelper;
import itransport.IR_PlantFailure;
import itransport.IR_PlantFailureHelper;
import itransport.IR_ReverseFlow;
import itransport.IR_ReverseFlowHelper;
import itransport.IR_RoadBlock;
import itransport.IR_RoadBlockHelper;
import itransport.IR_RoadWork;
import itransport.IR_RoadWorkHelper;
import itransport.IR_SlowTraffic;
import itransport.IR_SlowTrafficHelper;
import itransport.IR_UnattendedVehicle;
import itransport.IR_UnattendedVehicleHelper;
import itransport.IR_VehicleBreakdown;
import itransport.IR_VehicleBreakdownHelper;
import itransport.IR_Weather;
import itransport.IR_WeatherHelper;
import itransport.Itpt_IR;
import itransport.T_ELS_SeqHolder;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.his.DB_His_IR;
import itransport.oim.oie.db.ope.DB_IR;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;
import itransportEA.IncidentDataSeqHolder;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When OIE start, it needs reading current IR and historical IR
 * from database and (if it is a mode swith from platform to fallback) from
 * EMAS.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class InitIR {
	private static Logger log = Logger.getLogger(InitIR.class);
	private static boolean _gotIRSuccessFromEMAS2 = false;

	private static boolean _gotIRSuccessFromST = false;
	private static boolean _gotIRSuccessFromEA = false;

	public static boolean gotIRSuccessFromEMAS2() {
		return _gotIRSuccessFromEMAS2;
	}

	public static boolean gotIRSuccessFromST() {
		return _gotIRSuccessFromST;
	}

	public static boolean gotIRSuccessFromEA() {
		return _gotIRSuccessFromEA;
	}

	/**
	 * when switch from platform to fallback, read ELAS from EMAS2 and then merge
	 * them into IRs
	 * 
	 * @return IR_Item[]
	 */
	public static IR_Item[] getIRItemsFromEMAS2() {
		log.debug("InitIR.getIRItemsFromEMAS2() Start");
		// time range is 7 days
		Calendar cal = Calendar.getInstance();

		cal.add(Calendar.DATE, -7);
		long dStart = cal.getTime().getTime();

		T_ELS_SeqHolder seq = new T_ELS_SeqHolder();

		// if (GlobalVars.RETURN_SUCCESS ==
		// CorbaClientEMAS2.OE_GetPastAndCurrentELS(dStart, dEnd, seq)) {
		// when start date==end date, only current els returned
		if (GlobalVars.RETURN_SUCCESS == CorbaClientEMAS2.OE_GetPastAndCurrentELS(dStart, dStart, seq)) {
			log.debug("InitIR.getIRItemsFromEMAS2(), Call OE_GetPastAndCurrentELS Successed");
			_gotIRSuccessFromEMAS2 = true;
			// merge els to ir
			IR_Item[] items = IRHandling.mergeIRList(seq.value);
			log.debug("InitIR.getIRItemsFromEMAS2() End");
			return items;
		} else {
			log.debug("InitIR.getIRItemsFromEMAS2(), Call OE_GetPastAndCurrentELS Failed");
			_gotIRSuccessFromEMAS2 = false;
			return new IR_Item[0];
		}
	}

	/**
	 * when switch from platform to fallback, read ST IR from Short Tunnel and then
	 * merge them into IRs
	 * 
	 * @return IR_Item[]
	 */
	public static IR_Item[] getIRItemsFromST() {
		log.debug("InitIR.getIRItemsFromST() Start");

		T_ELS_SeqHolder seq = new T_ELS_SeqHolder();

		if (GlobalVars.RETURN_SUCCESS == CorbaClientST.OS_IR_GetList(seq)) {
			log.debug("InitIR.getIRItemsFromST(), Call OS_IR_GetList() Successed");
			_gotIRSuccessFromST = true;

			log.debug(seq.toString());
			// merge els to ir
			IR_Item[] items = IRHandling.mergeIRList(seq.value);

			log.debug(items.toString());

			log.debug("InitIR.getIRItemsFromST() End");
			return items;
		} else {
			log.debug("InitIR.getIRItemsFromST(), Call OS_IR_GetList() Failed");
			_gotIRSuccessFromST = false;
			return new IR_Item[0];
		}
	}

	/**
	 * when switch from platform to fallback, read EA IR from EMAS Arterial and then
	 * merge them into IRs
	 * 
	 * @return IR_Item[]
	 */
	public static IR_Item[] getIRItemsFromEA() {
		log.debug("InitIR.getIRItemsFromEA() Start");

		IncidentDataSeqHolder seq = new IncidentDataSeqHolder();

		if (GlobalVars.RETURN_SUCCESS == CorbaClientEA.OI_EA_IR_GetList(seq)) {
			log.debug("InitIR.getIRItemsFromEA(), Call OI_EA_IR_GetList() Successed");
			_gotIRSuccessFromEA = true;

			log.debug(seq.toString());
			// merge els to ir
			IR_Item[] items = IR_Item.createEAIRMain(seq.value);

			revertJunctionIRs(items);

			log.debug(items.toString());

			log.debug("InitIR.getIRItemsFromEA() End");
			return items;
		} else {
			log.debug("InitIR.getIRItemsFromEA(), Call OI_EA_IR_GetList() Failed");
			_gotIRSuccessFromEA = false;
			return new IR_Item[0];
		}
	}

	private static void revertJunctionIRs(IR_Item[] items) {
		List<IR_Item> junctionIrList = new ArrayList<IR_Item>();
		for (int i = 0; i < items.length; ++i) {
			if (items[i].isEAJunctionIR())
				junctionIrList.add(items[i]);
		}

		for (int i = 0; i < items.length; ++i) {
			int causeIRID = items[i].getCauseIRID();
			if (causeIRID != -1) {
				for (IR_Item item : junctionIrList) {
					if (causeIRID == item.getIR_ID()) {
						if ((item.getStartXCoor() == items[i].getStartXCoor())
								&& (item.getStartYCoor() == items[i].getStartYCoor()))
							items[i].setDisplayIRID(item.getIR_ID());
					}
				}

			}
		}
	}

	/**
	 * Read an IR item from database for given IR ID
	 * 
	 * @param ir_id int
	 * @throws SQLException
	 * @return IR_Item
	 */
	public static IR_Item getIRItemFromDB(int ir_id) throws SQLException {
		Connection conn = null;
		UserProfile user_profile = UserProfile.getNullUserProfile();
		try {
			conn = DB_Connection.getOperationConnection();
			Itpt_IR ir = getIRFromDB(conn, ir_id);
			IR_Item item = IR_Item.create(user_profile, ir);
			return item;

		} catch (Exception e) {
			throw new SQLException("No IR Found For IR ID=" + ir_id);
		} finally {
			DB_Connection.close(conn);
		}
	}

	/**
	 * read IR from our own db when platform mode
	 * 
	 * @return IR_Item[]
	 */
	public static IR_Item[] getIRItemsFromDB() {
		log.debug("InitIR.getIRItemsFromDB()");
		// first set all ifm status of IR from in progress to timeout in case
		// IFM module down
		DB_IR.setIFM_Status();

		int[] ir_ids = DB_IR.getAllIRID();
		Connection conn = null;
		UserProfile user_profile = UserProfile.getNullUserProfile();
		List<IR_Item> list = new LinkedList<IR_Item>();
		try {
			conn = DB_Connection.getOperationConnection();
			for (int i = 0; i < ir_ids.length; i++) {
				try {
					Itpt_IR ir = getIRFromDB(conn, ir_ids[i]);
					list.add(IR_Item.create(user_profile, ir));
				} catch (Exception e) {
					ErrorHandling.DBError(e);
				}
			} // for
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(conn);
		}
		log.debug("InitIR.getIRItemsFromDB() End, Total Number of IR=" + list.size());
		return list.toArray(new IR_Item[0]);
	}

	private static Itpt_IR getIRFromDB(Connection conn, int ir_id) throws Exception {
		try {
			IR_Main ir_main = DB_IR.getIRMain(conn, ir_id);
			ir_main.waiting_els = false;

			org.omg.CORBA.Any ir_type = readIRTypeFromDB(conn, ir_main.TYPE, ir_id);
			IR_Ex ir_ex = DB_IR.getIREx(conn, ir_id);
			Itpt_IR ir = new Itpt_IR(ir_main, ir_type, ir_ex.link_ir_id, ir_ex.important, ir_ex.nbOfVehicle,
					ir_ex.maxqEndPoint);
			return ir;
		} catch (Exception e) {
			throw e;
		}
	}

	private static org.omg.CORBA.Any readIRTypeFromDB(Connection conn, int ir_type, int ir_id) throws Exception {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		switch (ir_type) {
		case IR_Type_Base.TYPE_Accident:
			IR_Accident ir_ac = DB_IR.getIR_Accident(conn, ir_id);
			IR_AccidentHelper.insert(any, ir_ac);
			return any;

		case IR_Type_Base.TYPE_RoadWork:
			IR_RoadWork ir_rd = DB_IR.getIR_RoadWork(conn, ir_id);
			IR_RoadWorkHelper.insert(any, ir_rd);
			return any;

		case IR_Type_Base.TYPE_VehicleBreakdown:
			IR_VehicleBreakdown ir_vb = DB_IR.getIR_VehicleBreakdown(conn, ir_id);
			IR_VehicleBreakdownHelper.insert(any, ir_vb);
			return any;

		case IR_Type_Base.TYPE_Weather:
			IR_Weather ir_we = DB_IR.getIR_Weather(conn, ir_id);
			IR_WeatherHelper.insert(any, ir_we);
			return any;

		case IR_Type_Base.TYPE_Obstacle:
			IR_Obstacle ir_ob = DB_IR.getIR_Obstacle(conn, ir_id);
			IR_ObstacleHelper.insert(any, ir_ob);
			return any;

		case IR_Type_Base.TYPE_RoadBlock: // no special data for it
			IR_RoadBlock ir_rb = new IR_RoadBlock();
			IR_RoadBlockHelper.insert(any, ir_rb);
			return any;

		case IR_Type_Base.TYPE_SlowTraffic:
			IR_SlowTraffic ir_sl = DB_IR.getIR_SlowTraffic(conn, ir_id);
			IR_SlowTrafficHelper.insert(any, ir_sl);
			return any;

		case IR_Type_Base.TYPE_Miscellaneous: // no special data for it
			// dy
			// IR_Miscellaneous ir_mi = new IR_Miscellaneous();
			IR_Miscellaneous ir_mi = DB_IR.getIR_Miscellaneous(conn, ir_id);
			// dy
			IR_MiscellaneousHelper.insert(any, ir_mi);
			return any;

		case IR_Type_Base.TYPE_Diversion: // no special data for it
			IR_Diversion ir_di = new IR_Diversion();
			IR_DiversionHelper.insert(any, ir_di);
			return any;

		case IR_Type_Base.TYPE_UnattendedVehicle:
			IR_UnattendedVehicle ir_un = DB_IR.getIR_UnattendedVehicle(conn, ir_id);
			IR_UnattendedVehicleHelper.insert(any, ir_un);
			return any;
		// case IR_Item.Demonstration: //removed
		// case IR_Item.StrayAnimal: //removed
		// case IR_Item.Undefined: //remove
		// case IR_Item.Deviation: //removed
		// case IR_Item.Convoy: //removed

		// added form KPE, Sep. 07, 2005
		case IR_Type_Base.TYPE_Fire:// no special data for it
			IR_Fire ir_fire = new IR_Fire();
			IR_FireHelper.insert(any, ir_fire);
			return any;

		case IR_Type_Base.TYPE_PlantFailure:
			IR_PlantFailure ir_pfailure = DB_IR.getIR_PlantFailure(conn, ir_id);
			IR_PlantFailureHelper.insert(any, ir_pfailure);
			return any;

		case IR_Type_Base.TYPE_ReverseFlow:// no special data for it
			IR_ReverseFlow ir_rflow = new IR_ReverseFlow();
			IR_ReverseFlowHelper.insert(any, ir_rflow);
			return any;
		// added for KPE--end

		default:
			Exception e = new Exception("Warning: wrong ir type:" + ir_type);
			ErrorHandling.MiscError(e);
			return null;
		}
	}

	/**
	 * read IR from our own db when platform mode
	 * 
	 * @param start_date long
	 * @param end_date   long
	 * @return IR[]
	 */
	public static Itpt_IR[] getHisIRFromDB(long start_date, long end_date) {
		int[] ir_ids = DB_His_IR.getHisIRID(start_date, end_date);
		List<Itpt_IR> list = new LinkedList<Itpt_IR>();

		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			for (int i = 0; i < ir_ids.length; i++) {
				try {
					Itpt_IR ir = getHisIR(conn, ir_ids[i]);
					list.add(ir);
				} catch (Exception e) {
					ErrorHandling.DBError(e);
				}
			} // for
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(conn);
		}
		return list.toArray(new Itpt_IR[0]);
	}

	private static Itpt_IR getHisIR(Connection conn, int ir_id) throws SQLException, Exception {
		IR_Main ir_main = DB_His_IR.getIRMain(conn, ir_id);
		org.omg.CORBA.Any ir_type = readIRTypeFromHistDB(conn, ir_main.TYPE, ir_id);
		IR_Ex ir_ex = DB_His_IR.getIREx(conn, ir_id);
		return new Itpt_IR(ir_main, ir_type, ir_ex.link_ir_id, ir_ex.important, ir_ex.nbOfVehicle, ir_ex.maxqEndPoint);
	}

	public static IR_Item getHisIR_ItemFromDB(int ir_id) {
		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			Itpt_IR ir = getHisIR(conn, ir_id);
			return IR_Item.create(UserProfile.getNullUserProfile(), ir);
		} catch (SQLException e) {
			log.error(e);
			return null;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return null;
		} finally {
			DB_Connection.close(conn);
		}
	}

	public static Itpt_IR getHisIRFromDB(int ir_id) {
		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			return getHisIR(conn, ir_id);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return null;
		} finally {
			DB_Connection.close(conn);
		}
	}

	public static Itpt_IR[] getHisSubJunctionIRFromDB(int ir_id) {
		Connection conn = null;
		try {
			conn = DB_Connection.getHistoryConnection();
			return DB_His_IR.getHisSubJunctionIR(conn, ir_id);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return null;
		} finally {
			DB_Connection.close(conn);
		}
	}

	public static org.omg.CORBA.Any readIRTypeFromHistDB(Connection conn, int ir_type, int ir_id) throws Exception {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		switch (ir_type) {
		case IR_Type_Base.TYPE_Accident:
			IR_Accident ir_ac = DB_His_IR.getIR_Accident(conn, ir_id);
			IR_AccidentHelper.insert(any, ir_ac);
			return any;

		case IR_Type_Base.TYPE_RoadWork:
			IR_RoadWork ir_rd = DB_His_IR.getIR_RoadWork(conn, ir_id);
			IR_RoadWorkHelper.insert(any, ir_rd);
			return any;

		case IR_Type_Base.TYPE_VehicleBreakdown:
			IR_VehicleBreakdown ir_vb = DB_His_IR.getIR_VehicleBreakdown(conn, ir_id);
			IR_VehicleBreakdownHelper.insert(any, ir_vb);
			return any;

		case IR_Type_Base.TYPE_Weather:
			IR_Weather ir_we = DB_His_IR.getIR_Weather(conn, ir_id);
			IR_WeatherHelper.insert(any, ir_we);
			return any;

		case IR_Type_Base.TYPE_Obstacle:
			IR_Obstacle ir_ob = DB_His_IR.getIR_Obstacle(conn, ir_id);
			IR_ObstacleHelper.insert(any, ir_ob);
			return any;

		case IR_Type_Base.TYPE_RoadBlock: // no special data for it
			IR_RoadBlock ir_rb = new IR_RoadBlock();
			IR_RoadBlockHelper.insert(any, ir_rb);
			return any;

		case IR_Type_Base.TYPE_SlowTraffic:
			IR_SlowTraffic ir_sl = DB_His_IR.getIR_SlowTraffic(conn, ir_id);
			IR_SlowTrafficHelper.insert(any, ir_sl);
			return any;

		case IR_Type_Base.TYPE_Miscellaneous: // no special data for it
			// dy
			// IR_Miscellaneous ir_mi = new IR_Miscellaneous();
			IR_Miscellaneous ir_mi = DB_His_IR.getIR_Miscellaneous(conn, ir_id);
			// dy
			IR_MiscellaneousHelper.insert(any, ir_mi);
			return any;

		case IR_Type_Base.TYPE_Diversion: // no special data for it
			IR_Diversion ir_di = new IR_Diversion();
			IR_DiversionHelper.insert(any, ir_di);
			return any;

		case IR_Type_Base.TYPE_UnattendedVehicle:
			IR_UnattendedVehicle ir_un = DB_His_IR.getIR_UnattendedVehicle(conn, ir_id);
			IR_UnattendedVehicleHelper.insert(any, ir_un);
			return any;
		// case IR_Item.Demonstration: //removed
		// case IR_Item.StrayAnimal: //removed
		// case IR_Item.Undefined: //remove
		// case IR_Item.Deviation: //removed
		// case IR_Item.Convoy: //removed

		// added form KPE, Sep. 07, 2005
		case IR_Type_Base.TYPE_Fire:// no special data for it
			IR_Fire ir_fire = new IR_Fire();
			IR_FireHelper.insert(any, ir_fire);
			return any;

		case IR_Type_Base.TYPE_PlantFailure:
			IR_PlantFailure ir_pfailure = DB_His_IR.getIR_PlantFailure(conn, ir_id);
			IR_PlantFailureHelper.insert(any, ir_pfailure);
			return any;

		case IR_Type_Base.TYPE_ReverseFlow:// no special data for it
			IR_ReverseFlow ir_rflow = new IR_ReverseFlow();
			IR_ReverseFlowHelper.insert(any, ir_rflow);
			return any;
		// added for KPE--end

		default:
			throw new Exception("Warning: wrong ir type:" + ir_type);
		}
	}

	// test program
//	public static void main(String[] args) throws Exception {
//		String propertiesFile = args[0];
//		try {
//			if (!Configs.loadProperties(propertiesFile)) { // properties must be
//															// loaded before
//															// doing anything
//				System.out.println("Load properties file " + propertiesFile
//						+ " failed");
//				System.exit(0);
//			}
//
//			// init database connection before any database operation
//			GlobalVars.initDBPools();
//			GlobalVars.init();
//
//			Calendar cal = Calendar.getInstance();
//			java.util.Date end = cal.getTime();
//			cal.add(Calendar.YEAR, -1);
//			java.util.Date start = cal.getTime();
//			Itpt_IR[] ir = InitIR
//					.getHisIRFromDB(start.getTime(), end.getTime());
//			for (int i = 0; i < ir.length; i++) {
//				System.out.println(ir[i].toString());
//			}
//		} catch (Exception e) {
//			log.error(e);
//		} finally {
//		}
//	}
}
