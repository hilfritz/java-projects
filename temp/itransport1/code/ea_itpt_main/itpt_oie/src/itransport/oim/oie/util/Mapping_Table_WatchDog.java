package itransport.oim.oie.util;

import java.sql.SQLException;
import java.util.Date;

import org.apache.log4j.Logger;

import itransport.EaEqtLinkMappingStruct;
import itransport.EmasEqtLinkMappingStruct;
import itransport.IR_Label;
import itransport.IrLabelGeneralStruct;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.ope.DB_Equipment;
import itransport.oim.oie.db.ope.DB_LinkID_EAEquip;
import itransport.oim.oie.db.ope.DB_LinkID_EMASEquip;
import itransport.oim.oie.db.ope.DB_Mapping_Update;
import itransport.oim.oie.intf.kpe.KPEEqtHandling;
import itransport.oim.oie.ir.IRHandling;
import itransport.oim.oie.ir.IRLabelHandling;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Table Eway_Layout and EMAS_Equip_Mapping may change every day,
 * so we must chekc if this is any change since we got last time, and notify IW
 * if yes.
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

public class Mapping_Table_WatchDog {
	private static Logger log = Logger.getLogger(Mapping_Table_WatchDog.class);
	private static long _lastModifiedTime_EwayLayout = 0;
	private static long _lastModifiedTime_EMAS_Equip_Mapping = 0;
	private static long _lastModifiedTime_KPE_Equip = 0;

	// ST oct 2010: added for EA
	private static long _lastModifiedTime_EAC_Equip_Mapping = 0;

	private static long getModifiedTime(String table_name) throws SQLException {
		Date d = DB_Mapping_Update.getUpdateTime(table_name);
		return d.getTime();
	}

	private static void checkMappingTable() {
		// for table eway_layout. if it is modified, OIE to get new ir_ent,
		// ir_exit and send to IWs
		try {
			long time = getModifiedTime("EWAY_LAYOUT");
			if (_lastModifiedTime_EwayLayout != time) {
				log.debug("Mapping_Table_WatchDog, Eway_Layout Table Changed, To Notify IWs");
				org.omg.CORBA.Any any = IRLabelHandling.getConfigIRLabelData(IR_Label.ir_ent);
				IrLabelGeneralStruct data = new IrLabelGeneralStruct(IR_Label.ir_ent, any);
				CorbaEventChannel.sendToAllCCM_IRLabelUpdate(data);

				any = IRLabelHandling.getConfigIRLabelData(IR_Label.ir_exit);
				data = new IrLabelGeneralStruct(IR_Label.ir_exit, any);
				CorbaEventChannel.sendToAllCCM_IRLabelUpdate(data);

				_lastModifiedTime_EwayLayout = time;
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		// for table emas_equip_mapping, OIE send the new values to IWs if any
		// modification found
		try {
			long time = getModifiedTime("EMAS_EQUIP_MAPPING");
			if (_lastModifiedTime_EMAS_Equip_Mapping != time) {
				log.debug("Mapping_Table_WatchDog, EMAS_Equip_Mapping Table Changed, To Notify IWs");
				EmasEqtLinkMappingStruct[] data = DB_Equipment.getConfigEMASEqtMap();
				// after the mapping table change, re-init buffer
				DB_LinkID_EMASEquip.re_init(data);

				CorbaEventChannel.EmasLinkMappingUpdated(data);
				_lastModifiedTime_EMAS_Equip_Mapping = time;
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		// for table eac_equip_mapping, OIE send the new values to IWs if any
		// modification found
		try {
			long time = getModifiedTime("EAC_EQUIP_MAPPING");
			if (_lastModifiedTime_EAC_Equip_Mapping != time) {
				log.debug("Mapping_Table_WatchDog, EAC_Equip_Mapping Table Changed, To Notify IWs");
				EaEqtLinkMappingStruct[] data = DB_Equipment.getConfigEAEqtMap();
				// after the mapping table change, re-init buffer
				DB_LinkID_EAEquip.re_init(data);

				CorbaEventChannel.EaLinkMappingUpdated(data);
				_lastModifiedTime_EAC_Equip_Mapping = time;
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		// for table KPE_equip, OIE reload the records (equip ID in KPE data
		// boundary) into buffer
		try {
			long time = getModifiedTime("KPE_EQUIP");
			if (_lastModifiedTime_KPE_Equip != time) {
				log.debug("Mapping_Table_WatchDog, KPE_Equip Table Changed, To Reload Data");
				_lastModifiedTime_KPE_Equip = time;
				KPEEqtHandling.reloadKPEBoundary();
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

	}

	private Mapping_Table_WatchDog() {
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			checkMappingTable();
			IRHandling.removeTimeoutKPEMCEFinishedInfo();
		}
	}

}
