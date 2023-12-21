package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to store EMAS traffic data into the historical
 * database.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.sql.SQLException;

public class TiHubWriteEMASDataThread implements Runnable {
	// private EMASTrafficMeasure[] traffic = null;
	// private final static String insert_stmt = "INSERT INTO dbo.HIST_EMAS_TRAFFIC_MEASURE ("+
	// "link_id,date_time,vol,occ,speed, headway,delay,veh_length,flow1,flow2,flow3,"+
	// "flow4,flow5) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static void main(final String[] argv) {
		// EMASTrafficMeasure[] temp = new EMASTrafficMeasure[1];
		// temp[0]=new
		// EMASTrafficMeasure(1,System.currentTimeMillis(),"test",(short)1,8.9f,(short)1,(short)1,(short)1,(short)1,(short)1,(short)1,(short)1,(short)1,(short)1);
		// new TiHubWriteEMASDataThread().start();
	}

	/** default constructor */
	public TiHubWriteEMASDataThread() {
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
		// //get EMAS traffic information from the buffer
		// traffic = (EMASTrafficMeasure[])TiHubApp._EMASDataList.get();
		// try
		// {
		// //insert into database
		// insertEMASData();
		// }
		// catch (SQLException e)
		// {
		// try
		// {
		// insertEMASData();
		// }
		// catch (SQLException se)
		// {
		// TiHubCommon.getErrorLog().write(se);
		// //log.info(se.getMessage());
		// //TiHubCommon.getErrorLog().write("TiHubWriteEMASDataThread.run " + se.toString());
		// //se.printStackTrace();
		// }
		// }
		// finally
		// {
		// //TiHubApp._EMASDataList.remove();
		// traffic = null;
		// }
		// }
	}

	/** write EMAS raw data into i-transport historical database */
	public void insertEMASData() throws SQLException {
		// String insert_stmt = "INSERT INTO dbo.HIST_EMAS_TRAFFIC_MEASURE ("+
		// "link_id,date_time,vol,occ,speed, headway,delay,veh_length,flow1,flow2,flow3,"+
		// "flow4,flow5) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
		//
		// Connection conn = null;
		// PreparedStatement ps = null;
		//
		// try
		// {
		// conn = TiHubDBAccess.getHistConnection();
		// if (conn == null)
		// {
		// return;
		// }
		// ps = conn.prepareStatement(insert_stmt);
		// ((OraclePreparedStatement)ps).setExecuteBatch(traffic.length);
		// for (int i = 0; i < traffic.length; i++)
		// {
		// ps.setInt(1, traffic[i].LinkId);
		// ps.setTimestamp(2, new Timestamp(traffic[i].dateTime));
		// ps.setInt(3, traffic[i].FlowForAllVehicles);
		// ps.setFloat(4, traffic[i].AverageOccupancyRate);
		// ps.setInt(5, traffic[i].AverageSpeed);
		// ps.setInt(6, traffic[i].AverageHeadway);
		// ps.setInt(7, traffic[i].AverageDelay);
		// ps.setInt(8, traffic[i].AverageVehicleLength);
		// ps.setInt(9, traffic[i].FlowOfClass1Vehicle);
		// ps.setInt(10, traffic[i].FlowOfClass2Vehicle);
		// ps.setInt(11, traffic[i].FlowOfClass3Vehicle);
		// ps.setInt(12, traffic[i].FlowOfClass4Vehicle);
		// ps.setInt(13, traffic[i].FlowOfClass5Vehicle);
		// ps.executeUpdate();
		// }
		// ((OraclePreparedStatement)ps).sendBatch();
		// conn.commit();
		// TiHubCommon.getErrorLog().write("wrote EMAS Ddata:"+traffic.length);
		// //ps.close();
		// //conn.close();
		// //TiHubDBAccess.closeHIS(conn);
		// //update GUI
		// TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB, System.currentTimeMillis());
		// }
		// catch(SQLException se)
		// {
		// //se.printStackTrace();
		// TiHubCommon.getErrorLog().write(se);
		// //log.info(se.getMessage());
		// //TiHubCommon.getErrorLog().write("TiHubWriteEMASDataThread.insertEMASData "+se.toString());
		// for (int i=0;i<traffic.length;i++)
		// {
		// TiHubCommon.getErrorLog().write(traffic[i].toString());
		// }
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
		// //e.printStackTrace();
		// TiHubCommon.getErrorLog().write(e);
		// //TiHubCommon.getErrorLog().write("TiHubWriteEMASDataThread.insertEMASData "+e.toString());
		// }
		// finally
		// {
		// TiHubDBAccess.close(ps);
		// //TiHubDBAccess.close(conn);
		// TiHubDBAccess.closeHIS(conn);
		// }
	}
}