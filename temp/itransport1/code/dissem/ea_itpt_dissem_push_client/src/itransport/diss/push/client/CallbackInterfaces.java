package itransport.diss.push.client;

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

public class CallbackInterfaces {
	private IncidentCallbackInterface			incidentCallback			= null;
	private TrafficDataCallbackInterface		trafficDataCallback			= null;
	private TrafficDataTimeCallbackInterface	trafficDataTimeCallback		= null;
	private TrafficDataVolCallbackInterface		trafficDataVolCallback		= null;
	private TrafficDataSpdCallbackInterface		trafficDataSpdCallback		= null;
	private TrafficDataSpdBandCallbackInterface	trafficDataSpdBandCallback	= null;
	private VMSCallbackInterface				vmsCallback					= null;
	private FullGraphicVMSCallbackInterface		fgvmsCallback				= null;		//WangDa
	private TravelTimeCallbackInterface			travelTimeCallback			= null;
	private RoadOpeningCallbackInterface		roadOpeningCallback			= null;
	private PlannedRoadOpeningCallbackInterface	plannedRoadOpeningCallback	= null;
	private ERPRateCallbackInterface			erpRateCallback				= null;
	private TechnicalAlarmCallbackInterface		technicalAlarmCallback		= null;
	private PGSCallbackInterface				pgsCallbackInterface		= null;
	private StaticImageCallbackInterface		staticImageCallback			= null;
	private StaticFileCallbackInterface			staticFileCallback			= null;
	private TravelTimeEaCallbackInterface		travelTimeEaCallback		= null;

	public IncidentCallbackInterface getIncidentCallback() {
		return incidentCallback;
	}

	public void setIncidentCallback(IncidentCallbackInterface incidentCallback) {
		this.incidentCallback = incidentCallback;
	}

	public TrafficDataCallbackInterface getTrafficDataCallback() {
		return trafficDataCallback;
	}

	public void setTrafficDataCallback(TrafficDataCallbackInterface trafficDataCallback) {
		this.trafficDataCallback = trafficDataCallback;
	}

	public TrafficDataTimeCallbackInterface getTrafficDataTimeCallback() {
		return trafficDataTimeCallback;
	}

	public void setTrafficDataTimeCallback(TrafficDataTimeCallbackInterface trafficDataTimeCallback) {
		this.trafficDataTimeCallback = trafficDataTimeCallback;
	}

	public TrafficDataVolCallbackInterface getTrafficDataVolCallback() {
		return trafficDataVolCallback;
	}

	public void setTrafficDataVolCallback(TrafficDataVolCallbackInterface trafficDataVolCallback) {
		this.trafficDataVolCallback = trafficDataVolCallback;
	}

	public TrafficDataSpdCallbackInterface getTrafficDataSpdCallback() {
		return trafficDataSpdCallback;
	}

	public void setTrafficDataSpdCallback(TrafficDataSpdCallbackInterface trafficDataSpdCallback) {
		this.trafficDataSpdCallback = trafficDataSpdCallback;
	}

	public TrafficDataSpdBandCallbackInterface getTrafficDataSpdBandCallback() {
		return trafficDataSpdBandCallback;
	}

	public void setTrafficDataSpdBandCallback(TrafficDataSpdBandCallbackInterface trafficDataSpdBandCallback) {
		this.trafficDataSpdBandCallback = trafficDataSpdBandCallback;
	}

	public VMSCallbackInterface getVmsCallback() {
		return vmsCallback;
	}

	public void setVmsCallback(VMSCallbackInterface vmsCallback) {
		this.vmsCallback = vmsCallback;
	}
	
	/**
	 * @author dwang
	 * @return
	 */
	public FullGraphicVMSCallbackInterface getFgvmsCallback() {
		return fgvmsCallback;
	}

	/**
	 * @author dwang
	 * @param fgvmsCallback
	 */
	public void setFgvmsCallback(FullGraphicVMSCallbackInterface fgvmsCallback) {
		this.fgvmsCallback = fgvmsCallback;
	}

	public TravelTimeCallbackInterface getTravelTimeCallback() {
		return travelTimeCallback;
	}

	public void setTravelTimeCallback(TravelTimeCallbackInterface travelTimeCallback) {
		this.travelTimeCallback = travelTimeCallback;
	}

	public RoadOpeningCallbackInterface getRoadOpeningCallback() {
		return roadOpeningCallback;
	}

	public void setRoadOpeningCallback(RoadOpeningCallbackInterface roadOpeningCallback) {
		this.roadOpeningCallback = roadOpeningCallback;
	}

	public PlannedRoadOpeningCallbackInterface getPlannedRoadOpeningCallback() {
		return plannedRoadOpeningCallback;
	}

	public void setPlannedRoadOpeningCallback(PlannedRoadOpeningCallbackInterface plannedRoadOpeningCallback) {
		this.plannedRoadOpeningCallback = plannedRoadOpeningCallback;
	}

	public ERPRateCallbackInterface getErpRateCallback() {
		return erpRateCallback;
	}

	public void setErpRateCallback(ERPRateCallbackInterface erpRateCallback) {
		this.erpRateCallback = erpRateCallback;
	}

	public TechnicalAlarmCallbackInterface getTechnicalAlarmCallback() {
		return technicalAlarmCallback;
	}

	public void setTechnicalAlarmCallback(TechnicalAlarmCallbackInterface technicalAlarmCallback) {
		this.technicalAlarmCallback = technicalAlarmCallback;
	}

	public StaticImageCallbackInterface getStaticImageCallback() {
		return staticImageCallback;
	}

	public void setStaticImageCallback(StaticImageCallbackInterface staticImageCallback) {
		this.staticImageCallback = staticImageCallback;
	}

	public StaticFileCallbackInterface getStaticFileCallback() {
		return staticFileCallback;
	}

	public void setStaticFileCallback(StaticFileCallbackInterface staticFileCallback) {
		this.staticFileCallback = staticFileCallback;
	}

	public PGSCallbackInterface getPgsCallbackInterface() {
		return pgsCallbackInterface;
	}

	public void setPgsCallbackInterface(PGSCallbackInterface pgsCallbackInterface) {
		this.pgsCallbackInterface = pgsCallbackInterface;
	}

	public TravelTimeEaCallbackInterface getTravelTimeEaCallback() {
		return travelTimeEaCallback;
	}

	public void setTravelTimeEaCallback(TravelTimeEaCallbackInterface travelTimeEaCallback) {
		this.travelTimeEaCallback = travelTimeEaCallback;
	}

}
