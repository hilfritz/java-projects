package itransport.dissem.nea.client.xmlEntity.convertor;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import itransport.dissem.nea.client.dao.entity.Entity_NEA_24HR_FORECAST;
import itransport.dissem.nea.client.util.Configs;
import itransport.dissem.nea.client.util.NEAIntfConstant;
import itransport.dissem.nea.client.xmlEntity.nowcast_24hr.Channel;

public class DBEntityConverter_NEA_24HR_FORECAST
		extends
			XMLToDBEntityConverter<Entity_NEA_24HR_FORECAST, Channel> {

	public DBEntityConverter_NEA_24HR_FORECAST() {
		super(Entity_NEA_24HR_FORECAST.class, Channel.class);
	}

	@Override
	protected String getXMLSchemaFileDirectory() {
		return Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_XML_SCHEMA_FORECAST_24HR);
	}

	@Override
	protected List<Entity_NEA_24HR_FORECAST> mapJAXBObjectToDBEntity(
			Channel object) throws Exception {
		String strForecastDateFormat = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_FORAMT_24HR_FORECAST_DATE);
		String strForecastTimeFormat = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_FORAMT_24HR_FORECAST_TIME);
		if (strForecastDateFormat == null || strForecastTimeFormat == null) {
			log.error("Forecast Date or Time value format for 2HR Now Cast is not configured.");
			throw new IllegalArgumentException(
					"Forecast Date or Time value format for 2HR Now Cast is not configured.");
		}
		Date timenow = Calendar.getInstance().getTime();
		SimpleDateFormat dateFormat = new SimpleDateFormat(
				strForecastDateFormat + " " + strForecastTimeFormat);
		
		boolean noNightInfo = object.getNight()==null;
		boolean noMornInfo = object.getMorn()==null;
		boolean noAfternoonInfo = object.getAfternoon()==null;
		boolean noNextnightInfo = object.getNextnight()==null;

		String FORECAST_DATE = object.getMain().getForecastIssue().getDate();
		String FORECAST_TIME = object.getMain().getForecastIssue().getTime();
		String strFORECAST_DATETIME = FORECAST_DATE + " " + FORECAST_TIME;
		
		Date FORECAST_DATETIME = dateFormat.parse(strFORECAST_DATETIME);
		Double TEMPERATURE_HIGH = object.getMain().getTemperature().getHigh()
				.doubleValue();
		Double TEMPERATURE_LOW = object.getMain().getTemperature().getLow()
				.doubleValue();
		String TEMPERATURE_UNIT = object.getMain().getTemperature().getUnit();
		Double RELATIVE_HUMIDITY_HIGH = object.getMain().getRelativeHumidity()
				.getHigh().doubleValue();
		Double RELATIVE_HUMIDITY_LOW = object.getMain().getRelativeHumidity()
				.getLow().doubleValue();
		String RELATIVE_HUMIDITY_UNIT = object.getMain().getRelativeHumidity()
				.getUnit();
		String WIND_DIRECTION = object.getMain().getWind().getDirection();
		String WIND_SPEED = object.getMain().getWind().getSpeed();
		String FORECAST_WHOLE_SINGPAORE = object.getMain().getWxmain();
		String FORECAST_TEXT = object.getMain().getForecast();
		String FORECAST_PAST = object.getMain().getPastweather();
		String		NIGHT_PERIOD			=		noNightInfo ?		null:	object.getNight().getTimePeriod();
		String		NIGHT_WF_EAST			=		noNightInfo ?		null:	object.getNight().getWxeast();
		String		NIGHT_WF_WEST			=		noNightInfo ?		null:	object.getNight().getWxwest();
		String		NIGHT_WF_NORTH			=		noNightInfo ?		null:	object.getNight().getWxnorth();
		String		NIGHT_WF_SOUTH			=		noNightInfo ?		null:	object.getNight().getWxsouth();
		String		NIGHT_WF_CENTRAL		=		noNightInfo ?		null:	object.getNight().getWxcentral();
		String		MORNING_PERIOD			=		noMornInfo?		null: object.getMorn().getTimePeriod();
		String		MORNING_WF_EAST			=		noMornInfo?		null: object.getMorn().getWxeast();
		String		MORNING_WF_WEST			=		noMornInfo?		null: object.getMorn().getWxwest();
		String		MORNING_WF_NORTH		=		noMornInfo?		null: object.getMorn().getWxnorth();
		String		MORNING_WF_SOUTH		=		noMornInfo?		null: object.getMorn().getWxsouth();
		String		MORNING_WF_CENTRAL		=		noMornInfo?		null: object.getMorn().getWxcentral();
		String		AFTERNOON_WF_PERIOD		=		noAfternoonInfo?	null:	object.getAfternoon().getTimePeriod();
		String		AFTERNOON_WF_EAST		=		noAfternoonInfo?	null:	object.getAfternoon().getWxeast();
		String		AFTERNOON_WF_WEST		=		noAfternoonInfo?	null:	object.getAfternoon().getWxwest();
		String		AFTERNOON_WF_NORTH		=		noAfternoonInfo?	null:	object.getAfternoon().getWxnorth();
		String		AFTERNOON_WF_SOUTH		=		noAfternoonInfo?	null:	object.getAfternoon().getWxsouth();
		String		AFTERNOON_WF_CENTRAL	=		noAfternoonInfo?	null:	object.getAfternoon().getWxcentral();
		String		NEXT_NIGHT_WF_PERIOD	=		noNextnightInfo?	null:	object.getNextnight().getTimePeriod();
		String		NEXT_NIGHT_WF_EAST		=		noNextnightInfo?	null:	object.getNextnight().getWxeast();
		String		NEXT_NIGHT_WF_WEST		=		noNextnightInfo?	null:	object.getNextnight().getWxwest();
		String		NEXT_NIGHT_WF_NORTH		=		noNextnightInfo?	null:	object.getNextnight().getWxnorth();
		String		NEXT_NIGHT_WF_SOUTH		=		noNextnightInfo?	null:	object.getNextnight().getWxsouth();
		String		NEXT_NIGHT_WF_CENTRAL 	= 		noNextnightInfo?	null:	object.getNextnight().getWxcentral();
		Date RETRIEVAL_DATE = timenow;
		Boolean TRANSFERED = false;

		Entity_NEA_24HR_FORECAST entity = new Entity_NEA_24HR_FORECAST();
		entity.setFORECAST_DATETIME(FORECAST_DATETIME);
		entity.setTEMPERATURE_HIGH(TEMPERATURE_HIGH);
		entity.setTEMPERATURE_LOW(TEMPERATURE_LOW);
		entity.setTEMPERATURE_UNIT(TEMPERATURE_UNIT);
		entity.setRELATIVE_HUMIDITY_HIGH(RELATIVE_HUMIDITY_HIGH);
		entity.setRELATIVE_HUMIDITY_LOW(RELATIVE_HUMIDITY_LOW);
		entity.setRELATIVE_HUMIDITY_UNIT(RELATIVE_HUMIDITY_UNIT);
		entity.setWIND_DIRECTION(WIND_DIRECTION);
		entity.setWIND_SPEED(WIND_SPEED);
		entity.setFORECAST_WHOLE_SINGPAORE(FORECAST_WHOLE_SINGPAORE);
		entity.setFORECAST_TEXT(FORECAST_TEXT);
		entity.setFORECAST_PAST(FORECAST_PAST);
		entity.setNIGHT_PERIOD(NIGHT_PERIOD);
		entity.setNIGHT_WF_EAST(NIGHT_WF_EAST);
		entity.setNIGHT_WF_WEST(NIGHT_WF_WEST);
		entity.setNIGHT_WF_NORTH(NIGHT_WF_NORTH);
		entity.setNIGHT_WF_SOUTH(NIGHT_WF_SOUTH);
		entity.setNIGHT_WF_CENTRAL(NIGHT_WF_CENTRAL);
		entity.setMORNING_PERIOD(MORNING_PERIOD);
		entity.setMORNING_WF_EAST(MORNING_WF_EAST);
		entity.setMORNING_WF_WEST(MORNING_WF_WEST);
		entity.setMORNING_WF_NORTH(MORNING_WF_NORTH);
		entity.setMORNING_WF_SOUTH(MORNING_WF_SOUTH);
		entity.setMORNING_WF_CENTRAL(MORNING_WF_CENTRAL);
		entity.setAFTERNOON_WF_PERIOD(AFTERNOON_WF_PERIOD);
		entity.setAFTERNOON_WF_EAST(AFTERNOON_WF_EAST);
		entity.setAFTERNOON_WF_WEST(AFTERNOON_WF_WEST);
		entity.setAFTERNOON_WF_NORTH(AFTERNOON_WF_NORTH);
		entity.setAFTERNOON_WF_SOUTH(AFTERNOON_WF_SOUTH);
		entity.setAFTERNOON_WF_CENTRAL(AFTERNOON_WF_CENTRAL);
		entity.setNEXT_NIGHT_WF_PERIOD(NEXT_NIGHT_WF_PERIOD);
		entity.setNEXT_NIGHT_WF_EAST(NEXT_NIGHT_WF_EAST);
		entity.setNEXT_NIGHT_WF_WEST(NEXT_NIGHT_WF_WEST);
		entity.setNEXT_NIGHT_WF_NORTH(NEXT_NIGHT_WF_NORTH);
		entity.setNEXT_NIGHT_WF_SOUTH(NEXT_NIGHT_WF_SOUTH);
		entity.setNEXT_NIGHT_WF_CENTRAL(NEXT_NIGHT_WF_CENTRAL);
		entity.setRETRIEVAL_DATE(RETRIEVAL_DATE);
		entity.setTRANSFERED(TRANSFERED);
		
		List<Entity_NEA_24HR_FORECAST> result = new LinkedList<Entity_NEA_24HR_FORECAST>();
		result.add(entity);
		return result;
	}
}
