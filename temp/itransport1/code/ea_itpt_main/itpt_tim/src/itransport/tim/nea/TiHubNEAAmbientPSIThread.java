package itransport.tim.nea;

import itransport.NEAAmbientPSIListHolder;
import itransport.structNEAAmbientPSI;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubConstant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;

import org.apache.log4j.Logger;

public class TiHubNEAAmbientPSIThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubNEAAmbientPSIThread.class);
	private static final HashMap<String, Integer> neaLinkIdMappings = new HashMap<String, Integer>();

	@Override
	public void run() {
		initNeaLinkIdMappings();
		sleep(TiHubConstant.getNEAMQRetryInterval() * 60 * 1000);

		while (true) {
			log.info("Thread for retrieving NEA Ambient PSI wakeup");

			long maxDate = new Date().getTime();

			NEAAmbientPSIListHolder records = new NEAAmbientPSIListHolder();
			records.value = new structNEAAmbientPSI[0];
			boolean result = getDataFromDissem(records, maxDate) && saveDataToDB(records);

			if (result == true) {
				deleteDataFromDissem(maxDate);
				sleep(TiHubConstant.getNEAMQAmbientPSIInterval() * 60 * 1000);
			} else {
				sleep(TiHubConstant.getNEAMQRetryInterval() * 60 * 1000);
			}
		}
	}

	private void initNeaLinkIdMappings() {
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;

		try {
			conn = TiHubDBAccess.getOpeConnecton();
			psmt = conn.prepareStatement("SELECT ID, LINK_ID FROM DBO.NEA_LINK_MAPPING");
			rs = psmt.executeQuery();

			while (rs.next()) {
				neaLinkIdMappings.put(rs.getString("ID"), rs.getInt("LINK_ID"));
			}

		} catch (Exception ex) {
			log.error("Error in TiHubNEAAmbientPSIThread.initNeaLinkIdMappings", ex);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(psmt);
			TiHubDBAccess.closeOPE(conn);
		}
	}

	private boolean getDataFromDissem(NEAAmbientPSIListHolder records, long maxDate) {
		boolean corbaResult;

		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				log.info("start DD_GetNEAAmbientPSI: maxDate=" + maxDate);
				corbaResult = TiHubCommonCorba.getDISSServer().DD_GetNEAAmbientPSI(records, maxDate);
				log.info("end DD_GetNEAAmbientPSI: corbaResult=" + corbaResult);
			} catch (Exception ex) {
				log.error("Error in TiHubNEAAmbientPSIThread.getDataFromDissem", ex);
				TiHubCommonCorba.setDISSServer(null);
				corbaResult = false;
			}
		} else {
			log.info("Unable to call DD_GetNEAAmbientPSI, CORBA Down");
			corbaResult = false;
		}

		return corbaResult;
	}

	private boolean saveDataToDB(NEAAmbientPSIListHolder records) {
		boolean result;
		Connection conn = null;
		PreparedStatement psmt = null;

		try {
			conn = TiHubDBAccess.getHistConnection();
			psmt = conn
					.prepareStatement("merge into DBO.HIST_NEA_AMBIENT_PSI "
							+ "using (select 1 from dual) "
							+ "on (RECORD_DATETIME = ? and ID = ?) "
							+ "when matched then update set NAME=?,STATUS=?,LATITUDE=?,LONGITUDE=?,LINK_ID=?,NPSI=?,NPSI_CO=?,NPSI_SO2=?,NPSI_NO2=?,NPSI_O3=?,NPSI_PM10=?,NPSI_PM25=?,NPSI_PM25_3HR=?,NO2_1HR_MAX=?,NO2_1HR_MAX_UNIT=?,O3_8HR_MAX=?,O3_8HR_MAX_UNIT=?,SO2_24HR=?,SO2_24HR_UNIT=?,PM25_24HR=?,PM25_24HR_UNIT=?,PM10_24HR=?,PM10_24HR_UNIT=?,CO_8HR_MAX=?,CO_8HR_MAX_UNIT=? "
							+ "when not matched then insert (RECORD_DATETIME,ID,NAME,STATUS,LATITUDE,LONGITUDE,LINK_ID,NPSI,NPSI_CO,NPSI_SO2,NPSI_NO2,NPSI_O3,NPSI_PM10,NPSI_PM25,NPSI_PM25_3HR,NO2_1HR_MAX,NO2_1HR_MAX_UNIT,O3_8HR_MAX,O3_8HR_MAX_UNIT,SO2_24HR,SO2_24HR_UNIT,PM25_24HR,PM25_24HR_UNIT,PM10_24HR,PM10_24HR_UNIT,CO_8HR_MAX,CO_8HR_MAX_UNIT) "
							+ "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");

			if (records.value != null && records.value.length > 0) {

				for (structNEAAmbientPSI record : records.value) {
					int i = 1;
					int linkID = neaLinkIdMappings.get(record.id) != null ? neaLinkIdMappings.get(record.id) : -1;

					// on
					psmt.setTimestamp(i++, new Timestamp(record.record_datetime));
					psmt.setString(i++, record.id);
					
					// set
					psmt.setString(i++, record.name);
					psmt.setString(i++, record.status);
					psmt.setFloat(i++, record.latitude);
					psmt.setFloat(i++, record.longitude);
					psmt.setInt(i++, linkID);
					psmt.setFloat(i++, record.npsi);
					psmt.setFloat(i++, record.npsi_co);
					psmt.setFloat(i++, record.npsi_so2);
					psmt.setFloat(i++, record.npsi_no2);
					psmt.setFloat(i++, record.npsi_o3);
					psmt.setFloat(i++, record.npsi_pm10);
					psmt.setFloat(i++, record.npsi_pm25);
					psmt.setFloat(i++, record.npsi_pm25_3hr);
					psmt.setFloat(i++, record.no2_1hr_max);
					psmt.setString(i++, record.no2_1hr_max_unit);
					psmt.setFloat(i++, record.o3_8hr_max);
					psmt.setString(i++, record.o3_8hr_max_unit);
					psmt.setFloat(i++, record.so2_24hr);
					psmt.setString(i++, record.so2_24hr_unit);
					psmt.setFloat(i++, record.pm25_24hr);
					psmt.setString(i++, record.pm25_24hr_unit);
					psmt.setFloat(i++, record.pm10_24hr);
					psmt.setString(i++, record.pm10_24hr_unit);
					psmt.setFloat(i++, record.co_8hr_max);
					psmt.setString(i++, record.co_8hr_max_unit);
					
					// values
					psmt.setTimestamp(i++, new Timestamp(record.record_datetime));
					psmt.setString(i++, record.id);
					psmt.setString(i++, record.name);
					psmt.setString(i++, record.status);
					psmt.setFloat(i++, record.latitude);
					psmt.setFloat(i++, record.longitude);
					psmt.setInt(i++, linkID);
					psmt.setFloat(i++, record.npsi);
					psmt.setFloat(i++, record.npsi_co);
					psmt.setFloat(i++, record.npsi_so2);
					psmt.setFloat(i++, record.npsi_no2);
					psmt.setFloat(i++, record.npsi_o3);
					psmt.setFloat(i++, record.npsi_pm10);
					psmt.setFloat(i++, record.npsi_pm25);
					psmt.setFloat(i++, record.npsi_pm25_3hr);
					psmt.setFloat(i++, record.no2_1hr_max);
					psmt.setString(i++, record.no2_1hr_max_unit);
					psmt.setFloat(i++, record.o3_8hr_max);
					psmt.setString(i++, record.o3_8hr_max_unit);
					psmt.setFloat(i++, record.so2_24hr);
					psmt.setString(i++, record.so2_24hr_unit);
					psmt.setFloat(i++, record.pm25_24hr);
					psmt.setString(i++, record.pm25_24hr_unit);
					psmt.setFloat(i++, record.pm10_24hr);
					psmt.setString(i++, record.pm10_24hr_unit);
					psmt.setFloat(i++, record.co_8hr_max);
					psmt.setString(i++, record.co_8hr_max_unit);

					psmt.addBatch();
				}

				psmt.executeBatch();
				conn.commit();
				log.info("Inserted " + records.value.length + " records into HIST_NEA_AMBIENT_PSI");
			} else {
				log.info("No records to insert into HIST_NEA_AMBIENT_PSI");
			}

			result = true;
		} catch (Exception ex) {
			log.error("Error in TiHubNEAAmbientPSIThread.saveDataToDB", ex);
			result = false;

			try {
				conn.rollback();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} finally {
			TiHubDBAccess.close(psmt);
			TiHubDBAccess.closeHIS(conn);
		}

		return result;
	}

	private void deleteDataFromDissem(long maxDate) {
		if (TiHubCommonCorba.getDISSServer() != null) {
			try {
				log.info("start DD_DeleteNEAAmbientPSI: maxDate=" + maxDate);
				boolean corbaResult = TiHubCommonCorba.getDISSServer().DD_DeleteNEAAmbientPSI(maxDate);
				log.info("end DD_DeleteNEAAmbientPSI: corbaResult=" + corbaResult);
			} catch (Exception ex) {
				log.error("Error in TiHubNEAAmbientPSIThread.deleteDataFromDissem", ex);
				TiHubCommonCorba.setDISSServer(null);
			}
		}
	}

	private void sleep(long milliseconds) {
		try {
			Thread.sleep(milliseconds);
		} catch (Exception ex) {
			log.error(ex);
		}
	}

	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

}
