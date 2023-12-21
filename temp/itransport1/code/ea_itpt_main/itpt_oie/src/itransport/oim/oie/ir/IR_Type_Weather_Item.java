package itransport.oim.oie.ir;

import java.sql.Connection;

import itransport.IR_Weather;
import itransport.IR_WeatherHelper;
import itransport.T_ELS;
import itransport.T_ELS_VehInfo;
import itransport.T_ELS_Weather;
import itransport.T_ELS_WeatherHelper;
import itransport.oim.oie.db.his.DB_His_IR;
import itransport.oim.oie.db.ope.DB_IR;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description:Represent an IR Weather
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

public class IR_Type_Weather_Item extends IR_Type_Base {
	private IR_Weather _data;

	public IR_Type_Weather_Item(IR_Weather data) {
		setIRType(IR_Type_Base.TYPE_Weather);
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
		DB_IR.deleteWeather(conn, _data.IR_ID);
	}

	@Override
	protected T_ELS_VehInfo[] getELSVehicles(int els_id) {
		return new T_ELS_VehInfo[0];
	}

	// change emas weather condition to ir weather detail
	// event: 0--rain, 1--wind, 2--forest fire, 3--bush file, 4--haze
	// condition: 0--drizzle, 1--heavy, 2--thunderstorm, 3--violent, 4--stormy,
	// 5--lateral, 6--in gust
	private static byte to_IR_WeatherDetail(int event, int condition) {
		return (byte) (condition - event * 20);
		// switch (event) {
		// case 0: //--rain, for rain, condition should be 0,1 or 2
		// if (condition >= 3) { //invalid datta
		// Exception e = new Exception("Invalid data of T_ELS_Weather, event=" +
		// event + ",condition=" + condition);
		// ErrorHandling.MiscError(e);
		// return (byte) condition;
		// }
		// case 1: //--wind, for wind, condition should be 3,4,5 or 6
		// if (condition < 0 || condition > 3) {
		// Exception e = new Exception("Invalid data of T_ELS_Weather, event=" +
		// event + ",condition=" + condition);
		// ErrorHandling.MiscError(e);
		// }
		// return (byte) condition;
		// //case 2: //--forest fire, removed
		// case 3: //--bush file, condition no use
		// case 4: //--haze, condition no use
		// return (byte) condition;
		// default:
		// Exception e = new Exception("Invalid data of T_ELS_Weather, event=" +
		// event + ",condition=" + condition);
		// ErrorHandling.MiscError(e);
		// return (byte) condition;
		// }
	}

	// change ir weather detail to emas wether condition
	// EVENT DETAIL DESC
	// 0 0 Drizzle
	// 0 1 Heavy
	// 0 2 Thunderstorm
	// 1 0 Violent
	// 1 1 Stirmy
	// 1 2 Lateral
	// 1 3 In Gusts

	private static byte to_ELS_WeatherCondition(int event, int detail) {
		return (byte) (event * 20 + detail);
		// switch (event) {
		// case 0: //wind
		// return (byte) detail;
		// case 1: //rain
		// return (byte) (detail + 3);
		// default: //others
		// return (byte) detail;
		// }

	}

	public static IR_Weather to_IR_Weather(T_ELS els_main, T_ELS_Weather t_we, int ir_id) {
		// copy data from T_ELS_Weather to IR_Weather
		IR_Weather we = new IR_Weather();
		we.IR_ID = ir_id;
		we.OPINION = (byte) t_we.Opinion;
		we.START_TIME = els_main.StartDT;
		we.VISIBILITY = (byte) t_we.Visibility;
		we.WEATHER_DETAIL = to_IR_WeatherDetail(t_we.Event, t_we.Condition);
		we.WEATHER_EVENT = (byte) t_we.Event;
		return we;
	}

	public static T_ELS_Weather to_ELS_Weather(IR_Weather we, int els_id) {
		// copy data from T_ELS_Weather to IR_Weather
		T_ELS_Weather t_we = new T_ELS_Weather();
		t_we.Condition = to_ELS_WeatherCondition(we.WEATHER_EVENT, we.WEATHER_DETAIL);
		t_we.ELSID = els_id;
		t_we.Event = we.WEATHER_EVENT;
		t_we.Opinion = we.OPINION;
		t_we.Visibility = we.VISIBILITY;
		return t_we;
	}

	@Override
	public org.omg.CORBA.Any toCorbaAny() {
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		IR_WeatherHelper.insert(any, _data);
		return any;
	}

	@Override
	public org.omg.CORBA.Any toELSCorbaAny(int els_id) {
		T_ELS_Weather t_we = IR_Type_Weather_Item.to_ELS_Weather(_data, els_id);
		org.omg.CORBA.Any any = GlobalVars.createCorbaAny();
		T_ELS_WeatherHelper.insert(any, t_we);
		return any;
	}

	@Override
	public void setIRID(int ir_id) {
		_data.IR_ID = ir_id;
		// no tow id to set
	}

	@Override
	public String toString() {
		return _data.toString();
	}

	@Override
	public byte getTypeDetail() {
		return _data.WEATHER_EVENT;
	}

	@Override
	public byte getVISIBILITY() {
		return _data.VISIBILITY;
	}

	public byte getWeatherDetail() {
		return _data.WEATHER_DETAIL;
	}

	public byte getOpinion() {
		return _data.OPINION;
	}

}
