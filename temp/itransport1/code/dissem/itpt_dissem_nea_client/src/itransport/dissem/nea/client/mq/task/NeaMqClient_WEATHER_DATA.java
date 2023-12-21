package itransport.dissem.nea.client.mq.task;

import java.io.StringReader;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;

import itransport.dissem.nea.client.DataDuplicationManager;
import itransport.dissem.nea.client.dao.MySQLDAO;
import itransport.dissem.nea.client.dao.entity.Entity_NEA_WEATHER_DATA;
import itransport.dissem.nea.client.mq.data.DATASET;
import itransport.dissem.nea.client.mq.data.NEA_TYPES;
import itransport.dissem.nea.client.mq.data.TRECORD;
import itransport.dissem.nea.client.mq.data.TSTATION;
import itransport.dissem.nea.client.mq.data.TRECORD.READING;
import itransport.dissem.nea.client.util.Configs;
import itransport.dissem.nea.client.util.NEAIntfConstant;

public class NeaMqClient_WEATHER_DATA extends NeaMqClient {

	@Override
	protected String getTopic() throws IllegalArgumentException {
		String topic = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_NEA_MQ_TOPIC_RAINFALL);
		if (topic == null) {
			throw new IllegalArgumentException(
					NEAIntfConstant.CONST_KEY_NEA_MQ_TOPIC_RAINFALL
							+ " is not congifured.");
		}
		return topic;
	}

	@Override
	protected String getSubscriptionName() throws IllegalArgumentException {
		String subscriptionName = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_NEA_MQ_SUBSCRIPTION_NAME_RAINFALL);
		if (subscriptionName == null) {
			throw new IllegalArgumentException(
					NEAIntfConstant.CONST_KEY_NEA_MQ_SUBSCRIPTION_NAME_RAINFALL
							+ " is not congifured.");
		}
		return subscriptionName;
	}

	@Override
	protected void processData(String msg) throws Exception {
		JAXBContext context = JAXBContext.newInstance(DATASET.class);
		Unmarshaller unMarshaller = context.createUnmarshaller();
		DATASET data = (DATASET) unMarshaller.unmarshal(new StringReader(msg));

		boolean isWeatherDataType = NEAIntfConstant.CONST_KEY_NEA_MQ_WEATHER_DATA_TYPE
				.equalsIgnoreCase(data.getType());

		if (isWeatherDataType) {
			List<Entity_NEA_WEATHER_DATA> insertingList = extractDBEntity(data);

			if (insertingList != null && insertingList.size() > 0) {
				MySQLDAO<Entity_NEA_WEATHER_DATA> dao = new MySQLDAO<Entity_NEA_WEATHER_DATA>();
				dao.replace(insertingList
						.toArray(new Entity_NEA_WEATHER_DATA[insertingList
								.size()]));
				log.info("Inserted [" + insertingList.size()
						+ "] records into NEA_WEATHER_DATA");
				DataDuplicationManager.getInstance().duplicateNEAWeatherData(insertingList);
			} else {
				log.warn("WARNING: INVALID Header for Weather Data Type detected : ["
						+ data.getType() + "]");
			}
		}
	}

	private List<Entity_NEA_WEATHER_DATA> extractDBEntity(DATASET data) {
		SimpleDateFormat formatter = new SimpleDateFormat(
				Configs.getStringProperty(NEAIntfConstant.CONST_KEY_FORAMT_WEATHER_DATA_DATETIME));
		List<Entity_NEA_WEATHER_DATA> insertingList = new LinkedList<Entity_NEA_WEATHER_DATA>();

		for (TSTATION s : data.getSTATION()) {
			for (TRECORD record : s.getRECORD()) {
				Entity_NEA_WEATHER_DATA newData = new Entity_NEA_WEATHER_DATA();

				try {
					newData.setRECORD_DATETIME(formatter.parse(record
							.getTimestamp()));
					newData.setID(s.getID());
					newData.setNAME(s.getNAME());
					newData.setSTATUS(s.getSTATUS());
					newData.setLATITUDE(s.getLATITUDE());
					newData.setLONGITUDE(s.getLONGITUDE());
					newData.setDBT_1M_F(getReadingValue(record.getREADING(),
							NEA_TYPES.DBT_1M_F));
					newData.setDBT_1M_F_UNIT(getReadingUnit(
							record.getREADING(), NEA_TYPES.DBT_1M_F_UNIT));
					newData.setTB1_RAINFALL_5MIN_TOTAL_F(getReadingValue(
							record.getREADING(),
							NEA_TYPES.TB1_RAINFALL_5MIN_TOTAL_F));
					newData.setTB1_RAINFALL_5MIN_TOTAL_F_UNIT(getReadingUnit(
							record.getREADING(),
							NEA_TYPES.TB1_RAINFALL_5MIN_TOTAL_F_UNIT));
					newData.setTB1_RAINFALL_1HR_TOTAL_F(getReadingValue(
							record.getREADING(),
							NEA_TYPES.TB1_RAINFALL_1HR_TOTAL_F));
					newData.setTB1_RAINFALL_1HR_TOTAL_F_UNIT(getReadingUnit(
							record.getREADING(),
							NEA_TYPES.TB1_RAINFALL_1HR_TOTAL_F_UNIT));
					newData.setTB1_RAINFALL_30MIN_TOTAL_F(getReadingValue(
							record.getREADING(),
							NEA_TYPES.TB1_RAINFALL_30MIN_TOTAL_F));
					newData.setTB1_RAINFALL_30MIN_TOTAL_F_UNIT(getReadingUnit(
							record.getREADING(),
							NEA_TYPES.TB1_RAINFALL_30MIN_TOTAL_F_UNIT));

					insertingList.add(newData);
				} catch (Exception e) {
					log.error(
							"Error encountered when converting information to DB Entity - Entity_NEA_WEATHER_DATA.",
							e);
				}
			}
		}
		return insertingList;
	}

	private static float getReadingValue(List<READING> reading, NEA_TYPES type) {
		for (READING r : reading) {
			if (type.getType().equalsIgnoreCase(r.getType())) {
				return r.getValue();
			}
		}
		return -1;
	}

	private static String getReadingUnit(List<READING> reading, NEA_TYPES type) {
		for (READING r : reading) {
			if (type.getType().equalsIgnoreCase(r.getType())) {
				return r.getUnit();
			}
		}
		return null;
	}
}
