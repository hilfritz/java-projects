package itransport.oim.oie.ir;

import java.sql.Connection;

import itransport.IR_RoadWork;
import itransport.IR_RoadWorkHelper;
import itransport.IR_Tow;
import itransport.T_ELS;
import itransport.T_ELS_Roadwork;
import itransport.T_ELS_RoadworkHelper;
import itransport.T_ELS_VehInfo;
import itransport.oim.oie.db.his.DB_His_IR;
import itransport.oim.oie.db.ope.DB_IR;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description:Represent an IR RoadWork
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

public class IR_Type_RoadWork_Item extends IR_Type_Base {
	private IR_RoadWork _data;

	public IR_Type_RoadWork_Item(IR_RoadWork data) {
		setIRType(IR_Type_Base.TYPE_RoadWork);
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
		DB_IR.deleteRoadwork(conn, _data.IR_ID);
	}

	@Override
	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {

		// dy: return tow
		// return new T_ELS_VehInfo[0];
		return IR_Item.to_ELS_VehInfo(_data.irtow, els_id);
		// dy

	}

	public static IR_RoadWork to_IR_Roadwork(T_ELS els_main, T_ELS_Roadwork t_rw, int ir_id) {
		// copy data from T_ELS_RoadWork to IR_RoadWork
		IR_RoadWork rw = new IR_RoadWork();
		rw.CONTRACT_COMPANY = t_rw.Contractor;
		rw.IR_ID = ir_id;
		rw.RD_WK_TYPE = (byte) t_rw.RoadworkType;
		rw.RD_WK_TYPE_DESC = t_rw.RepairComment;
		rw.SITE_SUPER_NAME = t_rw.Supervisor;
		rw.SITE_SUPER_NO = t_rw.Handphone;
		rw.START_TIME = els_main.StartDT;
		rw.WK_PERMIT_NO = t_rw.Permit;
		// dy: set tow of rw
		rw.irtow = IR_Item.to_IR_Tow(els_main.Vehicles);
		// dy
		return rw;
	}

	public String getContractor() {
		return _data.CONTRACT_COMPANY;
	}

	public byte getRoadWorkType() {
		return _data.RD_WK_TYPE;
	}

	public String getRoadWorkTypeDesc() {
		return _data.RD_WK_TYPE_DESC;
	}

	public String getSupervisorName() {
		return _data.SITE_SUPER_NAME;
	}

	public String getSupervisorNo() {
		return _data.SITE_SUPER_NO;
	}

	public long getStartTime() {
		return _data.START_TIME;
	}

	public String getPermitNo() {
		return _data.WK_PERMIT_NO;
	}

	public static T_ELS_Roadwork to_ELS_Roadwork(IR_RoadWork rw, int els_id) {
		// copy data from T_ELS_RoadWork to IR_RoadWork
		T_ELS_Roadwork t_rw = new T_ELS_Roadwork();
		t_rw.Contractor = rw.CONTRACT_COMPANY;
		t_rw.ELSID = els_id;
		t_rw.Handphone = rw.SITE_SUPER_NO;
		t_rw.MaintComment = ""; // rw.RD_WK_TYPE_DESC;
		t_rw.Permit = rw.WK_PERMIT_NO;
		t_rw.RepairComment = rw.RD_WK_TYPE_DESC;
		t_rw.RoadworkType = rw.RD_WK_TYPE;
		t_rw.Supervisor = rw.SITE_SUPER_NAME;
		t_rw.TypeOther = ""; // rw.RD_WK_TYPE_DESC;
		return t_rw;
	}

	@Override
	public org.omg.CORBA.Any toCorbaAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_RoadWorkHelper.insert(any, _data);
		return any;
	}

	@Override
	public org.omg.CORBA.Any toELSCorbaAny(int els_id) {
		T_ELS_Roadwork t_rw = IR_Type_RoadWork_Item.to_ELS_Roadwork(_data, els_id);
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		T_ELS_RoadworkHelper.insert(any, t_rw);
		return any;
	}

	@Override
	public void setIRID(int ir_id) {
		_data.IR_ID = ir_id;
		// no tow id to set
		// dy: to set ir id of each tow
		setTowID(ir_id);
		// dy
	}

	// dy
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
	public byte getTypeDetail() {
		return _data.RD_WK_TYPE;
	}

	public IR_Tow[] getIrTow() {
		return _data.irtow;
	}
}
