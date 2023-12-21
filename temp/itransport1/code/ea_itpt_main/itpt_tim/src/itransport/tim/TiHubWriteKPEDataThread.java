package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to store KPE traffic data into the historical
 * database. This is for KPE system.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.sql.SQLException;

import itransport.KPEMCETrafficMeasure;

public class TiHubWriteKPEDataThread implements Runnable {
	private final KPEMCETrafficMeasure[] traffic = null;

	public static void main(final String[] argv) {
		// KPETrafficMeasure[] temp = new KPETrafficMeasure[1];
		// temp[0]=new
		// KPETrafficMeasure(System.currentTimeMillis(),1,"test",(short)1,8.9f,(short)1,(short)1,(short)1,(short)1,(short)1,(short)1,(short)1,(short)1,(short)1);
		// new TiHubWriteKPEDataThread().start();
	}

	/** deafult constructor */
	public TiHubWriteKPEDataThread() {
	}

	/** starts this thread */
	public void start() {
		// Thread d = new Thread(this);
		// d.start();
	}

	/** main proces of the thread */
	public void run() {
		// while(true)
		// {
		// //get KPE traffic data from the buffer
		// traffic = (KPETrafficMeasure[])TiHubApp._KPEDataList.get();
		// //write into database
		// try
		// {
		// insertKPEData();
		// }
		// catch (SQLException e)
		// {
		// try
		// {
		// insertKPEData();
		// }
		// catch (SQLException se)
		// {
		// TiHubCommon.getErrorLog().write(se);
		// }
		// }
		// finally
		// {
		// traffic = null;
		// }
		// }
	}

	/** write KPE raw data into i-transport historical database */
	public void insertKPEData() throws SQLException {
		// String insert_stmt = "INSERT INTO dbo.HIST_KPE_TRAFFIC_MEASURE ("+
		// "link_id,date_time,vol,occ,speed, headway,flow1,flow2,flow3,"+
		// "flow4,flow5) VALUES (?,?,?,?,?,?,,?,?,?,?,?)";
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
		// ps.setInt(1, traffic[i].linkID);
		// ps.setTimestamp(2, new Timestamp(traffic[i].dateTime));
		// if (traffic[i].vol<99999)
		// {
		// ps.setInt(3, traffic[i].vol);
		// }
		// else
		// {
		// ps.setNull(3,java.sql.Types.INTEGER);
		// }
		// if (traffic[i].occ<9999)
		// {
		// ps.setFloat(4, traffic[i].occ);
		// }
		// else
		// {
		// ps.setNull(4,java.sql.Types.INTEGER);
		// }
		// if (traffic[i].speed<999)
		// {
		// ps.setInt(5, traffic[i].speed);
		// }
		// else
		// {
		// ps.setNull(5,java.sql.Types.INTEGER);
		// }
		// if (traffic[i].headway<999)
		// {
		// ps.setInt(6, traffic[i].headway);
		// }
		// else
		// {
		// ps.setNull(6,java.sql.Types.INTEGER);
		// }
		// if (traffic[i].vol1<99999)
		// {
		// ps.setInt(7, traffic[i].vol1);
		// }
		// else
		// {
		// ps.setNull(7,java.sql.Types.INTEGER);
		// }
		// if (traffic[i].vol2<99999)
		// {
		// ps.setInt(8, traffic[i].vol2);
		// }
		// else
		// {
		// ps.setNull(8,java.sql.Types.INTEGER);
		// }
		// if (traffic[i].vol3<99999)
		// {
		// ps.setInt(9, traffic[i].vol3);
		// }
		// else
		// {
		// ps.setNull(9,java.sql.Types.INTEGER);
		// }
		// if (traffic[i].vol4<99999)
		// {
		// ps.setInt(10, traffic[i].vol4);
		// }
		// else
		// {
		// ps.setNull(10,java.sql.Types.INTEGER);
		// }
		// if (traffic[i].vol5<99999)
		// {
		// ps.setInt(11, traffic[i].vol5);
		// }
		// else
		// {
		// ps.setNull(11,java.sql.Types.INTEGER);
		// }
		//        
		// ps.executeUpdate();
		// }
		// ((OraclePreparedStatement)ps).sendBatch();
		// conn.commit();
		// TiHubCommon.getErrorLog().write("wrote KPE Ddata:"+traffic.length);
		// TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB, System.currentTimeMillis());
		// }
		// catch(SQLException se)
		// {
		// TiHubCommon.getErrorLog().write(se);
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
		// TiHubCommon.getErrorLog().write(e);
		// }
		// finally
		// {
		// TiHubDBAccess.close(ps);
		// TiHubDBAccess.closeHIS(conn);
		// }
	}
}