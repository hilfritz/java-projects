package itransport.oim.oie.intf.umh;

import java.sql.SQLException;

import itransport.UMH_Contractor;
import itransport.UMH_Contractor_SeqHolder;
import itransport.UMH_FailureClass;
import itransport.UMH_FailureClass_SeqHolder;
import itransport.UMH_LaborCode;
import itransport.UMH_LaborCode_SeqHolder;
import itransport.UMH_ProblemCode;
import itransport.UMH_ProblemCode_SeqHolder;
import itransport.UMH_SignalInv;
import itransport.UMH_SignalInv_SeqHolder;
import itransport.UMH_WO_Hierarchy;
import itransport.UMH_WO_Hierarchy_SeqHolder;
import itransport.UMH_WO_Priority;
import itransport.UMH_WO_Priority_SeqHolder;
import itransport.UMH_WO_Status;
import itransport.UMH_WO_Status_SeqHolder;
import itransport.oim.oie.db.ope.umh.DB_UMH_Contractor;
import itransport.oim.oie.db.ope.umh.DB_UMH_FailureClass;
import itransport.oim.oie.db.ope.umh.DB_UMH_LaborCode;
import itransport.oim.oie.db.ope.umh.DB_UMH_ProblemCode;
import itransport.oim.oie.db.ope.umh.DB_UMH_SignalInv;
import itransport.oim.oie.db.ope.umh.DB_UMH_WO_Hierarchy;
import itransport.oim.oie.db.ope.umh.DB_UMH_WO_Priority;
import itransport.oim.oie.db.ope.umh.DB_UMH_WO_Status;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class to read UMH related static data from database table
 * </p>
 * <p>
 * Copyright: Copyright (c) 2004
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class UMHStaticDataHandling {
	public static int getContractor(UMH_Contractor_SeqHolder list) {
		try {
			list.value = DB_UMH_Contractor.getAll();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			list.value = new UMH_Contractor[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int getFailureClass(UMH_FailureClass_SeqHolder list) {
		try {
			list.value = DB_UMH_FailureClass.getAll();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			list.value = new UMH_FailureClass[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int getGet_LaborCode(UMH_LaborCode_SeqHolder list) {
		try {
			list.value = DB_UMH_LaborCode.getAll();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			list.value = new UMH_LaborCode[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int getProblemCode(UMH_ProblemCode_SeqHolder list) {
		try {
			list.value = DB_UMH_ProblemCode.getAll();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			list.value = new UMH_ProblemCode[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int getSignalInv(UMH_SignalInv_SeqHolder list) {
		try {
			list.value = DB_UMH_SignalInv.getAll();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			list.value = new UMH_SignalInv[0];
			return GlobalVars.RETURN_FAILED;
		}

	}

	public static int getWO_Status(UMH_WO_Status_SeqHolder list) {
		try {
			list.value = DB_UMH_WO_Status.getAll();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			list.value = new UMH_WO_Status[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int getWO_Hierarchy(UMH_WO_Hierarchy_SeqHolder list) {
		try {
			list.value = DB_UMH_WO_Hierarchy.getAll();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			list.value = new UMH_WO_Hierarchy[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int getWO_Priority(UMH_WO_Priority_SeqHolder list) {
		try {
			list.value = DB_UMH_WO_Priority.getAll();
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			list.value = new UMH_WO_Priority[0];
			return GlobalVars.RETURN_FAILED;
		}
	}

}
