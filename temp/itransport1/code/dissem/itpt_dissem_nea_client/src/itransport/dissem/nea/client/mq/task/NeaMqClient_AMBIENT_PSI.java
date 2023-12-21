package itransport.dissem.nea.client.mq.task;

import java.io.StringReader;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;

import itransport.dissem.nea.client.DataDuplicationManager;
import itransport.dissem.nea.client.dao.MySQLDAO;
import itransport.dissem.nea.client.dao.entity.Entity_NEA_AMBIENT_PSI;
import itransport.dissem.nea.client.mq.data.DATASET;
import itransport.dissem.nea.client.mq.data.NEA_TYPES;
import itransport.dissem.nea.client.mq.data.TRECORD;
import itransport.dissem.nea.client.mq.data.TRECORD.READING;
import itransport.dissem.nea.client.mq.data.TSTATION;
import itransport.dissem.nea.client.util.Configs;
import itransport.dissem.nea.client.util.NEAIntfConstant;

public class NeaMqClient_AMBIENT_PSI extends NeaMqClient {

	@Override
	protected String getTopic() throws IllegalArgumentException {
		String topic = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_NEA_MQ_TOPIC_PSI);
		if (topic == null) {
			throw new IllegalArgumentException(
					NEAIntfConstant.CONST_KEY_NEA_MQ_TOPIC_PSI
							+ " is not congifured.");
		}
		return topic;
	}

	@Override
	protected String getSubscriptionName() throws IllegalArgumentException {
		String subscriptionName = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_NEA_MQ_SUBSCRIPTION_NAME_PSI);
		if (subscriptionName == null) {
			throw new IllegalArgumentException(
					NEAIntfConstant.CONST_KEY_NEA_MQ_SUBSCRIPTION_NAME_PSI
							+ " is not congifured.");
		}
		return subscriptionName;
	}

	@Override
	protected void processData(String msg) throws Exception {
		JAXBContext context = JAXBContext.newInstance(DATASET.class);
		Unmarshaller unMarshaller = context.createUnmarshaller();
		DATASET data = (DATASET) unMarshaller.unmarshal(new StringReader(msg));

		boolean isAmbientPSIType = NEAIntfConstant.CONST_KEY_NEA_MQ_AMBIENT_PSI_TYPE
				.equalsIgnoreCase(data.getType());
		if (isAmbientPSIType) {
			List<Entity_NEA_AMBIENT_PSI> insertingList = extractDBEntity(data);

			if (insertingList != null && insertingList.size() > 0) {
				MySQLDAO<Entity_NEA_AMBIENT_PSI> dao = new MySQLDAO<Entity_NEA_AMBIENT_PSI>();
				dao.replace(insertingList
						.toArray(new Entity_NEA_AMBIENT_PSI[insertingList
								.size()]));
				log.info("Inserted [" + insertingList.size()
						+ "] records into NEA_AMBIENT_PSI");
				DataDuplicationManager.getInstance().duplicateNEAPSIData(insertingList);
			}
		} else {
			log.warn("WARNING: INVALID Header for Ambient PSI Type detected : ["
					+ data.getType() + "]");
		}
	}

	private List<Entity_NEA_AMBIENT_PSI> extractDBEntity(DATASET data) {
		SimpleDateFormat formatter = new SimpleDateFormat(
				Configs.getStringProperty(NEAIntfConstant.CONST_KEY_FORAMT_AMBIENT_PSI_DATETIME));
		List<Entity_NEA_AMBIENT_PSI> insertingList = new LinkedList<Entity_NEA_AMBIENT_PSI>();
		for (TSTATION s : data.getSTATION()) {
			for (TRECORD record : s.getRECORD()) {
				try {
					Entity_NEA_AMBIENT_PSI newData = new Entity_NEA_AMBIENT_PSI();
					newData.setRECORD_DATETIME(formatter.parse(record
							.getTimestamp()));
					newData.setID(s.getID());
					newData.setNAME(s.getNAME());
					newData.setSTATUS(s.getSTATUS());
					newData.setLATITUDE(s.getLATITUDE());
					newData.setLONGITUDE(s.getLONGITUDE());
					newData.setNPSI(getReadingValue(record.getREADING(),
							NEA_TYPES.NPSI));
					newData.setNPSI_CO(getReadingValue(record.getREADING(),
							NEA_TYPES.NPSI_CO));
					newData.setNPSI_SO2(getReadingValue(record.getREADING(),
							NEA_TYPES.NPSI_SO2));
					newData.setNPSI_NO2(getReadingValue(record.getREADING(),
							NEA_TYPES.NPSI_NO2));
					newData.setNPSI_O3(getReadingValue(record.getREADING(),
							NEA_TYPES.NPSI_O3));
					newData.setNPSI_PM10(getReadingValue(record.getREADING(),
							NEA_TYPES.NPSI_PM10));
					newData.setNPSI_PM25(getReadingValue(record.getREADING(),
							NEA_TYPES.NPSI_PM25));
					newData.setNPSI_PM25_3HR(getReadingValue(
							record.getREADING(), NEA_TYPES.NPSI_PM25_3HR));
					newData.setNO2_1HR_MAX(getReadingValue(record.getREADING(),
							NEA_TYPES.NO2_1HR_MAX));
					newData.setNO2_1HR_MAX_UNIT(getReadingUnit(
							record.getREADING(), NEA_TYPES.NO2_1HR_MAX_UNIT));
					newData.setO3_8HR_MAX(getReadingValue(record.getREADING(),
							NEA_TYPES.O3_8HR_MAX));
					newData.setO3_8HR_MAX_UNIT(getReadingUnit(
							record.getREADING(), NEA_TYPES.O3_8HR_MAX_UNIT));
					newData.setSO2_24HR(getReadingValue(record.getREADING(),
							NEA_TYPES.SO2_24HR));
					newData.setSO2_24HR_UNIT(getReadingUnit(
							record.getREADING(), NEA_TYPES.SO2_24HR_UNIT));
					newData.setPM25_24HR(getReadingValue(record.getREADING(),
							NEA_TYPES.PM25_24HR));
					newData.setPM25_24HR_UNIT(getReadingUnit(
							record.getREADING(), NEA_TYPES.PM25_24HR_UNIT));
					newData.setPM10_24HR(getReadingValue(record.getREADING(),
							NEA_TYPES.PM10_24HR));
					newData.setPM10_24HR_UNIT(getReadingUnit(
							record.getREADING(), NEA_TYPES.PM10_24HR_UNIT));
					newData.setCO_8HR_MAX(getReadingValue(record.getREADING(),
							NEA_TYPES.CO_8HR_MAX));
					newData.setCO_8HR_MAX_UNIT(getReadingUnit(
							record.getREADING(), NEA_TYPES.CO_8HR_MAX_UNIT));

					insertingList.add(newData);
				} catch (Exception e) {
					log.error("Error encountered when converting information to DB Entity - Entity_NEA_AMBIENT_PSI.", e);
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
