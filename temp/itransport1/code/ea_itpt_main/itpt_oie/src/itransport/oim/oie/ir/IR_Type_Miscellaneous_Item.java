package itransport.oim.oie.ir;

import java.sql.Connection;

import itransport.IR_Miscellaneous;
import itransport.IR_MiscellaneousHelper;
import itransport.IR_Tow;
import itransport.T_ELS;
import itransport.T_ELS_Misc;
import itransport.T_ELS_MiscHelper;
import itransport.T_ELS_VehInfo;
import itransport.oim.oie.db.his.DB_His_IR;
import itransport.oim.oie.db.ope.DB_IR;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description:Represent an IR Miscellaneous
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

public class IR_Type_Miscellaneous_Item extends IR_Type_Base {

	private IR_Miscellaneous _data;

	public IR_Type_Miscellaneous_Item(IR_Miscellaneous data) {
		setIRType(IR_Type_Base.TYPE_Miscellaneous);
		_data = data;
	}

	@Override
	public void saveToHisDB(Connection conn) throws Exception {
		// no special data for mis
		// dy: save to his db
		DB_His_IR.save(conn, _data);
		// dy
	}

	@Override
	public void saveToDB(Connection conn) throws Exception {
		// no special data for mis
		// dy: save to db
		DB_IR.save(conn, _data);
		// dy
	}

	@Override
	public void deleteFromDB(Connection conn) throws Exception {
		// no special action
		// dy: delte from db
		DB_IR.deleteMiscellaneous(conn, _data.IR_ID);
		// dy
	}

	@Override
	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {
		// dy: return tow, see IR accreturn
		// IR_Item.to_ELS_VehInfo(_data.irtow,els_id);
		// return new T_ELS_VehInfo[0];
		return IR_Item.to_ELS_VehInfo(_data.irtow, els_id);
		// dy
	}

	public static IR_Miscellaneous to_IR_Misc(T_ELS els_main, T_ELS_Misc t_mi, int ir_id) {
		// copy data from T_ELS_Mics to IR_Miscellaneous
		// no special data for it
		// dy: misc.irtow = IR_Item.to_IR_Tow(els_main.Vehicles);then return
		// misc
		// return new IR_Miscellaneous();
		IR_Miscellaneous ir_mi = new IR_Miscellaneous();
		ir_mi.irtow = IR_Item.to_IR_Tow(els_main.Vehicles);
		return ir_mi;
		// dy
	}

	public static T_ELS_Misc to_ELS_Misc(IR_Miscellaneous t_mi, int els_id) {
		// copy data from T_ELS_Mics to IR_Miscellaneous
		// no special data for it
		return new T_ELS_Misc(els_id);
	}

	@Override
	public org.omg.CORBA.Any toCorbaAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_MiscellaneousHelper.insert(any, _data);
		return any;
	}

	@Override
	public org.omg.CORBA.Any toELSCorbaAny(int els_id) {
		T_ELS_Misc t_mi = IR_Type_Miscellaneous_Item.to_ELS_Misc(_data, els_id);
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		T_ELS_MiscHelper.insert(any, t_mi);
		return any;
	}

	@Override
	public void setIRID(int ir_id) {
		// nothing to do
		// dy: to set ir id of each tow
		_data.IR_ID = ir_id;
		setTowID(ir_id);
		// dy
	}

	// dy
	private void setTowID(int ir_id) {
		for (int i = 0; i < _data.irtow.length; i++) {
			_data.irtow[i].IR_ID = ir_id;
		}
	}

	// dy

	@Override
	public String toString() {
		return _data.toString();
	}

	public IR_Tow[] getIrTow() {
		return _data.irtow;
	}

	@Override
	public byte getTypeDetail() {
		return _data.SITUATION_TYPE;
	}

	public short getMiscellaneousType() {
		return _data.SITUATION_TYPE;
	}

}
