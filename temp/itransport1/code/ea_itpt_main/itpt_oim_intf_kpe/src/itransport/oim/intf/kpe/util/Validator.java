package itransport.oim.intf.kpe.util;

import org.apache.log4j.Logger;

import ITransportKPE.IncidentData;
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

public class Validator {
    private final static Logger log = Logger.getLogger(Validator.class);
    
    // This buffer only for testing purpose Mark by Yang xiaobo November 2005
    private Validator() {
    }
    
    /**
     * Checks For Incident Data validity
     * 
     * @param data
     *            IncidentData
     * @return boolean
     */
    public static boolean validateIncidentData(IncidentData data) {
        /*
         * try { log.info("[Validator]validateIncidentData() started"); if (!validateIncident(data.incidentID,
         * data.incidentType)) return false;
         * 
         * if (validateUpDnPoint(data.upPoint, data.dnPoint)) return false;
         * 
         * if (validateCauseSource(data.causeSource, data.source)) return false;
         * 
         * if (validateLocation(data.locationType, data.locationCode, data.locationDetail)) return false;
         * 
         * if (validateMiscellaneous(data.startDateTime, data.roadName, data.direction, data.laneBlockage, data.status))
         * return false;
         * 
         * if (validateMandatoryIncident(data)) return false;
         * 
         * }catch (Exception ex) { log.info("[Validator]validateIncidentData() error", ex); return false; }
         */
        return true;
    }
    
    /**
     * Validates the traffic data pushed from KpeItpms
     * 
     * @param data
     *            TrafficData[]
     * @return boolean
     */
    public static boolean validateTrafficData(TrafficData[] data) {
        // if any of the equipment is wrong, throughs all bunch as failure
        /*
         * int length = data.length; for (int i = 0; i < length; i++) { if
         * (!buffer.getAidBuffer().contains(data[i].equipmentID)) { log.info("[Validator]invalid EquipmentID : " +
         * data[i].equipmentID); return false; } }
         */
        return true;
    }
    
    /**
     * Validates the travel time pushed from KpeItpms
     * 
     * @param data
     *            TravelTimeData[]
     * @return boolean
     */
    public static boolean validateTravelTimeData(TravelTimeData[] data) {
        int length = data.length;
        
        for (int i = 0; i < length; i++) {
            /*
             * if ( (!buffer.getExitEntranceCodes().contains(data[i].origin)) ||
             * (!buffer.getExitEntranceCodes().contains(data[i].destination))) {
             * log.info("[Validator]invalid Origin/Destination : " + data[i].origin + "/" + data[i].destination); return
             * false; }
             */

            if (data[i].travelTime > 99) {
                log.info("[Validator]invalid Travel Time : " + data[i].travelTime);
                return false;
            }
        }
        return true;
    }
    
    /**
     * Validates SignBoardDisplay input from KpeItpms
     * 
     * @param equipmentID
     *            String
     * @param bitmapDisplay
     *            String
     * @param textDisplay
     *            String
     * @return boolean
     */
    public static boolean validateSignBoardDisplay(String equipmentID, String bitmapDisplay, String textDisplay) {
        
        // may be needed enhancement by adding aditional criteria for validation
        /*
         * if (!buffer.getSignIdBuffer().contains(equipmentID)) { log.info("[Validator]invalid EquipmentID : " +
         * equipmentID); return false; }
         */
        return true;
    }
    
    /**
     * Validates SignBoardStatus input from KpeItpms
     * 
     * @param equipmentID
     *            String
     * @param status
     *            boolean
     * @return boolean
     */
    public static boolean validateSignBoardStatus(String equipmentID, boolean status) {
        /*
         * if (!buffer.getSignIdBuffer().contains(equipmentID)) { log.info("[Validator]invalid EquipmentID : " +
         * equipmentID); return false; }
         */
        return true;
    }
    
    /**
     * Validates barriersStatus input from KpeItpms
     * 
     * @param barriersID
     *            String
     * @param status
     *            int
     * @return boolean
     */
    public static boolean validateBarriersStatus(String barriersID, int status) {
        /*
         * if (!buffer.getBarriersIdBuffer().contains(barriersID)) { log.info("[Validator]invalid BarriersID : " +
         * barriersID); return false; }
         */
        if (status < 0 || status > 2) {
            log.info("[Validator]invalid Barriers Status : " + status);
            return false;
        }
        // 0: open; 1:closed; 2:failure
        
        return true;
    }
    
    /**
     * Validates cameraStatus input from KpeItpms
     * 
     * @param cameraID
     *            String
     * @param status
     *            boolean
     * @return boolean
     */
    public static boolean validateCameraStatus(String cameraID, boolean status) {
        
        /*
         * if (!buffer.getCctvIdBuffer().contains(cameraID)) { log.info("[Validator]invalid CameraID : " + cameraID);
         * return false; }
         */
        return true;
    }
    
    /**
     * validate AckRecommendedAction
     * 
     * @param incidentID
     *            int
     * @param inferencePlanID
     *            int
     * @param action
     *            boolean
     * @return boolean
     * */
    public static boolean validateAckRecommendedAction(int incidentID, int inferencePlanID, boolean action) {
        if (incidentID == -1) {
            log.info("[Validator]invalid incidentID : " + incidentID);
            return false;
        }
        
        if (inferencePlanID == -1) {
            log.info("[Validator]invalid inferencePlanID : " + inferencePlanID);
            return false;
        }
        return true;
    }
}
