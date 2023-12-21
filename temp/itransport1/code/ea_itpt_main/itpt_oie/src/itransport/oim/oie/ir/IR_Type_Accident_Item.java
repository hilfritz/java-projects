package itransport.oim.oie.ir;

import java.sql.Connection;

import itransport.IR_Accident;
import itransport.IR_AccidentHelper;
import itransport.IR_Tow;
import itransport.T_ELS;
import itransport.T_ELS_Accident;
import itransport.T_ELS_AccidentHelper;
import itransport.T_ELS_VehInfo;
import itransport.oim.oie.db.his.DB_His_IR;
import itransport.oim.oie.db.ope.DB_IR;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Represent an IR accident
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

public class IR_Type_Accident_Item extends IR_Type_Base {
	private IR_Accident _data;
	private short nbOfVeh;

	public IR_Type_Accident_Item(IR_Accident data) {
		setIRType(IR_Type_Base.TYPE_Accident);
		_data = data;
	}

	@Override
	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {
		return IR_Item.to_ELS_VehInfo(_data.irtow, els_id);
	}

	public static IR_Accident to_IR_Accident(T_ELS els_main, T_ELS_Accident t_ac, int ir_id) {
		// copy data from T_ELS_Accident to IR_Accident
		IR_Accident ac = new IR_Accident();
		ac.IR_ID = ir_id;
		ac.ACC_TYPE = (byte) t_ac.AccType;
		ac.ACC_TYPE_OTH = t_ac.AccTypeOther;
		ac.DAMAGE = t_ac.DamageGov;
		ac.DANGER_TYPE = (byte) t_ac.AccDangerType;
		ac.DANGER_TYPE_OTH = t_ac.AccDangerOTher;

		ac.FATAL_NO = (short) t_ac.NumKilled;
		ac.IR_ID = t_ac.ELSID;
		ac.ROAD_STATE = (byte) t_ac.RoadState;
		ac.SERIOUS_NO = (short) t_ac.NumSeriousInjury;
		ac.SLIGHT_NO = (short) t_ac.NumSlightInjury;
		ac.START_TIME = els_main.StartDT;
		ac.TIME_OF_REMOVAL = t_ac.DTRemShd;

		ac.irtow = IR_Item.to_IR_Tow(els_main.Vehicles);
		return ac;
	}

	public byte getACC_TYPE() {
		return _data.ACC_TYPE;
	}

	public String getACC_TYPE_OTHER() {
		return _data.ACC_TYPE_OTH;
	}

	public String getDAMAGE() {
		return _data.DAMAGE;
	}

	public byte getDANGER_TYPE() {
		return _data.DANGER_TYPE;
	}

	public String getDANGER_TYPE_OTH() {
		return _data.DANGER_TYPE_OTH;
	}

	public byte getROAD_STATE() {
		return _data.ROAD_STATE;
	}

	public static T_ELS_Accident to_ELS_Accident(IR_Accident ac, int els_id) {
		// copy data from T_ELS_Accident to IR_Accident
		T_ELS_Accident t_ac = new T_ELS_Accident();
		t_ac.AccDangerOTher = ac.DANGER_TYPE_OTH;
		t_ac.AccType = ac.ACC_TYPE;
		t_ac.AccDangerType = ac.DANGER_TYPE;
		t_ac.AccTypeOther = ac.ACC_TYPE_OTH;
		t_ac.DamageGov = ac.DAMAGE;
		t_ac.DTRemShd = ac.TIME_OF_REMOVAL;
		t_ac.ELSID = els_id;

		t_ac.NumKilled = ac.FATAL_NO;
		t_ac.NumSeriousInjury = ac.SERIOUS_NO;
		t_ac.NumSlightInjury = ac.SLIGHT_NO;

		t_ac.RoadState = ac.ROAD_STATE;
		return t_ac;
	}

	@Override
	public org.omg.CORBA.Any toCorbaAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_AccidentHelper.insert(any, _data);
		return any;
	}

	@Override
	public org.omg.CORBA.Any toELSCorbaAny(int els_id) {
		T_ELS_Accident t_ac = IR_Type_Accident_Item.to_ELS_Accident(_data, els_id);
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		T_ELS_AccidentHelper.insert(any, t_ac);
		return any;
	}

	@Override
	public void saveToHisDB(Connection conn) throws Exception {
		DB_His_IR.save(conn, _data);
	}

	@Override
	public void saveToDB(Connection conn) throws Exception {
		DB_IR.save(conn, _data, nbOfVeh);
	}

	@Override
	public void deleteFromDB(Connection conn) throws Exception {
		DB_IR.deleteAcc(conn, _data.IR_ID);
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
		return _data.ACC_TYPE;
	}

	@Override
	public int getFATAL_NO() {
		return _data.FATAL_NO;

	}

	@Override
	public int getSERIOUS_NO() {
		return _data.SERIOUS_NO;
	}

	@Override
	public int getSLIGHT_NO() {
		return _data.SLIGHT_NO;
	}

	public void setNbOfVeh(short nbOfVeh) {
		this.nbOfVeh = nbOfVeh;
	}

	public short getNbOfVeh() {
		return nbOfVeh;
	}

	public IR_Tow[] getIrTow() {
		return _data.irtow;
	}

}
