package itransport.dissem.nea.client.xmlEntity.convertor;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import itransport.dissem.nea.client.dao.entity.Entity_NEA_2HR_NOW_CAST;
import itransport.dissem.nea.client.util.Configs;
import itransport.dissem.nea.client.util.NEAIntfConstant;
import itransport.dissem.nea.client.xmlEntity.nowcast_2hr.Channel;
import itransport.dissem.nea.client.xmlEntity.nowcast_2hr.Channel.Item.WeatherForecast.Area;

public class DBEntityConverter_NEA_2HR_NOW_CAST
		extends
			XMLToDBEntityConverter<Entity_NEA_2HR_NOW_CAST, Channel> {

	public DBEntityConverter_NEA_2HR_NOW_CAST() {
		super(Entity_NEA_2HR_NOW_CAST.class, Channel.class);
	}

	@Override
	protected String getXMLSchemaFileDirectory() {
		return Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_XML_SCHEMA_NOWCAST_2HR);
	}

	@Override
	protected List<Entity_NEA_2HR_NOW_CAST> mapJAXBObjectToDBEntity(
			Channel object) throws Exception {
		String strForecastDateFormat = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_FORAMT_2HR_NOWCAST_DATE);
		String strForecastTimeFormat = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_FORAMT_2HR_NOWCAST_TIME);
		if (strForecastDateFormat == null || strForecastTimeFormat == null) {
			log.error("Forecast Date or Time value format for 2HR Now Cast is not configured.");
			throw new IllegalArgumentException(
					"Forecast Date or Time value format for 2HR Now Cast is not configured.");
		}
		SimpleDateFormat dateFormat = new SimpleDateFormat(
				strForecastDateFormat + " " + strForecastTimeFormat);

		List<Entity_NEA_2HR_NOW_CAST> resultList = new LinkedList<Entity_NEA_2HR_NOW_CAST>();

		String strForecastIssueDateTime = object.getItem().getForecastIssue()
				.getDate()
				+ " " + object.getItem().getForecastIssue().getTime();

		Date forcastIssueDateTime = dateFormat.parse(strForecastIssueDateTime);
		String validTime = object.getItem().getValidTime();
		Date retrievalTime = Calendar.getInstance().getTime();
		Boolean transfered = false;
		for (Area area : object.getItem().getWeatherForecast().getArea()) {
			String forecast = area.getForecast();
			double lat = Double.parseDouble(area.getLat());
			double lon = Double.parseDouble(area.getLon());
			String name = area.getName();

			Entity_NEA_2HR_NOW_CAST newValue = new Entity_NEA_2HR_NOW_CAST();
			newValue.setFORECAST_DATETIME(forcastIssueDateTime);
			newValue.setVALID_TIME(validTime);
			newValue.setFORECAST(forecast);
			newValue.setLOCATION_LAT(lat);
			newValue.setLOCATION_LON(lon);
			newValue.setLOCATION_NAME(name);
			newValue.setRETRIEVAL_DATE(retrievalTime);
			newValue.setTRANSFERED(transfered);
			resultList.add(newValue);
		}

		return resultList;
	}

}
