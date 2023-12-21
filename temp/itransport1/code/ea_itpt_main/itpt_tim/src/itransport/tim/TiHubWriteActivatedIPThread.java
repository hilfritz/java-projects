package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to store activated IP into the historical
 * database.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

import org.apache.log4j.Logger;

import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;
import oracle.sql.STRUCT;
import oracle.sql.StructDescriptor;
import itransport.structIPCmd;
import itransport.tim.common.TiHubCommon;
import itransport.tim.db.TiHubDBAccess;

public class TiHubWriteActivatedIPThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubWriteActivatedIPThread.class);
	
	private TiHubActivatedIPObject ipObj = null;

	// private final static String insert_stmt = "INSERT INTO dbo.HIST_ACTIVATED_IP ("+
	// "ir_id,ip_id,activated_date,activated_ip) VALUES (?,?,?,?)";

	public static void main(final String[] argv) {
		final structIPCmd[] temp = new structIPCmd[1];
		temp[0] = new structIPCmd(1, "em", "ctl", "eqt_1", "testcommand", " ", " ", "MA", 1);
		new TiHubWriteActivatedIPThread().start();
	}

	/** default constructor */
	public TiHubWriteActivatedIPThread() {
	}

	/** starts this thread */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		while (true) {
			// get activated IP from the buffer
			this.ipObj = (TiHubActivatedIPObject) TiHubCommon.getActivatedIPList().get();
			// insert activated IP into database
			try {
				insertActivatedIP();
			} catch (final SQLException e) {
				try {
					insertActivatedIP();
				} catch (final SQLException se) {
					log.error(se);
					// log.info(se.getMessage());
					// TiHubCommon.getErrorLog().write("TiHubWriteActivatedIPThread.run " + se.toString());
					// se.printStackTrace();
				}
			} finally {
				// TiHubApp._ActivatedIPList.remove();
				this.ipObj = null;
			}
		}
	}

	/** write activated IP from OI Engine into i-transport historical database */
	public void insertActivatedIP() throws SQLException {
		final String insert_stmt = "INSERT INTO dbo.HIST_ACTIVATED_IP (ir_id,ip_id,activated_date,activated_ip) VALUES (?,?,?,?)";
		PreparedStatement ps = null;
		Connection conn = null;
		StructDescriptor sdesc = null;
		ArrayDescriptor adesc = null;
		Object[][] ipAttr = null;
		STRUCT[] ip = null;

		try {
			conn = TiHubDBAccess.getHistConnection();
			ps = conn.prepareStatement(insert_stmt);
			// ((oracle.jdbc.OraclePreparedStatement)ps).setExecuteBatch(traffic_.length);
			sdesc = StructDescriptor.createDescriptor("DBO.ACTIVATED_IP_OBJ", conn);
			adesc = ArrayDescriptor.createDescriptor("DBO.ACTIVATED_IP_TBL", conn);
			// ipAttr = new Object[ipObj._activatedIp.length][6];
			ipAttr = new Object[this.ipObj._activatedIp.length][7];
			ip = new STRUCT[this.ipObj._activatedIp.length];
			for (int i = 0; i < this.ipObj._activatedIp.length; i++) {
				ipAttr[i][0] = new BigDecimal(this.ipObj._activatedIp[i].cmd_id);
				ipAttr[i][1] = this.ipObj._activatedIp[i].sys_id;
				ipAttr[i][2] = this.ipObj._activatedIp[i].eqt_ctrl_type;
				ipAttr[i][3] = this.ipObj._activatedIp[i].eqt_site_id;
				ipAttr[i][4] = this.ipObj._activatedIp[i].cmd_parameter_list;
				ipAttr[i][5] = this.ipObj._activatedIp[i].cmd_status;
				ipAttr[i][6] = new BigDecimal(this.ipObj._activatedIp[i].ack);
				ip[i] = new STRUCT(sdesc, conn, ipAttr[i]);
			}
			final ARRAY newArray = new ARRAY(adesc, conn, ip);
			ps.setInt(1, this.ipObj._irId);
			ps.setInt(2, this.ipObj._ipId);
			ps.setTimestamp(3, new Timestamp(this.ipObj._activatedDate));
			ps.setArray(4, newArray);
			ps.executeUpdate();
			conn.commit();
			// ps.close();
			// conn.close();
			// TiHubDBAccess.closeHIS(conn);
			// log.info("written AP to DB: "+ipObj._irId+" "+ipObj._ipId);
			log.info("written AP to DB: " + this.ipObj._irId + " " + this.ipObj._ipId);
			// update GUI
			TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB, System.currentTimeMillis());
		} catch (final SQLException se) {
			// se.printStackTrace();
			log.error(se);
			// log.info(se.getMessage());
			// TiHubCommon.getErrorLog().write("TiHubWriteActivatedIP.insertActivatedIP "+se.toString());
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
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubWriteActivatedIP.insertActivatedIP "+e.toString());
		} finally {
			TiHubDBAccess.close(ps);
			// TiHubDBAccess.close(conn);
			TiHubDBAccess.closeHIS(conn);
			sdesc = null;
			adesc = null;
			ipAttr = null;
			ip = null;
		}
	}
}