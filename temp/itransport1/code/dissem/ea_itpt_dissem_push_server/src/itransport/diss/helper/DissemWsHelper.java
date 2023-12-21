package itransport.diss.helper;

import itransport.diss.data.FullGraphicVMSMsg;
import itransport.diss.intf.db.MySqlDAO;
import itransport.diss.logic.DelayForFtpToComplete;
import itransport.diss.logic.LogPushFailures;
import itransport.diss.util.ConfigReader;
import itransport.ws.FileWrapper;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

import javax.activation.DataHandler;
import javax.activation.FileDataSource;
import javax.mail.util.ByteArrayDataSource;

import org.apache.axis2.context.MessageContext;
import org.apache.log4j.Logger;

public class DissemWsHelper {
	private static Logger log = Logger.getLogger(DissemWsHelper.class);

	private static final String KPE_IMAGES_PATH = ConfigReader
			.getStaticImagesKpePath();
	private static final String EMAS_IMAGES_PATH = ConfigReader
			.getStaticImagesEmasPath();
	private static final String STATIC_FILES_PATH = ConfigReader
			.getStaticFilesPath();
	private static final String STATIC_ERP_FILES_PATH = ConfigReader
			.getStaticFileErpPath();

	// List file that contains the filename of the latest static images
	private static final String KPE_IMAGES_LIST_FILE = ConfigReader
			.getStaticImagesKpeList();
	private static final String EMAS_IMAGES_LIST_FILE = ConfigReader
			.getStaticImagesEmasList();

	// Image IDs for KPE
	private static HashMap<String, String> kpeImages = new HashMap<String, String>();

	// This stores the file location mapping of the static images and files
	private static HashMap<String, String> staticImageFilesMapping = new HashMap<String, String>();
	private static final SimpleDateFormat DATE_FORMATTER = new SimpleDateFormat(
			"yyyyMMddHHmmss");
	// Static Constructor to initialize HashMap
	static {
		try {
			kpeImages = MySqlDAO.initKpeImages();
		} catch (Exception e) {
			log.error("Error initializing the kpeImages HashMap");
			e.printStackTrace();
		}
		
		try {
			staticImageFilesMapping = MySqlDAO.initStaticImageFilesMapping();
		} catch (Exception e) {
			log.error("Error initializing the StaticImageFilesMapping HashMap");
			e.printStackTrace();
		}
		
		// KPE Image IDs
		/*kpeImages.put("1001", "1001");
		kpeImages.put("1002", "1002");
		kpeImages.put("1003", "1003");
		kpeImages.put("1004", "1004");
		kpeImages.put("1005", "1005");
		kpeImages.put("1006", "1006");*/

		/**
		 * WangDa added for MCE version MCE Static Images
		 */
		/*kpeImages.put("1501", "1501");
		kpeImages.put("1502", "1502");
		kpeImages.put("1503", "1503");
		kpeImages.put("1504", "1504");*/

		// KPE Static Images
		/*staticImageFilesMapping.put("IMAGE_1001", KPE_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_1002", KPE_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_1003", KPE_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_1004", KPE_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_1005", KPE_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_1006", KPE_IMAGES_PATH);*/
		
		/**
		 * WangDa added for MCE version MCE Static Images
		 */
		/*staticImageFilesMapping.put("IMAGE_1501", KPE_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_1502", KPE_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_1503", KPE_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_1504", KPE_IMAGES_PATH);*/

		// EMAS Static Images
		
		/*staticImageFilesMapping.put("IMAGE_1701", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_1702", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_1703", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_1705", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_2701", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_2702", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_2703", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_2704", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_2705", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_3793", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_3795", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_3796", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_3797", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_3798", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_3799", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_4701", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_4702", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_4703", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_4704", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_4706", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_4708", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_4710", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_4712", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_4713", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_4798", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_4799", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_5794", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_5795", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_5797", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_5798", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_5799", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_6701", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_6703", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_6704", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_6705", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_6706", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_6708", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_7791", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_7796", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_7798", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_8701", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_9701", EMAS_IMAGES_PATH);
		staticImageFilesMapping.put("IMAGE_9703", EMAS_IMAGES_PATH);*/
		 
		// Static Files
		staticImageFilesMapping.put("STATIC_newNodeId.txt", STATIC_FILES_PATH
				+ "newNodeId.txt");
		staticImageFilesMapping.put("STATIC_ptz_1.txt", STATIC_FILES_PATH
				+ "ptz_1.txt");
		staticImageFilesMapping.put("STATIC_roadltasegment.txt",
				STATIC_FILES_PATH + "roadltasegment.txt");
		staticImageFilesMapping.put("STATIC_ROAD_LTA_SEGMENT.txt",
				STATIC_FILES_PATH + "ROAD_LTA_SEGMENT.txt");
		staticImageFilesMapping.put("STATIC_VMS.xls", STATIC_FILES_PATH
				+ "VMS.xls");
		staticImageFilesMapping.put(
				"STATIC_ROAD_LTA_SEGMENT_START_END_NODE.txt", STATIC_FILES_PATH
						+ "ROAD_LTA_SEGMENT_START_END_NODE.txt");

		// Static ERP Files
		staticImageFilesMapping.put("STATIC_erpgantry.xls", STATIC_FILES_PATH
				+ "erpgantry.xls");
		staticImageFilesMapping.put("STATIC_erpscheme.txt",
				STATIC_ERP_FILES_PATH + "erpscheme.txt");
	}

	/*
	 * Helper method to populate FileWrapper with file content and filename
	 */
	public static FileWrapper getFile(String filename, String username)
			throws Exception {
		FileDataSource dataSource = new FileDataSource(getFileLocation(
				filename, username));
		DataHandler fileDataHandler = new DataHandler(dataSource);

		// Put inside wrapper which will preserve the filename
		FileWrapper fileWrapper = new FileWrapper();
		fileWrapper.setFile(fileDataHandler);
		fileWrapper.setFilename(dataSource.getName());

		return fileWrapper;
	}

	/**
	 * Helper method to populate FileWrapper from byte array
	 * 
	 * @param result
	 * @return
	 * @throws Exception
	 */
	public static FileWrapper getImageVMSFile(FullGraphicVMSMsg result)
			throws Exception {

		FileWrapper fileWrapper = new FileWrapper();

		ByteArrayDataSource dataSource = new ByteArrayDataSource(
				result.getMsg(), "image/bmp");
		DataHandler fileDataHandler = new DataHandler(dataSource);

		// Put inside wrapper which will preserve the filename
		fileWrapper.setFile(fileDataHandler);
		fileWrapper.setFilename("FGVMS_" + result.getEquipID() + "_"
				+ getTimeStamp(result.getDate()) + ".bmp");

		return fileWrapper;
	}

	/**
	 * Format date information
	 * 
	 * @author WangDa
	 * @param date
	 * @return
	 */
	public static String getTimeStamp(Date date) {
		return DATE_FORMATTER.format(date);
	}

	/*
	 * Pass in the filename, the full file path plus filename will be returned
	 */
	private static String getFileLocation(String filename, String username)
			throws Exception {
		Date currentDate = new Date();

		String fileLocation = staticImageFilesMapping.get(filename);

		if (fileLocation == null) {
			log.error("Unable to retrieve filelocation for: " + filename);
			return null;
		} else {

			// Need to locate the latest static images
			if (filename.startsWith("IMAGE_")) {
				fileLocation += locateLatestStaticImages(getImageId(filename));
				DelayForFtpToComplete.wait(fileLocation, currentDate, username);
			}

			return fileLocation;
		}
	}

	/*
	 * This method is used to locate image id
	 */
	private static String getImageId(String filename) {
		String[] results = filename.split("_");

		// If able to split the filename to 2 parts and
		// 2nd part have 4 or more characters,
		// return image id that consist of 2nd part
		if (results.length == 2 && results[1].length() >= 4) {
			return results[1];
		} else {
			// Cannot find imageId
			return null;
		}

	}

	/*
	 * This method is to locate the latest static images
	 */
	private static String locateLatestStaticImages(String imageId)
			throws Exception {

		BufferedReader reader = null;
		try {
			// Determine whether image is KPE or EMAS
			if (isKPEImage(imageId)) {
				// KPE image
				reader = new BufferedReader(
						new FileReader(KPE_IMAGES_LIST_FILE));
			} else {
				// EMAS image
				reader = new BufferedReader(new FileReader(
						EMAS_IMAGES_LIST_FILE));
			}

			String buffer = null;
			while ((buffer = reader.readLine()) != null) {
				if (isStaticImageIdMatch(buffer, imageId)) {
					return buffer;
				}
			}

			throw new FileNotFoundException(
					"Cannot find the latest image for: " + imageId);
		} finally {
			if (reader != null) {
				try {
					reader.close();
				} catch (Exception e) {
				}
			}
		}
	}

	public static HashMap<String, String> getLatestImageFilenames()
			throws Exception {
		HashMap<String, String> result = new HashMap<String, String>();
		BufferedReader kpeReader = null;
		BufferedReader emasReader = null;

		try {
			kpeReader = new BufferedReader(new FileReader(KPE_IMAGES_LIST_FILE));
			emasReader = new BufferedReader(new FileReader(
					EMAS_IMAGES_LIST_FILE));

			String buffer = null;
			while ((buffer = kpeReader.readLine()) != null) {
				if (buffer.trim().length() > 0) {
					result.put(buffer.substring(0, buffer.length() - 8), buffer);
				}
			}

			while ((buffer = emasReader.readLine()) != null) {
				if (buffer.trim().length() > 0) {
					result.put(buffer.substring(0, buffer.length() - 8), buffer);
				}
			}
		} finally {
			if (kpeReader != null) {
				try {
					kpeReader.close();
				} catch (Exception e) {
				}
			}

			if (emasReader != null) {
				try {
					emasReader.close();
				} catch (Exception e) {
				}
			}
		}

		return result;
	}

	private static boolean isKPEImage(String imageId) {
		return kpeImages.containsKey(imageId);
	}

	private static boolean isStaticImageIdMatch(String imageId, String startWith) {
		return imageId.startsWith(startWith);
	}

	public static String getClientIpAddress() {
		MessageContext inMessageContext = MessageContext
				.getCurrentMessageContext();
		String ip = (String) inMessageContext.getProperty("REMOTE_ADDR");
		return ip;
	}

	public static boolean isAllowedToAccessWebService(String username,
			String password, String trafficData) {
		String ipAddr = getClientIpAddress();

		if (MySqlDAO.isAllowedToDownload(username, password, trafficData)) {
			return true;
		} else {
			LogPushFailures.logAccessDeniedForWebServices(ipAddr, username,
					trafficData);
			return false;
		}

	}

	public static boolean isAllowedToPush(String username, String password,
			String trafficData) {
		String ipAddr = getClientIpAddress();

		if (MySqlDAO.isAllowedToPush(username, password, ipAddr, trafficData)) {
			return true;
		} else {
			LogPushFailures.logAccessDeniedForTriggerPush(ipAddr, username,
					trafficData);
			return false;
		}

	}

	public static boolean isAllowedToLoginKeepAlive(String username,
			boolean isLogin) {
		String ipAddr = getClientIpAddress();

		if (MySqlDAO.isAllowedToLogin(username)) {
			return true;
		} else {
			if (isLogin) {
				LogPushFailures.logAccessDeniedForLogin(ipAddr, username);
			} else {
				LogPushFailures.logAccessDeniedForKeepAlive(ipAddr, username);
			}
			return false;
		}
	}
}
