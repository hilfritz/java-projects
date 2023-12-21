package itransport.tpeg.util;

import itransport.tpeg.client.CallbackInterfaces;
import itransport.tpeg.client.file.EATravelTimeToFileCallback;
import itransport.tpeg.client.file.IncidentToFileCallback;
import itransport.tpeg.client.file.PlannedRoadworkToFileCallback;
import itransport.tpeg.client.file.RoadworkToFileCallback;
import itransport.tpeg.client.file.TechnicalAlarmToFileCallback;
import itransport.tpeg.client.file.TrafficSpeedToFileCallback;
import itransport.tpeg.client.file.TravelTimeToFileCallback;
import itransport.tpeg.client.intf.EATravelTimeCallbackInterface;
import itransport.tpeg.client.intf.IncidentCallbackInterface;
import itransport.tpeg.client.intf.PlannedRoadworkCallbackInterface;
import itransport.tpeg.client.intf.RoadworkCallbackInterface;
import itransport.tpeg.client.intf.TechnicalAlarmCallbackInterface;
import itransport.tpeg.client.intf.TrafficSpeedCallbackInterface;
import itransport.tpeg.client.intf.TravelTimeCallbackInterface;
import itransport.tpeg.util.ws.CallEATravelTimeWebService;
import itransport.tpeg.util.ws.CallIncidentWebService;
import itransport.tpeg.util.ws.CallPlannedRoadworkWebService;
import itransport.tpeg.util.ws.CallRoadworkWebService;
import itransport.tpeg.util.ws.CallTechnicalAlarmWebService;
import itransport.tpeg.util.ws.CallTrafficSpeedWebService;
import itransport.tpeg.util.ws.CallTravelTimeWebService;
import itransport.tpeg.ws.TpegWsStub.FileWrapper;
import itransport.tpeg.ws.TpegWsStub.GetEATravelTimeTpeg;
import itransport.tpeg.ws.TpegWsStub.GetIncidentTpeg;
import itransport.tpeg.ws.TpegWsStub.GetPlannedRoadworkTpeg;
import itransport.tpeg.ws.TpegWsStub.GetRoadworkTpeg;
import itransport.tpeg.ws.TpegWsStub.GetTechAlarmTpeg;
import itransport.tpeg.ws.TpegWsStub.GetTrafficSpeedTpeg;
import itransport.tpeg.ws.TpegWsStub.GetTravelTimeTpeg;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

import org.apache.log4j.Logger;

public class PushHelper {
	private static Logger				log							= Logger.getLogger(PushHelper.class);
	private static CallbackInterfaces	defaultCallbackInterface	= TpegServerUtil.generateDefaultCallbackInterfaces();

	private static int					READ_LIMIT					= 100 * 1024 * 1024;

	/*
	 * For traffic speed, the incoming stream is GZIP, so must wrapped with
	 * GZIPInputStream before using
	 */
	public static
			void
			handleTrafficSpeedPush(TrafficSpeedCallbackInterface trafficSpeedCallback, String tpegType)
																										throws IOException {
		GetTrafficSpeedTpeg param = new GetTrafficSpeedTpeg();

		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TpegServerUtil.getTpegWsStub().getTrafficSpeedTpeg(param).get_return();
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
			handleIncidentPush(IncidentCallbackInterface incidentCallback, String tpegType) throws IOException {
		GetIncidentTpeg param = new GetIncidentTpeg();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TpegServerUtil.getTpegWsStub().getIncidentTpeg(param).get_return();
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
			handleTechnicalAlarmPush(TechnicalAlarmCallbackInterface technicalAlarmCallback, String tpegType)
																												throws IOException {
		GetTechAlarmTpeg param = new GetTechAlarmTpeg();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TpegServerUtil.getTpegWsStub().getTechAlarmTpeg(param).get_return();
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
			handleTravelTimePush(TravelTimeCallbackInterface travelTimeCallback, String tpegType) throws IOException {
		GetTravelTimeTpeg param = new GetTravelTimeTpeg();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TpegServerUtil.getTpegWsStub().getTravelTimeTpeg(param).get_return();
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
			EATravelTimeCallbackInterface eaTravelTimeCallback, String tpegType)
			throws IOException {
		GetEATravelTimeTpeg param = new GetEATravelTimeTpeg();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TpegServerUtil.getTpegWsStub().getEATravelTimeTpeg(param).get_return();
		InputStream inputStream = new BufferedInputStream(new GZIPInputStream(fileWrapper.getFile().getInputStream()));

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

	public static void
			handleRoadworkPush(RoadworkCallbackInterface roadworkTimeCallback, String tpegType) throws IOException {
		GetRoadworkTpeg param = new GetRoadworkTpeg();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TpegServerUtil.getTpegWsStub().getRoadworkTpeg(param).get_return();
		InputStream inputStream = new BufferedInputStream(new GZIPInputStream(fileWrapper.getFile().getInputStream()));

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(roadworkTimeCallback instanceof RoadworkToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((RoadworkToFileCallback) defaultCallbackInterface.getRoadworkCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					false);
			inputStream.reset();
		}

		roadworkTimeCallback.onPush(inputStream, fileWrapper.getFilename());
	}

	public static void handlePlannedRoadworkPush(PlannedRoadworkCallbackInterface plannedRoadworkTimeCallback,
													String tpegType) throws IOException {
		GetPlannedRoadworkTpeg param = new GetPlannedRoadworkTpeg();
		param.setUsername(ConfigLoader.getUsername());
		param.setPassword(ConfigLoader.getPassword());

		FileWrapper fileWrapper = TpegServerUtil.getTpegWsStub().getPlannedRoadworkTpeg(param).get_return();
		InputStream inputStream = new BufferedInputStream(new GZIPInputStream(fileWrapper.getFile().getInputStream()));

		// If client have provide custom implementation, save to hdd first for
		// verification
		if (!(plannedRoadworkTimeCallback instanceof PlannedRoadworkToFileCallback)) {
			inputStream.mark(READ_LIMIT);
			((PlannedRoadworkToFileCallback) defaultCallbackInterface.getPlannedRoadworkCallback()).onPush(inputStream,
					fileWrapper.getFilename(),
					false);
			inputStream.reset();
		}

		plannedRoadworkTimeCallback.onPush(inputStream, fileWrapper.getFilename());
	}

	public static boolean triggerWebServiceBasedOnService(CallbackInterfaces callbackInterfaces, String tpegType) {
		// Incident
		if (tpegType.equals(TpegConstants.TPEG_TYPE_INCIDENT)) {
			if (callbackInterfaces.getIncidentCallback() != null) {
				new Thread(new CallIncidentWebService(callbackInterfaces.getIncidentCallback(), tpegType)).start();
			} else {
				log.info("IncidentCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (tpegType.equals(TpegConstants.TPEG_TYPE_TRAFFIC_SPEED)) {
			// Traffic Speed
			if (callbackInterfaces.getTrafficSpeedCallback() != null) {
				new Thread(new CallTrafficSpeedWebService(callbackInterfaces.getTrafficSpeedCallback(), tpegType)).start();
			} else {
				log.info("TrafficSpeedCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (tpegType.equals(TpegConstants.TPEG_TYPE_TECH_ALARM)) {
			// Technical Alarm
			if (callbackInterfaces.getTechnicalAlarmCallback() != null) {
				new Thread(new CallTechnicalAlarmWebService(callbackInterfaces.getTechnicalAlarmCallback(), tpegType)).start();
			} else {
				log.info("TechnicalAlarmCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (tpegType.equals(TpegConstants.TPEG_TYPE_TRAVEL_TIME)) {
			// Travel Time
			if (callbackInterfaces.getTravelTimeCallback() != null) {
				new Thread(new CallTravelTimeWebService(callbackInterfaces.getTravelTimeCallback(), tpegType)).start();
			} else {
				log.info("TravelTimeCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (tpegType.equals(TpegConstants.TPEG_TYPE_TRAVEL_TIME_EA)) {
			// EA Travel Time
			if (callbackInterfaces.getEATravelTimeCallback() != null) {
				new Thread(new CallEATravelTimeWebService(callbackInterfaces.getEATravelTimeCallback(), tpegType)).start();
			} else {
				log.info("EATravelTimeCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (tpegType.equals(TpegConstants.TPEG_TYPE_ROADWORK)) {
			// Roadwork
			if (callbackInterfaces.getRoadworkCallback() != null) {
				new Thread(new CallRoadworkWebService(callbackInterfaces.getRoadworkCallback(), tpegType)).start();
			} else {
				log.info("RoadworkCallbackInterface not provided, ignoring push");
			}
			return true;
		} else if (tpegType.equals(TpegConstants.TPEG_TYPE_PLANNED_ROADWORK)) {
			// Planned Roadwork
			if (callbackInterfaces.getPlannedRoadworkCallback() != null) {
				new Thread(new CallPlannedRoadworkWebService(callbackInterfaces.getPlannedRoadworkCallback(), tpegType)).start();
			} else {
				log.info("PlannedRoadworkCallbackInterface not provided, ignoring push");
			}
			return true;
		} else {
			log.warn("Unsupported TPEG type: " + tpegType);
			return false;
		}
	}
}
