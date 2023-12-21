package itransport.tmc.util;

import itransport.tmc.client.CallbackInterfaces;
import itransport.tmc.client.file.EATravelTimeToFileCallback;
import itransport.tmc.client.file.IncidentToFileCallback;
import itransport.tmc.client.file.LocationTableToFileCallback;
import itransport.tmc.client.file.PgsToFileCallback;
import itransport.tmc.client.file.TechnicalAlarmToFileCallback;
import itransport.tmc.client.file.TrafficSpeedToFileCallback;
import itransport.tmc.client.file.TravelTimeToFileCallback;
import itransport.tmc.client.intf.EATravelTimeCallbackInterface;
import itransport.tmc.client.intf.IncidentCallbackInterface;
import itransport.tmc.client.intf.LocationTableCallbackInterface;
import itransport.tmc.client.intf.PgsCallbackInterface;
import itransport.tmc.client.intf.TechnicalAlarmCallbackInterface;
import itransport.tmc.client.intf.TrafficSpeedCallbackInterface;
import itransport.tmc.client.intf.TravelTimeCallbackInterface;
import itransport.tmc.util.ws.CallEATravelTimeWebService;
import itransport.tmc.util.ws.CallIncidentWebService;
import itransport.tmc.util.ws.CallLocationTableWebService;
import itransport.tmc.util.ws.CallPgsWebService;
import itransport.tmc.util.ws.CallTechnicalAlarmWebService;
import itransport.tmc.util.ws.CallTrafficSpeedWebService;
import itransport.tmc.util.ws.CallTravelTimeWebService;
import itransport.tmc.ws.TmcWsStub.FileWrapper;
import itransport.tmc.ws.TmcWsStub.GetEATravelTimeTmc;
import itransport.tmc.ws.TmcWsStub.GetIncidentTmc;
import itransport.tmc.ws.TmcWsStub.GetLocationTableTmc;
import itransport.tmc.ws.TmcWsStub.GetPgsTmc;
import itransport.tmc.ws.TmcWsStub.GetTechAlarmTmc;
import itransport.tmc.ws.TmcWsStub.GetTrafficSpeedTmc;
import itransport.tmc.ws.TmcWsStub.GetTravelTimeTmc;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

import org.apache.log4j.Logger;

public class PushHelper {
	private static Logger				log							= Logger.getLogger(PushHelper.class);
	private static CallbackInterfaces	defaultCallbackInterface	= TmcServerUtil.generateDefaultCallbackInterfaces();

	private static int					READ_LIMIT					= 100 * 1024 * 1024;

	/*
	 * For traffic speed, the incoming stream is GZIP, so must wrapped with
	 * GZIPInputStream before using
	 */
	public static
			void
			handleTrafficSpeedPush(TrafficSpeedCallbackInterface trafficSpeedCallback, String tmcType)
																										throws IOException {
		GetTrafficSpeedTmc param = new GetTrafficSpeedTmc();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TmcServerUtil.getTmcWsStub().getTrafficSpeedTmc(param).get_return();
		InputStream inputStream = new BufferedInputStream(new GZIPInputStream(fileWrapper.getFile().getInputStream()));

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(trafficSpeedCallback instanceof TrafficSpeedToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((TrafficSpeedToFileCallback) defaultCallbackInterface.getTrafficSpeedCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					false);
			inputStream.reset();
		}

		trafficSpeedCallback.onPush(inputStream, fileWrapper.getFilename());
	}

	public static void
			handleIncidentPush(IncidentCallbackInterface incidentCallback, String tmcType) throws IOException {
		GetIncidentTmc param = new GetIncidentTmc();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TmcServerUtil.getTmcWsStub().getIncidentTmc(param).get_return();
		InputStream inputStream = new BufferedInputStream(new GZIPInputStream(fileWrapper.getFile().getInputStream()));

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(incidentCallback instanceof IncidentToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((IncidentToFileCallback) defaultCallbackInterface.getIncidentCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					false);
			inputStream.reset();
		}

		incidentCallback.onPush(inputStream, fileWrapper.getFilename());

	}

	public static
			void
			handleTechnicalAlarmPush(TechnicalAlarmCallbackInterface technicalAlarmCallback, String tmcType)
																											throws IOException {
		GetTechAlarmTmc param = new GetTechAlarmTmc();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TmcServerUtil.getTmcWsStub().getTechAlarmTmc(param).get_return();
		InputStream inputStream = new BufferedInputStream(new GZIPInputStream(fileWrapper.getFile().getInputStream()));

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(technicalAlarmCallback instanceof TechnicalAlarmToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((TechnicalAlarmToFileCallback) defaultCallbackInterface.getTechnicalAlarmCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					false);
			inputStream.reset();
		}

		technicalAlarmCallback.onPush(inputStream, fileWrapper.getFilename());
	}

	public static void
			handleTravelTimePush(TravelTimeCallbackInterface travelTimeCallback, String tmcType) throws IOException {
		GetTravelTimeTmc param = new GetTravelTimeTmc();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TmcServerUtil.getTmcWsStub().getTravelTimeTmc(param).get_return();
		InputStream inputStream = new BufferedInputStream(new GZIPInputStream(fileWrapper.getFile().getInputStream()));

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(travelTimeCallback instanceof TravelTimeToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((TravelTimeToFileCallback) defaultCallbackInterface.getTravelTimeCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					false);
			inputStream.reset();
		}

		travelTimeCallback.onPush(inputStream, fileWrapper.getFilename());
	}
	
	public static void handleEATravelTimePush(
			EATravelTimeCallbackInterface eaTravelTimeCallback, String tmcType)
			throws IOException {
		GetEATravelTimeTmc param = new GetEATravelTimeTmc();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TmcServerUtil.getTmcWsStub()
				.getEATravelTimeTmc(param).get_return();
		InputStream inputStream = new BufferedInputStream(new GZIPInputStream(
				fileWrapper.getFile().getInputStream()));

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(eaTravelTimeCallback instanceof EATravelTimeToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((EATravelTimeToFileCallback) defaultCallbackInterface
					.getEATravelTimeCallback()).onPush(inputStream,
					fileWrapper.getFilename(), false);
			inputStream.reset();
		}

		eaTravelTimeCallback.onPush(inputStream, fileWrapper.getFilename());
}

	public static void handlePgsPush(PgsCallbackInterface pgsCallbackInterface, String tmcType) throws IOException {
		GetPgsTmc param = new GetPgsTmc();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TmcServerUtil.getTmcWsStub().getPgsTmc(param).get_return();
		InputStream inputStream = new BufferedInputStream(new GZIPInputStream(fileWrapper.getFile().getInputStream()));

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(pgsCallbackInterface instanceof PgsToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((PgsToFileCallback) defaultCallbackInterface.getPgsCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					false);
			inputStream.reset();
		}

		pgsCallbackInterface.onPush(inputStream, fileWrapper.getFilename());
	}

	public static void handleLocationTablePush(LocationTableCallbackInterface locationTableCallbackInterface,
												String tmcType) throws IOException {
		GetLocationTableTmc param = new GetLocationTableTmc();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TmcServerUtil.getTmcWsStub().getLocationTableTmc(param).get_return();
		InputStream inputStream = fileWrapper.getFile().getInputStream();

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(locationTableCallbackInterface instanceof LocationTableToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((LocationTableToFileCallback) defaultCallbackInterface.getLocationTableCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					false);
			inputStream.reset();
		}

		locationTableCallbackInterface.onPush(inputStream, fileWrapper.getFilename());
	}

	public static boolean triggerWebServiceBasedOnService(CallbackInterfaces callbackInterfaces, String tmcType) {
		// Incident
		if (tmcType.equals(TmcConstants.TMC_TYPE_INCIDENT)) {
			if (callbackInterfaces.getIncidentCallback() != null) {
				new Thread(new CallIncidentWebService(callbackInterfaces.getIncidentCallback(), tmcType)).start();
			} else {
				log.info("IncidentCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (tmcType.equals(TmcConstants.TMC_TYPE_TRAFFIC_SPEED)) {
			// Traffic Speed
			if (callbackInterfaces.getTrafficSpeedCallback() != null) {
				new Thread(new CallTrafficSpeedWebService(callbackInterfaces.getTrafficSpeedCallback(), tmcType)).start();
			} else {
				log.info("TrafficSpeedCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (tmcType.equals(TmcConstants.TMC_TYPE_TECH_ALARM)) {
			// Technical Alarm
			if (callbackInterfaces.getTechnicalAlarmCallback() != null) {
				new Thread(new CallTechnicalAlarmWebService(callbackInterfaces.getTechnicalAlarmCallback(), tmcType)).start();
			} else {
				log.info("TechnicalAlarmCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (tmcType.equals(TmcConstants.TMC_TYPE_TRAVEL_TIME)) {
			// Travel Time
			if (callbackInterfaces.getTravelTimeCallback() != null) {
				new Thread(new CallTravelTimeWebService(callbackInterfaces.getTravelTimeCallback(), tmcType)).start();
			} else {
				log.info("EATravelTimeCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (tmcType.equals(TmcConstants.TMC_TYPE_TRAVEL_TIME_EA)) {
			// EA Travel Time
			if (callbackInterfaces.getEATravelTimeCallback() != null) {
				new Thread(new CallEATravelTimeWebService(callbackInterfaces.getEATravelTimeCallback(), tmcType)).start();
			} else {
				log.info("EATravelTimeCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (tmcType.equals(TmcConstants.TMC_TYPE_PGS)) {
			// PGS
			if (callbackInterfaces.getPgsCallback() != null) {
				new Thread(new CallPgsWebService(callbackInterfaces.getPgsCallback(), tmcType)).start();
			} else {
				log.info("PgsCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (tmcType.equals(TmcConstants.TMC_TYPE_LOCATION_TABLE)) {
			// Location Table
			if (callbackInterfaces.getLocationTableCallback() != null) {
				new Thread(new CallLocationTableWebService(callbackInterfaces.getLocationTableCallback(), tmcType)).start();
			} else {
				log.info("LocationTableCallbackInterface not provided, ignoring push");
			}
			return true;
		} else {
			log.warn("Unsupported TMC type: " + tmcType);
			return false;
		}
	}
}
