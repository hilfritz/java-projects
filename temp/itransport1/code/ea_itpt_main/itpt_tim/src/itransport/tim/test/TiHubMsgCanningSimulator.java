package itransport.tim.test;

import itransport.structPartialIR;
import itransport.tim.common.TiHubCommon;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.utils.TiHubConstant;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import org.apache.log4j.Logger;

/**
 * @author sylvie.tang
 * 
 */
public class TiHubMsgCanningSimulator {
	private static final Logger log = Logger.getLogger(TiHubMsgCanningSimulator.class);

	/**
	 * @param args
	 *            args[0] = path of tihub.properties (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\data\\tihub.properties)
	 *            args[1] = path of error logs directory (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\error_logs) args[2]
	 *            = path of IR details file (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\data\\error_logs)
	 * 
	 */
	static String[] eaDataFileName;

	public static void main(String[] args) {

		// test message canning

		setup(args);
		canMessage(eaDataFileName);
	}

	public static void canMessage(String[] filesName) {
		String theFileName = "";
		File file = null;
		ArrayList files = new ArrayList();

		for (int i = 0; i < filesName.length; i++) {
			theFileName = filesName[i];
			file = new File(theFileName);
			if (file.exists()) {
				files.add(file);
			}

		}

		OIE_DEMImpl odImpl = new OIE_DEMImpl();
		if (files.size() == 1) {
			file = (File) files.get(0);
			structPartialIR ir = readIRDetails(file.getPath());

			// TiHubCanning.canMsg(ir);

			// call the OIE-DEM intf

			odImpl.OD_Partial_IR_New(ir);

			file.delete();

		} else if (files.size() > 1) {
			List liste = new ArrayList();
			for (int i = 0; i < files.size(); i++) {
				file = (File) files.get(i);
				structPartialIR ir = readIRDetails(file.getPath());
				if (ir != null) {
					liste.add(ir);
				}

				file.delete();
			}

			if (!liste.isEmpty()) {
				// TiHubCanning.canMsg((structPartialIR[]) liste.toArray(new structPartialIR[0]));
				odImpl.OD_Partial_IRList_New((structPartialIR[]) liste.toArray(new structPartialIR[0]));
			}
		}

	}

	private static void setup(String[] args) {

		if (args.length < 2) {
			log.info("Usage: TiHubMsgCanningSimulator tihub_property_file_name Test_IR_file_name1 [Test_IR_file_name2] [Test_IR_file_name3] [Test_IR_file_name4]");
			System.exit(0);
		}
		TiHubCommon.setPropertyFile(args[0]);
		TiHubConstant.readProperties();
		if (args.length == 2) {
			eaDataFileName[0] = args[1];
		} else {
			ArrayList irFiles = new ArrayList();
			for (int i = 1; i < args.length; i++) {
				irFiles.add(args[i]);
			}
			eaDataFileName = (String[]) irFiles.toArray(new String[0]);
		}
	}

	private static structPartialIR readIRDetails(String irFile) {
		FileInputStream fis = null;
		Properties pro = null;

		Date date;
		DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		structPartialIR ir = null;
		int irId = -1;
		int displayLinkId = -1;
		byte type = 0;
		String startTimeStr = "";
		String endTimeStr = "";
		String congtEndDateStr = "";
		long startDate = 0l;
		long endDate = 0l;
		byte dir = 0;

		String roadName = "";
		float upPoint = 0f;
		float dnPoint = 0f;
		String upNodeDesc = "";
		String dnNodeDesc = "";
		int distToUpNode = 0;
		byte locType = 0;
		byte locCode = 0;
		String locDetail = "";
		String laneBlockage = "";
		boolean congtStatus = false;

		boolean simulateFlag = false;
		long congtEndDate = 0l;
		float qEndPoint = 0f;
		String timeOfRemovalStr = "";
		long timeOfRemoval = 0l;
		double startXpoint=0.0d, endXpoint=0.0d, startYpoint=0.0d, endYpoint=0.0d, qEndX = 0.0d, qEndY=0.0d;
		
		String otherSource = "";
		String camID = "";
		double maxQLength = 0.0d, tunnelX = 0.0d, tunnelY = 0.0d;
		String faxComments = "";
		

		try {
			pro = new Properties();
			fis = new FileInputStream(irFile);
			pro.load(fis);
			fis.close();

			if (pro.size() > 0) {
				irId = Integer.parseInt(pro.getProperty("IR_ID"));
				type = Byte.parseByte(pro.getProperty("TYPE"));
				startTimeStr = pro.getProperty("START_TIME");
				endTimeStr = pro.getProperty("END_TIME");
				startDate = 0l;
				endDate = 0l;

				if (!startTimeStr.equals("0")) {
					date = (Date) formatter.parse(startTimeStr);
					startDate = date.getTime();
				}

				if (!endTimeStr.equals("0")) {
					date = (Date) formatter.parse(endTimeStr);
					endDate = date.getTime();
				}

				dir = Byte.parseByte(pro.getProperty("DIR"));

				roadName = pro.getProperty("ROAD_NAME");
				upPoint = Float.parseFloat(pro.getProperty("UP_POINT"));
				dnPoint = Float.parseFloat(pro.getProperty("DN_POINT"));
				upNodeDesc = pro.getProperty("UP_NODE_DESC");
				dnNodeDesc = pro.getProperty("DN_NODE_DESC");
				distToUpNode = Integer.parseInt(pro.getProperty("DIST_TO_UPNODE"));
				locType = Byte.parseByte(pro.getProperty("LOC_TYPE"));
				locCode = Byte.parseByte(pro.getProperty("LOC_CODE"));
				locDetail = pro.getProperty("LOC_DETAIL");
				laneBlockage = pro.getProperty("LANE_BLOCKAGE");
				congtStatus = Boolean.parseBoolean(pro.getProperty("CONGT_STATUS"));
				simulateFlag = Boolean.parseBoolean(pro.getProperty("SIMULATED_FLAG"));

				congtEndDate = 0l;

				congtEndDateStr = pro.getProperty("CONGT_END_TIME");

				if (!congtEndDateStr.equals("0")) {
					date = (Date) formatter.parse(congtEndDateStr);
					congtEndDate = date.getTime();
				}

				qEndPoint = Float.parseFloat(pro.getProperty("Q_END_POINT"));
				timeOfRemovalStr = pro.getProperty("TIME_OF_REMOVAL");
				timeOfRemoval = 0l;

				if (!timeOfRemovalStr.equals("0")) {

					date = (Date) formatter.parse(timeOfRemovalStr);

					timeOfRemoval = date.getTime();
				}

				displayLinkId = Integer.parseInt(pro.getProperty("DISPLAY_LINK_ID"));
			
				startXpoint = Double.parseDouble(pro.getProperty("START_X_COORD"));
				startYpoint= Double.parseDouble(pro.getProperty("START_Y_COORD"));
				endXpoint= Double.parseDouble(pro.getProperty("END_X_COORD"));
				endYpoint= Double.parseDouble(pro.getProperty("END_Y_COORD"));
				qEndX= Double.parseDouble(pro.getProperty("Q_END_X"));
				qEndY= Double.parseDouble(pro.getProperty("Q_END_Y"));
				ir = new structPartialIR(irId, // ir_id,
						(byte) 0, // zone_id,
						type, // type,
						startDate, // start_time,
						endDate, // end_time
						dir, // dir
						roadName, // road_name
						upPoint, // up_point
						dnPoint, // dn_point
						0, // up_link_id
						0,// dn_link_id
						startXpoint, // start_x_coord
						startYpoint, // start_y_coord
						endXpoint, // end_x_coord
						endYpoint, // end_y_coord
						0,// 703018858, // up_node_id
						0,// 704000961, // dn_node_id
						upNodeDesc, // up_node_desc
						dnNodeDesc, // dn_node_desc
						0, // up_site_id
						0, // dn_site_id
						distToUpNode,// dist_to_upnode
						locType, // loc type
						locCode, // loc_code
						locDetail, // loc_detail
						(byte) 2, // veriState
						laneBlockage, // laneBlockage
						(byte) 0, // source
						-1, // cause
						0f, // dist_to_linkUpnode
						congtStatus, // congt_status
						0l, // congt_start_time
						congtEndDate, // congt_end_time,
						qEndPoint, // congt_end_point;
						qEndX, // q_end_x
						qEndY, // q_end_y
						timeOfRemoval, // time of removal
						(byte) 0, // type detail
						0, // fatal_no
						0, // serious_no
						0, // slight_no
						(byte) 0, // visibility
						true, // req_ip
						simulateFlag, // simulate flag
						"Testing", // comments
						System.currentTimeMillis(), // displatch vrs time
						System.currentTimeMillis(), // dispatch ltm time
						displayLinkId, // display_link_id
						1, // nb of veh
						0, // important
						"",
						otherSource,
						camID,
						maxQLength,
						tunnelX,
						tunnelY,
						faxComments
				);
			}
		} catch (ParseException e) {
			log.error("Unable to parse date", e);
		} catch (FileNotFoundException e) {
			log.error("File not found", e);
		} catch (IOException e) {
			log.error("I/O exception", e);
		}

		return ir;
	}

}
