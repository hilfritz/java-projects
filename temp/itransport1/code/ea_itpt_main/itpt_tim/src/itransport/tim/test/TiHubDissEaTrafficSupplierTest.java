package itransport.tim.test;

import itransport.ea.EATrafficMeasure;
import itransport.tim.TiHubDISSEaTrafficSupplier;
import itransport.tim.common.TiHubCommon;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.utils.TiHubConstant;

import java.io.BufferedReader;
import java.io.FileReader;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

public class TiHubDissEaTrafficSupplierTest {
	private static final Logger log = Logger.getLogger(TiHubDissEaTrafficSupplierTest.class);

	/**
	 * @param args
	 *            args[0] = path of tihub.properties (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\data\\tihub.properties)
	 *            args[1] = path of error logs directory (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\error_logs) args[2]
	 *            = path of IR details file (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\data\\error_logs)
	 * 
	 */

	static String eaDataFileName = "";

	public static void main(String[] args) {

		// test sending EA traffic measures to Dissem

		setup(args);

		log.info("Start TiHubDISSEaTrafficSupplier");
		int delay = TiHubConstant.getDelay(TiHubConstant.getEaDataDisseminateInterval());
		new TiHubDISSEaTrafficSupplier(delay).start();

		BufferedReader br = null;
		String brLine = "";
		StringTokenizer st;
		ArrayList listTT = new ArrayList();
		String eqtId = "";
		int linkId = 0, volume;
		short measureType = 0, laneId, laneType, averageOccupancy, classCount1, classCount2, classCount3, classCount4, classCount5;
		float averageSpeed, averageHeadway;
		long timestmp = 0;
		String detDateStr = "";
		DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

		try {
			br = new BufferedReader(new FileReader(eaDataFileName));
			brLine = br.readLine();
			EATrafficMeasure eaTraffMeasure = null;
			while (brLine != null) {
				// Format of the txt file
				// eqtId; linkId; detTime; lane Id; lane type; measure type; average speed; average occupancy; average
				// headway; volume; class 1 to 5

				st = new StringTokenizer(brLine, ";");
				// eqtId
				eqtId = st.nextToken();

				// link id
				linkId = Integer.parseInt(st.nextToken());

				// detTime
				// timestamp
				detDateStr = (String) st.nextToken();
				timestmp = ((Date) formatter.parse(detDateStr)).getTime();

				// laneId
				laneId = Short.parseShort(st.nextToken());

				// laneType
				laneType = Short.parseShort(st.nextToken());

				// measureType
				measureType = Short.parseShort(st.nextToken());

				// average speed
				averageSpeed = Float.parseFloat(st.nextToken());

				// average occupancy
				averageOccupancy = Short.parseShort(st.nextToken());

				// averageHeadway
				averageHeadway = Float.parseFloat(st.nextToken());

				// volume
				volume = Integer.parseInt(st.nextToken());

				// class count 1 to 5
				classCount1 = Short.parseShort(st.nextToken());
				classCount2 = Short.parseShort(st.nextToken());
				classCount3 = Short.parseShort(st.nextToken());
				classCount4 = Short.parseShort(st.nextToken());
				classCount5 = Short.parseShort(st.nextToken());

				eaTraffMeasure = new EATrafficMeasure(eqtId, linkId, timestmp, laneId, laneType, measureType,
						averageSpeed, averageOccupancy, averageHeadway, volume, classCount1, classCount2, classCount3,
						classCount4, classCount5);

				listTT.add(eaTraffMeasure);

				brLine = br.readLine();

			}
			br.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			log.error(e);
		}

		EATrafficMeasure[] traffic = (EATrafficMeasure[]) listTT.toArray(new EATrafficMeasure[0]);

		// call the OIE-DEM intf

		OIE_DEMImpl odImpl = new OIE_DEMImpl();
		odImpl.OD_EA_Traffic_Measure(traffic);

	}

	private static void setup(String[] args) {
		TiHubCommon.setPropertyFile(args[0]);
		eaDataFileName = args[1];
		if (args.length < 1) {
			log.info("Usage: TiHubTTCalculator tihub_property_file_name");
			System.exit(0);
		}
	}

}
