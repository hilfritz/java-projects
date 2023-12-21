package itransport.tim.diss.sysaw;

import java.util.ArrayList;

public class DissemServices {
	private static final String	SERVICE_NAME_PULL		= "PULL";
	private static final String	SERVICE_NAME_PUSH		= "PUSH";
	private static final String	SERVICE_NAME_TMC		= "TMC";
	private static final String	SERVICE_NAME_TPEG		= "TPEG";
	private static final String	DATA_TYPE_CAMERA_ID		= "CAMERA_ID";
	private static final String	DATA_TYPE_STATIC_FILE	= "STATIC_FILE";
	private static final String	DATA_TYPE_DATA_TYPE		= "DATA_TYPE";

	public static boolean retrievePullServicesConfiguration(ArrayList<String> dataTypes, ArrayList<String> cameraIds,
															ArrayList<String> staticFiles) {
		boolean result = false;

		try {
			dataTypes.addAll(retrieveConfigurationFromDatabase(DATA_TYPE_DATA_TYPE, SERVICE_NAME_PULL));
			cameraIds.addAll(retrieveConfigurationFromDatabase(DATA_TYPE_CAMERA_ID, SERVICE_NAME_PULL));
			staticFiles.addAll(retrieveConfigurationFromDatabase(DATA_TYPE_STATIC_FILE, SERVICE_NAME_PULL));

			result = true;
		} catch (Exception ex) {
			System.out.println("Error in retrievePullServicesConfiguration");
			ex.printStackTrace();

			result = false;
			dataTypes.clear();
			cameraIds.clear();
			staticFiles.clear();
		}

		return result;
	}

	public static boolean retrievePushServicesConfiguration(ArrayList<String> dataTypes, ArrayList<String> cameraIds,
															ArrayList<String> staticFiles) {
		boolean result = false;

		try {
			dataTypes.addAll(retrieveConfigurationFromDatabase(DATA_TYPE_DATA_TYPE, SERVICE_NAME_PUSH));
			cameraIds.addAll(retrieveConfigurationFromDatabase(DATA_TYPE_CAMERA_ID, SERVICE_NAME_PUSH));
			staticFiles.addAll(retrieveConfigurationFromDatabase(DATA_TYPE_STATIC_FILE, SERVICE_NAME_PUSH));

			result = true;
		} catch (Exception ex) {
			System.out.println("Error in retrievePushServicesConfiguration");
			ex.printStackTrace();

			result = false;
			dataTypes.clear();
			cameraIds.clear();
			staticFiles.clear();
		}

		return result;
	}

	public static boolean retrieveTmcServicesConfiguration(ArrayList<String> dataTypes) {
		boolean result = false;

		try {
			dataTypes.addAll(retrieveConfigurationFromDatabase(DATA_TYPE_DATA_TYPE, SERVICE_NAME_TMC));

			result = true;
		} catch (Exception ex) {
			System.out.println("Error in retrieveTmcServicesConfiguration");
			ex.printStackTrace();

			result = false;
			dataTypes.clear();
		}

		return result;
	}

	public static boolean retrieveTpegServicesConfiguration(ArrayList<String> dataTypes) {
		boolean result = false;

		try {
			dataTypes.addAll(retrieveConfigurationFromDatabase(DATA_TYPE_DATA_TYPE, SERVICE_NAME_TPEG));

			result = true;
		} catch (Exception ex) {
			System.out.println("Error in retrieveTpegServicesConfiguration");
			ex.printStackTrace();

			result = false;
			dataTypes.clear();
		}

		return result;
	}

	private static ArrayList<String>
			retrieveConfigurationFromDatabase(String dataType, String serviceName) throws Exception {
		return DissemDbDao.getDissemServicesConfiguration(dataType, serviceName);
	}
}
