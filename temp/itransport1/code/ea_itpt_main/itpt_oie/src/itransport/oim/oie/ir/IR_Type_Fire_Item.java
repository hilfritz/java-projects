package itransport.oim.oie.ir;

import java.sql.Connection;

import org.omg.CORBA.Any;

import itransport.IR_Fire;
import itransport.IR_FireHelper;
import itransport.T_ELS_VehInfo;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:Represent an IR Fire, a new IR type added for KPE
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003-2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class IR_Type_Fire_Item extends IR_Type_Base {
	private IR_Fire _data;

	public IR_Type_Fire_Item(IR_Fire data) {
		_data = data;
	}

	@Override
	public void setIRID(int ir_id) {
		// nothing to do
	}

	@Override
	public Any toELSCorbaAny(int els_id) {
		/** @todo Implement this itransport.oim.oie.IR_Type_Base abstract method */
		throw new java.lang.UnsupportedOperationException("Method toELSCorbaAny() should not be called.");
	}

	@Override
	public org.omg.CORBA.Any toCorbaAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_FireHelper.insert(any, _data);
		return any;
	}

	@Override
	public void saveToDB(Connection conn) throws java.lang.Exception {
		// no special data to save
	}

	@Override
	public void saveToHisDB(Connection conn) throws java.lang.Exception {
		// no special data to save
	}

	@Override
	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {
		/** @todo Implement this itransport.oim.oie.IR_Type_Base abstract method */
		throw new java.lang.UnsupportedOperationException("Method getELSVehicles() should not be called.");
	}

	@Override
	public void deleteFromDB(Connection conn) throws java.lang.Exception {
		// no special data to delete
	}

	@Override
	public String toString() {
		return _data.toString();
	}

}
