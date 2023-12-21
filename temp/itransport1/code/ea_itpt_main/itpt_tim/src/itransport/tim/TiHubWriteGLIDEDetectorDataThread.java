package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to store GLIDE detector data into the
 * historical database.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */
//import java.util.*;
//import java.sql.*;
//import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.DetectorCountStruct;
import itransport.tim.common.TiHubCommon;
import itransport.tim.db.TiHubDBAccess;

public class TiHubWriteGLIDEDetectorDataThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubWriteGLIDEDetectorDataThread.class);
	
	private TiHubGLIDEDetectorDataObject detObj = null;
	// private static final String
	// GLIDE_DETECTOR_INSERT="INSERT INTO dbo.HIST_GLIDE_DETECTOR_DATA (DATE_TIME,SITE_ID,DET_INFO) VALUES (?,?,?)";
	final private int batchSize = 100;
	private Vector objVector = new Vector();

	public static void main(final String[] argv) {
		final DetectorCountStruct[] temp1 = new DetectorCountStruct[3];
		temp1[0] = new DetectorCountStruct((byte) 1, (byte) 1);
		temp1[1] = new DetectorCountStruct((byte) 2, (byte) 2);
		temp1[2] = new DetectorCountStruct((byte) 3, (byte) 3);
		new TiHubWriteGLIDEDetectorDataThread().start();
	}

	/** default constructor */
	public TiHubWriteGLIDEDetectorDataThread() {
	}

	/** starts this thread */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		while (true) {
			// get GLIDE detector count from the buffer
			this.detObj = (TiHubGLIDEDetectorDataObject) TiHubCommon.getGLIDEDetectorDataList().get();
			// write into database if get enough data
			this.objVector.add(this.detObj);
			if (this.objVector.size() >= this.batchSize) {
				try {
					insertGLIDEDetectorData();
				} catch (final SQLException e) {
					try {
						insertGLIDEDetectorData();
					} catch (final SQLException se) {
						log.error(se);
						// se.printStackTrace();
						// log.info(se.getMessage());
						// TiHubCommon.getErrorLog().write("TiHubWriteGLIDEDetectorData.run " + se.toString());
					}
				} finally {
					// TiHubApp._GLIDEDetectorDataList.remove();
					this.objVector = null;
					this.detObj = null;
					this.objVector = new Vector();
				}
			}
		}
	}

	/** write raw data into the historical database */
	/*
	 * public void insertGLIDEDetectorData() throws SQLException { //structDetVol[] tempObj=null; String
	 * GLIDE_DETECTOR_INSERT="INSERT INTO dbo.HIST_GLIDE_DETECTOR_DATA (DATE_TIME,SITE_ID,DET_INFO) VALUES (?,?,?)";
	 * PreparedStatement ps=null; Connection conn = null; StructDescriptor sdesc = null; ArrayDescriptor adesc = null;
	 * Object[][] det_attr = null; STRUCT[] det = null;
	 * 
	 * try { conn = TiHubDBAccess.getHistConnection(); ps = conn.prepareStatement(GLIDE_DETECTOR_INSERT); sdesc =
	 * StructDescriptor.createDescriptor("DBO.DET_OBJ",conn); adesc =
	 * ArrayDescriptor.createDescriptor("DBO.DET_TBL",conn); int arrLength = 0; for (int i = 0; i <
	 * detObj._siteInfo.length; i++) { arrLength += detObj._siteInfo[i].detInfo.length; } det_attr = new
	 * Object[arrLength][2]; det = new STRUCT[arrLength]; int count = 0; for (int i=0;i<detObj._siteInfo.length;i++) {
	 * for (int j=0;j<detObj._siteInfo[i].detInfo.length;j++) { det_attr[count][0] = new
	 * BigDecimal(detObj._siteInfo[i].detInfo[j].detId); det_attr[count][1] = new
	 * BigDecimal(detObj._siteInfo[i].detInfo[j].detVol); det[count] = new STRUCT(sdesc,conn,det_attr[count]); count++;
	 * } } ARRAY newArray = new ARRAY(adesc,conn,det); ps.setTimestamp(1,new Timestamp(detObj._time));
	 * ps.setInt(2,detObj._siteID); ps.setArray(3,newArray); ps.executeUpdate(); conn.commit();
	 * TiHubCommon.getErrorLog().write("Wrote GLIDE Det Data:"+detObj._siteID); //ps.close(); //conn.close();
	 * //TiHubDBAccess.closeHIS(conn); //update GUI TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB,
	 * System.currentTimeMillis()); } catch(SQLException se) { //se.printStackTrace();
	 * TiHubCommon.getErrorLog().write(se); //log.info(se.getMessage());
	 * //TiHubCommon.getErrorLog().write("TiHubWriteGLIDEDetectorData.insertGLIDEDetectorData "+se.toString()); int
	 * errcode = se.getErrorCode(); if (errcode==TiHubVars.ERRCODE1 || errcode==TiHubVars.ERRCODE2 ||
	 * errcode==TiHubVars.ERRCODE3) { throw se; } else { try { conn.rollback(); } catch(Exception e) {} } }
	 * catch(Exception e) { //e.printStackTrace(); TiHubCommon.getErrorLog().write(e);
	 * //TiHubCommon.getErrorLog().write("TiHubWriteGLIDEDetectorData.insertGLIDEDetectorData "+e.toString()); } finally
	 * { TiHubDBAccess.close(ps); //TiHubDBAccess.close(conn); TiHubDBAccess.closeHIS(conn); sdesc = null; adesc = null;
	 * det_attr = null; det = null; } }
	 */

	/** write GLIDE detector count raw data into i-transport historical database */
	// modified by Wang Dongyun on 20050105 for HIST_GLIDE_DET_DATA to replace nested table
	public void insertGLIDEDetectorData() throws SQLException {
		// structDetVol[] tempObj=null;
		final String GLIDE_DETECTOR_INSERT = "INSERT INTO dbo.HIST_GLIDE_DET_DATA (DATE_TIME,SITE_ID,DET_ID,VOL) VALUES (?,?,?,?)";
		PreparedStatement ps = null;
		Connection conn = null;
		int count = 0;
		final boolean write_flag = false;

		try {
			// if (isWrite())
			// {
			conn = TiHubDBAccess.getHistConnection();
			ps = conn.prepareStatement(GLIDE_DETECTOR_INSERT);

			for (int k = 0; k < this.objVector.size(); k++) {
				this.detObj = (TiHubGLIDEDetectorDataObject) this.objVector.elementAt(k);
				for (int i = 0; i < this.detObj._detInfo.length; i++) {
					ps.setTimestamp(1, new Timestamp(this.detObj._time));
					ps.setInt(2, this.detObj._siteID);
					ps.setInt(3, this.detObj._detInfo[i].detId);
					ps.setInt(4, this.detObj._detInfo[i].detCount);
					ps.executeUpdate();
					count++;
				}
			}
			conn.commit();
			log.info("Wrote GLIDE Det Data:" + count);
			// ps.close();
			// conn.close();
			// TiHubDBAccess.closeHIS(conn);
			// update GUI
			TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB, System.currentTimeMillis());
			// }
		} catch (final SQLException se) {
			// se.printStackTrace();
			log.error(se);
			// log.info(se.getMessage());
			// TiHubCommon.getErrorLog().write("TiHubWriteGLIDEDetectorData.insertGLIDEDetectorData "+se.toString());
			final int errcode = se.getErrorCode();
			if ((errcode == TiHubVars.ERRCODE1) || (errcode == TiHubVars.ERRCODE2) || (errcode == TiHubVars.ERRCODE3)) {
				throw se;
			} else {
				try {
					conn.rollback();
				} catch (final Exception e) {
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubWriteGLIDEDetectorData.insertGLIDEDetectorData "+e.toString());
		} finally {
			TiHubDBAccess.close(ps);
			// TiHubDBAccess.close(conn);
			TiHubDBAccess.closeHIS(conn);
		}
	}

	/** write only if the detector volume is greater than zero */
	// private boolean isWrite()
	// {
	// boolean write_flag = false;
	//    
	// for (int i=0; i<detObj._siteInfo.length; i++)
	// {
	// for (int j=0; j<detObj._siteInfo[i].detInfo.length; j++)
	// {
	// if (detObj._siteInfo[i].detInfo[j].detVol>0)
	// {
	// return true;
	// }
	// }
	// }
	// return write_flag;
	// }
}