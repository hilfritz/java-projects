package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is a TI-Hub socket client that will communicate with
 * a socket server on GIS-ADMIN.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import itransport.structPoint;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.utils.TiHubConstant;
import itransport.tim.visibroker.TiHubVBJUtility;

import java.util.StringTokenizer;

import org.apache.log4j.Logger;

public class TiHubSocket implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubSocket.class);
	
	long sleepTime = 0;

	/** default constructor */
	public TiHubSocket() {
	}

	/** starts this thread */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** process the messages */
	public void run() {
		TiHubSocketWrapper.createSocket();
		while (true) {
			doit();
		}
	}

	/** process the socket message */
	public void doit() {
		// log.info("in doit()");
		if (TiHubSocketWrapper.isReady()) {
			// log.info("in Wrapper ready");
			readIn();
		} else {
			this.sleepTime = TiHubConstant.getSocketClientSleepTime();
			// System.err.println("wait for " + sleepTime + " milli-seconds and re-create again!");
			try {
				Thread.sleep(this.sleepTime);
			} catch (final Exception se) {
				// se.printStackTrace();
				log.error(se);
				// log.info("TiHubSocketWrapper.createSocket "+se.toString());
			}
			TiHubSocketWrapper.createSocket();
		}
	}

	/** read message from the socket */
	private void readIn() {
		final String inLine = TiHubSocketWrapper.readLine();
		if (inLine != null) {
			// log.info(inLine);
			log.info(inLine);
			if (inLine.startsWith("G01")) { // ping message
				replyPingMsg(inLine);
			} else if (inLine.startsWith("G02")) { // ad hoc request
				passAdhocReq(inLine);
			} else if (inLine.startsWith("G03")) { // ack for RIMS GIS update
				passUpdateAck(inLine);
			} else if (inLine.startsWith("G04")) { // ack for JE 3 GIS update
				passJE3UpdateAck(inLine);
			} else if (inLine.startsWith("G05")) { // i-transport GIS map update
				passGISUpdate(inLine);
			} else if (inLine.startsWith("G06")) { // i-transport GIS map compress alert
				passPreCompress(inLine);
			} else if (inLine.startsWith("G07")) { // i-transport GIS map compress notification
				passPostCompress(inLine);
			}
		} else {
			TiHubSocketWrapper.close();
		}
	}

	/** reply ping message */
	private void replyPingMsg(final String str) {
		// log.info("reply ping");
		TiHubSocketWrapper.writeLine("D01" + str.substring(3, str.length()));
		TiHubSocketWrapper.setAfterPing(true);
	}

	/** send Ad hoc request to OIE */
	private void passAdhocReq(final String str) {
		// boolean DO_RIMS_Map_Upload_Ack (in long no_layers, in itransport::StringList layer_name, in
		// itransport::PointList points, in string transmit_date, in octet flag)
		structPoint[] points = null;
		String[] layer_names = null;
		String str_date = null;
		int mIndex1 = 0, mIndex2 = 0;

		try {
			mIndex1 = str.indexOf("UPLOAD_DATE=");
			str_date = str.substring(mIndex1 + 12);
			mIndex1 = str.indexOf("LYR_NAME={");
			if (mIndex1 != -1) // has layer names
			{
				mIndex2 = str.indexOf("}", mIndex1);
				layer_names = getNames(str.substring(mIndex1 + 10, mIndex2));
			} else {
				layer_names = new String[0];
			}
			mIndex1 = str.indexOf("AREA={");
			if (mIndex1 != -1) // has areas
			{
				mIndex2 = str.indexOf("}", mIndex1);
				points = getPoints(str.substring(mIndex1 + 6, mIndex2));
			} else {
				points = new structPoint[0];
			}
			if (TiHubCommonCorba.getOIEServer() == null) {
				TiHubVBJUtility.getOIECorbaServer();
			}
			if (TiHubCommonCorba.getOIEServer() == null) {
				// log.info("get OI Engine CORBA Server not success");
				log.warn("get OI Engine CORBA Server not success");
				OIE_DEMImpl.updateOIECorbaStatus(false);
			} else {
				try {
					// boolean DO_RIMS_Map_Upload_Adhoc_Req (in itransport::PointList points, in itransport::StringList
					// layer_name, in string upload_date);
					log.info("start DO_RIMS_Map_Upload_Adhoc_Req");
					TiHubCommonCorba.getOIEServer().DO_RIMS_Map_Upload_Adhoc_Req(points, layer_names, str_date);
					log.info("end DO_RIMS_Map_Upload_Adhoc_Req");
					// log.info("get OI Engine CORBA Server success");
					OIE_DEMImpl.updateOIECorbaStatus(true);
				} catch (final Exception cf) {
					// cf.printStackTrace();
					log.error(cf);
					TiHubCommonCorba.setOIEServer(null);
					OIE_DEMImpl.updateOIECorbaStatus(false);
					// log.info("TiHubSocket.passAdhocReq (send to OIE) "+cf.toString());
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("TiHubSocket.passAdhocReq "+e.toString());
		} finally {
			points = null;
			layer_names = null;
			str_date = null;
		}
	}

	/** send update ack to OIE */
	private void passUpdateAck(final String str) {
		// G03|MSG_TYPE=1|MODE=1|STATUS=1\n
		int msg_type = 0, mode = 0, status = 0;

		try {
			int mIndex1 = str.indexOf("MSG_TYPE=");
			int mIndex2 = str.indexOf("|", mIndex1);
			msg_type = Integer.parseInt(str.substring(mIndex1 + 9, mIndex2));
			mIndex1 = str.indexOf("MODE=");
			mIndex2 = str.indexOf("|", mIndex1);
			mode = Integer.parseInt(str.substring(mIndex1 + 5, mIndex2));
			mIndex1 = str.indexOf("STATUS=");
			status = Integer.parseInt(str.substring(mIndex1 + 7));
			if (TiHubCommonCorba.getOIEServer() == null) {
				TiHubVBJUtility.getOIECorbaServer();
			}
			if (TiHubCommonCorba.getOIEServer() == null) {
				// log.info("get OI Engine CORBA Server not success");
				log.warn("get OI Engine CORBA Server not success");
				OIE_DEMImpl.updateOIECorbaStatus(false);
			} else {
				try {
					// boolean DO_RIMS_Map_Upload_Ack (in long no_layers, in itransport::StringList layer_name, in
					// itransport::PointList points, in string transmit_date, in octet flag);
					log.info("start DO_RIMS_Map_Upload_Ack");
					TiHubCommonCorba.getOIEServer().DO_RIMS_Map_Upload_Ack(msg_type, mode, status);
					log.info("end DO_RIMS_Map_Upload_Ack");
					// log.info("get OI Engine CORBA Server success");
					OIE_DEMImpl.updateOIECorbaStatus(true);
				} catch (final Exception cf) {
					// cf.printStackTrace();
					log.error(cf);
					TiHubCommonCorba.setOIEServer(null);
					OIE_DEMImpl.updateOIECorbaStatus(false);
					// log.info("TiHubSocket.passUpdateAck (send to OIE) "+cf.toString());
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("TiHubSocket.passUpdateAck "+e.toString());
		}
	}

	/** send J-Eyes III update ack to OIE */
	private void passJE3UpdateAck(final String str) {
		// G04|FLAG=0\n;
		try {
			final int mIndx1 = str.indexOf("FLAG=");
			;
			final byte flag = Byte.parseByte(str.substring(mIndx1 + 5));
			if (TiHubCommonCorba.getOIEServer() == null) {
				TiHubVBJUtility.getOIECorbaServer();
			}
			if (TiHubCommonCorba.getOIEServer() == null) {
				// log.info("get OI Engine CORBA Server not success");
				log.warn("get OI Engine CORBA Server not success");
				OIE_DEMImpl.updateOIECorbaStatus(false);
			} else {
				try {
					// boolean DO_RIMS_Map_Upload_Ack (in long no_layers, in itransport::StringList layer_name, in
					// itransport::PointList points, in string transmit_date, in octet flag);
					log.info("start DO_JE3_Map_Upload_Ack");
					// TiHubCommonCorba.getOIEServer().DO_JE3_Map_Upload_Ack (flag);
					log.info("end DO_JE3_Map_Upload_Ack");
					// log.info("get OI Engine CORBA Server success");
					OIE_DEMImpl.updateOIECorbaStatus(true);
				} catch (final Exception cf) {
					// cf.printStackTrace();
					log.error(cf);
					TiHubCommonCorba.setOIEServer(null);
					OIE_DEMImpl.updateOIECorbaStatus(false);
					// log.info("TiHubSocket.passJE3UpdateAck (send to OIE) "+cf.toString());
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("TiHubSocket.passJE3UpdateAck "+e.toString());
		}
	}

	/** send GID update to OIE */
	private void passGISUpdate(final String str) {
		int type;
		String[] layer_names = null;
		try {
			// G05|UPDATE_TYPE=2|NAME={GIS_VMS_ATTR.lyr,GIS_SOS_ATTR.lyr,GIS_EXPRESSWAY.lyr}|\n
			int mIndex1 = str.indexOf("UPDATE_TYPE=");
			int mIndex2 = str.indexOf("|", mIndex1);
			type = Integer.parseInt(str.substring(mIndex1 + 12, mIndex2));
			mIndex1 = str.indexOf("NAME={");
			mIndex2 = str.indexOf("}", mIndex1);
			layer_names = getNames(str.substring(mIndex1 + 6, mIndex2));
			if (TiHubCommonCorba.getOIEServer() == null) {
				TiHubVBJUtility.getOIECorbaServer();
			}
			if (TiHubCommonCorba.getOIEServer() == null) {
				// log.info("get OI Engine CORBA Server not success");
				log.warn("get OI Engine CORBA Server not success");
				OIE_DEMImpl.updateOIECorbaStatus(false);
			} else {
				try {
					log.info("start DO_Map_Update");
					TiHubCommonCorba.getOIEServer().DO_Map_Update(type, layer_names);
					log.info("end DO_Map_Update");
					// log.info("get OI Engine CORBA Server success");
					OIE_DEMImpl.updateOIECorbaStatus(true);
				} catch (final Exception cf) {
					// cf.printStackTrace();
					log.error(cf);
					TiHubCommonCorba.setOIEServer(null);
					OIE_DEMImpl.updateOIECorbaStatus(false);
					// log.info("TiHubSocket.passGISUpdate (send to OIE) "+cf.toString());
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("TiHubSocket.passGISUpdate "+e.toString());
		} finally {
			layer_names = null;
		}
	}

	/** send pre-compress message to OIE */
	private void passPreCompress(final String str) {
		String[] table_names = null;
		try {
			// G06|TABLE_NAME={gis_vms_attr,gis_sos_attr}\n
			final int mIndex1 = str.indexOf("TABLE_NAME={");
			final int mIndex2 = str.indexOf("}", mIndex1);
			table_names = getNames(str.substring(mIndex1 + 12, mIndex2));
			if (TiHubCommonCorba.getOIEServer() == null) {
				TiHubVBJUtility.getOIECorbaServer();
			}
			if (TiHubCommonCorba.getOIEServer() == null) {
				// log.info("get OI Engine CORBA Server not success");
				log.warn("get OI Engine CORBA Server not success");
				OIE_DEMImpl.updateOIECorbaStatus(false);
			} else {
				try {
					// boolean DO_Map_Update (in long no_layers, in itransport::StringList layer_name, in boolean
					// je3_affected);
					log.info("start DO_GIS_Pre_Compress");
					TiHubCommonCorba.getOIEServer().DO_GIS_Pre_Compress(table_names);
					log.info("end DO_GIS_Pre_Compress");
					// log.info("get OI Engine CORBA Server success");
					OIE_DEMImpl.updateOIECorbaStatus(true);
				} catch (final Exception cf) {
					// cf.printStackTrace();
					log.error(cf);
					TiHubCommonCorba.setOIEServer(null);
					OIE_DEMImpl.updateOIECorbaStatus(false);
					// log.info("TiHubSocket.passPreCompress (send to OIE) "+cf.toString());
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("TiHubSocket.passPreCompress "+e.toString());
		} finally {
			table_names = null;
		}
	}

	/** send post-compress message to OIE */
	private void passPostCompress(final String str) {
		boolean flag = false;
		try {
			// G07|FLAG=0\n
			final int mIndx1 = str.indexOf("FLAG=");
			final int mflag = Integer.parseInt(str.substring(mIndx1 + 5));
			if (mflag == 1) {
				flag = true;
			} else {
				flag = false;
			}
			if (TiHubCommonCorba.getOIEServer() == null) {
				TiHubVBJUtility.getOIECorbaServer();
			}
			if (TiHubCommonCorba.getOIEServer() == null) {
				// log.info("get OI Engine CORBA Server not success");
				log.warn("get OI Engine CORBA Server not success");
				OIE_DEMImpl.updateOIECorbaStatus(false);
			} else {
				try {
					// boolean DO_Map_Update (in long no_layers, in itransport::StringList layer_name, in boolean
					// je3_affected);
					log.info("start DO_GIS_Post_Compress");
					TiHubCommonCorba.getOIEServer().DO_GIS_Post_Compress(flag);
					log.info("end DO_GIS_Post_Compress");
					// log.info("get OI Engine CORBA Server success");
					OIE_DEMImpl.updateOIECorbaStatus(true);
				} catch (final Exception cf) {
					// cf.printStackTrace();
					log.error(cf);
					TiHubCommonCorba.setOIEServer(null);
					OIE_DEMImpl.updateOIECorbaStatus(false);
					// log.info("TiHubSocket.passPostCompress (send to OIE) "+cf.toString());
				}
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("TiHubSocket.passPostCompress "+e.toString());
		}
	}

	/** get names from the string of names */
	private String[] getNames(final String str) {
		StringTokenizer st = null;
		String[] names = null;

		try {
			st = new StringTokenizer(str, ",");
			final int size = st.countTokens();
			names = new String[size];
			for (int i = 0; i < size; i++) {
				names[i] = st.nextToken();
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("TiHubSocket.getNames "+e.toString());
		}
		st = null;
		return names;
	}

	/** get points from the string of points */
	private structPoint[] getPoints(final String str) {
		String temp_str1 = null, temp_str2 = null;
		StringTokenizer st = null;
		structPoint[] points = null;
		try {

			st = new StringTokenizer(str, ",");
			int no_points = 0;
			while (st.hasMoreTokens()) {
				no_points++;
				st.nextToken();
			}
			no_points = no_points / 2;
			points = new structPoint[no_points];
			st = new StringTokenizer(str + ",", "),");
			int i = 0;
			while (st.hasMoreElements()) {
				temp_str1 = st.nextToken().substring(1);
				temp_str2 = st.nextToken();
				points[i++] = new structPoint(Double.parseDouble(temp_str1), Double.parseDouble(temp_str2));
			}
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// log.info("TiHubSocket.getPoints "+e.toString());
		}
		temp_str1 = null;
		temp_str2 = null;
		st = null;
		return points;
	}
}