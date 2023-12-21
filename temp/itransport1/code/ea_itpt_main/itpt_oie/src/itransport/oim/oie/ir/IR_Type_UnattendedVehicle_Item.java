package itransport.oim.oie.ir;

import java.sql.Connection;

import itransport.IR_Tow;
import itransport.IR_UnattendedVehicle;
import itransport.IR_UnattendedVehicleHelper;
import itransport.T_ELS;
import itransport.T_ELS_UnattendedVehicle;
import itransport.T_ELS_UnattendedVehicleHelper;
import itransport.T_ELS_VehInfo;
import itransport.oim.oie.db.his.DB_His_IR;
import itransport.oim.oie.db.ope.DB_IR;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description:Represent an IR UnattendedVehicle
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

public class IR_Type_UnattendedVehicle_Item extends IR_Type_Base {
	private IR_UnattendedVehicle _data;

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
		DB_IR.deleteUnattendVehicle(conn, _data.IR_ID);
	}

	@Override
	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {
		return IR_Item.to_ELS_VehInfo(_data.irtow, els_id);
	}

	public static IR_UnattendedVehicle to_IR_UnattendedVehicle(T_ELS els_main, T_ELS_UnattendedVehicle t_un,
			int ir_id) {
		// copy data from T_ELS_UnattendedVehicle to IR_UnattendedVehicle
		IR_UnattendedVehicle un = new IR_UnattendedVehicle();
		un.CL_BY_TP = (byte) t_un.Clearance;
		un.CL_TP_OFFICER = t_un.TPID; // traffic police officer id
		un.DAMAGE = t_un.DamGov;
		un.DANGER_TYPE = (byte) t_un.DangerType;
		un.DANGER_TYPE_OTH = t_un.DangerTypeOther;
		un.IR_ID = ir_id;
		un.irtow = IR_Item.to_IR_Tow(els_main.Vehicles);
		un.OTH = t_un.Others;
		un.START_TIME = els_main.StartDT;
		un.TIME_OF_REMOVAL = t_un.DTRemShd;
		un.VALUABLE = t_un.Valuables;
		return un;
	}

	public String getValuable() {
		return _data.VALUABLE;
	}

	public static T_ELS_UnattendedVehicle to_ELS_UnattendedVehicle(IR_UnattendedVehicle un, int els_id) {
		// copy data from T_ELS_UnattendedVehicle to IR_UnattendedVehicle
		T_ELS_UnattendedVehicle t_un = new T_ELS_UnattendedVehicle();
		t_un.Clearance = un.CL_BY_TP;
		t_un.DamGov = un.DAMAGE;
		t_un.DangerType = un.DANGER_TYPE;
		t_un.DangerTypeOther = un.DANGER_TYPE_OTH;
		t_un.DTRemShd = un.TIME_OF_REMOVAL;
		t_un.ELSID = els_id;
		t_un.Others = un.OTH;
		t_un.TPID = un.CL_TP_OFFICER; // traffic police officer id
		t_un.Valuables = un.VALUABLE;
		return t_un;
	}

	@Override
	public org.omg.CORBA.Any toCorbaAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_UnattendedVehicleHelper.insert(any, _data);
		return any;
	}

	@Override
	public org.omg.CORBA.Any toELSCorbaAny(int els_id) {
		T_ELS_UnattendedVehicle t_un = IR_Type_UnattendedVehicle_Item.to_ELS_UnattendedVehicle(_data, els_id);
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		T_ELS_UnattendedVehicleHelper.insert(any, t_un);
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

	public IR_Type_UnattendedVehicle_Item(IR_UnattendedVehicle data) {
		setIRType(IR_Type_Base.TYPE_UnattendedVehicle);
		_data = data;
	}

	public boolean getClearByTP() {
		return _data.CL_BY_TP == 1;
	}

	public String getClearTPOfficer() {
		return _data.CL_TP_OFFICER;
	}

	public String getDangerTypeOther() {
		return _data.DANGER_TYPE_OTH;
	}

	public IR_Tow[] getIrTow() {
		return _data.irtow;
	}
}
