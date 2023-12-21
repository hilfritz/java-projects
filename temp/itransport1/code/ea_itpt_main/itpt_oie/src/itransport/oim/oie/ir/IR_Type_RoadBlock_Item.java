package itransport.oim.oie.ir;

import java.sql.Connection;

import itransport.IR_RoadBlock;
import itransport.IR_RoadBlockHelper;
import itransport.T_ELS;
import itransport.T_ELS_Roadblock;
import itransport.T_ELS_RoadblockHelper;
import itransport.T_ELS_VehInfo;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description:Represent an IR RoadBlock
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

public class IR_Type_RoadBlock_Item extends IR_Type_Base {
	private IR_RoadBlock _data;

	public IR_Type_RoadBlock_Item(IR_RoadBlock data) {
		setIRType(IR_Type_Base.TYPE_RoadBlock);
		_data = data;
	}

	@Override
	public void saveToHisDB(Connection conn) throws Exception {
		// no special data
	}

	@Override
	public void saveToDB(Connection conn) throws Exception {
		// no special data
	}

	@Override
	public void deleteFromDB(Connection conn) throws Exception {
		// no special action
	}

	@Override
	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {
		return new T_ELS_VehInfo[0];
	}

	public static IR_RoadBlock to_IR_Roadblock(T_ELS els_main, T_ELS_Roadblock t_rb, int ir_id) {
		// copy data from T_ELS_RoadBlock to IR_RoadBlock
		// no special data for it
		return new IR_RoadBlock();
	}

	public static T_ELS_Roadblock to_ELS_Roadblock(IR_RoadBlock rb, int els_id) {
		// copy data from T_ELS_RoadBlock to IR_RoadBlock
		// no special data for it
		return new T_ELS_Roadblock(els_id);
	}

	@Override
	public org.omg.CORBA.Any toCorbaAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_RoadBlockHelper.insert(any, _data);
		return any;
	}

	@Override
	public org.omg.CORBA.Any toELSCorbaAny(int els_id) {
		T_ELS_Roadblock t_rb = IR_Type_RoadBlock_Item.to_ELS_Roadblock(_data, els_id);
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		T_ELS_RoadblockHelper.insert(any, t_rb);
		return any;
	}

	@Override
	public void setIRID(int ir_id) {
		// tothing to do
	}

	@Override
	public String toString() {
		return _data.toString();
	}
}
