package itransport.oim.oie.ir;

import java.sql.Connection;

import org.omg.CORBA.Any;

import itransport.IR_ReverseFlow;
import itransport.IR_ReverseFlowHelper;
import itransport.T_ELS_VehInfo;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:Represent an IR reverse flow, a new IR type added for KPE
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

public class IR_Type_ReverseFlow_Item extends IR_Type_Base {
	private IR_ReverseFlow _data;

	public IR_Type_ReverseFlow_Item(IR_ReverseFlow data) {
		_data = data;
	}

	@Override
	public void setIRID(int ir_id) {
		// nothing to do
	}

	@Override
	public Any toELSCorbaAny(int els_id) {
		/** @todo Implement this itransport.oim.oie.IR_Type_Base abstract method */
		throw new java.lang.UnsupportedOperationException("Method toELSCorbaAny() not yet implemented.");
	}

	@Override
	public org.omg.CORBA.Any toCorbaAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_ReverseFlowHelper.insert(any, _data);
		return any;
	}

	@Override
	public void saveToDB(Connection conn) throws java.lang.Exception {
		// do nothing
	}

	@Override
	public void saveToHisDB(Connection conn) throws java.lang.Exception {
		// do nothing
	}

	@Override
	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {
		/** @todo Implement this itransport.oim.oie.IR_Type_Base abstract method */
		throw new java.lang.UnsupportedOperationException("Method getELSVehicles() should not be called.");
	}

	@Override
	public void deleteFromDB(Connection conn) throws java.lang.Exception {
		// do nothing
	}

	@Override
	public String toString() {
		return _data.toString();
	}

}
