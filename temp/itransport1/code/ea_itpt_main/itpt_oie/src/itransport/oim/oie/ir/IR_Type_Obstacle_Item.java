package itransport.oim.oie.ir;

import java.sql.Connection;

import itransport.IR_Obstacle;
import itransport.IR_ObstacleHelper;
import itransport.IR_Tow;
import itransport.T_ELS;
import itransport.T_ELS_Obstacle;
import itransport.T_ELS_ObstacleHelper;
import itransport.T_ELS_VehInfo;
import itransport.oim.oie.db.his.DB_His_IR;
import itransport.oim.oie.db.ope.DB_IR;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description:Represent an IR Obstacle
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

public class IR_Type_Obstacle_Item extends IR_Type_Base {
	private IR_Obstacle _data;

	public IR_Type_Obstacle_Item(IR_Obstacle data) {
		setIRType(IR_Type_Base.TYPE_Obstacle);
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
		DB_IR.deleteObstacle(conn, _data.IR_ID);
	}

	@Override
	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {
		return IR_Item.to_ELS_VehInfo(_data.irtow, els_id);
	}

	public static IR_Obstacle to_IR_Obstacle(T_ELS els_main, T_ELS_Obstacle t_ob, int ir_id) {
		// copy data from T_ELS_Obstacle to IR_Obstacle
		IR_Obstacle ob = new IR_Obstacle();
		ob.IR_ID = ir_id;
		ob.irtow = IR_Item.to_IR_Tow(els_main.Vehicles);
		ob.OBSTACLE_TYPE = (short) t_ob.ObjectType;
		ob.OBSTACLE_TYPE_OTH = t_ob.Other;
		ob.START_TIME = els_main.StartDT;
		ob.TIME_OF_REMOVAL = t_ob.RemovalDT;
		return ob;
	}

	public static T_ELS_Obstacle to_ELS_Obstacle(IR_Obstacle ob, int els_id) {
		// copy data from T_ELS_Obstacle to IR_Obstacle
		T_ELS_Obstacle t_ob = new T_ELS_Obstacle();
		t_ob.ELSID = els_id;
		t_ob.ObjectType = ob.OBSTACLE_TYPE;
		t_ob.Other = ob.OBSTACLE_TYPE_OTH;
		t_ob.RemovalDT = ob.TIME_OF_REMOVAL;
		return t_ob;
	}

	@Override
	public org.omg.CORBA.Any toCorbaAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_ObstacleHelper.insert(any, _data);
		return any;
	}

	@Override
	public org.omg.CORBA.Any toELSCorbaAny(int els_id) {
		T_ELS_Obstacle t_ob = IR_Type_Obstacle_Item.to_ELS_Obstacle(_data, els_id);
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		T_ELS_ObstacleHelper.insert(any, t_ob);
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
		return (byte) _data.OBSTACLE_TYPE;
	}

//	public static void main(String[] args) {
//	}

	public short getObstacleType() {
		return _data.OBSTACLE_TYPE;
	}

	public String getObstacleTypeOther() {
		return _data.OBSTACLE_TYPE_OTH;
	}

	public IR_Tow[] getIrTow() {
		return _data.irtow;
	}

}
