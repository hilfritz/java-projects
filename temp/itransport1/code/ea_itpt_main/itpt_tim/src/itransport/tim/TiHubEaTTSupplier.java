package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: this call is used to send the EA travel time to Dissem at the
 * specified interval.</p>
 * <p>Company: Steria Asia Pte Ltd</p>
 * @author ST
 * @version 1.0
 */

import itransport.ea.EATravelTimeData;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.misc.TiHubTTCalculation;
import itransport.tim.utils.TiHubConstant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Map.Entry;

import oracle.jdbc.OraclePreparedStatement;

import org.apache.log4j.Logger;

public class TiHubEaTTSupplier implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubEaTTSupplier.class);
	
	private long endTime, currTime;

	public static void main(final String[] argv) {
		new TiHubEaTTSupplier().start();
	}

	/** default constructor */
	public TiHubEaTTSupplier() {
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		// sleep till the interval
		final int delay = TiHubConstant.getDelay(TiHubConstant.getEaTravelTimeInterval());
		try {
			Thread.sleep(delay);
		} catch (final Exception te) {
			log.error(te);
		}
		while (true) {// send out travel time
			log.info("Thread wakeup for sending EA travel time");

			// send itpt EA travel time to Dissem
			if (TiHubConstant.getSendEaTravelTimeToDissem().equals("Y") && TiHubConstant.getEaBlocked().equals("N")) {
				sendTTandWriteDB();
			} else {
				if (TiHubConstant.getSendEaTravelTimeToDissem().equals("N")) {
					log.debug(
							"TravelTime: SEND_EA_TT_TO_DISSEM is disabled, not sending to Dissem");
				} else {

					log.debug("TravelTime: EA blocked, not sending to Dissem");
				}
			}

			this.endTime = TiHubConstant.getRelativeDelay(TiHubConstant.getEaTravelTimeInterval());
			this.currTime = Calendar.getInstance().getTime().getTime();
			try {
				Thread.sleep(this.endTime - this.currTime);
			} catch (final Exception te) {
				log.error(te);
			}
			// need to check sleep time again as it will wake up earlier according to the monitoring
			this.currTime = System.currentTimeMillis();
			if ((this.endTime - this.currTime) >= 1000) // wake up earlier more than/equal to 1 second
			{
				try {
					Thread.sleep(this.endTime - this.currTime);
				} catch (final Exception te) {
					log.error(te);
				}
			} else if ((this.currTime - this.endTime) >= 1000) // wake up late more than/equal to 1 second
			{
				try {
					Thread.sleep((this.endTime + TiHubConstant.getEaTravelTimeInterval() * 60000) - this.currTime);
				} catch (final Exception te) {
					log.error(te);
				}
			}
		}
	}

	/** send travel time to Dissem */
	private void sendTTandWriteDB() {
		try {
			ArrayList ttList = new ArrayList();
			synchronized (TiHubTTCalculation.eaTravelTime) {
				
				Iterator<Entry<String, EATravelTimeData>> it = TiHubTTCalculation.eaTravelTime.entrySet().iterator();
				
				while(it.hasNext()) {
					Entry<String, EATravelTimeData> entry = it.next();
					ttList.add(entry.getValue());
					it.remove();
				}
			}

			// display the TT to be sent to dissem
			for (int i = 0; i < ttList.size(); i++) {
				EATravelTimeData tt = (EATravelTimeData) ttList.get(i);
				log.info(
						"Send EA TT to Dissem and write into DB: origin=" + tt.origin + ", dest=" + tt.destination
								+ ", originLinkId= " + tt.originLinkId + ", destLinkId= " + tt.destLinkId + ", TT= "
								+ tt.travelTime);

			}

			if (TiHubCommonCorba.getDISSServer() != null) {

				try {

					// send to Dissem
					if (ttList.size() > 0) {
						log.info("start DD_EA_Travel_Time");
						TiHubCommonCorba.getDISSServer().DD_EA_Travel_Time(
								(EATravelTimeData[]) ttList.toArray(new EATravelTimeData[0]));
						log.info("end DD_EA_Travel_Time");
						// update GUI
						// ST 11/08/2010: not shown on GUI, no need to update
					} else {
						log.info("EA Travel Time not ready");
					}

					// store in DB
					writeIntoDB(ttList);

				} catch (final Exception cf) {
					log.error(cf);
					TiHubCommonCorba.setDISSServer(null);
				}
			}
		} catch (final Exception e) {
			log.error(e);
		}
	}

	/**
	 * store the travel time into hist_db
	 * 
	 * @throws SQLException
	 */
	private void writeIntoDB(ArrayList ttList) throws SQLException {
		final String insertStmt = "INSERT INTO dbo.HIST_EAC_ITPT_TRAVEL_TIME (date_time, origin, destination, travel_time) VALUES (?,?,?,?)";
		Connection conn = null;
		PreparedStatement ps = null;
		final ResultSet rs = null;
		final int batchSize = 50;
		int mCount = 0;
		int ttListSize = 0;
		Date today = null;

		log.info(
				"Storing calculated EA travel time in database. Started at "
						+ Calendar.getInstance().getTime().toString());

		try {
			conn = TiHubDBAccess.getHistConnection();
			if (conn == null) {
				return;
			}

			ttListSize = ttList.size();
			if (ttListSize != 0) {
				today = new Date();
				mCount = 0;
				ps = conn.prepareStatement(insertStmt);
				((OraclePreparedStatement) ps).setExecuteBatch(batchSize);
				EATravelTimeData eaTT = null;
				while (!ttList.isEmpty()) {
					eaTT = (EATravelTimeData) ttList.remove(0);
					ps.setTimestamp(1, new Timestamp(today.getTime()));
					ps.setString(2, eaTT.origin);
					ps.setString(3, eaTT.destination);
					ps.setInt(4, eaTT.travelTime);
					ps.executeUpdate();
					mCount++;
					if (mCount == batchSize) {
						((OraclePreparedStatement) ps).sendBatch();
						conn.commit();
						mCount = 0;
					}
				}
				((OraclePreparedStatement) ps).sendBatch();
				conn.commit();
				log.info(
						"Calculated EA travel time saved into HIST_EAC_ITPT_TRAVEL_TIME table: " + ttListSize
								+ " records");

			}

		} catch (final SQLException se) {
			log.error(se);
			final int errcode = se.getErrorCode();
			if ((errcode == TiHubVars.ERRCODE1) || (errcode == TiHubVars.ERRCODE2) || (errcode == TiHubVars.ERRCODE3)) {
				throw se;
			} else {
				try {
					conn.rollback();
				} catch (final Exception re) {
				}
			}
		} catch (final Exception e) {
			log.error(e);
		} finally {
			TiHubDBAccess.close(rs);
			TiHubDBAccess.close(ps);
			TiHubDBAccess.closeHIS(conn);
		}
	}

}