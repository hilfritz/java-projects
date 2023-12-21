package itransport.tim.test;

import itransport.ea.EAAdjustedSpeedData;
import itransport.tim.common.TiHubCommon;
import itransport.tim.dem.corba.OIE_DEMImpl;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.log4j.Logger;

public class TiHubFusionEngineAdjSpeedSimulator {
	private static final Logger log = Logger.getLogger(TiHubFusionEngineAdjSpeedSimulator.class);

	/**
	 * @param args
	 *            args[0] = path of tihub.properties (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\data\\tihub.properties)
	 *            args[1] = path of error logs directory (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\error_logs) args[2]
	 *            = path of IR details file (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\data\\error_logs)
	 * 
	 */

	static String eaDataFileName = "";

	public static void main(String[] args) {

		// test adjusted speed data fusion

		setup(args);
		fuseData(eaDataFileName);

	}

	public static void fuseData(String fileName) {

		int linkId;
		short measureType;
		String eqtId = "", detDateStr = "";
		float speed = 0.0f;

		StringTokenizer st;
		DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		long detDate;

		Vector mData = new Vector();
		File file = new File(fileName);
		if (file.exists()) {
			try {
				log.info("Received Adjusted speed");
				BufferedReader br = new BufferedReader(new FileReader(fileName));
				String brLine = br.readLine();

				EAAdjustedSpeedData eaTrafficMeas = null;

				while (brLine != null) {

					// Format of the txt file
					// equipId; linkId; adjustedSpeed; timestamp; measureType;

					st = new StringTokenizer(brLine, ";");
					// equip id
					eqtId = st.nextToken();

					// link id
					linkId = Integer.parseInt(st.nextToken());

					// speed
					speed = Float.parseFloat(st.nextToken());

					// det time
					detDateStr = (String) st.nextToken();
					detDate = ((Date) formatter.parse(detDateStr)).getTime();

					// measure type
					measureType = Short.parseShort(st.nextToken());

					// eaTrafficMeas = new EAAdjustedSpeedData(eqtId, linkId, speed, detDate, measureType);
					eaTrafficMeas = new EAAdjustedSpeedData(eqtId, linkId, measureType, speed, detDate);

					mData.addElement(eaTrafficMeas);
					brLine = br.readLine();
				}
				br.close();

				// delete the file
				file.delete();
				log.info("File " + fileName + " deleted.");

			} catch (Exception e) {
				log.error("Exception in Adjusted Speed Fusion EngineSimulator", e);
			}

			OIE_DEMImpl odImpl = new OIE_DEMImpl();
			odImpl.OD_EA_Adjusted_Speed((EAAdjustedSpeedData[]) mData.toArray(new EAAdjustedSpeedData[0]));
		}
	}

	private static void setup(String[] args) {
		TiHubCommon.setPropertyFile(args[0]);

		eaDataFileName = args[1];

		if (args.length < 2) {
			log.info("Usage: TiHubFusionEngineSimulator tihub_property_file_name EA_traffic_data_test_file_name");
			System.exit(0);
		}
	}

}
