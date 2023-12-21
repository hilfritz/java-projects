package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to store JEYES traffic data into the historical
 * database.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.sql.SQLException;

public class TiHubWriteJEYESDataThread implements Runnable {
	// JE1TrafficMeasure[] traffic = null;
	// private final static String insert_stmt = "INSERT INTO dbo.HIST_JEYE_TRAFFIC_MEASURE ("+
	// "LINK_ID,DATE_TIME,SPEED,VOL,OCC) VALUES (?,?,?,?,?)";

	public static void main(final String[] argv) {
		// JE1TrafficMeasure[] temp = new JE1TrafficMeasure[1];
		// temp[0]=new JE1TrafficMeasure(System.currentTimeMillis(),1,77.5f,1,89.5f);
		// new TiHubWriteJEYESDataThread().start();
	}

	/** default constructor */
	public TiHubWriteJEYESDataThread() {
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
		// //get J-Eyes traffic data from the buffer
		// traffic = (JE1TrafficMeasure[])TiHubApp._JEYEDataList.get();
		// //write into database
		// try
		// {
		// insertJEYEData();
		// }
		// catch (SQLException e)
		// {
		// try
		// {
		// insertJEYEData();
		// }
		// catch (SQLException se)
		// {
		// TiHubCommon.getErrorLog().write(se);
		// //se.printStackTrace();
		// //log.info(se.getMessage());
		// //TiHubCommon.getErrorLog().write("TiHubWriteJJEYESDataThread.run " + se.toString());
		// }
		// }
		// finally
		// {
		// //TiHubApp._JEYEDataList.remove();
		// traffic = null;
		// }
		// }
	}

	/** write J-Eyes raw data into i-transport historical database */
	public void insertJEYEData() throws SQLException {
		// int i=0;
		// PreparedStatement ps = null;
		// Connection conn = null;
		// String insert_stmt = "INSERT INTO dbo.HIST_JEYE_TRAFFIC_MEASURE ("+
		// "LINK_ID,DATE_TIME,SPEED,VOL,OCC) VALUES (?,?,?,?,?)";
		//        
		// try
		// {
		// conn = TiHubDBAccess.getHistConnection();
		// ps = conn.prepareStatement(insert_stmt);
		// ((oracle.jdbc.OraclePreparedStatement)ps).setExecuteBatch(traffic.length);
		// for (i = 0; i < traffic.length; i++)
		// {
		// ps.setInt(1, traffic[i].LinkID);
		// ps.setTimestamp(2, new Timestamp(traffic[i].dateTime));
		// ps.setFloat(3, traffic[i].averageSpeed);
		// ps.setInt(4, traffic[i].Volume);
		// ps.setFloat(5, traffic[i].Occupancy);
		// ps.executeUpdate();
		// }
		// ((oracle.jdbc.OraclePreparedStatement)ps).sendBatch();
		// conn.commit();
		// TiHubCommon.getErrorLog().write("Wrote JEYE data:"+traffic.length);
		// //ps.close();
		// //conn.close();
		// //TiHubDBAccess.closeHIS(conn);
		// //update GUI
		// TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB, System.currentTimeMillis());
		// }
		// catch(SQLException se)
		// {
		// TiHubCommon.getErrorLog().write(se);
		// //se.printStackTrace();
		// //log.info(se.getMessage());
		// //TiHubCommon.getErrorLog().write("TiHubWriteJEYESDataThread.insertJEYEData "+se.toString());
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
		// //e.printStackTrace();
		// //log.info(e.getMessage());
		// //TiHubCommon.getErrorLog().write("TiHubWriteJEYESDataThread.insertJEYEData "+e.toString());
		// }
		// finally
		// {
		// TiHubDBAccess.close(ps);
		// //TiHubDBAccess.close(conn);
		// TiHubDBAccess.closeHIS(conn);
		// }
	}
}