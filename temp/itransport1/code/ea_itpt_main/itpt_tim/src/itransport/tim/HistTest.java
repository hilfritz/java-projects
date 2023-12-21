package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to store fused traffic data in the historical
 * database based on the intervals specified in the property file. It also calculate
 * the estimated traffic data and stored it back into the operational database.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Calendar;

import org.apache.log4j.Logger;

import oracle.jdbc.OraclePreparedStatement;
import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;
import oracle.sql.STRUCT;
import oracle.sql.StructDescriptor;
import itransport.tim.db.TiHubDBAccess;
import itransport.tim.utils.TiHubConstant;
import itransport.tim.utils.TiHubUtility;

public class HistTest {
	private static final Logger log = Logger.getLogger(HistTest.class);
	
	private final int[] idArr_, speedArr_, volArr_, occArr_;
	private final char[] losArr_;
	private final static String INSERT_STMT = "INSERT INTO dbo.HIST_LINK_DATA ("
			+ "LINK_ID,DATE_TIME,SPEED,VOL,OCC,LOS) VALUES (?,?,?,?,?,?)";
	private final static String DAY_CAT_STMT = "SELECT DAY_CAT,DATE_TIME FROM dbo.ESTIMATE_TRAFFIC_TEST WHERE DAY_CAT=? AND DATE_TIME=?";
	private final static String ESTI_INSERT = "INSERT INTO dbo.ESTIMATE_TRAFFIC_TEST (day_cat,date_time,esti_data_test) VALUES (?,?,?)";

	public static void main(final String[] argv) {
		log.info(new java.util.Date(System.currentTimeMillis()).toString());
		final int size = 2;
		final int[] idArr = new int[2];
		idArr[0] = 3;
		idArr[1] = 2;
		final int[] speedArr = new int[2];
		speedArr[0] = 11;
		speedArr[1] = 11;
		final int[] volArr = new int[2];
		volArr[0] = 11;
		volArr[1] = 11;
		final char[] losArr = new char[2];
		losArr[0] = 'A';
		losArr[1] = 'B';
		final int[] occArr = new int[2];
		occArr[0] = 11;
		occArr[1] = 11;
		new HistTest(idArr, speedArr, volArr, losArr, occArr).doit();
	}

	public HistTest(final int[] id, final int[] speed, final int[] vol, final char[] los, final int[] occ) {
		this.idArr_ = id;
		this.speedArr_ = speed;
		this.volArr_ = vol;
		this.losArr_ = los;
		this.occArr_ = occ;
	}

	public void doit() {
		Statement stmt = null;
		PreparedStatement ps = null;
		PreparedStatement mps = null;
		Connection conn = null;

		try {

			final Calendar cal = Calendar.getInstance();
			/*
			 * ArrayList histdata = null; TiHubCurrTrafficInfo.getLinkDataForHist(histdata); int size =
			 * ((Integer)histdata.get(TiHubCurrTrafficInfo.SIZE_INDEX)).intValue(); int[] idArr =
			 * (int[])histdata.get(TiHubCurrTrafficInfo.ID_INDEX); int[] speedArr =
			 * (int[])histdata.get(TiHubCurrTrafficInfo.LINK_SPEED_INDEX); int[] volArr =
			 * (int[])histdata.get(TiHubCurrTrafficInfo.LINK_VOL_INDEX); char[] losArr =
			 * (char[])histdata.get(TiHubCurrTrafficInfo.LINK_LOS_INDEX); int[] occArr =
			 * (int[])histdata.get(TiHubCurrTrafficInfo.LINK_OCC_INDEX);
			 */
			final int size = this.idArr_.length;
			conn = TiHubDBAccess.getHistConnection();
			ps = conn.prepareStatement(INSERT_STMT);
			((oracle.jdbc.OraclePreparedStatement) ps).setExecuteBatch(size);
			try {
				for (int i = 0; i < size; i++) {
					ps.setInt(1, this.idArr_[i]);
					ps.setTimestamp(2, new Timestamp(cal.getTime().getTime()));
					// ps.setDate(2, new Date(cal.getTime().getTime()));
					ps.setInt(3, this.speedArr_[i]);
					ps.setInt(4, this.volArr_[i]);
					ps.setInt(5, this.occArr_[i]);
					ps.setString(6, String.valueOf(this.losArr_[i]));
					ps.execute();
				}
				((oracle.jdbc.OraclePreparedStatement) ps).sendBatch();
				conn.commit();
				ps.close();
				conn.close();
			} catch (final SQLException se1) {
				log.info(se1.getMessage());
				ps = null;
				conn = null;
			}
			// update GUI
			TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB, System.currentTimeMillis());

			// calculate estimated traffic data
			final int interval = TiHubConstant.getEstDataUpdatePeriod();
			final int index = TiHubUtility.getIndex(cal);
			log.info("index is" + index);
			final int m_time = ((cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE)) / interval) * interval;
			log.info("m_time is" + m_time);
			int ret = 0;
			String txt = null;
			conn = TiHubDBAccess.getOpeConnecton();
			final float alpha = TiHubConstant.getEstDataParameter();
			ps = conn.prepareStatement(DAY_CAT_STMT);
			ps.setInt(1, index);
			ps.setInt(2, m_time);
			ps.setQueryTimeout(300000);
			final ResultSet rs = ps.executeQuery();
			if (rs.next()) // already store this day category and time
			{
				for (int i = 0; i < size; i++) {
					if ((this.speedArr_[i] >= 0) && (this.volArr_[i] >= 0)) // speed and volume are not estimated value
					{
						txt = "UPDATE TABLE(SELECT t.esti_data_test FROM dbo.ESTIMATE_TRAFFIC_TEST t WHERE t.day_cat="
								+ index + " AND t.date_time=" + m_time + ") p set p.speed=p.speed*" + (1 - alpha) + "+"
								+ alpha * this.speedArr_[i] + ",p.vol=p.vol*" + (1 - alpha) + "+" + this.volArr_[i]
								* alpha + " WHERE p.link_id=" + this.idArr_[i];
					} else if ((this.speedArr_[i] >= 0) && (this.volArr_[i] < 0)) // volume is estimated value
					{
						txt = "UPDATE TABLE(SELECT t.esti_data_test FROM dbo.ESTIMATE_TRAFFIC_TEST t WHERE t.day_cat="
								+ index + " AND t.date_time=" + m_time + ") p set p.speed=p.speed*" + (1 - alpha) + "+"
								+ alpha * this.speedArr_[i] + " WHERE p.link_id=" + this.idArr_[i];
					} else // speed is estimated
					{
						txt = "UPDATE TABLE(SELECT t.esti_data_test FROM dbo.ESTIMATE_TRAFFIC_TEST t WHERE t.day_cat="
								+ index + " AND t.date_time=" + m_time + ") p set p.vol=p.vol*" + (1 - alpha) + "+"
								+ this.volArr_[i] * alpha + " WHERE p.link_id=" + this.idArr_[i];
					}
					stmt = conn.createStatement();
					ret = stmt.executeUpdate(txt);
					conn.commit();
					stmt.close();
					if (ret == 0) // no record updated
					{
						if ((this.speedArr_[i] >= 0) && (this.volArr_[i] >= 0)) // speed and volume are not estimated
						{
							txt = "INSERT INTO TABLE(SELECT t.esti_data_test FROM dbo.ESTIMATE_TRAFFIC_TEST t WHERE t.day_cat="
									+ index
									+ " AND t.date_time="
									+ m_time
									+ ") VALUES ("
									+ this.idArr_[i]
									+ ","
									+ this.speedArr_[i] + "," + this.volArr_[i] + ")";
						} else if (this.speedArr_[i] >= 0) // speed is not estimated
						{
							txt = "INSERT INTO TABLE(SELECT t.esti_data_test FROM dbo.ESTIMATE_TRAFFIC_TEST t WHERE t.day_cat="
									+ index
									+ " AND t.date_time="
									+ m_time
									+ ") VALUES ("
									+ this.idArr_[i]
									+ ","
									+ this.speedArr_[i] + ",0)";
						} else // volume is not estimated
						{
							txt = "INSERT INTO TABLE(SELECT t.esti_data_test FROM dbo.ESTIMATE_TRAFFIC_TEST t WHERE t.day_cat="
									+ index
									+ " AND t.date_time="
									+ m_time
									+ ") VALUES ("
									+ this.idArr_[i]
									+ ",0,"
									+ this.volArr_[i] + ")";
						}
						stmt = conn.createStatement();
						stmt.executeUpdate(txt);
						conn.commit();
						stmt.close();
					}
				}
			} else // no record for this day category and time
			{
				mps = conn.prepareStatement(ESTI_INSERT);
				final StructDescriptor sdesc = StructDescriptor.createDescriptor("DBO.LINK_ESTI_TEST_OBJ", conn);
				final ArrayDescriptor adesc = ArrayDescriptor.createDescriptor("DBO.LINK_ESTI_TEST_TBL", conn);
				((OraclePreparedStatement) mps).setExecuteBatch(size);
				final Object[][] esti_attr = new Object[size][3];
				final STRUCT[] esti = new STRUCT[size];
				for (int i = 0; i < size; i++) {
					esti_attr[i][0] = new BigDecimal(this.idArr_[i]);
					esti_attr[i][1] = new BigDecimal(this.speedArr_[i]);
					esti_attr[i][2] = new BigDecimal(this.volArr_[i]);
					esti[i] = new STRUCT(sdesc, conn, esti_attr[i]);
				}
				final ARRAY newArray = new ARRAY(adesc, conn, esti);
				mps.setInt(1, index);
				mps.setInt(2, m_time);
				mps.setArray(3, newArray);
				mps.executeUpdate();
				((OraclePreparedStatement) mps).sendBatch();
				conn.commit();
				mps.close();
			}
			rs.close();
			ps.close();
			conn.close();
			// update GUI
			// TiHubUserInterface.setInfoConTime(TiHubUserInterface.CURRDB, System.currentTimeMillis());
		} catch (final SQLException se) {
			log.info(se.getMessage());
			try {
				conn.rollback();
				ps.close();
				conn.close();
			} catch (final SQLException sse) {
				log.info(sse.getMessage());
			}
		} catch (final Exception e) {
			log.error(e);
		}
		mps = null;
		stmt = null;
		ps = null;
		conn = null;
	}
}