package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to update activated IP Ack from KPE into the historical
 * database.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.sql.SQLException;

public class TiHubUpdateKPEAPAckThread implements Runnable {
	// private TiHubKPEAPAckObject ipAckObj = null;
	// private final static String insert_stmt = "INSERT INTO dbo.HIST_ACTIVATED_IP ("+
	// "ir_id,ip_id,activated_date,activated_ip) VALUES (?,?,?,?)";

	public static void main(final String[] argv) {
		// new TiHubUpdateKPEAPAckThread().start();
	}

	/** default constructor */
	public TiHubUpdateKPEAPAckThread() {
	}

	/** starts this thread */
	public void start() {
		// Thread d = new Thread(this);
		// d.start();
	}

	/** main process of the thread */
	public void run() {
		// while(true)
		// {
		// ipAckObj = (TiHubKPEAPAckObject)TiHubApp._KPEAPAckList.get();
		// try
		// {
		// updateActivatedIPACK();
		// }
		// catch (SQLException e)
		// {
		// try
		// {
		// updateActivatedIPACK();
		// }
		// catch (SQLException se)
		// {
		// TiHubCommon.getErrorLog().write(se);
		// }
		// }
		// finally
		// {
		// ipAckObj = null;
		// }
		// }
	}

	/** write activated IP from OI Engine into the historical database */
	public void updateActivatedIPACK() throws SQLException {
		// String stmt =
		// "UPDATE TABLE(SELECT activated_ip from dbo.hist_activated_ip WHERE ir_id=? and ip_id=?) Set cmd_status=? WHERE sys_id=?)";
		// PreparedStatement ps = null;
		// Connection conn = null;
		//    
		// try
		// {
		// conn = TiHubDBAccess.getHistConnection();
		// ps = conn.prepareStatement(stmt);
		// ps.setInt(1,ipAckObj._irId);
		// ps.setInt(2,ipAckObj._ipId);
		// ps.setString(3,ipAckObj._ack);
		// ps.setString(4,"KP");
		// ps.executeUpdate();
		// conn.commit();
		// TiHubCommon.getErrorLog().write("written KPE AP Ack to DB: "+ipAckObj._irId+" "+ipAckObj._ipId+" "+ipAckObj._ack);
		// //update GUI
		// TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB, System.currentTimeMillis());
		// }
		// catch(SQLException se)
		// {
		// TiHubCommon.getErrorLog().write(se);
		// int errcode = se.getErrorCode();
		// if (errcode==TiHubVars.ERRCODE1 || errcode==TiHubVars.ERRCODE2 || errcode==TiHubVars.ERRCODE3)
		// {
		// throw se;
		// }
		// else
		// {
		// try
		// {
		// conn.rollback();
		// }
		// catch(Exception re)
		// {}
		// }
		// }
		// catch(Exception e)
		// {
		// TiHubCommon.getErrorLog().write(e);
		// }
		// finally
		// {
		// TiHubDBAccess.close(ps);
		// TiHubDBAccess.closeHIS(conn);
		// }
	}
}