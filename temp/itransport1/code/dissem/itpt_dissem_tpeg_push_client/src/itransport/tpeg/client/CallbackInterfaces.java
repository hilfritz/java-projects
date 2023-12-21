package itransport.tpeg.client;

import itransport.tpeg.client.intf.EATravelTimeCallbackInterface;
import itransport.tpeg.client.intf.IncidentCallbackInterface;
import itransport.tpeg.client.intf.PlannedRoadworkCallbackInterface;
import itransport.tpeg.client.intf.RoadworkCallbackInterface;
import itransport.tpeg.client.intf.TechnicalAlarmCallbackInterface;
import itransport.tpeg.client.intf.TrafficSpeedCallbackInterface;
import itransport.tpeg.client.intf.TravelTimeCallbackInterface;

public class CallbackInterfaces {
	private IncidentCallbackInterface			incidentCallback		= null;
	private TrafficSpeedCallbackInterface		trafficSpeedCallback	= null;
	private TravelTimeCallbackInterface			travelTimeCallback		= null;
	private EATravelTimeCallbackInterface		eaTravelTimeCallback	= null;
	private TechnicalAlarmCallbackInterface		technicalAlarmCallback	= null;
	private RoadworkCallbackInterface			roadworkCallback		= null;
	private PlannedRoadworkCallbackInterface	plannedRoadworkCallback	= null;

	public IncidentCallbackInterface getIncidentCallback() {
		return incidentCallback;
	}

	public void setIncidentCallback(IncidentCallbackInterface incidentCallback) {
		this.incidentCallback = incidentCallback;
	}

	public TrafficSpeedCallbackInterface getTrafficSpeedCallback() {
		return trafficSpeedCallback;
	}

	public void setTrafficSpeedCallback(TrafficSpeedCallbackInterface trafficSpeedCallback) {
		this.trafficSpeedCallback = trafficSpeedCallback;
	}

	public TravelTimeCallbackInterface getTravelTimeCallback() {
		return travelTimeCallback;
	}

	public void setTravelTimeCallback(TravelTimeCallbackInterface travelTimeCallback) {
		this.travelTimeCallback = travelTimeCallback;
	}
	
	public EATravelTimeCallbackInterface getEATravelTimeCallback() {
		return eaTravelTimeCallback;
	}

	public void setEATravelTimeCallback(EATravelTimeCallbackInterface eaTravelTimeCallback) {
		this.eaTravelTimeCallback = eaTravelTimeCallback;
	}

	public TechnicalAlarmCallbackInterface getTechnicalAlarmCallback() {
		return technicalAlarmCallback;
	}

	public void setTechnicalAlarmCallback(TechnicalAlarmCallbackInterface technicalAlarmCallback) {
		this.technicalAlarmCallback = technicalAlarmCallback;
	}

	public RoadworkCallbackInterface getRoadworkCallback() {
		return roadworkCallback;
	}

	public void setRoadworkCallback(RoadworkCallbackInterface roadworkCallback) {
		this.roadworkCallback = roadworkCallback;
	}

	public PlannedRoadworkCallbackInterface getPlannedRoadworkCallback() {
		return plannedRoadworkCallback;
	}

	public void setPlannedRoadworkCallback(PlannedRoadworkCallbackInterface plannedRoadworkCallback) {
		this.plannedRoadworkCallback = plannedRoadworkCallback;
	}
}
