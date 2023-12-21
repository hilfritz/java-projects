package itransport.oim.intf.kpe.corba.client;

import itransport.IR;
import itransport.oim.intf.kpe.ServiceLocator;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.ErrorHandler;
import itransport.oim.intf.kpe.util.KPEProperties;
import itransport.oim.intf.kpe.util.KPEUtil;
import itransport.oim.intf.kpe.util.Recorder;

import org.apache.log4j.Logger;

import ITransportKPE.ITransport_KPE_Interface;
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

public class KPEITClient {
    public static int sessionID = -1;
    private final ServiceLocator locator = ServiceLocator.getInstance();
    private String errMsg;
    private final static Logger log = Logger.getLogger(KPEITClient.class);
    
    /**
     * <pre>
     *   long login (in string userName, in string password)
     *     raises (ITransportKPE.AuthenticationFailedException);
     * </pre>
     */
    public synchronized int login() {
        try {
            // if(sessionID != -1) return;
            // 18/01/2006 modified
            
            String userName = KPEProperties.getKPEInterfaceUserName();
            String password = KPEProperties.getKPEInterfacePassword();
            
            log.info(Constant.IT_KPE_DIRECTION + "login() started. " + Recorder.getRecord(userName, password));
            
            // TODO: call corba server to login
            ITransport_KPE_Interface object = locator.getITransport_KPE_Interface();
            sessionID = object.login(userName, password);
            log.info(Constant.IT_KPE_DIRECTION + "login() ended");
            return sessionID;
        } catch (Exception ex) {
            errMsg = Constant.IT_KPE_DIRECTION + "KPEITClient.login() failure";
            KPEUtil.sleep(KPEProperties.getLoginInterval());
            ErrorHandler.handleITKPEInterface(errMsg, ex);
            return -1;
        }
    }
    
    /**
     * <pre>
     *   void logout (in long sessionID)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     */
    public synchronized void logout() {
        try {
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.logout() started");
            // TODO: call Corba Server logout
            ITransport_KPE_Interface object = locator.getITransport_KPE_Interface();
            object.logout(sessionID);
            
            sessionID = -1;
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.logout() end");
        } catch (Exception ex) {
            errMsg = Constant.IT_KPE_DIRECTION + "KPEITClient.logout() failure";
            ErrorHandler.handleITKPEInterface(errMsg, ex);
        }
    }
    
    public synchronized void resetSessionID() {
        sessionID = -1;
    }
    
    /**
     * <pre>
     *   ITransportKPE.Word sendIncidentData (in long sessionID,
     *        in ITransportKPE.IncidentData incidentData)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param _ir
     *            IR
     * @return short
     */
    public short sendIncidentData(IR _ir) {
        try {
            
            // log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendIncidentData(IR) started. " +
            // Recorder.getRecord(sessionID, _ir));
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendIncidentData(IR:" + _ir.irmain.IR_ID + ") started ");
            
            IncidentData incident = itransport.oim.intf.kpe.util.IRHelper.getKPEIR(_ir);
            ITransport_KPE_Interface object = locator.getITransport_KPE_Interface();
            short result = object.sendIncidentData(sessionID, incident);
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendIncidentData(IR:" + _ir.irmain.IR_ID + ") end - "
                    + result);
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_KPE_DIRECTION + "KPEITClient.sendIncidentData(IR:" + _ir.irmain.IR_ID + ") failure";
            ErrorHandler.handleITKPEInterface(errMsg, ex);
            return Constant.FAILURE;
            // return Constant.SUCCESS ;
        }
    }
    
    /**
     * <pre>
     *   ITransportKPE.Word sendTrafficData (in long sessionID,
     *                                       in long long dateTime,
     *        in ITransportKPE.TrafficDataSeq trafficData)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param dateTime
     *            long
     * @param trafficData
     *            TrafficData[]
     * @return short
     */
    public short sendTrafficData(long dateTime, TrafficData[] trafficData) {
        try {
            // log.info(Constant.IT_KPE_DIRECTION + "sendTrafficData() started. " +
            // Recorder.getRecord(sessionID, dateTime, trafficData));
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendTrafficData() started. "
                    + Recorder.getRecordWithoutContent(sessionID, dateTime, trafficData));
            
            ITransport_KPE_Interface object = locator.getITransport_KPE_Interface();
            short result = object.sendTrafficData(sessionID, dateTime, trafficData);
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendTrafficData() end - " + result);
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_KPE_DIRECTION + "KPEITClient.sendTrafficData() failure";
            ErrorHandler.handleITKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     *   ITransportKPE.Word sendTravelTimeData (in long sessionID,
     *                                          in long long dateTime,
     *        in ITransportKPE.TravelTimeDataSeq travelTimeData)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param dateTime
     *            long
     * @param travelTimeData
     *            TravelTimeData[]
     * @return short
     */
    public short sendTravelTimeData(long dateTime, TravelTimeData[] travelTimeData) {
        try {
            log.info(Constant.IT_KPE_DIRECTION + "sendTravelTimeData() started. "
                    + Recorder.getRecord(sessionID, dateTime, travelTimeData));
            
            // log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendTravelTimeData() started. " +
            // Recorder.getRecordWithoutContent(sessionID, dateTime, travelTimeData));
            // ////////////////////////// March 2006 ////////////////////
            int index = 0;
            if (travelTimeData != null)
                index = travelTimeData.length;
            else
                return Constant.FAILURE;
            ;
            
            for (int i = 0; i < index; i++) {
                // log.info(Constant.IT_KPE_DIRECTION + "sendTravelTimeData() started. " + i +
                // travelTimeData[i].destination.substring(0,6) );
                if (travelTimeData[i].destination.substring(0, 9).compareToIgnoreCase("ttkpemce_") == 0) {
                    travelTimeData[i].destination = travelTimeData[i].destination.substring(9,
                            travelTimeData[i].destination.length());
                    
                }
                ;
                
                if (travelTimeData[i].origin.substring(0, 9).compareToIgnoreCase("ttkpemce_") == 0) {
                    travelTimeData[i].origin = travelTimeData[i].origin.substring(9, travelTimeData[i].origin.length());
                }
                ;
                
            }
            
            // ////////////////////////
            ITransport_KPE_Interface object = locator.getITransport_KPE_Interface();
            short result = object.sendTravelTimeData(sessionID, dateTime, travelTimeData);
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendTravelTimeData() end, returned value is :" + result);
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_KPE_DIRECTION + "KPEITClient.sendTravelTimeData() failure";
            ErrorHandler.handleITKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     *   ITransportKPE.Word sendSignBoardDisplay (in long sessionID,
     *                                            in string equipmentID,
     *                                            in string bitmapDisplay,
     *                                            in string textDisplay)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param equipmentID
     *            String
     * @param bitmapDisplay
     *            String
     * @param textDisplay
     *            String
     * @return short
     */
    public short sendSignBoardDisplay(String equipmentID, String bitmapDisplay, String textDisplay) {
        try {
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendSignBoardDisplay() started. "
                    + Recorder.getRecord(sessionID, equipmentID, bitmapDisplay, textDisplay));
            ITransport_KPE_Interface object = locator.getITransport_KPE_Interface();
            short result = object.sendSignBoardDisplay(sessionID, equipmentID, bitmapDisplay, textDisplay);
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendSignBoardDisplay() end - " + result);
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_KPE_DIRECTION + "KPEITClient.sendSignBoardDisplay() failure";
            ErrorHandler.handleITKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     *   ITransportKPE.Word sendSignBoardStatus (in long sessionID,
     *                                           in string equipmentID,
     *                                           in boolean status)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param equipmentID
     *            String
     * @param status
     *            boolean
     * @return short
     */
    public short sendSignBoardStatus(String equipmentID, boolean status) {
        try {
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendSignBoardStatus() started. "
                    + Recorder.getRecord(sessionID, equipmentID, status));
            ITransport_KPE_Interface object = locator.getITransport_KPE_Interface();
            short result = object.sendSignBoardStatus(sessionID, equipmentID, status);
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendSignBoardStatus() end - " + result);
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_KPE_DIRECTION + "KPEITClient.sendSignBoardStatus() failure";
            ErrorHandler.handleITKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     *   ITransportKPE.Word sendCameraStatus (in long sessionID, in string cameraID,
     *                                        in boolean status)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param cameraID
     *            String
     * @param status
     *            boolean
     * @return short
     */
    public short sendCameraStatus(String cameraID, boolean status) {
        try {
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendCameraStatus() started. "
                    + Recorder.getRecord(sessionID, cameraID, status));
            ITransport_KPE_Interface object = locator.getITransport_KPE_Interface();
            short result = object.sendCameraStatus(sessionID, cameraID, status);
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendCameraStatus() end - " + result);
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_KPE_DIRECTION + "KPEITClient.sendCameraStatus() failure";
            ErrorHandler.handleITKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     *   ITransportKPE.Word sendRecommendedAction (in long sessionID,
     *                                             in long incidentID,
     *                                             in long inferencePlanID,
     *                                             in string recommendedAction)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param incidentID
     *            int
     * @param inferencePlanID
     *            int
     * @param recommendedAction
     *            String
     * @return short
     */
    public short sendRecommendedAction(int incidentID, int inferencePlanID, String recommendedAction) {
        try {
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendRecommendedAction() started. "
                    + Recorder.getRecord(sessionID, incidentID, inferencePlanID, recommendedAction));
            ITransport_KPE_Interface object = locator.getITransport_KPE_Interface();
            short result = object.sendRecommendedAction(sessionID, incidentID, inferencePlanID, recommendedAction);
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.sendRecommendedAction() end - " + result);
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_KPE_DIRECTION + "KPEITClient.sendRecommendedAction() failure";
            ErrorHandler.handleITKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     *   ITransportKPE.Word ackRecommendedAction (in long sessionID,
     *                                            in long incidentID,
     *                                            in long inferencePlanID,
     *                                            in boolean actionTaken)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param incidentID
     *            int
     * @param inferencePlanID
     *            int
     * @param actionTaken
     *            boolean
     * @return short
     * @exception Exception
     */
    /*
     * public short ackRecommendedAction(int incidentID, int inferencePlanID, boolean actionTaken) throws Exception {
     * log.info(Constant.IT_KPE_DIRECTION + "ackRecommendedAction() started. Parameters passed in : " + "sessionID=" +
     * sessionID + ", incidentID=" + incidentID + ", inferencePlanID=" + inferencePlanID + ", actionTaken=" +
     * actionTaken); log.info(Constant.IT_KPE_DIRECTION + "ackRecommendedAction() end"); return (short) 0; }
     */

    /**
     * <pre>
     *   ITransportKPE.Word updateLabels (in long sessionID,
     *                                    in ITransportKPE.Word lableCategory,
     *                                    in ITransportKPE.LabelDataSeq labelData)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param lableCategory
     *            short
     * @param labelData
     *            LabelData[]
     * @return short
     */
    public short updateLabels(short lableCategory, LabelData[] labelData) {
        try {
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.updateLabels() started. "
                    + Recorder.getRecord(sessionID, lableCategory, labelData));
            ITransport_KPE_Interface object = locator.getITransport_KPE_Interface();
            short result = object.updateLabels(sessionID, lableCategory, labelData);
            log.info(Constant.IT_KPE_DIRECTION + "KPEITClient.updateLabels() end - " + result);
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_KPE_DIRECTION + "KPEITClient.updateLabels() failure";
            ErrorHandler.handleITKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
}
