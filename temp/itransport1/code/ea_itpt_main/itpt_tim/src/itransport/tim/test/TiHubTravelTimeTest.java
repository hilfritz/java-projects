package itransport.tim.test;

import itransport.ea.TravelTime;
import itransport.tim.TiHubEaTTSupplier;
import itransport.tim.TiHubEaTravelTimeThread;
import itransport.tim.common.TiHubCommon;
import itransport.tim.dem.corba.OIE_DEMImpl;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

public class TiHubTravelTimeTest {
	private static final Logger log = Logger.getLogger(TiHubTravelTimeTest.class);

	/**
	 * @param args
	 *            args[0] = path of tihub.properties (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\data\\tihub.properties)
	 *            args[1] = path of error logs directory (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\error_logs) args[2]
	 *            = path of IR details file (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\data\\error_logs)
	 * 
	 */

	static String eaDataFileName = "";

	public static void main(String[] args) {
		// test sending EA travel time to dissem
		setup(args);

		log.info("Start TiHubTravelTimeThread");
		new TiHubEaTravelTimeThread().start();

		log.info("Start TiHubTTSupplier");
		new TiHubEaTTSupplier().start();

	}

	public static void checkEaTravelTime(String fileName) {
		BufferedReader br = null;
		String brLine = "";
		StringTokenizer st;
		TravelTime eaTravelTime = null;
		ArrayList listTT = new ArrayList();
		int odId = 0;
		short measureType = 0;
		long timestmp = 0;
		byte travelTime, confidenceLevel;
		String detDateStr = "";
		DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

		File file = new File(fileName);
		if (file.exists()) {
			try {
				listTT.clear();
				br = new BufferedReader(new FileReader(fileName));
				brLine = br.readLine();

				while (brLine != null) {
					// Format of the txt file
					// ODID; traveltime; confidence level; timestamp;

					st = new StringTokenizer(brLine, ";");
					// odId
					odId = Integer.parseInt(st.nextToken());

					// travel time
					travelTime = Byte.parseByte(st.nextToken());

					// confidence lvel
					confidenceLevel = Byte.parseByte(st.nextToken());

					// measure type
					measureType = Short.parseShort(st.nextToken());

					// timestamp
					detDateStr = (String) st.nextToken();
					timestmp = ((Date) formatter.parse(detDateStr)).getTime();

					eaTravelTime = new TravelTime(odId, travelTime, confidenceLevel, measureType, timestmp);

					listTT.add(eaTravelTime);

					brLine = br.readLine();

				}
				br.close();
				// delete the file

				file.delete();
				log.info("File " + fileName + " deleted.");
			} catch (Exception e) {
				log.error(e);
			}

			TravelTime[] ttList = (TravelTime[]) listTT.toArray(new TravelTime[0]);

			// call the OIE-DEM intf
			OIE_DEMImpl oieDemImpl = new OIE_DEMImpl();
			oieDemImpl.OD_EA_TT(ttList);
		}

	}

	private static void setup(String[] args) {
		TiHubCommon.setPropertyFile(args[0]);
		eaDataFileName = args[1];
		if (args.length < 2) {
			log.info("Usage: TiHubTTCalculator tihub_property_file_name");
			System.exit(0);
		}
	}

}
