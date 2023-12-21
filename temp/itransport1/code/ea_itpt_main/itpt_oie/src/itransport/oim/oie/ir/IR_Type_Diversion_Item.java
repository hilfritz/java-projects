package itransport.oim.oie.ir;

import java.sql.Connection;

import itransport.IR_Diversion;
import itransport.IR_DiversionHelper;
import itransport.T_ELS;
import itransport.T_ELS_Diversion;
import itransport.T_ELS_DiversionHelper;
import itransport.T_ELS_VehInfo;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description:Represent an IR Diversion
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

public class IR_Type_Diversion_Item extends IR_Type_Base {
	private IR_Diversion _data;

	public IR_Type_Diversion_Item(IR_Diversion data) {
		setIRType(IR_Type_Base.TYPE_Diversion);
		_data = data;

	}

	@Override
	public void saveToHisDB(Connection conn) throws Exception {
		// no special data form diversion
	}

	@Override
	public void saveToDB(Connection conn) throws Exception {
		// no special data for diversion
	}

	@Override
	public void deleteFromDB(Connection conn) throws Exception {
		// no special action
	}

	@Override
	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {
		return new T_ELS_VehInfo[0];
	}

	@Override
	public org.omg.CORBA.Any toCorbaAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_DiversionHelper.insert(any, _data);
		return any;
	}

	@Override
	public org.omg.CORBA.Any toELSCorbaAny(int els_id) {
		T_ELS_Diversion t_di = IR_Type_Diversion_Item.to_ELS_Diversion(_data, els_id);
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		T_ELS_DiversionHelper.insert(any, t_di);
		return any;
	}

	public static IR_Diversion to_IR_Diversion(T_ELS els_main, T_ELS_Diversion t_di, int ir_id) {
		// copy data from T_ELS_Diversion to IR_Diversion
		// no special data for it
		return new IR_Diversion();
	}

	public static T_ELS_Diversion to_ELS_Diversion(IR_Diversion di, int els_id) {
		// copy data from T_ELS_Diversion to IR_Diversion
		// no special data for it
		return new T_ELS_Diversion(els_id);
	}

	@Override
	public void setIRID(int ir_id) {
		// nothing to do
	}

	@Override
	public String toString() {
		return _data.toString();
	}

}
