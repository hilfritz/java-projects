package itransport.oim.oie.alert;

/**
 * <p>
 * Title: TrafficAlertCamInfo
 * </p>
 * <p>
 * Description: This class is used for capturing camera information for viewing
 * of traffic alerts. Reference to CO_ViewTrafficAlert of class CorbaServerIW
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0, 10 Jun 2003
 */

public class TrafficAlertCamInfo {
	private String _cameraID;
	private short _presetID;

	public TrafficAlertCamInfo() {
		_cameraID = "";
		_presetID = 0;
	}

	public TrafficAlertCamInfo(String cameraID, short presetID) {
		_cameraID = cameraID;
		_presetID = presetID;
	}

	public void setCameraID(String cameraID) {
		_cameraID = cameraID;
	}

	public void setPresetID(short presetID) {
		_presetID = presetID;
	}

	public String getCameraID() {
		return _cameraID;
	}

	public short getPresetID() {
		return _presetID;
	}

}