package itransport.dissem.nea.client.xmlEntity.convertor;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import javax.xml.bind.JAXBElement;

import itransport.dissem.nea.client.dao.entity.Entity_NEA_4DAYS_OUTLOOK;
import itransport.dissem.nea.client.util.Configs;
import itransport.dissem.nea.client.util.NEAIntfConstant;
import itransport.dissem.nea.client.xmlEntity.nowcast_4days.Channel;
import itransport.dissem.nea.client.xmlEntity.nowcast_4days.Channel.Item.WeatherForecast.RelativeHumidity;
import itransport.dissem.nea.client.xmlEntity.nowcast_4days.Channel.Item.WeatherForecast.Temperature;
import itransport.dissem.nea.client.xmlEntity.nowcast_4days.Channel.Item.WeatherForecast.Wind;

public class DBEntityConverter_NEA_4DAYS_OUTLOOK
		extends
			XMLToDBEntityConverter<Entity_NEA_4DAYS_OUTLOOK, Channel> {

	private static final String CONST_ELEMENT_NAME_day = "day";
	private static final String CONST_ELEMENT_NAME_relativeHumidity = "relativeHumidity";
	private static final String CONST_ELEMENT_NAME_wind = "wind";
	private static final String CONST_ELEMENT_NAME_forecast = "forecast";
	private static final String CONST_ELEMENT_NAME_temperature = "temperature";
	private static final String CONST_ELEMENT_NAME_icon = "icon";
	

	private int count_DAY = 1;
	private int count_FORECAST_TEXT = 1;
	private int count_FORECAST = 1;
	private int count_TEMPERATURE = 1;
	private int count_RELATIVE_HUMIDITY = 1;
	private int count_WIND = 1;

	public DBEntityConverter_NEA_4DAYS_OUTLOOK() {
		super(Entity_NEA_4DAYS_OUTLOOK.class, Channel.class);
	}

	@Override
	protected String getXMLSchemaFileDirectory() {
		return Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_XML_SCHEMA_OUTLOOK_4DAYS);
	}

	@Override
	protected List<Entity_NEA_4DAYS_OUTLOOK> mapJAXBObjectToDBEntity(
			Channel object) throws Exception {
		String strForecastDateFormat = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_FORAMT_4DAYS_OUTLOOK_DATE);
		String strForecastTimeFormat = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_FORAMT_4DAYS_OUTLOOK_TIME);
		if (strForecastDateFormat == null || strForecastTimeFormat == null) {
			log.error("Forecast Date or Time value format for 2HR Now Cast is not configured.");
			throw new IllegalArgumentException(
					"Forecast Date or Time value format for 2HR Now Cast is not configured.");
		}
		Date timenow = Calendar.getInstance().getTime();
		SimpleDateFormat dateFormat = new SimpleDateFormat(
				strForecastDateFormat + " " + strForecastTimeFormat);

		String FORECAST_DATE = object.getItem().getForecastIssue().getDate();
		String FORECAST_TIME = object.getItem().getForecastIssue().getTime();
		String strFORECAST_DATETIME = FORECAST_DATE + " " + FORECAST_TIME;
		
		Date   FORECAST_DATETIME			=  dateFormat.parse(strFORECAST_DATETIME);
		String DAY1							=  null;
		String DAY1_FORECAST_TEXT			=  null;
		String DAY1_FORECAST				=  null;
		Double DAY1_TEMPERATURE_HIGH 		=  null;
		Double DAY1_TEMPERATURE_LOW	 		=  null;
		String DAY1_TEMPERATURE_UNIT 		=  null;
		Double DAY1_RELATIVE_HUMIDITY_HIGH 	=  null;
		Double DAY1_RELATIVE_HUMIDITY_LOW 	=  null;
		String DAY1_RELATIVE_HUMIDITY_UNIT 	=  null;
		String DAY1_WIND_DIRECTION			=  null;
		String DAY1_WIND_SPEED				=  null;
		String DAY2							=  null;
		String DAY2_FORECAST_TEXT			=  null;
		String DAY2_FORECAST				=  null;
		Double DAY2_TEMPERATURE_HIGH 		=  null;
		Double DAY2_TEMPERATURE_LOW	 		=  null;
		String DAY2_TEMPERATURE_UNIT 		=  null;
		Double DAY2_RELATIVE_HUMIDITY_HIGH 	=  null;
		Double DAY2_RELATIVE_HUMIDITY_LOW 	=  null;
		String DAY2_RELATIVE_HUMIDITY_UNIT 	=  null;
		String DAY2_WIND_DIRECTION			=  null;
		String DAY2_WIND_SPEED				=  null;
		String DAY3							=  null;
		String DAY3_FORECAST_TEXT			=  null;
		String DAY3_FORECAST				=  null;
		Double DAY3_TEMPERATURE_HIGH 		=  null;
		Double DAY3_TEMPERATURE_LOW	 		=  null;
		String DAY3_TEMPERATURE_UNIT 		=  null;
		Double DAY3_RELATIVE_HUMIDITY_HIGH 	=  null;
		Double DAY3_RELATIVE_HUMIDITY_LOW 	=  null;
		String DAY3_RELATIVE_HUMIDITY_UNIT 	=  null;
		String DAY3_WIND_DIRECTION			=  null;
		String DAY3_WIND_SPEED				=  null;
		String DAY4							=  null;
		String DAY4_FORECAST_TEXT			=  null;
		String DAY4_FORECAST				=  null;
		Double DAY4_TEMPERATURE_HIGH 		=  null;
		Double DAY4_TEMPERATURE_LOW	 		=  null;
		String DAY4_TEMPERATURE_UNIT 		=  null;
		Double DAY4_RELATIVE_HUMIDITY_HIGH 	=  null;
		Double DAY4_RELATIVE_HUMIDITY_LOW 	=  null;
		String DAY4_RELATIVE_HUMIDITY_UNIT 	=  null;
		String DAY4_WIND_DIRECTION			=  null;
		String DAY4_WIND_SPEED				=  null;
		Date RETRIEVAL_DATE					=  timenow;
		Boolean TRANSFERED					=  false;

		count_DAY = 1;
		count_FORECAST_TEXT = 1;
		count_FORECAST = 1;
		count_TEMPERATURE = 1;
		count_RELATIVE_HUMIDITY = 1;
		count_WIND = 1;

		for (JAXBElement<?> element : object.getItem().getWeatherForecast()
				.getDayOrForecastOrIcon()) {
			String elementName = element.getName().toString();
			if (elementName.equalsIgnoreCase(CONST_ELEMENT_NAME_day)) {
				String elementValue = (String) element.getValue();
				switch(count_DAY){
					case 1:
						DAY1 = elementValue;
						break;
					case 2:
						DAY2 = elementValue;
						break;
					case 3:
						DAY3 = elementValue;
						break;
					case 4:
						DAY4 = elementValue;
						break;
					default:
						log.warn("Exceeded Number of ["+CONST_ELEMENT_NAME_day+"]");
				}
				count_DAY++;
			} else if (elementName
					.equalsIgnoreCase(CONST_ELEMENT_NAME_forecast)) {
				String elementValue = (String) element.getValue();
				switch(count_FORECAST_TEXT){
					case 1:
						DAY1_FORECAST_TEXT = elementValue;
						break;
					case 2:
						DAY2_FORECAST_TEXT = elementValue;
						break;
					case 3:
						DAY3_FORECAST_TEXT = elementValue;
						break;
					case 4:
						DAY4_FORECAST_TEXT = elementValue;
						break;
					default:
						log.warn("Exceeded Number of ["+CONST_ELEMENT_NAME_forecast+"]");
				}
				count_FORECAST_TEXT++;
			} else if (elementName.equalsIgnoreCase(CONST_ELEMENT_NAME_icon)) {
				String elementValue = (String) element.getValue();
				switch(count_FORECAST){
					case 1:
						DAY1_FORECAST = elementValue;
						break;
					case 2:
						DAY2_FORECAST = elementValue;
						break;
					case 3:
						DAY3_FORECAST = elementValue;
						break;
					case 4:
						DAY4_FORECAST = elementValue;
						break;
					default:
						log.warn("Exceeded Number of ["+CONST_ELEMENT_NAME_icon+"]");
				}
				count_FORECAST++;
			} else if (elementName
					.equalsIgnoreCase(CONST_ELEMENT_NAME_temperature)) {
				Temperature elementValue = (Temperature) element.getValue();
				switch(count_TEMPERATURE){
					case 1:
						DAY1_TEMPERATURE_HIGH 		=  Double.valueOf(elementValue.getHigh());
						DAY1_TEMPERATURE_LOW	 	=  Double.valueOf(elementValue.getLow());
						DAY1_TEMPERATURE_UNIT 		=  elementValue.getUnit();
						break;
					case 2:
						DAY2_TEMPERATURE_HIGH 		=  Double.valueOf(elementValue.getHigh());
						DAY2_TEMPERATURE_LOW	 	=  Double.valueOf(elementValue.getLow());
						DAY2_TEMPERATURE_UNIT 		=  elementValue.getUnit();
						break;
					case 3:
						DAY3_TEMPERATURE_HIGH 		=  Double.valueOf(elementValue.getHigh());
						DAY3_TEMPERATURE_LOW	 	=  Double.valueOf(elementValue.getLow());
						DAY3_TEMPERATURE_UNIT 		=  elementValue.getUnit();
						break;
					case 4:
						DAY4_TEMPERATURE_HIGH 		=  Double.valueOf(elementValue.getHigh());
						DAY4_TEMPERATURE_LOW	 	=  Double.valueOf(elementValue.getLow());
						DAY4_TEMPERATURE_UNIT 		=  elementValue.getUnit();
						break;
					default:
						log.warn("Exceeded Number of ["+CONST_ELEMENT_NAME_temperature+"]");
				}
				count_TEMPERATURE++;
			} else if (elementName.equalsIgnoreCase(CONST_ELEMENT_NAME_wind)) {
				Wind elementValue = (Wind) element.getValue();
				switch(count_WIND){
					case 1:
						DAY1_WIND_DIRECTION			=  elementValue.getDirection();
						DAY1_WIND_SPEED				=  elementValue.getSpeed();
						break;
					case 2:
						DAY2_WIND_DIRECTION			=  elementValue.getDirection();
						DAY2_WIND_SPEED				=  elementValue.getSpeed();
						break;
					case 3:
						DAY3_WIND_DIRECTION			=  elementValue.getDirection();
						DAY3_WIND_SPEED				=  elementValue.getSpeed();
						break;
					case 4:
						DAY4_WIND_DIRECTION			=  elementValue.getDirection();
						DAY4_WIND_SPEED				=  elementValue.getSpeed();
						break;
					default:
						log.warn("Exceeded Number of ["+CONST_ELEMENT_NAME_wind+"]");
				}
				count_WIND++;
			} else if (elementName
					.equalsIgnoreCase(CONST_ELEMENT_NAME_relativeHumidity)) {
				RelativeHumidity elementValue = (RelativeHumidity) element.getValue();
				switch(count_RELATIVE_HUMIDITY){
					case 1:
						DAY1_RELATIVE_HUMIDITY_HIGH 	=  Double.valueOf(elementValue.getHigh());
						DAY1_RELATIVE_HUMIDITY_LOW 		=  Double.valueOf(elementValue.getLow());
						DAY1_RELATIVE_HUMIDITY_UNIT 	=  elementValue.getUnit();
						break;
					case 2:
						DAY2_RELATIVE_HUMIDITY_HIGH 	=  Double.valueOf(elementValue.getHigh());
						DAY2_RELATIVE_HUMIDITY_LOW 		=  Double.valueOf(elementValue.getLow());
						DAY2_RELATIVE_HUMIDITY_UNIT 	=  elementValue.getUnit();
						break;
					case 3:
						DAY3_RELATIVE_HUMIDITY_HIGH 	=  Double.valueOf(elementValue.getHigh());
						DAY3_RELATIVE_HUMIDITY_LOW 		=  Double.valueOf(elementValue.getLow());
						DAY3_RELATIVE_HUMIDITY_UNIT 	=  elementValue.getUnit();
						break;
					case 4:
						DAY4_RELATIVE_HUMIDITY_HIGH 	=  Double.valueOf(elementValue.getHigh());
						DAY4_RELATIVE_HUMIDITY_LOW 		=  Double.valueOf(elementValue.getLow());
						DAY4_RELATIVE_HUMIDITY_UNIT 	=  elementValue.getUnit();
						break;
					default:
						log.warn("Exceeded Number of ["+CONST_ELEMENT_NAME_relativeHumidity+"]");
				}
				count_RELATIVE_HUMIDITY++;
			} else {
				log.warn("Unrecognized Element Name of [" + elementName + "]");
			}
		}

		Entity_NEA_4DAYS_OUTLOOK entity = new Entity_NEA_4DAYS_OUTLOOK();
		entity.setFORECAST_DATETIME(FORECAST_DATETIME);
		entity.setDAY1(DAY1);
		entity.setDAY1_FORECAST_TEXT(DAY1_FORECAST_TEXT);
		entity.setDAY1_FORECAST(DAY1_FORECAST);
		entity.setDAY1_TEMPERATURE_HIGH(DAY1_TEMPERATURE_HIGH);
		entity.setDAY1_TEMPERATURE_LOW(DAY1_TEMPERATURE_LOW);
		entity.setDAY1_TEMPERATURE_UNIT(DAY1_TEMPERATURE_UNIT);
		entity.setDAY1_RELATIVE_HUMIDITY_HIGH(DAY1_RELATIVE_HUMIDITY_HIGH);
		entity.setDAY1_RELATIVE_HUMIDITY_LOW(DAY1_RELATIVE_HUMIDITY_LOW);
		entity.setDAY1_RELATIVE_HUMIDITY_UNIT(DAY1_RELATIVE_HUMIDITY_UNIT);
		entity.setDAY1_WIND_DIRECTION(DAY1_WIND_DIRECTION);
		entity.setDAY1_WIND_SPEED(DAY1_WIND_SPEED);
		entity.setDAY2(DAY2);
		entity.setDAY2_FORECAST_TEXT(DAY2_FORECAST_TEXT);
		entity.setDAY2_FORECAST(DAY2_FORECAST);
		entity.setDAY2_TEMPERATURE_HIGH(DAY2_TEMPERATURE_HIGH);
		entity.setDAY2_TEMPERATURE_LOW(DAY2_TEMPERATURE_LOW);
		entity.setDAY2_TEMPERATURE_UNIT(DAY2_TEMPERATURE_UNIT);
		entity.setDAY2_RELATIVE_HUMIDITY_HIGH(DAY2_RELATIVE_HUMIDITY_HIGH);
		entity.setDAY2_RELATIVE_HUMIDITY_LOW(DAY2_RELATIVE_HUMIDITY_LOW);
		entity.setDAY2_RELATIVE_HUMIDITY_UNIT(DAY2_RELATIVE_HUMIDITY_UNIT);
		entity.setDAY2_WIND_DIRECTION(DAY2_WIND_DIRECTION);
		entity.setDAY2_WIND_SPEED(DAY2_WIND_SPEED);
		entity.setDAY3(DAY3);
		entity.setDAY3_FORECAST_TEXT(DAY3_FORECAST_TEXT);
		entity.setDAY3_FORECAST(DAY3_FORECAST);
		entity.setDAY3_TEMPERATURE_HIGH(DAY3_TEMPERATURE_HIGH);
		entity.setDAY3_TEMPERATURE_LOW(DAY3_TEMPERATURE_LOW);
		entity.setDAY3_TEMPERATURE_UNIT(DAY3_TEMPERATURE_UNIT);
		entity.setDAY3_RELATIVE_HUMIDITY_HIGH(DAY3_RELATIVE_HUMIDITY_HIGH);
		entity.setDAY3_RELATIVE_HUMIDITY_LOW(DAY3_RELATIVE_HUMIDITY_LOW);
		entity.setDAY3_RELATIVE_HUMIDITY_UNIT(DAY3_RELATIVE_HUMIDITY_UNIT);
		entity.setDAY3_WIND_DIRECTION(DAY3_WIND_DIRECTION);
		entity.setDAY3_WIND_SPEED(DAY3_WIND_SPEED);
		entity.setDAY4(DAY4);
		entity.setDAY4_FORECAST_TEXT(DAY4_FORECAST_TEXT);
		entity.setDAY4_FORECAST(DAY4_FORECAST);
		entity.setDAY4_TEMPERATURE_HIGH(DAY4_TEMPERATURE_HIGH);
		entity.setDAY4_TEMPERATURE_LOW(DAY4_TEMPERATURE_LOW);
		entity.setDAY4_TEMPERATURE_UNIT(DAY4_TEMPERATURE_UNIT);
		entity.setDAY4_RELATIVE_HUMIDITY_HIGH(DAY4_RELATIVE_HUMIDITY_HIGH);
		entity.setDAY4_RELATIVE_HUMIDITY_LOW(DAY4_RELATIVE_HUMIDITY_LOW);
		entity.setDAY4_RELATIVE_HUMIDITY_UNIT(DAY4_RELATIVE_HUMIDITY_UNIT);
		entity.setDAY4_WIND_DIRECTION(DAY4_WIND_DIRECTION);
		entity.setDAY4_WIND_SPEED(DAY4_WIND_SPEED);
		entity.setRETRIEVAL_DATE(RETRIEVAL_DATE);
		entity.setTRANSFERED(TRANSFERED);
		
		List<Entity_NEA_4DAYS_OUTLOOK> result = new LinkedList<Entity_NEA_4DAYS_OUTLOOK>();
		result.add(entity);
		return result;
	}
}
