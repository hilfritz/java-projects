package itransport.dissem.nea.client;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.dao.DAO;
import itransport.dao.DBQueryDetail;
import itransport.dissem.nea.client.dao.MySQLDAO;
import itransport.dissem.nea.client.dao.entity.Entity_NEA_AMBIENT_PSI;
import itransport.dissem.nea.client.dao.entity.Entity_NEA_AMBIENT_PSI_ARCHIVE;
import itransport.dissem.nea.client.dao.entity.Entity_NEA_WEATHER_DATA;
import itransport.dissem.nea.client.dao.entity.Entity_NEA_WEATHER_DATA_ARCHIVE;
import itransport.dissem.nea.client.util.Configs;
import itransport.dissem.nea.client.util.NEAIntfConstant;
import itransport.utils.run.Sched.SchedJob;

public class DataDuplicationManager {
	private static final Logger log = Logger.getLogger(DataDuplicationManager.class);

	private static DataDuplicationManager instance = new DataDuplicationManager();

	private DataDuplicationManager() {

	}

	public static DataDuplicationManager getInstance() {
		return instance;
	}

	/**
	 * Handle the duplication of NEA PSI data for archiving purpose.
	 * 
	 * @param newPSIData
	 * @return
	 */
	public boolean duplicateNEAPSIData(Entity_NEA_AMBIENT_PSI newPSIData) {
		List<Entity_NEA_AMBIENT_PSI> mockList = new ArrayList<Entity_NEA_AMBIENT_PSI>();
		return duplicateNEAPSIData(mockList);
	}

	public boolean duplicateNEAPSIData(List<Entity_NEA_AMBIENT_PSI> newPSIData) {
		if (newPSIData == null) {
			return false;
		}
		try {
			log.info("DataDuplicationManager.duplicateNEAPSIData() started.");
			List<Entity_NEA_AMBIENT_PSI_ARCHIVE> archivingList = new ArrayList<Entity_NEA_AMBIENT_PSI_ARCHIVE>();
			for (Entity_NEA_AMBIENT_PSI psiData : newPSIData) {
				Entity_NEA_AMBIENT_PSI_ARCHIVE archivingData = new Entity_NEA_AMBIENT_PSI_ARCHIVE();
				archivingData.setRECORD_DATETIME(psiData.getRECORD_DATETIME());
				archivingData.setID(psiData.getID());
				archivingData.setNAME(psiData.getNAME());
				archivingData.setSTATUS(psiData.getSTATUS());
				archivingData.setLATITUDE(psiData.getLATITUDE());
				archivingData.setLONGITUDE(psiData.getLONGITUDE());
				archivingData.setNPSI(psiData.getNPSI());
				archivingData.setNPSI_CO(psiData.getNPSI_CO());
				archivingData.setNPSI_SO2(psiData.getNPSI_SO2());
				archivingData.setNPSI_NO2(psiData.getNPSI_NO2());
				archivingData.setNPSI_O3(psiData.getNPSI_O3());
				archivingData.setNPSI_PM10(psiData.getNPSI_PM10());
				archivingData.setNPSI_PM25(psiData.getNPSI_PM25());
				archivingData.setNPSI_PM25_3HR(psiData.getNPSI_PM25_3HR());
				archivingData.setNO2_1HR_MAX(psiData.getNO2_1HR_MAX());
				archivingData.setNO2_1HR_MAX_UNIT(psiData.getNO2_1HR_MAX_UNIT());
				archivingData.setO3_8HR_MAX(psiData.getO3_8HR_MAX());
				archivingData.setO3_8HR_MAX_UNIT(psiData.getO3_8HR_MAX_UNIT());
				archivingData.setSO2_24HR(psiData.getSO2_24HR());
				archivingData.setSO2_24HR_UNIT(psiData.getSO2_24HR_UNIT());
				archivingData.setPM25_24HR(psiData.getPM25_24HR());
				archivingData.setPM25_24HR_UNIT(psiData.getPM25_24HR_UNIT());
				archivingData.setPM10_24HR(psiData.getPM10_24HR());
				archivingData.setPM10_24HR_UNIT(psiData.getPM10_24HR_UNIT());
				archivingData.setCO_8HR_MAX(psiData.getCO_8HR_MAX());
				archivingData.setCO_8HR_MAX_UNIT(psiData.getCO_8HR_MAX_UNIT());
				archivingList.add(archivingData);
			}
			MySQLDAO<Entity_NEA_AMBIENT_PSI_ARCHIVE> dao = new MySQLDAO<Entity_NEA_AMBIENT_PSI_ARCHIVE>();
			dao.replace(archivingList.toArray(new Entity_NEA_AMBIENT_PSI_ARCHIVE[archivingList.size()]));
			log.info("DataDuplicationManager.duplicateNEAPSIData() done.");
		} catch (Exception e) {
			log.error("Failed to archive NEA_AMBIENT_PSI_ARCHIVE :", e);
			return false;
		}

		return true;
	}

	/**
	 * Handle the duplication of NEA Weather data for archiving purpose.
	 * 
	 * @param newWeatherData
	 * @return
	 */
	public boolean duplicateNEAWeatherData(Entity_NEA_WEATHER_DATA newPSIData) {
		List<Entity_NEA_WEATHER_DATA> mockList = new ArrayList<Entity_NEA_WEATHER_DATA>();
		return duplicateNEAWeatherData(mockList);
	}

	public boolean duplicateNEAWeatherData(List<Entity_NEA_WEATHER_DATA> newPSIData) {
		if (newPSIData == null) {
			return false;
		}
		try {
			log.info("DataDuplicationManager.duplicateNEAWeatherData() started.");
			List<Entity_NEA_WEATHER_DATA_ARCHIVE> archivingList = new ArrayList<Entity_NEA_WEATHER_DATA_ARCHIVE>();
			for (Entity_NEA_WEATHER_DATA psiData : newPSIData) {
				Entity_NEA_WEATHER_DATA_ARCHIVE archivingData = new Entity_NEA_WEATHER_DATA_ARCHIVE();

				archivingData.setRECORD_DATETIME(psiData.getRECORD_DATETIME());
				archivingData.setID(psiData.getID());
				archivingData.setNAME(psiData.getNAME());
				archivingData.setSTATUS(psiData.getSTATUS());
				archivingData.setLATITUDE(psiData.getLATITUDE());
				archivingData.setLONGITUDE(psiData.getLONGITUDE());
				archivingData.setDBT_1M_F(psiData.getDBT_1M_F());
				archivingData.setDBT_1M_F_UNIT(psiData.getDBT_1M_F_UNIT());
				archivingData.setTB1_RAINFALL_5MIN_TOTAL_F(psiData.getTB1_RAINFALL_5MIN_TOTAL_F());
				archivingData.setTB1_RAINFALL_5MIN_TOTAL_F_UNIT(psiData.getTB1_RAINFALL_5MIN_TOTAL_F_UNIT());
				archivingData.setTB1_RAINFALL_30MIN_TOTAL_F(psiData.getTB1_RAINFALL_30MIN_TOTAL_F());
				archivingData.setTB1_RAINFALL_30MIN_TOTAL_F_UNIT(psiData.getTB1_RAINFALL_30MIN_TOTAL_F_UNIT());
				archivingData.setTB1_RAINFALL_1HR_TOTAL_F(psiData.getTB1_RAINFALL_1HR_TOTAL_F());
				archivingData.setTB1_RAINFALL_1HR_TOTAL_F_UNIT(psiData.getTB1_RAINFALL_1HR_TOTAL_F_UNIT());

				archivingList.add(archivingData);
			}
			MySQLDAO<Entity_NEA_WEATHER_DATA_ARCHIVE> dao = new MySQLDAO<Entity_NEA_WEATHER_DATA_ARCHIVE>();
			dao.replace(archivingList.toArray(new Entity_NEA_WEATHER_DATA_ARCHIVE[archivingList.size()]));
			log.info("DataDuplicationManager.duplicateNEAWeatherData() done.");
		} catch (Exception e) {
			log.error("Failed to archive NEA_AMBIENT_PSI_ARCHIVE :", e);
			return false;
		}
		return true;
	}
	
	public static abstract class PurgingArchiveData extends SchedJob{
		public abstract int getMaxHourLife();
		@SuppressWarnings("rawtypes")
		public abstract DAO getDAO() throws Exception;
		
		public abstract String getTableName();
		
		public abstract String getPurgeCondition();
		
		@SuppressWarnings("rawtypes")
		@Override
		public void exec() {
			try {
				log.info("Purging Data in [" + getTableName() + "] started.");
				DAO dao = getDAO();
				String query = "DELETE FROM " + getTableName() + " " + getPurgeCondition();
				log.info("Purging Data with query : " + query);
				DBQueryDetail detail = new DBQueryDetail();
				detail.setSQLQuery(query);
				dao.execute(detail);
				log.info("Purging Data in [" + getTableName() + "] done.");
			} catch (Exception e) {
				log.error("Error when processing PurgingArchiveData." , e );
			}
		}
	}
	
	public static class PurgingArchiveData_NEA_WEATHER_DATA_ARCHIVE extends PurgingArchiveData{

		@Override
		public int getMaxHourLife() {
			return Integer
					.valueOf(Configs
							.getStringProperty(NEAIntfConstant.CONST_KEY_MAX_ARCHIVING_LIFE_NEA_WEATHER_DATA));
		}

		@SuppressWarnings("rawtypes")
		@Override
		public DAO getDAO() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
			return new MySQLDAO<Entity_NEA_WEATHER_DATA_ARCHIVE>();
		}

		@Override
		public String getTableName() {
			return "NEA_WEATHER_DATA_ARCHIVE";
		}

		@Override
		public String getPurgeCondition() {
			return "WHERE RECORD_DATETIME < DATE_SUB(NOW(), INTERVAL " + String.valueOf(getMaxHourLife()) + " HOUR)";
		}
		
	}
	
	public static class PurgingArchiveData_NEA_AMBIENT_PSI_ARCHIVE extends PurgingArchiveData{

		@Override
		public int getMaxHourLife() {
			return Integer
					.valueOf(Configs
							.getStringProperty(NEAIntfConstant.CONST_KEY_MAX_ARCHIVING_LIFE_NEA_AMBIENT_PSI));
		}

		@SuppressWarnings("rawtypes")
		@Override
		public DAO getDAO() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
			return new MySQLDAO<Entity_NEA_AMBIENT_PSI_ARCHIVE>();
		}

		@Override
		public String getTableName() {
			return "NEA_AMBIENT_PSI_ARCHIVE";
		}

		@Override
		public String getPurgeCondition() {
			return "WHERE RECORD_DATETIME < DATE_SUB(NOW(), INTERVAL " + String.valueOf(getMaxHourLife()) + " HOUR)";
		}
		
	}
}
