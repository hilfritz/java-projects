package itransport;

import itransport.oim.intf.kpe.util.BeanFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;

import ITransportKPE.IncidentData;
import ITransportKPE.PartnerData;

public class IR_Tester implements Runnable {
	private final static Logger log = Logger.getLogger(IR_Tester.class);

	private static final IR_Tester instance = new IR_Tester();
	private static final String FILENAME = "/usr/local/itransport/KPE_IR.txt";

	private IR_Tester() {
		Thread thread = new Thread(this);
		thread.setDaemon(true);
		thread.start();
	}

	public static IR_Tester getInstance() {
		return instance;
	}

	@Override
	public void run() {
		while (true) {
			try {
				Thread.sleep(5 * 1000);

				File file = new File(FILENAME);
				file.createNewFile();

				FileInputStream propFile = new FileInputStream(file);
				Properties prop = new Properties();
				prop.load(propFile);
				propFile.close();

				FileOutputStream clearFile = new FileOutputStream(file);
				IncidentData incident = handleFile(prop, clearFile);
				clearFile.close();

				if(incident != null) {
					BeanFactory.getProcessor().process(incident);
				}
			} catch (Exception ex) {
				log.error("Error in IR_Tester!", ex);
			}
		}
	}

	private IncidentData handleFile(Properties prop, FileOutputStream clearFile)
			throws IOException {
		String incidentID = prop.getProperty("incidentID", "");
		prop.setProperty("incidentID", "");

		String cameraID = prop.getProperty("cameraID", "");
		prop.setProperty("cameraID", "Not available");

		String cause = prop.getProperty("cause", "");
		prop.setProperty("cause", "0");

		String causeSource = prop.getProperty("causeSource", "");
		prop.setProperty("causeSource", "0");

		String comments = prop.getProperty("comments", "");
		prop.setProperty("comments", "");

		String congEndDateTime = prop.getProperty("congEndDateTime", "");
		prop.setProperty("congEndDateTime", "0");

		String congStartDateTime = prop.getProperty("congStartDateTime", "");
		prop.setProperty("congStartDateTime", "0");

		String congStatus = prop.getProperty("congStatus", "");
		prop.setProperty("congStatus", "false");

		String direction = prop.getProperty("direction", "");
		prop.setProperty("direction", "1");

		String endDateTime = prop.getProperty("endDateTime", "");
		prop.setProperty("endDateTime", "0");

		String incidentType = prop.getProperty("incidentType", "");
		prop.setProperty("incidentType", "8");

		String laneBlockage = prop.getProperty("laneBlockage", "");
		prop.setProperty("laneBlockage", "09999999921");

		String locationCode = prop.getProperty("locationCode", "");
		prop.setProperty("locationCode", "0");

		String locationType = prop.getProperty("locationType", "");
		prop.setProperty("locationType", "1");

		String locationDetail = prop.getProperty("locationDetail", "");
		prop.setProperty("locationDetail", "");

		String roadName = prop.getProperty("roadName", "");
		prop.setProperty("roadName", "KPE");
		
		String upPoint = prop.getProperty("upPoint", "");
		prop.setProperty("upPoint", "1.001");
		
		String dnPoint = prop.getProperty("dnPoint", "");
		prop.setProperty("dnPoint", "1.001");
		
		String congEndPointKm = prop.getProperty("congEndPointKm", "");
		prop.setProperty("congEndPointKm", "0.0");
		
		String congEndLocation = prop.getProperty("congEndLocation", "");
		prop.setProperty("congEndLocation", "");
		
		String source = prop.getProperty("source", "");
		prop.setProperty("source", "-9");

		String sourceOther = prop.getProperty("sourceOther", "");
		prop.setProperty("sourceOther", "");

		String startDateTime = prop.getProperty("startDateTime", "");
		prop.setProperty("startDateTime", "" + System.currentTimeMillis());

		String status = prop.getProperty("status", "");
		prop.setProperty("status", "1");

		prop.store(clearFile, null);

		if (incidentID.length() > 0) {
			IncidentData incident = new IncidentData();
			incident.cameraID = cameraID;
			incident.cause = Integer.valueOf(cause);
			incident.causeSource = Byte.valueOf(causeSource);
			incident.comments = comments;
			incident.congEndDateTime = Long.valueOf(congEndDateTime);
			incident.congStartDateTime = Long.valueOf(congStartDateTime);
			incident.congStatus = Boolean.valueOf(congStatus);
			incident.direction = Byte.valueOf(direction);
			incident.endDateTime = Long.valueOf(endDateTime);
			incident.incidentID = Integer.parseInt(incidentID);
			incident.incidentType = Byte.valueOf(incidentType);
			incident.laneBlockage = laneBlockage;
			incident.locationCode = Byte.valueOf(locationCode);
			incident.locationType = Byte.valueOf(locationType);
			incident.locationDetail = locationDetail;
			incident.partner = new PartnerData[0];
			incident.roadName = roadName;
			incident.upPoint = Float.valueOf(upPoint);
			incident.dnPoint = Float.valueOf(dnPoint);
			incident.congEndPointKm = Float.valueOf(congEndPointKm);
			incident.congEndLocation = congEndLocation;
			incident.source = Byte.valueOf(source);
			incident.sourceOther = sourceOther;
			incident.startDateTime = Long.valueOf(startDateTime);
			incident.status = Byte.valueOf(status);

			return incident;
		} else {
			return null;
		}
	}
}
