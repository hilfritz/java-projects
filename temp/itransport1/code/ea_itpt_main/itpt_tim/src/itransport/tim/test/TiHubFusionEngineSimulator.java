package itransport.tim.test;

import itransport.EMASTrafficMeasure;
import itransport.ea.EATrafficMeasure;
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

public class TiHubFusionEngineSimulator {
	private static final Logger log = Logger.getLogger(TiHubFusionEngineSimulator.class);

	/**
	 * @param args
	 *            args[0] = path of tihub.properties (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\data\\tihub.properties)
	 *            args[1] = path of error logs directory (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\error_logs) args[2]
	 *            = path of IR details file (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\data\\error_logs)
	 * 
	 */

	static String eaDataFileName = "";

	public static void main(String[] args) {

		// test fusion engine (except adjusted speed)

		setup(args);
		fuseData(eaDataFileName);

	}

	public static void fuseData(String fileName) {

		int linkId, vol;
		String eqtId = "", detDateStr = "";
		short laneId, laneType, measureType, averageOccupancy, classCount1, classCount2, classCount3, classCount4, classCount5;
		float headway = 0.0f, speed = 0.0f;

		StringTokenizer st;
		DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		long detDate;

		Vector mData = new Vector();
		File file = new File(fileName);
		if (file.exists()) {
			try {

				FileReader fReader = new FileReader(fileName);
				BufferedReader br = new BufferedReader(fReader);
				String brLine = br.readLine();

				EATrafficMeasure eaTrafficMeas = null;

				while (brLine != null) {
					// Format of the txt file
					// equipId; linkId; detTime; laneId; laneType;
					// measureType; averageSpeed; averageOccupancy;
					// averageHeadway; volume;
					// classCount1; classCount2; classCount3; classCount4; classCount5;

					st = new StringTokenizer(brLine, ";");
					// equip id
					eqtId = st.nextToken();

					// link id
					linkId = Integer.parseInt(st.nextToken());

					// det time
					detDateStr = (String) st.nextToken();
					detDate = ((Date) formatter.parse(detDateStr)).getTime();

					// lane id
					laneId = Short.parseShort(st.nextToken());

					// lane Type
					laneType = Short.parseShort(st.nextToken());

					// measure type
					measureType = Short.parseShort(st.nextToken());

					// speed
					speed = Float.parseFloat(st.nextToken());

					// occupancy
					averageOccupancy = Short.parseShort(st.nextToken());

					// headway
					headway = Float.parseFloat(st.nextToken());

					// volume
					vol = Integer.parseInt(st.nextToken());

					// class count 1 to 5
					classCount1 = Short.parseShort(st.nextToken());
					classCount2 = Short.parseShort(st.nextToken());
					classCount3 = Short.parseShort(st.nextToken());
					classCount4 = Short.parseShort(st.nextToken());
					classCount5 = Short.parseShort(st.nextToken());

					eaTrafficMeas = new EATrafficMeasure(eqtId, linkId, detDate, laneId, laneType, measureType, speed,
							averageOccupancy, headway, vol, classCount1, classCount2, classCount3, classCount4,
							classCount5);

					mData.addElement(eaTrafficMeas);
					brLine = br.readLine();
				}
				br.close();

				// delete the file

				file.delete();
				log.info("File " + fileName + " deleted.");

			} catch (Exception e) {
				log.error("Exception in FusionEnginesimulator", e);
			}

			OIE_DEMImpl odImpl = new OIE_DEMImpl();
			odImpl.OD_EA_Traffic_Measure((EATrafficMeasure[]) mData.toArray(new EATrafficMeasure[0]));
		}
	}
	
	public static void fuseEMASData(String fileName) {

		int linkId;
		String  detDateStr = "", countingStation="";
		short  speed, headway, flowForAllVehicles, delay, averageVehicleLength, classCount1, classCount2, classCount3, classCount4, classCount5;
		float averageOccupancyRate = 0.0f;

		StringTokenizer st;
		DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		long detDate;

		Vector mData = new Vector();
		File file = new File(fileName);
		if (file.exists()) {
			try {

				FileReader fReader = new FileReader(fileName);
				BufferedReader br = new BufferedReader(fReader);
				String brLine = br.readLine();

				EMASTrafficMeasure emasTrafficMeas = null;
				
	
				while (brLine != null) {
					// Format of the txt file
					// linkId; dateTime; countingStation; FlowForAllVehicles;
					// AverageOccupancyRate; averageSpeed; AverageHeadway;
					// AverageDelay; AverageVehicleLength;
					// classCount1; classCount2; classCount3; classCount4; classCount5;

					st = new StringTokenizer(brLine, ";");
					

					// link id
					linkId = Integer.parseInt(st.nextToken());

					// det time
					detDateStr = (String) st.nextToken();
					detDate = ((Date) formatter.parse(detDateStr)).getTime();

					// counting station id
					countingStation = st.nextToken();

					// FlowForAllVehicles 
					flowForAllVehicles = Short.parseShort(st.nextToken());

					// averageOccupancyRate
					averageOccupancyRate = Float.parseFloat(st.nextToken());

					// speed
					speed =  Short.parseShort(st.nextToken());

				
					// headway
					headway = Short.parseShort(st.nextToken());
					
					// delay
					delay = Short.parseShort(st.nextToken());

					// averageVehicleLength
					averageVehicleLength = Short.parseShort(st.nextToken());

					// class count 1 to 5
					classCount1 = Short.parseShort(st.nextToken());
					classCount2 = Short.parseShort(st.nextToken());
					classCount3 = Short.parseShort(st.nextToken());
					classCount4 = Short.parseShort(st.nextToken());
					classCount5 = Short.parseShort(st.nextToken());

					emasTrafficMeas = new EMASTrafficMeasure( linkId, detDate, countingStation, flowForAllVehicles, averageOccupancyRate, speed,
							headway, delay, averageVehicleLength, classCount1, classCount2, classCount3, classCount4,
							classCount5);

					mData.addElement(emasTrafficMeas);
					brLine = br.readLine();
				}
				br.close();

				// delete the file

				file.delete();
				log.info("File " + fileName + " deleted.");

			} catch (Exception e) {
				log.error("Exception in FusionEnginesimulator", e);
			}

			OIE_DEMImpl odImpl = new OIE_DEMImpl();
			odImpl.OD_EMAS_Traffic_Measure((EMASTrafficMeasure[]) mData.toArray(new EMASTrafficMeasure[0]));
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
