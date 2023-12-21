package itransport.oim.oie.ir;

import java.sql.Connection;

import itransport.IR_SlowTraffic;
import itransport.IR_SlowTrafficHelper;
import itransport.T_ELS;
import itransport.T_ELS_SlowTraffic;
import itransport.T_ELS_SlowTrafficHelper;
import itransport.T_ELS_VehInfo;
import itransport.oim.oie.db.his.DB_His_IR;
import itransport.oim.oie.db.ope.DB_IR;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description:Represent an IR SlowTraffic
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

public class IR_Type_SlowTraffic_Item extends IR_Type_Base {
	private IR_SlowTraffic _data;

	public IR_Type_SlowTraffic_Item(IR_SlowTraffic data) {
		setIRType(IR_Type_Base.TYPE_SlowTraffic);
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
		DB_IR.deleteSlowTraffic(conn, _data.IR_ID);
	}

	@Override
	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {
		return new T_ELS_VehInfo[0];
	}

	public static IR_SlowTraffic to_IR_SlowTraffic(T_ELS els_main, T_ELS_SlowTraffic t_sl, int ir_id) {
		// copy data from T_ELS_SlowTraffic to IR_SlowTraffic
		IR_SlowTraffic st = new IR_SlowTraffic();
		st.CUMU_CONGT = t_sl.CongestionLength;
		st.IR_ID = ir_id;
		st.START_TIME = els_main.StartDT;
		st.TRAFFIC_STATE = (byte) t_sl.TrafficState;
		return st;
	}

	public static T_ELS_SlowTraffic to_ELS_SlowTraffic(IR_SlowTraffic st, int els_id) {
		// copy data from T_ELS_SlowTraffic to IR_SlowTraffic
		T_ELS_SlowTraffic t_st = new T_ELS_SlowTraffic();
		t_st.CongestionLength = st.CUMU_CONGT;
		t_st.ELSID = els_id;
		t_st.TrafficState = st.TRAFFIC_STATE;
		return t_st;
	}

	@Override
	public org.omg.CORBA.Any toCorbaAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_SlowTrafficHelper.insert(any, _data);
		return any;
	}

	@Override
	public org.omg.CORBA.Any toELSCorbaAny(int els_id) {
		T_ELS_SlowTraffic t_rw = IR_Type_SlowTraffic_Item.to_ELS_SlowTraffic(_data, els_id);
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		T_ELS_SlowTrafficHelper.insert(any, t_rw);
		return any;
	}

	@Override
	public void setIRID(int ir_id) {
		_data.IR_ID = ir_id;
		// no tow id
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	public byte getTrafficState() {
		return _data.TRAFFIC_STATE;
	}

	@Override
	public byte getTypeDetail() {

		return _data.TRAFFIC_STATE;

	}

}
