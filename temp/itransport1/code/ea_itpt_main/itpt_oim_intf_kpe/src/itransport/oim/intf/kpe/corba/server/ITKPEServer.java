package itransport.oim.intf.kpe.corba.server;

import itransport.oim.intf.kpe.functions.Processor;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.KPEUtil;
import itransport.oim.intf.kpe.util.Recorder;

import org.apache.log4j.Logger;

import ITransportKPE.AuthenticationFailedException;
import ITransportKPE.ITransport_KPE_InterfacePOA;
import ITransportKPE.IncidentData;
import ITransportKPE.InvalidSessionIdException;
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

public class ITKPEServer extends ITransport_KPE_InterfacePOA {
    private itransport.oim.intf.kpe.security.SecurityManager manager = null;
    private final static Logger log = Logger.getLogger(ITKPEServer.class);
    private final Processor processor = BeanFactory.getProcessor();
    
    public ITKPEServer() {
        manager = itransport.oim.intf.kpe.security.SecurityManager.getInstance();
    }
    
    /**
     * <pre>
     *   long login (in string userName, in string password)
     *     raises (ITransportKPE.AuthenticationFailedException);
     * </pre>
     * 
     * @param userName
     *            String
     * @param password
     *            String
     * @return int
     * @exception AuthenticationFailedException
     */
    @Override
    public int login(String userName, String password) throws AuthenticationFailedException {
        try {
            KPEUtil.kpeAccessDenied();
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.login() started. "
                    + Recorder.getRecord(userName, password));
            int sessionID = manager.login(userName, password);
            // TODO: start Timeout Thread Check
            /*
             * monitor = new KPETimeoutMonitor(sessionID); Thread timeoutThread = new Thread(monitor);
             * timeoutThread.start();
             */
            /** end of thread starting */
            
            /** start to run initial delay thread */
            Thread initialThread = new Thread(BeanFactory.getInitialMonitor());
            initialThread.start();
            /** end of thread starting */
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.login() end");
            return sessionID;
        } catch (Exception ex) {
            log.error(Constant.KPE_IT_DIRECTION + " ITKPEServer.login() fail", ex);
            return Constant.FAILURE;
            /****************** Feb 20006 Yang xiaobo ***********/
        }
        
    }
    
    /**
     * <pre>
     *   void logout (in long sessionID)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param sessionID
     *            int
     * @exception InvalidSessionIdException
     */
    @Override
    public void logout(int sessionID) throws InvalidSessionIdException {
        try {
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.logout() started. sessionID=" + sessionID);
            /** stop the monitor and clear it */
            // monitor.stop();
            // monitor = null;
            if (!manager.isValidSession(sessionID))
                throw new InvalidSessionIdException();
            KPEUtil.kpeAccessDenied();
            
            manager.logout(sessionID);
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.logout() end");
        } catch (Exception ex) {
            log.error(Constant.KPE_IT_DIRECTION + " ITKPEServer.logout() failed", ex);
            
        }
    }
    
    /**
     * <pre>
     *   ITransportKPE.Word sendIncidentData (in long sessionID,
     *        in ITransportKPE.IncidentData incidentData)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param sessionID
     *            int
     * @param incidentData
     *            IncidentData
     * @return short
     * @exception InvalidSessionIdException
     */
    @Override
    public short sendIncidentData(int sessionID, IncidentData incidentData) throws InvalidSessionIdException {
        try {
            KPEUtil.kpeAccessDenied();
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendIncidentData() started. "
                    + Recorder.getRecord(sessionID, incidentData));
            manager.throwsInvalidSessionIdException(sessionID);
            
            if (!itransport.oim.intf.kpe.util.Validator.validateIncidentData(incidentData))
                return Constant.FAILURE;
            
            short result = processor.process(incidentData);
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendIncidentData() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITKPEServer.sendIncidentData() Exception", ex);
            return Constant.FAILURE;
            /****************** Feb 20006 Yang xiaobo ***********/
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
     * @param sessionID
     *            int
     * @param dateTime
     *            long
     * @param trafficData
     *            TrafficData[]
     * @return short
     * @exception InvalidSessionIdException
     */
    @Override
    public short sendTrafficData(int sessionID, long dateTime, TrafficData[] trafficData)
            throws InvalidSessionIdException {
        try {
            KPEUtil.kpeAccessDenied();
            // log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendTrafficData() started. " +
            // Recorder.getRecordWithoutContent(sessionID, dateTime, trafficData));
            
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendTrafficData() started. "
                    + Recorder.getRecord(sessionID, dateTime, trafficData));
            
            manager.throwsInvalidSessionIdException(sessionID);
            
            if (!itransport.oim.intf.kpe.util.Validator.validateTrafficData(trafficData))
                return Constant.FAILURE;
            
            short result = processor.processTrafficData(dateTime, trafficData);
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendTrafficData() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITKPEServer.sendTrafficData() Exception", ex);
            return Constant.FAILURE;
            /****************** Feb 20006 Yang xiaobo ***********/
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
     * @param sessionID
     *            int
     * @param dateTime
     *            long
     * @param travelTimeData
     *            TravelTimeData[]
     * @return short
     * @exception InvalidSessionIdException
     */
    @Override
    public short sendTravelTimeData(int sessionID, long dateTime, TravelTimeData[] travelTimeData)
            throws InvalidSessionIdException {
        try {
            KPEUtil.kpeAccessDenied();
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendTravelTimeData() started. "
                    + Recorder.getRecord(sessionID, dateTime, travelTimeData));
            manager.throwsInvalidSessionIdException(sessionID);
            
            if (!itransport.oim.intf.kpe.util.Validator.validateTravelTimeData(travelTimeData))
                return Constant.FAILURE;
            
            short result = processor.process(dateTime, travelTimeData);
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendTravelTimeData() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITKPEServer.sendTravelTimeData() Exception", ex);
            return Constant.FAILURE;
            /****************** Feb 20006 Yang xiaobo ***********/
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
     * @param sessionID
     *            int
     * @param equipmentID
     *            String
     * @param bitmapDisplay
     *            String
     * @param textDisplay
     *            String
     * @return short
     * @exception InvalidSessionIdException
     */
    @Override
    public short sendSignBoardDisplay(int sessionID, String equipmentID, String bitmapDisplay, String textDisplay)
            throws InvalidSessionIdException {
        try {
            KPEUtil.kpeAccessDenied();
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendSignBoardDisplay() started. "
                    + Recorder.getRecord(sessionID, equipmentID, bitmapDisplay, textDisplay));
            manager.throwsInvalidSessionIdException(sessionID);
            
            if (!itransport.oim.intf.kpe.util.Validator.validateSignBoardDisplay(equipmentID, bitmapDisplay,
                    textDisplay))
                return Constant.FAILURE;
            
            short result = processor.process(sessionID, equipmentID, bitmapDisplay, textDisplay);
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendSignBoardDisplay() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITKPEServer.sendSignBoardDisplay() Exception", ex);
            return Constant.FAILURE;
            /****************** Feb 20006 Yang xiaobo ***********/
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
     * @param sessionID
     *            int
     * @param equipmentID
     *            String
     * @param status
     *            boolean
     * @return short
     * @exception InvalidSessionIdException
     */
    @Override
    public short sendSignBoardStatus(int sessionID, String equipmentID, boolean status)
            throws InvalidSessionIdException {
        try {
            KPEUtil.kpeAccessDenied();
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendSignBoardStatus() started. "
                    + Recorder.getRecord(sessionID, equipmentID, status));
            manager.throwsInvalidSessionIdException(sessionID);
            
            if (!itransport.oim.intf.kpe.util.Validator.validateSignBoardStatus(equipmentID, status))
                return Constant.FAILURE;
            
            short result = processor.process(sessionID, equipmentID, status);
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendSignBoardStatus() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITKPEServer.sendSignBoardStatus() Exception", ex);
            return Constant.FAILURE;
            /****************** Feb 20006 Yang xiaobo ***********/
        }
        
    }
    
    /**
     * <pre>
     *   ITransportKPE.Word sendBarriersStatus (in long sessionID,
     *                                          in string barriersID, in long status)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param sessionID
     *            int
     * @param barriersID
     *            String
     * @param status
     *            int
     * @return short
     * @exception InvalidSessionIdException
     */
    @Override
    public short sendBarriersStatus(int sessionID, String barriersID, int status) throws InvalidSessionIdException {
        try {
            KPEUtil.kpeAccessDenied();
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendBarriersStatus() started. "
                    + Recorder.getRecord(sessionID, barriersID, status));
            manager.throwsInvalidSessionIdException(sessionID);
            
            if (!itransport.oim.intf.kpe.util.Validator.validateBarriersStatus(barriersID, status))
                return Constant.FAILURE;
            
            short result = processor.processBarriersStatus(sessionID, barriersID, status);
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendBarriersStatus() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITKPEServer.sendBarriersStatus() Exception", ex);
            return Constant.FAILURE;
            /****************** Feb 20006 Yang xiaobo ***********/
        }
        
    }
    
    /**
     * <pre>
     *   ITransportKPE.Word sendCameraStatus (in long sessionID, in string cameraID,
     *                                        in boolean status)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param sessionID
     *            int
     * @param cameraID
     *            String
     * @param status
     *            boolean
     * @return short
     * @exception InvalidSessionIdException
     */
    @Override
    public short sendCameraStatus(int sessionID, String cameraID, boolean status) throws InvalidSessionIdException {
        try {
            KPEUtil.kpeAccessDenied();
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendCameraStatus() started. "
                    + Recorder.getRecord(sessionID, cameraID, status));
            manager.throwsInvalidSessionIdException(sessionID);
            
            if (!itransport.oim.intf.kpe.util.Validator.validateCameraStatus(cameraID, status))
                return Constant.FAILURE;
            
            short result = processor.processCameraStatus(sessionID, cameraID, status);
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendCameraStatus() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITKPEServer.sendCameraStatus() Exception", ex);
            return Constant.FAILURE;
            /****************** Feb 20006 Yang xiaobo ***********/
        }
        
    }
    
    /**
     * <pre>
     *   ITransportKPE.Word sendPastTrafficData (in long sessionID,
     *                                           in long long dateTime,
     *        in ITransportKPE.TrafficDataSeq trafficData)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param sessionID
     *            int
     * @param dateTime
     *            long
     * @param trafficData
     *            TrafficData[]
     * @return short
     * @exception InvalidSessionIdException
     */
    @Override
    public short sendPastTrafficData(int sessionID, long dateTime, TrafficData[] trafficData)
            throws InvalidSessionIdException {
        try {
            KPEUtil.kpeAccessDenied();
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendPastTrafficData() started. "
                    + Recorder.getRecord(sessionID, dateTime, trafficData));
            // log.info(Constant.KPE_IT_DIRECTION +
            // " ITKPEServer.sendPastTrafficData() started. " +
            // Recorder.getRecordWithoutContent(sessionID, dateTime, trafficData));
            
            manager.throwsInvalidSessionIdException(sessionID);
            
            if (!itransport.oim.intf.kpe.util.Validator.validateTrafficData(trafficData))
                return Constant.FAILURE;
            
            short result = processor.processPastTrafficData(dateTime, trafficData);
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendPastTrafficData() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITKPEServer.sendPastTrafficData() Exception", ex);
            return Constant.FAILURE;
            /****************** Feb 20006 Yang xiaobo ***********/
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
     * @param sessionID
     *            int
     * @param incidentID
     *            int
     * @param inferencePlanID
     *            int
     * @param recommendedAction
     *            String
     * @return short
     * @exception InvalidSessionIdException
     */
    @Override
    public short sendRecommendedAction(int sessionID, int incidentID, int inferencePlanID, String recommendedAction)
            throws InvalidSessionIdException {
        
        log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendRecommendedAction() started. "
                + Recorder.getRecord(sessionID, incidentID, inferencePlanID, recommendedAction));
        throw new org.omg.CORBA.BAD_OPERATION("Operation not supported");
        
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
     * @param sessionID
     *            int
     * @param incidentID
     *            int
     * @param inferencePlanID
     *            int
     * @param actionTaken
     *            boolean
     * @return short
     * @exception InvalidSessionIdException
     */
    @Override
    public short ackRecommendedAction(int sessionID, int incidentID, int inferencePlanID, boolean actionTaken)
            throws InvalidSessionIdException {
        try {
            KPEUtil.kpeAccessDenied();
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.ackRecommendedAction() started. "
                    + Recorder.getRecord(sessionID, incidentID, inferencePlanID, actionTaken));
            
            manager.throwsInvalidSessionIdException(sessionID);
            
            if (!itransport.oim.intf.kpe.util.Validator.validateAckRecommendedAction(incidentID, inferencePlanID,
                    actionTaken))
                return Constant.FAILURE;
            
            short result = processor.process(incidentID, inferencePlanID, actionTaken);
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.ackRecommendedAction() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITKPEServer.ackRecommendedAction() Exception", ex);
            return Constant.FAILURE;
            /****************** Feb 20006 Yang xiaobo ***********/
        }
        
    }
    
    /**
     * <pre>
     *   ITransportKPE.Word updateLabels (in long sessionID,
     *                                    in ITransportKPE.Word lableCategory,
     *                                    in ITransportKPE.LabelDataSeq labelData)
     *     raises (ITransportKPE.InvalidSessionIdException);
     * </pre>
     * 
     * @param sessionID
     *            int
     * @param lableCategory
     *            short
     * @param labelData
     *            LabelData[]
     * @return short
     * @exception InvalidSessionIdException
     */
    @Override
    public short updateLabels(int sessionID, short lableCategory, LabelData[] labelData)
            throws InvalidSessionIdException {
        
        log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.updateLabels() started. "
                + Recorder.getRecord(sessionID, lableCategory, labelData));
        throw new org.omg.CORBA.BAD_OPERATION("Operation not supported");
    }

	/**
	 * <pre>
	 *   ITransportKPE.Word sendSignBoardDisplayImage (in string equipmentID,
	 *                                                 in ITransportKPE.VmsMessageImage message)
	 *     raises (ITransportKPE.InvalidSessionIdException);
	 * </pre>
	 * 
	 * @param sessionID
	 *            int
	 * @param equipmentID
	 *            String
	 * @param message
	 *            byte[]
	 * @return short
	 * @exception InvalidSessionIdException
	 */
	@Override
	public short sendSignBoardDisplayImage(int sessionID, String equipmentID,
			byte[] message) throws InvalidSessionIdException {
		try {
			KPEUtil.kpeAccessDenied();
			log.info(Constant.KPE_IT_DIRECTION
					+ " sendSignBoardDisplayImage() started. "
					+ Recorder.getRecord(sessionID, equipmentID, message));
			manager.throwsInvalidSessionIdException(sessionID);
			
			short result = processor.processSignBoardDisplayImage(sessionID, equipmentID, message);
            log.info(Constant.KPE_IT_DIRECTION + " ITKPEServer.sendSignBoardDisplayImage() end - " + result);
            return result;
		} catch (Exception ex) {
			log.error("ITKPEServer.sendSignBoardDisplayImage() Exception", ex);
			return Constant.FAILURE;
		}
	}
}