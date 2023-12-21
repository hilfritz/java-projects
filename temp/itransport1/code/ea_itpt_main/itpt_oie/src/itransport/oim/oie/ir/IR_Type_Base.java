package itransport.oim.oie.ir;

import java.sql.Connection;

import itransport.T_ELS_VehInfo;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: IR_Base is the base class of all IR_<type>, it defines the
 * common features of all IR_<type>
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

public abstract class IR_Type_Base {
	public static final int TYPE_Accident = 0;
	public static final int TYPE_RoadWork = 1;

	// public static final int TYPE_Demonstration = 2; //removed
	public static final int TYPE_VehicleBreakdown = 3;
	public static final int TYPE_Weather = 4;
	public static final int TYPE_Obstacle = 5;

	// public static final int TYPE_StrayAnimal = 6; //removed
	public static final int TYPE_RoadBlock = 7;
	public static final int TYPE_SlowTraffic = 8;
	public static final int TYPE_Miscellaneous = 9;

	// public static final int TYPE_Undefined = 10; //removed
	public static final int TYPE_Diversion = 11;

	// public static final int TYPE_Deviation = 12; //removed
	// public static final int TYPE_Convoy = 13; //removed

	public static final int TYPE_UnattendedVehicle = 14;

	public static final int TYPE_Fire = 15;
	public static final int TYPE_PlantFailure = 16;
	public static final int TYPE_ReverseFlow = 17;

	private int _type;

	public int getIRType() {
		return _type;
	}

	public void setIRType(int irtype) {
		_type = irtype;
	}

	public abstract void saveToDB(Connection conn) throws Exception;

	public abstract void deleteFromDB(Connection conn) throws Exception;

	public abstract void saveToHisDB(Connection conn) throws Exception;

	public abstract void setIRID(int ir_id);

	protected abstract T_ELS_VehInfo[] getELSVehicles(int els_id);

	public abstract org.omg.CORBA.Any toCorbaAny();

	public abstract org.omg.CORBA.Any toELSCorbaAny(int els_id);

	@Override
	public abstract String toString();

	public long getTIME_OF_REMOVAL() {
		return 0;
	}

	public byte getTypeDetail() {
		return 0;
	}

	public int getFATAL_NO() {
		return 0;
	}

	public int getSERIOUS_NO() {
		return 0;
	}

	public int getSLIGHT_NO() {
		return 0;
	}

	public byte getVISIBILITY() {
		return 0;
	}
}
