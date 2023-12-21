package itransport.diss.logic;

import itransport.diss.data.ERPRate;
import itransport.diss.data.EaTravelTime;
import itransport.diss.data.EwayTravelTime;
import itransport.diss.data.FullGraphicVMSMsg;
import itransport.diss.data.Incident;
import itransport.diss.data.Pgs;
import itransport.diss.data.RoadOpening;
import itransport.diss.data.TechnicalAlarm;
import itransport.diss.data.TrafficData;
import itransport.diss.data.TrafficDataSpd;
import itransport.diss.data.TrafficDataSpdBand;
import itransport.diss.data.TrafficDataTime;
import itransport.diss.data.TrafficDataVol;
import itransport.diss.data.TrafficSpeedBandConfig;
import itransport.diss.data.User;
import itransport.diss.data.VMSMsg;
import itransport.diss.helper.DissemWsHelper;
import itransport.diss.intf.db.MySqlDAO;
import itransport.ws.DissemWsIntf;
import itransport.ws.FileWrapper;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;

import javax.activation.DataHandler;

/*
 * Implementation class for Dissem PUSH web service
 */
public class DissemWsIntfImpl implements DissemWsIntf {

	// This will trigger the static image and PGS push per interval after web
	// service is running
	static {
		try {
			new StaticImagesPush().startScheduledPush();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	public Incident[] getIncident(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_IC");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_IC")) {
			return null;
		}

		List<Incident> result = MySqlDAO.getIncidents();
		return result.toArray(new Incident[0]);
	}

	public FileWrapper getTrafficData(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_TD");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_TD")) {
			return null;
		}

		List<TrafficData> result = MySqlDAO.getTrafficData();

		try {
			ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			GZIPOutputStream outputStream = new GZIPOutputStream(byteArrayOutputStream);

			outputStream.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n".getBytes());

			outputStream.write("<TrafficInfo>\n".getBytes());
			for (Iterator<TrafficData> iterator = result.iterator(); iterator.hasNext();) {
				TrafficData trafficData = iterator.next();
				outputStream.write("<TData>\n".getBytes());

				outputStream.write("<Date>".getBytes());
				outputStream.write(trafficData.getDate().toString().getBytes());
				outputStream.write("</Date>\n".getBytes());

				outputStream.write("<LinkID>".getBytes());
				outputStream.write(("" + trafficData.getLinkID()).getBytes());
				outputStream.write("</LinkID>\n".getBytes());

				outputStream.write("<Speed>".getBytes());
				outputStream.write(trafficData.getSpeed().getBytes());
				outputStream.write("</Speed>\n".getBytes());

				outputStream.write("<Volume>".getBytes());
				outputStream.write(trafficData.getVolume().getBytes());
				outputStream.write("</Volume>\n".getBytes());

				outputStream.write("</TData>\n".getBytes());
			}
			outputStream.write("</TrafficInfo>\n".getBytes());
			outputStream.flush();
			outputStream.close();

			DataHandler fileDataHandler = new DataHandler(byteArrayOutputStream.toByteArray(), "application/x-gzip");
			FileWrapper fileWrapper = new FileWrapper();
			fileWrapper.setFile(fileDataHandler);
			fileWrapper.setFilename("TrafficData.xml");

			return fileWrapper;
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}

	public TrafficDataTime getTrafficDataTime(String username, String password) {

		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_TD_Time");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_TD_Time")) {
			return null;
		}

		return MySqlDAO.getTrafficDataTime();
	}

	public FileWrapper getTrafficDataSpd(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_TD_Spd");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_TD_Spd")) {
			return null;
		}

		List<TrafficDataSpd> result = MySqlDAO.getTrafficDataSpd();

		try {
			ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			GZIPOutputStream outputStream = new GZIPOutputStream(byteArrayOutputStream);

			outputStream.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n".getBytes());

			outputStream.write("<TrafficInfo>\n".getBytes());
			for (Iterator<TrafficDataSpd> iterator = result.iterator(); iterator.hasNext();) {
				TrafficDataSpd trafficData = iterator.next();
				outputStream.write("<TData>\n".getBytes());

				outputStream.write("<LinkID>".getBytes());
				outputStream.write(("" + trafficData.getLinkID()).getBytes());
				outputStream.write("</LinkID>\n".getBytes());

				outputStream.write("<Speed>".getBytes());
				outputStream.write(trafficData.getSpeed().getBytes());
				outputStream.write("</Speed>\n".getBytes());

				outputStream.write("</TData>\n".getBytes());
			}
			outputStream.write("</TrafficInfo>\n".getBytes());
			outputStream.flush();
			outputStream.close();

			DataHandler fileDataHandler = new DataHandler(byteArrayOutputStream.toByteArray(), "application/x-gzip");
			FileWrapper fileWrapper = new FileWrapper();
			fileWrapper.setFile(fileDataHandler);
			fileWrapper.setFilename("TrafficDataSpd.xml");

			return fileWrapper;
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}

	public FileWrapper getTrafficDataVol(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_TD_Vol");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_TD_Vol")) {
			return null;
		}

		List<TrafficDataVol> result = MySqlDAO.getTrafficDataVol();

		try {
			ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			GZIPOutputStream outputStream = new GZIPOutputStream(byteArrayOutputStream);

			outputStream.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n".getBytes());

			outputStream.write("<TrafficInfo>\n".getBytes());
			for (Iterator<TrafficDataVol> iterator = result.iterator(); iterator.hasNext();) {
				TrafficDataVol trafficData = iterator.next();
				outputStream.write("<TData>\n".getBytes());

				outputStream.write("<LinkID>".getBytes());
				outputStream.write(("" + trafficData.getLinkID()).getBytes());
				outputStream.write("</LinkID>\n".getBytes());

				outputStream.write("<Volume>".getBytes());
				outputStream.write(trafficData.getVolume().getBytes());
				outputStream.write("</Volume>\n".getBytes());

				outputStream.write("</TData>\n".getBytes());
			}
			outputStream.write("</TrafficInfo>\n".getBytes());
			outputStream.flush();
			outputStream.close();

			DataHandler fileDataHandler = new DataHandler(byteArrayOutputStream.toByteArray(), "application/x-gzip");
			FileWrapper fileWrapper = new FileWrapper();
			fileWrapper.setFile(fileDataHandler);
			fileWrapper.setFilename("TrafficDataVol.xml");

			return fileWrapper;
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}

	public FileWrapper getStaticFiles(String filename, String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, filename);

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, filename)) {
			return null;
		}

		try {
			return DissemWsHelper.getFile(filename, username);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}

	public FileWrapper getStaticImages(String imagename, String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, imagename);

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, imagename)) {
			return null;
		}

		try {
			return DissemWsHelper.getFile(imagename, username);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}

	public void triggerStaticFileUpdate(String filename, String username, String password) {
		LogPushServices.logAccessToTriggerPush(DissemWsHelper.getClientIpAddress(), username, filename);

		if (!DissemWsHelper.isAllowedToPush(username, password, "STATIC_" + filename)) {
			return;
		}

		PushData.pushData("STATIC_" + filename);
	}

	public VMSMsg[] getVMSMsgs(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_VM");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_VM")) {
			return null;
		}

		List<VMSMsg> result = MySqlDAO.getVMSMsgs();
		return result.toArray(new VMSMsg[0]);
	}
	
	/**
	 * @author WangDa
	 */
	public FileWrapper getFullGraphicVMSMsgs(String eqtid, String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, eqtid);

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "FG_VM")) {
			return null;
		}

		try {
			FullGraphicVMSMsg result = MySqlDAO.getFullGrahpicVMSMsgs(eqtid);
			return DissemWsHelper.getImageVMSFile(result);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public TechnicalAlarm[] getTechnicalAlarms(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_TA");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_TA")) {
			return null;
		}

		List<TechnicalAlarm> result = MySqlDAO.getTechnicalAlarms();
		return result.toArray(new TechnicalAlarm[0]);
	}

	public EwayTravelTime[] getTravelTimes(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_TT");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_TT")) {
			return null;
		}

		List<EwayTravelTime> result = MySqlDAO.getTravelTimes();
		return result.toArray(new EwayTravelTime[0]);
	}

	public RoadOpening[] getRoadOpenings(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_RO");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_RO")) {
			return null;
		}

		List<RoadOpening> result = MySqlDAO.getRoadOpenings();
		return result.toArray(new RoadOpening[0]);
	}

	public RoadOpening[] getPlannedRoadOpenings(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_PR");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_PR")) {
			return null;
		}

		List<RoadOpening> result = MySqlDAO.getPlannedRoadOpenings();
		return result.toArray(new RoadOpening[0]);
	}

	public ERPRate[] getErpRates(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_EP");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_EP")) {
			return null;
		}

		List<ERPRate> result = MySqlDAO.getERPRates();
		return result.toArray(new ERPRate[0]);
	}

	public String[] verifyLogin(String username, String password) {
		LogPushServices.logAccessForClientLogin(DissemWsHelper.getClientIpAddress(), username);

		if (!DissemWsHelper.isAllowedToLoginKeepAlive(username, true)) {
			return null;
		}

		List<String> returnList = MySqlDAO.initiateConnection(username, password);

		// If login failed
		if (returnList == null || !Boolean.parseBoolean(returnList.get(0))) {
			User user = MySqlDAO.verifyLoginDetails(username, password);
			String ipAddress = DissemWsHelper.getClientIpAddress();

			if (user != null && !user.isUserActive()) {
				LogPushFailures.logLoginFailedDueToDeactivated(username, ipAddress);
			} else {
				LogPushFailures.logLoginFailed(username, ipAddress);
			}
			return null;
		} else {
			return returnList.toArray(new String[0]);
		}

	}

	public void triggerPush(String trafficData, String username, String password) {
		LogPushServices.logAccessToTriggerPush(DissemWsHelper.getClientIpAddress(), username, trafficData);

		if (!DissemWsHelper.isAllowedToPush(username, password, trafficData)) {
			return;
		}

		PushData.pushData(trafficData);
	}

	public Pgs[] getPgs(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_PG");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_PG")) {
			return null;
		}

		List<Pgs> result = MySqlDAO.getPgs(username);
		return result.toArray(new Pgs[0]);
	}

	public void keepAlive(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "KEEP_ALIVE");

		if (!DissemWsHelper.isAllowedToLoginKeepAlive(username, false)) {
			return;
		}

		User user = MySqlDAO.verifyLoginDetails(username, password);

		// If username and password is correct
		if (user != null) {
			// Update the last login date
			MySqlDAO.authenticateAccount(username, password);
		}
	}

	public EaTravelTime[] getEaTravelTimes(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_TT_EA");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_TT_EA")) {
			return null;
		}

		List<EaTravelTime> result = MySqlDAO.getEaTravelTimes();
		return result.toArray(new EaTravelTime[0]);
	}

	public FileWrapper getTrafficDataSpdBand(String username, String password) {
		LogPushServices.logAccessToWebService(DissemWsHelper.getClientIpAddress(), username, "XML_TD_Spd_Band");

		if (!DissemWsHelper.isAllowedToAccessWebService(username, password, "XML_TD_Spd_Band")) {
			return null;
		}
		
		/*-------------WangDa modified to include SpeedBand Configuration in the XML file--------------*/
		List<TrafficSpeedBandConfig> resultset = MySqlDAO.getTrafficSpeedBandConfigConfigs();
		List<TrafficDataSpdBand> result = MySqlDAO.getTrafficDataSpdBand();
		int index = resultset.size()-1;
	
		try {
			ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			GZIPOutputStream outputStream = new GZIPOutputStream(byteArrayOutputStream);

			outputStream.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n".getBytes());
			outputStream.write("<TrafficInfo>\n".getBytes());
			
			for (int i = 0;i < resultset.size();i++){
				TrafficSpeedBandConfig bandData = resultset.get(index);
				outputStream.write("<SpeedBandInfo>\n".getBytes());

				outputStream.write("<Band>".getBytes());
				outputStream.write(("" + bandData.getBand()).getBytes());
				outputStream.write("</Band>\n".getBytes());

				outputStream.write("<MinimumSpeed>".getBytes());
				outputStream.write(("" + bandData.getSpeedLowerBound()).getBytes());
				outputStream.write("</MinimumSpeed>\n".getBytes());
				
				outputStream.write("<MaximumSpeed>".getBytes());
				if(bandData.getSpeedUpperBound() == 0){
					outputStream.write(("").getBytes());
				}else{
					outputStream.write(("" + bandData.getSpeedUpperBound()).getBytes());
				}
				outputStream.write("</MaximumSpeed>\n".getBytes());
				
				outputStream.write("</SpeedBandInfo>\n".getBytes());
				index--;
			}
			
			for (Iterator<TrafficDataSpdBand> iterator = result.iterator(); iterator.hasNext();) {
				TrafficDataSpdBand trafficData = iterator.next();
				outputStream.write("<TData>\n".getBytes());

				outputStream.write("<LinkID>".getBytes());
				outputStream.write(("" + trafficData.getLinkID()).getBytes());
				outputStream.write("</LinkID>\n".getBytes());

				outputStream.write("<SpeedBand>".getBytes());
				outputStream.write(("" + trafficData.getBand()).getBytes());
				outputStream.write("</SpeedBand>\n".getBytes());

				outputStream.write("</TData>\n".getBytes());
			}
			outputStream.write("</TrafficInfo>\n".getBytes());
			outputStream.flush();
			outputStream.close();

			DataHandler fileDataHandler = new DataHandler(byteArrayOutputStream.toByteArray(), "application/x-gzip");
			FileWrapper fileWrapper = new FileWrapper();
			fileWrapper.setFile(fileDataHandler);
			fileWrapper.setFilename("TrafficDataSpdBand.xml");

			return fileWrapper;
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}
}
