package itransport.tim.test;

import itransport.ea.CMSInfo;
import itransport.tim.TiHubDISSPgsCmsSupplier;
import itransport.tim.common.TiHubCommon;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.utils.TiHubConstant;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

public class TiHubDissPgsCmsTest {
	private static final Logger log = Logger.getLogger(TiHubDissPgsCmsTest.class);

	/**
	 * @param args
	 *            args[0] = path of tihub.properties (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\data\\tihub.properties)
	 *            args[1] = path of error logs directory (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\error_logs) args[2]
	 *            = path of IR details file (e.g. C:\\Workspace\\RP147\\ea_itpt_common\\data\\error_logs)
	 * 
	 */

	static String eaDataFileName = "";

	public static void main(String[] args) {

		// test sending PGS info to Dissem

		setup(args);
		checkPgsInfo(eaDataFileName);
		int delay = TiHubConstant.getDelay(TiHubConstant.getPgsInterval());
		new TiHubDISSPgsCmsSupplier(delay).start();

	}

	public static void checkPgsInfo(String fileName) {

		BufferedReader br = null;
		String brLine = "";
		StringTokenizer st;
		ArrayList listTT = new ArrayList();
		int capacity = 0, availableLots = 0;

		String cmsId = "";
		long timestmp = 0;

		String detDateStr = "";
		DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		CMSInfo cmsInfo = null;

		File file = new File(fileName);
		if (file.exists()) {
			try {
				listTT.clear();
				br = new BufferedReader(new FileReader(fileName));
				brLine = br.readLine();

				while (brLine != null) {
					// Format of the txt file
					// cmsID; capacity; avaiLots; detTime;

					st = new StringTokenizer(brLine, ";");
					// cmsId
					cmsId = st.nextToken();

					// capacity
					capacity = Integer.parseInt(st.nextToken());

					// available lots
					availableLots = Integer.parseInt(st.nextToken());

					// timestamp
					detDateStr = (String) st.nextToken();
					timestmp = ((Date) formatter.parse(detDateStr)).getTime();

					cmsInfo = new CMSInfo(cmsId, capacity, availableLots, timestmp);

					listTT.add(cmsInfo);

					brLine = br.readLine();

				}
				br.close();
				// delete the file

				file.delete();
				log.info("File " + fileName + " deleted.");

			} catch (Exception e) {
				log.error("Exception in FusionEnginesimulator", e);
			}

			CMSInfo[] cmsList = (CMSInfo[]) listTT.toArray(new CMSInfo[0]);

			// call the OIE-DEM intf
			OIE_DEMImpl oieDemImpl = new OIE_DEMImpl();
			oieDemImpl.OD_CMS(cmsList);
		}

	}

	private static void setup(String[] args) {
		TiHubCommon.setPropertyFile(args[0]);
		eaDataFileName = args[1];
		TiHubCommon.initPgsAreas();
		if (args.length < 2) {
			log.info("Usage: TiHubPgsCms tihub_property_file_name");
			System.exit(0);
		}
	}

}
