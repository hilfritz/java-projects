package itransport.oim.oie.ir;

import java.sql.Connection;

import org.omg.CORBA.Any;

import itransport.IR_PlantFailure;
import itransport.IR_PlantFailureHelper;
import itransport.T_ELS_VehInfo;
import itransport.oim.oie.db.his.DB_His_IR;
import itransport.oim.oie.db.ope.DB_IR;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:Represent an IR plant failure, a new IR type added for KPE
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

public class IR_Type_PlantFailure_Item extends IR_Type_Base {
	private IR_PlantFailure _data;

	public IR_Type_PlantFailure_Item(IR_PlantFailure data) {
		_data = data;
	}

	@Override
	public void setIRID(int ir_id) {
		_data.IR_ID = ir_id;
	}

	@Override
	public Any toELSCorbaAny(int els_id) {
		/** @todo Implement this itransport.oim.oie.IR_Type_Base abstract method */
		throw new java.lang.UnsupportedOperationException("Method toELSCorbaAny() should not be called.");
	}

	@Override
	public org.omg.CORBA.Any toCorbaAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_PlantFailureHelper.insert(any, _data);
		return any;
	}

	@Override
	public void saveToDB(Connection conn) throws java.lang.Exception {
		DB_IR.save(conn, _data);
	}

	@Override
	public void saveToHisDB(Connection conn) throws java.lang.Exception {
		DB_His_IR.save(conn, _data);
	}

	@Override
	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {
		/** @todo Implement this itransport.oim.oie.IR_Type_Base abstract method */
		throw new java.lang.UnsupportedOperationException("Method getELSVehicles() should not be called.");
	}

	@Override
	public void deleteFromDB(Connection conn) throws java.lang.Exception {
		DB_IR.deletePlantFailure(conn, _data.IR_ID);
	}

	@Override
	public String toString() {
		return _data.toString();
	}

}
