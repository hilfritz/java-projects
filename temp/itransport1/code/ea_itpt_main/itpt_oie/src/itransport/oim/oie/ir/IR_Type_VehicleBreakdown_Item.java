package itransport.oim.oie.ir;

import java.sql.Connection;

import itransport.IR_Tow;
import itransport.IR_VehicleBreakdown;
import itransport.IR_VehicleBreakdownHelper;
import itransport.T_ELS;
import itransport.T_ELS_VehInfo;
import itransport.T_ELS_VehicleBreakdown;
import itransport.T_ELS_VehicleBreakdownHelper;
import itransport.oim.oie.db.his.DB_His_IR;
import itransport.oim.oie.db.ope.DB_IR;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description:Represent an IR VehicleBreakdown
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

public class IR_Type_VehicleBreakdown_Item extends IR_Type_Base {

	private IR_VehicleBreakdown _data;

	public IR_Type_VehicleBreakdown_Item(IR_VehicleBreakdown data) {
		setIRType(IR_Type_Base.TYPE_VehicleBreakdown);
		_data = data;
	}

	@Override
	public void saveToHisDB(Connection conn) throws Exception {
		DB_His_IR.save(conn, _data);
	}

	@Override
	public void saveToDB(Connection conn) throws Exception {
		DB_IR.save(conn, _data);
	}

	@Override
	public void deleteFromDB(Connection conn) throws Exception {
		DB_IR.deleteBreakdown(conn, _data.IR_ID);
	}

	@Override
	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {
		return IR_Item.to_ELS_VehInfo(_data.irtow, els_id);
	}

	public static IR_VehicleBreakdown to_IR_VehicleBreakdown(T_ELS els_main, T_ELS_VehicleBreakdown t_vb, int ir_id) {
		// copy data from T_ELS_VehicleBreakdown to IR_VehicleBreakdown
		IR_VehicleBreakdown ve = new IR_VehicleBreakdown();
		ve.BREAKDOWN_TYPE = (byte) t_vb.BreakType;
		ve.BREAKDOWN_TYPE_OTH = t_vb.BreakTypeOther;
		ve.DAMAGE = t_vb.DamageVeh;
		ve.DANGER_TYPE = (byte) t_vb.DangerType;
		ve.DANGER_TYPE_OTH = t_vb.DangerTypeOther;
		ve.IR_ID = ir_id;
		ve.irtow = IR_Item.to_IR_Tow(els_main.Vehicles);
		ve.START_TIME = els_main.StartDT;
		ve.TIME_OF_REMOVAL = t_vb.DTRemShd;
		return ve;
	}

	public static T_ELS_VehicleBreakdown to_ELS_VehicleBreakdown(IR_VehicleBreakdown vb, int els_id) {
		// copy data from T_ELS_VehicleBreakdown to IR_VehicleBreakdown
		T_ELS_VehicleBreakdown t_vb = new T_ELS_VehicleBreakdown();
		t_vb.BreakType = vb.BREAKDOWN_TYPE;
		t_vb.BreakTypeOther = vb.BREAKDOWN_TYPE_OTH;
		t_vb.DamageVeh = vb.DAMAGE;
		t_vb.DangerType = vb.DANGER_TYPE;
		t_vb.DangerTypeOther = vb.DANGER_TYPE_OTH;
		t_vb.DTRemShd = vb.TIME_OF_REMOVAL;
		t_vb.ELSID = els_id;

		return t_vb;
	}

	@Override
	public org.omg.CORBA.Any toCorbaAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_VehicleBreakdownHelper.insert(any, _data);
		return any;
	}

	@Override
	public org.omg.CORBA.Any toELSCorbaAny(int els_id) {
		T_ELS_VehicleBreakdown t_vb = IR_Type_VehicleBreakdown_Item.to_ELS_VehicleBreakdown(_data, els_id);
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		T_ELS_VehicleBreakdownHelper.insert(any, t_vb);
		return any;
	}

	@Override
	public void setIRID(int ir_id) {
		_data.IR_ID = ir_id;
		setTowID(ir_id);
	}

	private void setTowID(int ir_id) {
		for (int i = 0; i < _data.irtow.length; i++) {
			_data.irtow[i].IR_ID = ir_id;
		}
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	@Override
	public long getTIME_OF_REMOVAL() {
		return _data.TIME_OF_REMOVAL;
	}

	@Override
	public byte getTypeDetail() {
		return _data.BREAKDOWN_TYPE;
	}

	public byte getBreakDownType() {
		return _data.BREAKDOWN_TYPE;
	}

	public String getBreakDownTypeOther() {
		return _data.BREAKDOWN_TYPE_OTH;
	}

	public IR_Tow[] getIrTow() {
		return _data.irtow;
	}

}
