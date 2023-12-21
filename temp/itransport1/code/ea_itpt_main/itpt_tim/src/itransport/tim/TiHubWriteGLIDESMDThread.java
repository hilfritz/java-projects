package itransport.tim;

/**
 * <p>
 * Title: TI-Hub Application
 * </p>
 * <p>
 * Description: This class is used to store GLIDE System Monitor Data into the historical database. Currently this class
 * is not in use.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author: Wang Dong Yun
 * @version 1.0
 */
// import java.util.*;
// import java.sql.*;

public class TiHubWriteGLIDESMDThread implements Runnable {
	// private TiHubGLIDESMDObject smdObj = null;
	// private static final String
	// GLIDE_SMD_INSERT="INSERT INTO dbo.HIST_GLIDE_SMD (date_time,region_name,ss_no,sp_no,lp_no,cl) VALUES (?,?,?,?,?,?)";
	// private static final String
	// GLIDE_SA_INSERT="INSERT INTO dbo.HIST_GLIDE_SA_DATA (date_time,region_name,link_id,sa_no,sa_v) VALUES (?,?,?,?,?)";
	//  
	// public static void main(String[] argv)
	// {
	// SSSMDStruct[] temp = new SSSMDStruct[2];
	// /*
	// structSAData[] temp1 = new structSAData[3];
	// temp1[0] = new structSAData(1,"A",1,100);
	// temp1[1] = new structSAData(2,"A",1,100);
	// temp1[2] = new structSAData(3,"A",1,100);
	// temp[0]=new structSSData(1,1,1,1,temp1,null);
	// temp[1]=new structSSData(2,2,2,2,temp1,null);
	// new TiHubWriteGLIDESMDThread(System.currentTimeMillis(),"test",temp).start();
	// */
	// }
	//
	// public TiHubWriteGLIDESMDThread()
	// {
	// }
	//
	// /** starts this thread */
	// public void start()
	// {
	// Thread d = new Thread(this);
	// d.start();
	// }
	//  
	public void run() {
		// while(true)
		// {
		// smdObj = (TiHubGLIDESMDObject)TiHubApp._GLIDESMDList.get();
		// try
		// {
		// insertGLIDESMD();
		// }
		// catch (SQLException e)
		// {
		// try
		// {
		// insertGLIDESMD();
		// }
		// catch (SQLException se)
		// {
		// log.info(se.getMessage());
		// TiHubCommon.getErrorLog().write("TiHubWriteGLIDESMDThread.run " + se.toString());
		// }
		// }
		// TiHubApp._GLIDESMDList.remove();
		// smdObj = null;
		// }
	}
	//
	// /** write raw data into the historical database */
	// public void insertGLIDESMD() throws SQLException
	// {
	// //int i=0, x=0, y=-1;
	// //structSAData[] temp_obj=null;
	// PreparedStatement ps=null;
	// Connection conn = null;
	//
	// try
	// {
	// conn = TiHubDBAccess.getHistConnection();
	// ps = conn.prepareStatement(GLIDE_SMD_INSERT);
	// ((OraclePreparedStatement)ps).setExecuteBatch(smdObj._ss_info.length);
	// for (int i = 0; i < smdObj._ss_info.length; i++)
	// {
	// ps.setTimestamp(1,new Timestamp(smdObj._time));
	// ps.setString(2,smdObj._region_name);
	// ps.setInt(3,smdObj._ss_info[i].ssNo);
	// ps.setInt(4,smdObj._ss_info[i].spNo);
	// ps.setInt(5,smdObj._ss_info[i].lpNo);
	// ps.setInt(6,smdObj._ss_info[i].cycleTime);
	// ps.executeUpdate();
	// }
	// ((OraclePreparedStatement)ps).sendBatch();
	// conn.commit();
	// int size = 0;
	// for (int i=0;i<smdObj._ss_info.length;i++)
	// {
	// size += smdObj._ss_info[i].linksaInfo.length;
	// }
	// ps = conn.prepareStatement(GLIDE_SA_INSERT);
	// ((OraclePreparedStatement)ps).setExecuteBatch(size);
	// for (int i=0;i<smdObj._ss_info.length;i++)
	// {
	// for (int j=0;j<smdObj._ss_info[i].linksaInfo.length;j++)
	// {
	// ps.setTimestamp(1,new Timestamp(smdObj._time));
	// ps.setString(2,smdObj._region_name);
	// ps.setInt(3,smdObj._ss_info[i].linksaInfo[j].linkId);
	// ps.setInt(4,smdObj._ss_info[i].linksaInfo[j].saNo);
	// ps.setInt(5,smdObj._ss_info[i].linksaInfo[j].saLevelV);
	// ps.executeUpdate();
	// }
	// }
	// ((OraclePreparedStatement)ps).sendBatch();
	// conn.commit();
	// ps.close();
	// conn.close();
	// //update GUI
	// TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB, System.currentTimeMillis());
	// }
	// catch(SQLException se)
	// {
	// log.info(se.getMessage());
	// TiHubCommon.getErrorLog().write("TiHubWriteGLIDESMDThread.insertGLIDESMD "+se.toString());
	// int errcode = se.getErrorCode();
	// if (errcode==TiHubVars.ERRCODE1 || errcode==TiHubVars.ERRCODE2 || errcode==TiHubVars.ERRCODE3)
	// {
	// throw se;
	// }
	// else
	// {
	// conn.rollback();
	// }
	// }
	// catch(Exception e)
	// {
	// e.printStackTrace();
	// TiHubCommon.getErrorLog().write("TiHubWriteGLIDESMDThread.insertGLIDESMD "+e.toString());
	// }
	// finally
	// {
	// TiHubDBAccess.close(ps);
	// TiHubDBAccess.close(conn);
	// }
	// }
}