package itransport.diss.push.util;

import itransport.diss.push.client.CallbackInterfaces;
import itransport.diss.push.client.file.ERPRateToFileCallback;
import itransport.diss.push.client.file.FullGraphicVMSToFileCallback;
import itransport.diss.push.client.file.IncidentToFileCallback;
import itransport.diss.push.client.file.PGSToFileCallback;
import itransport.diss.push.client.file.PlannedRoadOpeningToFileCallback;
import itransport.diss.push.client.file.RoadOpeningToFileCallback;
import itransport.diss.push.client.file.StaticFileToFileCallback;
import itransport.diss.push.client.file.StaticImageToFileCallback;
import itransport.diss.push.client.file.TechnicalAlarmToFileCallback;
import itransport.diss.push.client.file.TrafficDataSpdBandToFileCallback;
import itransport.diss.push.client.file.TrafficDataSpdToFileCallback;
import itransport.diss.push.client.file.TrafficDataTimeToFileCallback;
import itransport.diss.push.client.file.TrafficDataToFileCallback;
import itransport.diss.push.client.file.TrafficDataVolToFileCallback;
import itransport.diss.push.client.file.TravelTimeEaToFileCallback;
import itransport.diss.push.client.file.TravelTimeToFileCallback;
import itransport.diss.push.client.file.VMSToFileCallback;
import itransport.diss.push.client.intf.ERPRateCallbackInterface;
import itransport.diss.push.client.intf.FullGraphicVMSCallbackInterface;
import itransport.diss.push.client.intf.IncidentCallbackInterface;
import itransport.diss.push.client.intf.PGSCallbackInterface;
import itransport.diss.push.client.intf.PlannedRoadOpeningCallbackInterface;
import itransport.diss.push.client.intf.RoadOpeningCallbackInterface;
import itransport.diss.push.client.intf.StaticFileCallbackInterface;
import itransport.diss.push.client.intf.StaticImageCallbackInterface;
import itransport.diss.push.client.intf.TechnicalAlarmCallbackInterface;
import itransport.diss.push.client.intf.TrafficDataCallbackInterface;
import itransport.diss.push.client.intf.TrafficDataSpdBandCallbackInterface;
import itransport.diss.push.client.intf.TrafficDataSpdCallbackInterface;
import itransport.diss.push.client.intf.TrafficDataTimeCallbackInterface;
import itransport.diss.push.client.intf.TrafficDataVolCallbackInterface;
import itransport.diss.push.client.intf.TravelTimeCallbackInterface;
import itransport.diss.push.client.intf.TravelTimeEaCallbackInterface;
import itransport.diss.push.client.intf.VMSCallbackInterface;
import itransport.diss.push.stub.DissemWsStub.ERPRate;
import itransport.diss.push.stub.DissemWsStub.EaTravelTime;
import itransport.diss.push.stub.DissemWsStub.EwayTravelTime;
import itransport.diss.push.stub.DissemWsStub.FileWrapper;
import itransport.diss.push.stub.DissemWsStub.GetEaTravelTimes;
import itransport.diss.push.stub.DissemWsStub.GetErpRates;
import itransport.diss.push.stub.DissemWsStub.GetFullGraphicVMSMsgs;
import itransport.diss.push.stub.DissemWsStub.GetIncident;
import itransport.diss.push.stub.DissemWsStub.GetPgs;
import itransport.diss.push.stub.DissemWsStub.GetPlannedRoadOpenings;
import itransport.diss.push.stub.DissemWsStub.GetRoadOpenings;
import itransport.diss.push.stub.DissemWsStub.GetStaticFiles;
import itransport.diss.push.stub.DissemWsStub.GetStaticImages;
import itransport.diss.push.stub.DissemWsStub.GetTechnicalAlarms;
import itransport.diss.push.stub.DissemWsStub.GetTrafficData;
import itransport.diss.push.stub.DissemWsStub.GetTrafficDataSpd;
import itransport.diss.push.stub.DissemWsStub.GetTrafficDataSpdBand;
import itransport.diss.push.stub.DissemWsStub.GetTrafficDataTime;
import itransport.diss.push.stub.DissemWsStub.GetTrafficDataVol;
import itransport.diss.push.stub.DissemWsStub.GetTravelTimes;
import itransport.diss.push.stub.DissemWsStub.GetVMSMsgs;
import itransport.diss.push.stub.DissemWsStub.Incident;
import itransport.diss.push.stub.DissemWsStub.Pgs;
import itransport.diss.push.stub.DissemWsStub.RoadOpening;
import itransport.diss.push.stub.DissemWsStub.TechnicalAlarm;
import itransport.diss.push.stub.DissemWsStub.TrafficDataTime;
import itransport.diss.push.stub.DissemWsStub.VMSMsg;
import itransport.diss.push.util.ws.CallERPRateWebService;
import itransport.diss.push.util.ws.CallFullGraphicVMSWebService;
import itransport.diss.push.util.ws.CallIncidentWebService;
import itransport.diss.push.util.ws.CallPgsWebService;
import itransport.diss.push.util.ws.CallPlannedRoadOpeningWebService;
import itransport.diss.push.util.ws.CallRoadOpeningWebService;
import itransport.diss.push.util.ws.CallStaticFileWebService;
import itransport.diss.push.util.ws.CallStaticImageWebService;
import itransport.diss.push.util.ws.CallTechnicalAlarmWebService;
import itransport.diss.push.util.ws.CallTrafficDataSpdBandWebService;
import itransport.diss.push.util.ws.CallTrafficDataSpdWebService;
import itransport.diss.push.util.ws.CallTrafficDataTimeWebService;
import itransport.diss.push.util.ws.CallTrafficDataVolWebService;
import itransport.diss.push.util.ws.CallTrafficDataWebService;
import itransport.diss.push.util.ws.CallTravelTimeEaWebService;
import itransport.diss.push.util.ws.CallTravelTimeWebService;
import itransport.diss.push.util.ws.CallVMSWebService;
import itransport.diss.push.util.xml.XmlGenerator;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

import org.apache.log4j.Logger;

public class PushHelper {
	private static Logger				log							= Logger.getLogger(PushHelper.class);
	private static CallbackInterfaces	defaultCallbackInterface	= DissemServerUtil.generateDefaultCallbackInterfaces();

	private static int					READ_LIMIT					= 20 * 1024 * 1024;

	public static void handleStaticImageDataPush(StaticImageCallbackInterface staticImageCallback, String trafficData,
													String userName) throws IOException {
		GetStaticImages param = new GetStaticImages();
		param.setImagename(trafficData);
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		FileWrapper fileWrapper = DissemServerUtil.getDissemWsStub().getStaticImages(param).get_return();
		InputStream inputStream = fileWrapper.getFile().getInputStream();

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(staticImageCallback instanceof StaticImageToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((StaticImageToFileCallback) defaultCallbackInterface.getStaticImageCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					userName,
					false);
			inputStream.reset();
		}

		staticImageCallback.onPush(inputStream, fileWrapper.getFilename(), userName);
	}

	public static void handleStaticFileDataPush(StaticFileCallbackInterface staticFileCallback, String trafficData,
												String userName) throws IOException {
		GetStaticFiles param = new GetStaticFiles();
		param.setFilename(trafficData);
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		FileWrapper fileWrapper = DissemServerUtil.getDissemWsStub().getStaticFiles(param).get_return();
		InputStream inputStream = fileWrapper.getFile().getInputStream();

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(staticFileCallback instanceof StaticFileToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((StaticFileToFileCallback) defaultCallbackInterface.getStaticFileCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					userName,
					false);
			inputStream.reset();
		}

		staticFileCallback.onPush(inputStream, fileWrapper.getFilename(), userName);
	}

	/*
	 * For traffic data, the incoming stream is GZIP, so must wrapped with
	 * GZIPInputStream before using
	 */
	public static void handleTrafficDataPush(TrafficDataCallbackInterface trafficDataCallback, String trafficData,
												String userName) throws IOException {
		GetTrafficData param = new GetTrafficData();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		FileWrapper fileWrapper = DissemServerUtil.getDissemWsStub().getTrafficData(param).get_return();
		InputStream inputStream = new BufferedInputStream(new GZIPInputStream(fileWrapper.getFile().getInputStream()));

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(trafficDataCallback instanceof TrafficDataToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((TrafficDataToFileCallback) defaultCallbackInterface.getTrafficDataCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					userName,
					false);
			inputStream.reset();
		}

		trafficDataCallback.onPush(inputStream, fileWrapper.getFilename(), userName);
	}

	/*
	 * For traffic data vol, the incoming stream is GZIP, so must wrapped with
	 * GZIPInputStream before using
	 */
	public static void handleTrafficDataVolPush(TrafficDataVolCallbackInterface trafficDataVolCallback,
												String trafficData, String userName) throws IOException {
		GetTrafficDataVol param = new GetTrafficDataVol();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		FileWrapper fileWrapper = DissemServerUtil.getDissemWsStub().getTrafficDataVol(param).get_return();
		InputStream inputStream = new BufferedInputStream(new GZIPInputStream(fileWrapper.getFile().getInputStream()));

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(trafficDataVolCallback instanceof TrafficDataVolToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((TrafficDataVolToFileCallback) defaultCallbackInterface.getTrafficDataVolCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					userName,
					false);
			inputStream.reset();
		}

		trafficDataVolCallback.onPush(inputStream, fileWrapper.getFilename(), userName);
	}

	/*
	 * For traffic data spd, the incoming stream is GZIP, so must wrapped with
	 * GZIPInputStream before using
	 */
	public static void handleTrafficDataSpdPush(TrafficDataSpdCallbackInterface trafficDataSpdCallback,
												String trafficData, String userName) throws IOException {
		GetTrafficDataSpd param = new GetTrafficDataSpd();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		FileWrapper fileWrapper = DissemServerUtil.getDissemWsStub().getTrafficDataSpd(param).get_return();
		InputStream inputStream = new BufferedInputStream(new GZIPInputStream(fileWrapper.getFile().getInputStream()));

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(trafficDataSpdCallback instanceof TrafficDataSpdToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((TrafficDataSpdToFileCallback) defaultCallbackInterface.getTrafficDataSpdCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					userName,
					false);
			inputStream.reset();
		}

		trafficDataSpdCallback.onPush(inputStream, fileWrapper.getFilename(), userName);
	}

	/*
	 * For traffic data spd band, the incoming stream is GZIP, so must wrapped
	 * with GZIPInputStream before using
	 */
	public static void handleTrafficDataSpdBandPush(TrafficDataSpdBandCallbackInterface trafficDataSpdBandCallback,
													String trafficData, String userName) throws IOException {
		GetTrafficDataSpdBand param = new GetTrafficDataSpdBand();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		FileWrapper fileWrapper = DissemServerUtil.getDissemWsStub().getTrafficDataSpdBand(param).get_return();
		InputStream inputStream = new BufferedInputStream(new GZIPInputStream(fileWrapper.getFile().getInputStream()));

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(trafficDataSpdBandCallback instanceof TrafficDataSpdBandToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((TrafficDataSpdBandToFileCallback) defaultCallbackInterface.getTrafficDataSpdBandCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					userName,
					false);
			inputStream.reset();
		}

		trafficDataSpdBandCallback.onPush(inputStream, fileWrapper.getFilename(), userName);
	}

	public static void handleTrafficDataTimePush(TrafficDataTimeCallbackInterface trafficDataTimeCallback,
													String trafficData, String userName) throws IOException {
		GetTrafficDataTime param = new GetTrafficDataTime();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		TrafficDataTime trafficDataTime = DissemServerUtil.getDissemWsStub().getTrafficDataTime(param).get_return();
		InputStream inputStream = XmlGenerator.convertToTrafficDataTimeXmlStream(trafficDataTime);

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(trafficDataTimeCallback instanceof TrafficDataTimeToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((TrafficDataTimeToFileCallback) defaultCallbackInterface.getTrafficDataTimeCallback()).onPush(inputStream,
					"TrafficDataTime.xml",
					userName,
					false);
			inputStream.reset();
		}

		trafficDataTimeCallback.onPush(inputStream, "TrafficDataTime.xml", userName);
	}

	public static void handleIncidentPush(IncidentCallbackInterface incidentCallback, String trafficData,
											String userName) throws IOException {
		GetIncident param = new GetIncident();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		Incident[] incidents = DissemServerUtil.getDissemWsStub().getIncident(param).get_return();
		incidents = incidents != null ? incidents : new Incident[0];

		InputStream inputStream = XmlGenerator.convertToIncidentXmlStream(incidents);

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(incidentCallback instanceof IncidentToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((IncidentToFileCallback) defaultCallbackInterface.getIncidentCallback()).onPush(inputStream,
					"Incident.xml",
					userName,
					false);
			inputStream.reset();
		}

		incidentCallback.onPush(inputStream, "Incident.xml", userName);
	}

	public static void handleVMSPush(VMSCallbackInterface vmsCallback,
			String trafficData, String userName) throws IOException {
		GetVMSMsgs param = new GetVMSMsgs();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		VMSMsg[] vmsMsgs = DissemServerUtil.getDissemWsStub().getVMSMsgs(param)
				.get_return();
		vmsMsgs = vmsMsgs != null ? vmsMsgs : new VMSMsg[0];

		InputStream inputStream = XmlGenerator.convertToVMSXmlStream(vmsMsgs);

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(vmsCallback instanceof VMSToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((VMSToFileCallback) defaultCallbackInterface.getVmsCallback())
					.onPush(inputStream, "VMS.xml", userName, false);
			inputStream.reset();
		}

		vmsCallback.onPush(inputStream, "VMS.xml", userName);
	}

	/**
	 * @author dwang
	 * @param fgvmsCallback
	 * @param trafficData
	 * @param userName
	 * @throws IOException
	 */
	public static void handleFullGraphicVMSPush(
			FullGraphicVMSCallbackInterface fgvmsCallback, String trafficData,
			String userName) throws IOException {
		GetFullGraphicVMSMsgs param = new GetFullGraphicVMSMsgs();
		String eqtid = trafficData.substring(6);
		param.setEqtid(eqtid);
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		FileWrapper fileWrapper = DissemServerUtil.getDissemWsStub().getFullGraphicVMSMsgs(param).get_return();
		InputStream inputStream = fileWrapper.getFile().getInputStream();

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(fgvmsCallback instanceof FullGraphicVMSToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((FullGraphicVMSToFileCallback) defaultCallbackInterface.getFgvmsCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					userName,
					false);
			inputStream.reset();
		}

		fgvmsCallback.onPush(inputStream, fileWrapper.getFilename(), userName);
	}

	public static void handleTechnicalAlarmPush(TechnicalAlarmCallbackInterface technicalAlarmCallback,
												String trafficData, String userName) throws IOException {
		GetTechnicalAlarms param = new GetTechnicalAlarms();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		TechnicalAlarm[] technicalAlarms = DissemServerUtil.getDissemWsStub().getTechnicalAlarms(param).get_return();
		technicalAlarms = technicalAlarms != null ? technicalAlarms : new TechnicalAlarm[0];

		InputStream inputStream = XmlGenerator.convertToTechnicalAlarmXmlStream(technicalAlarms);
		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(technicalAlarmCallback instanceof TechnicalAlarmToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((TechnicalAlarmToFileCallback) defaultCallbackInterface.getTechnicalAlarmCallback()).onPush(inputStream,
					"TechnicalAlarm.xml",
					userName,
					false);
			inputStream.reset();
		}

		technicalAlarmCallback.onPush(inputStream, "TechnicalAlarm.xml", userName);
	}

	public static void handleTravelTimePush(TravelTimeCallbackInterface travelTimeCallback, String trafficData,
											String userName) throws IOException {
		GetTravelTimes param = new GetTravelTimes();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		EwayTravelTime[] travelTimes = DissemServerUtil.getDissemWsStub().getTravelTimes(param).get_return();
		travelTimes = travelTimes != null ? travelTimes : new EwayTravelTime[0];

		InputStream inputStream = XmlGenerator.convertToTravelTimeXmlStream(travelTimes);
		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(travelTimeCallback instanceof TravelTimeToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((TravelTimeToFileCallback) defaultCallbackInterface.getTravelTimeCallback()).onPush(inputStream,
					"TravelTime.xml",
					userName,
					false);
			inputStream.reset();
		}

		travelTimeCallback.onPush(inputStream, "TravelTime.xml", userName);
	}

	public static void handleRoadOpeningPush(RoadOpeningCallbackInterface roadOpeningCallback, String trafficData,
												String userName) throws IOException {
		GetRoadOpenings param = new GetRoadOpenings();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		RoadOpening[] roadOpenings = DissemServerUtil.getDissemWsStub().getRoadOpenings(param).get_return();
		roadOpenings = roadOpenings != null ? roadOpenings : new RoadOpening[0];

		InputStream inputStream = XmlGenerator.convertToRoadOpeningXmlStream(roadOpenings);
		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(roadOpeningCallback instanceof RoadOpeningToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((RoadOpeningToFileCallback) defaultCallbackInterface.getRoadOpeningCallback()).onPush(inputStream,
					"RoadOpening.xml",
					userName,
					false);
			inputStream.reset();
		}

		roadOpeningCallback.onPush(inputStream, "RoadOpening.xml", userName);
	}

	public static void handlePlannedRoadOpeningPush(PlannedRoadOpeningCallbackInterface plannedRoadOpeningCallback,
													String trafficData, String userName) throws IOException {
		GetPlannedRoadOpenings param = new GetPlannedRoadOpenings();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		RoadOpening[] plannedRoadOpenings = DissemServerUtil.getDissemWsStub()
															.getPlannedRoadOpenings(param)
															.get_return();
		plannedRoadOpenings = plannedRoadOpenings != null ? plannedRoadOpenings : new RoadOpening[0];

		InputStream inputStream = XmlGenerator.convertToPlannedRoadOpeningXmlStream(plannedRoadOpenings);
		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(plannedRoadOpeningCallback instanceof PlannedRoadOpeningToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((PlannedRoadOpeningToFileCallback) defaultCallbackInterface.getPlannedRoadOpeningCallback()).onPush(inputStream,
					"PlannedRoadOpening.xml",
					userName,
					false);
			inputStream.reset();
		}

		plannedRoadOpeningCallback.onPush(inputStream, "PlannedRoadOpening.xml", userName);
	}

	public static
			void
			handleERPRatePush(ERPRateCallbackInterface erpRateCallback, String trafficData, String userName)
																											throws IOException {
		GetErpRates param = new GetErpRates();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		ERPRate[] erpRates = DissemServerUtil.getDissemWsStub().getErpRates(param).get_return();
		erpRates = erpRates != null ? erpRates : new ERPRate[0];

		InputStream inputStream = XmlGenerator.convertToERPRateXmlStream(erpRates);
		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(erpRateCallback instanceof ERPRateToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((ERPRateToFileCallback) defaultCallbackInterface.getErpRateCallback()).onPush(inputStream,
					"ERPRate.xml",
					userName,
					false);
			inputStream.reset();
		}

		erpRateCallback.onPush(inputStream, "ERPRate.xml", userName);
	}

	public static
			void
			handlePgsPush(PGSCallbackInterface pgsCallbackInterface, String trafficData, String userName)
																											throws IOException {
		GetPgs param = new GetPgs();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		Pgs[] pgs = DissemServerUtil.getDissemWsStub().getPgs(param).get_return();
		pgs = pgs != null ? pgs : new Pgs[0];

		InputStream inputStream = XmlGenerator.convertToPgsXmlStream(pgs);
		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(pgsCallbackInterface instanceof PGSToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((PGSToFileCallback) defaultCallbackInterface.getPgsCallbackInterface()).onPush(inputStream,
					"PGS.xml",
					userName,
					false);
			inputStream.reset();
		}

		pgsCallbackInterface.onPush(inputStream, "PGS.xml", userName);
	}

	public static void handleTravelTimeEaPush(TravelTimeEaCallbackInterface travelTimeEaCallback, String trafficData,
												String userName) throws IOException {
		GetEaTravelTimes param = new GetEaTravelTimes();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		log.info("Accessing server for " + trafficData);
		EaTravelTime[] travelTimes = DissemServerUtil.getDissemWsStub().getEaTravelTimes(param).get_return();
		travelTimes = travelTimes != null ? travelTimes : new EaTravelTime[0];

		InputStream inputStream = XmlGenerator.convertToTravelTimeEaXmlStream(travelTimes);
		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(travelTimeEaCallback instanceof TravelTimeEaToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((TravelTimeEaToFileCallback) defaultCallbackInterface.getTravelTimeEaCallback()).onPush(inputStream,
					"TravelTimeEA.xml",
					userName,
					false);
			inputStream.reset();
		}

		travelTimeEaCallback.onPush(inputStream, "TravelTimeEA.xml", userName);
	}

	public static boolean triggerWebServiceBasedOnService(CallbackInterfaces callbackInterfaces, String service,
															String userName) {
		// Incident
		if (service.equals("XML_IC")) {
			if (callbackInterfaces.getIncidentCallback() != null) {
				new Thread(new CallIncidentWebService(callbackInterfaces.getIncidentCallback(), service, userName)).start();
			} else {
				log.info("IncidentCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.equals("XML_TD")) {
			// Traffic Data
			if (callbackInterfaces.getTrafficDataCallback() != null) {
				new Thread(new CallTrafficDataWebService(callbackInterfaces.getTrafficDataCallback(), service, userName)).start();
			} else {
				log.info("TrafficDataCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.equals("XML_TD_Time")) {
			// Traffic Data Time
			if (callbackInterfaces.getTrafficDataTimeCallback() != null) {
				new Thread(new CallTrafficDataTimeWebService(	callbackInterfaces.getTrafficDataTimeCallback(),
																service,
																userName)).start();
			} else {
				log.info("TrafficDataTimeCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.equals("XML_TD_Vol")) {
			// Traffic Data Vol
			if (callbackInterfaces.getTrafficDataVolCallback() != null) {
				new Thread(new CallTrafficDataVolWebService(callbackInterfaces.getTrafficDataVolCallback(),
															service,
															userName)).start();
			} else {
				log.info("TrafficDataVolCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.equals("XML_TD_Spd")) {
			// Traffic Data Spd
			if (callbackInterfaces.getTrafficDataSpdCallback() != null) {
				new Thread(new CallTrafficDataSpdWebService(callbackInterfaces.getTrafficDataSpdCallback(),
															service,
															userName)).start();
			} else {
				log.info("TrafficDataSpdCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.equals("XML_TD_Spd_Band")) {
			// Traffic Data Spd Band
			if (callbackInterfaces.getTrafficDataSpdBandCallback() != null) {
				new Thread(new CallTrafficDataSpdBandWebService(callbackInterfaces.getTrafficDataSpdBandCallback(),
																service,
																userName)).start();
			} else {
				log.info("TrafficDataSpdBandCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.equals("XML_VM")) {
			// VMS
			if (callbackInterfaces.getVmsCallback() != null) {
				new Thread(new CallVMSWebService(callbackInterfaces.getVmsCallback(), service, userName)).start();
			} else {
				log.info("VMSCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.startsWith("FG_VM")) {
			// Full Graphic VMS
			if (callbackInterfaces.getFgvmsCallback() != null) {
				new Thread(new CallFullGraphicVMSWebService(callbackInterfaces.getFgvmsCallback(), service, userName)).start();
			} else {
				log.info("FGVMSCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.equals("XML_TA")) {
			// Technical Alarm
			if (callbackInterfaces.getTechnicalAlarmCallback() != null) {
				new Thread(new CallTechnicalAlarmWebService(callbackInterfaces.getTechnicalAlarmCallback(),
															service,
															userName)).start();
			} else {
				log.info("TechnicalAlarmCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.equals("XML_TT")) {
			// Travel Time
			if (callbackInterfaces.getTravelTimeCallback() != null) {
				new Thread(new CallTravelTimeWebService(callbackInterfaces.getTravelTimeCallback(), service, userName)).start();
			} else {
				log.info("TravelTimeCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.equals("XML_TT_EA")) {
			// EA Travel Time
			if (callbackInterfaces.getTravelTimeEaCallback() != null) {
				new Thread(new CallTravelTimeEaWebService(	callbackInterfaces.getTravelTimeEaCallback(),
															service,
															userName)).start();
			} else {
				log.info("TravelTimeEaCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.equals("XML_RO")) {
			// Road Opening
			if (callbackInterfaces.getRoadOpeningCallback() != null) {
				new Thread(new CallRoadOpeningWebService(callbackInterfaces.getRoadOpeningCallback(), service, userName)).start();
			} else {
				log.info("RoadOpeningCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.equals("XML_PR")) {
			// Planned Road Opening
			if (callbackInterfaces.getPlannedRoadOpeningCallback() != null) {
				new Thread(new CallPlannedRoadOpeningWebService(callbackInterfaces.getPlannedRoadOpeningCallback(),
																service,
																userName)).start();
			} else {
				log.info("PlannedRoadOpeningCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.equals("XML_EP")) {
			// ERP Rate
			if (callbackInterfaces.getErpRateCallback() != null) {
				new Thread(new CallERPRateWebService(callbackInterfaces.getErpRateCallback(), service, userName)).start();
			} else {
				log.info("ErpRateCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.equals("XML_PG")) {
			// PGS
			if (callbackInterfaces.getPgsCallbackInterface() != null) {
				new Thread(new CallPgsWebService(callbackInterfaces.getPgsCallbackInterface(), service, userName)).start();
			} else {
				log.info("PgsCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.startsWith("STATIC_")) {
			// Static File
			if (callbackInterfaces.getStaticFileCallback() != null) {
				new Thread(new CallStaticFileWebService(callbackInterfaces.getStaticFileCallback(), service, userName)).start();
			} else {
				log.info("StaticFileCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (service.startsWith("IMAGE_")) {
			// Static Image
			if (callbackInterfaces.getStaticImageCallback() != null) {
				new Thread(new CallStaticImageWebService(callbackInterfaces.getStaticImageCallback(), service, userName)).start();
			} else {
				log.info("StaticImageCallbackInterface not provided, ignoring push");
			}
			return true;
		} else {
			log.warn("Unsupported service: " + service);
			return false;
		}
	}
}
