package itransport.tmc.client;

import itransport.tmc.client.intf.EATravelTimeCallbackInterface;
import itransport.tmc.client.intf.IncidentCallbackInterface;
import itransport.tmc.client.intf.LocationTableCallbackInterface;
import itransport.tmc.client.intf.PgsCallbackInterface;
import itransport.tmc.client.intf.TechnicalAlarmCallbackInterface;
import itransport.tmc.client.intf.TrafficSpeedCallbackInterface;
import itransport.tmc.client.intf.TravelTimeCallbackInterface;

public class CallbackInterfaces {
	private IncidentCallbackInterface		incidentCallback		= null;
	private TrafficSpeedCallbackInterface	trafficSpeedCallback	= null;
	private TravelTimeCallbackInterface		travelTimeCallback		= null;
	private EATravelTimeCallbackInterface	eaTravelTimeCallback	= null;
	private TechnicalAlarmCallbackInterface	technicalAlarmCallback	= null;
	private PgsCallbackInterface			pgsCallback				= null;
	private LocationTableCallbackInterface	locationTableCallback	= null;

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
	
	public EATravelTimeCallbackInterface getEATravelTimeCallback() {
		return eaTravelTimeCallback;
	}

	public void setTravelTimeCallback(TravelTimeCallbackInterface travelTimeCallback) {
		this.travelTimeCallback = travelTimeCallback;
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

	public PgsCallbackInterface getPgsCallback() {
		return pgsCallback;
	}

	public void setPgsCallback(PgsCallbackInterface pgsCallbackInterface) {
		this.pgsCallback = pgsCallbackInterface;
	}

	public LocationTableCallbackInterface getLocationTableCallback() {
		return locationTableCallback;
	}

	public void setLocationTableCallback(LocationTableCallbackInterface locationTableCallback) {
		this.locationTableCallback = locationTableCallback;
	}
}
