package itransport.oim.intf.kpe.util;

import itransport.IR;
import itransport.utils.StringUtil;
import ITransportKPE.IncidentData;
import ITransportKPE.LabelData;
import ITransportKPE.TrafficData;
import ITransportKPE.TravelTimeData;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public class Recorder {
    private Recorder() {
    }
    
    public static String getRecord(String user, String password) {
        final StringBuffer buffer = new StringBuffer(" : userName=");
        buffer.append(user);
        buffer.append(", password=");
        buffer.append(password);
        return buffer.toString();
    }
    
    public static String getRecord(int sessionID, IncidentData incidentData) {
        final StringBuffer buffer = new StringBuffer("(IncidentData) : sessionID=");
        buffer.append(sessionID);
        buffer.append(",incidentData=");
        buffer.append(incidentData.toString());
        return buffer.toString();
    }
    
    public static String getRecord(int sessionID, long dateTime, TrafficData[] trafficData) {
        final StringBuffer buffer = new StringBuffer(" : sessionID=");
        String append = "";
        buffer.append(sessionID);
        buffer.append(", dateTime=");
        buffer.append(dateTime);
        
        int index = 0;
        if (trafficData != null)
            index = trafficData.length;
        
        append = ", TrafficData[] length=";
        buffer.append(append);
        buffer.append(index);
        
        if (index > 0)
            buffer.append(", content {");
        
        for (int i = 0; i < index; i++) {
            if (i == (index - 1))
                append = trafficData[i].toString() + "}";
            else
                append = trafficData[i].toString() + ",\n";
            buffer.append(append);
        }
        
        return buffer.toString();
    }
    
    public static String getRecordWithoutContent(int sessionID, long dateTime, TrafficData[] trafficData) {
        final StringBuffer buffer = new StringBuffer(" : sessionID=");
        String append = "";
        buffer.append(sessionID);
        buffer.append(", dateTime=");
        buffer.append(dateTime);
        
        int index = 0;
        if (trafficData != null)
            index = trafficData.length;
        
        append = ", TrafficData[] length=";
        buffer.append(append);
        buffer.append(index);
        
        return buffer.toString();
    }
    
    public static String getRecord(int sessionID, long dateTime, TravelTimeData[] travelTimeData) {
        final StringBuffer buffer = new StringBuffer(" in : sessionID=");
        String append = "";
        buffer.append(sessionID);
        buffer.append(", dateTime=");
        buffer.append(dateTime);
        
        int index = 0;
        if (travelTimeData != null)
            index = travelTimeData.length;
        
        append = ", TravelTimeData[] length=";
        buffer.append(append);
        buffer.append(index);
        
        if (index > 0)
            buffer.append(", content {");
        
        for (int i = 0; i < index; i++) {
            if (i == (index - 1))
                append = travelTimeData[i].toString() + "}";
            else
                append = travelTimeData[i].toString() + ",\n";
            buffer.append(append);
        }
        return buffer.toString();
    }
    
    public static String getRecordWithoutContent(int sessionID, long dateTime, TravelTimeData[] travelTimeData) {
        final StringBuffer buffer = new StringBuffer(" in : sessionID=");
        String append = "";
        buffer.append(sessionID);
        buffer.append(", dateTime=");
        buffer.append(dateTime);
        
        int index = 0;
        if (travelTimeData != null)
            index = travelTimeData.length;
        
        append = ", TravelTimeData[] length=";
        buffer.append(append);
        buffer.append(index);
        
        return buffer.toString();
    }
    
    public static String getRecord(int sessionID, String equipmentID, String bitmapDisplay, String textDisplay) {
        final StringBuffer buffer = new StringBuffer(" : sessionID=");
        buffer.append(sessionID);
        buffer.append(", equipmentID=");
        buffer.append(equipmentID);
        buffer.append(", bitmapDisplay=");
        buffer.append(bitmapDisplay);
        buffer.append(", textDisplay=");
        buffer.append(textDisplay);
        return buffer.toString();
    }
    
    public static String getRecord(int sessionID, String equipmentID, boolean status) {
        final StringBuffer buffer = new StringBuffer(" : sessionID=");
        buffer.append(sessionID);
        buffer.append(", equipmentID=");
        buffer.append(equipmentID);
        buffer.append(", status=");
        buffer.append(status);
        return buffer.toString();
    }
    
    public static String getRecord(int sessionID, String barriersID, int status) {
        final StringBuffer buffer = new StringBuffer(" : sessionID=");
        buffer.append(", barriersID=");
        buffer.append(barriersID);
        buffer.append(", status=");
        buffer.append(status);
        return buffer.toString();
    }
    
    public static String getRecord(int sessionID, int incidentID, int inferencePlanID, String recommendedAction) {
        final StringBuffer buffer = new StringBuffer(" : sessionID=");
        buffer.append(sessionID);
        buffer.append(", incidentID=");
        buffer.append(incidentID);
        buffer.append(", inferencePlanID");
        buffer.append(inferencePlanID);
        buffer.append(", recommendedAction=");
        buffer.append(recommendedAction);
        return buffer.toString();
    }
    
    public static String getRecord(int sessionID, int incidentID, int inferencePlanID, boolean actionTaken) {
        final StringBuffer buffer = new StringBuffer("Parameters passed in : sessionID=");
        buffer.append(sessionID);
        buffer.append(", incidentID=");
        buffer.append(incidentID);
        buffer.append(", inferencePlanID=");
        buffer.append(inferencePlanID);
        buffer.append(", actionTaken=");
        buffer.append(actionTaken);
        return buffer.toString();
    }
    
    public static String getRecord(int sessionID, short lableCategory, LabelData[] labelData) {
        final StringBuffer buffer = new StringBuffer("Parameters passed in : sessionID=");
        String append = "";
        buffer.append(sessionID);
        buffer.append(", lableCategory=");
        buffer.append(lableCategory);
        
        int index = 0;
        if (labelData != null)
            index = labelData.length;
        
        append = ", LabelData[] length=";
        buffer.append(append);
        buffer.append(index);
        
        if (index > 0)
            buffer.append(", content {");
        
        for (int i = 0; i < index; i++) {
            if (i == (index - 1))
                append = StringUtil.convertTo1Line(labelData[i].toString()) + "}";
            else
                append = StringUtil.convertTo1Line(labelData[i].toString()) + ",\n";
            buffer.append(append);
        }
        return buffer.toString();
    }
    
    public static String getRecord(int sessionID, IR ir) {
        final StringBuffer buffer = new StringBuffer("<IR> : sessionID=");
        buffer.append(sessionID);
        buffer.append(", ir = ");
        // version 6.00 ,cause exception......
        // /buffer.append(ir.toString());
        // ///
        // buffer.append(StringUtil.convertTo1Line(ir.toString()));
        return buffer.toString();
    }

	public static String getRecord(int sessionID, String equipmentID,
			byte[] message) {
		final StringBuffer buffer = new StringBuffer("(SignBoardDisplayImage) : sessionID=");
		buffer.append(sessionID);
		buffer.append(",equipmentID=");
		buffer.append(equipmentID);
		buffer.append(",message.length=");
		buffer.append(message.length);
		return buffer.toString();
	}
}