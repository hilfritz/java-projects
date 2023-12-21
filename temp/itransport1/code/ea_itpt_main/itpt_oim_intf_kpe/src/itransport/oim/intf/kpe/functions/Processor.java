package itransport.oim.intf.kpe.functions;

import itransport.oim.intf.kpe.cache.KPEEquipFaultManager;
import itransport.oim.intf.kpe.cache.TrafficDataManager;
import itransport.oim.intf.kpe.cache.TravelTimeManager;
import itransport.oim.intf.kpe.corba.client.OIEITClient;
import itransport.oim.intf.kpe.persistent.history.vo.TravelTime;
import itransport.oim.intf.kpe.security.UserInfo;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.ESignBoardHelper;
import itransport.oim.intf.kpe.util.IRHelper;
import itransport.oim.intf.kpe.util.KPEProperties;
import itransport.oim.intf.kpe.util.KPEUtil;
import itransport.oim.intf.kpe.util.RecommendActionHelper;
import itransport.oim.intf.kpe.util.TrafficHelper;

import org.apache.log4j.Logger;

import ITransportKPE.IncidentData;
import ITransportKPE.InvalidSessionIdException;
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
 * @version 1.0 Modified by Yang xiaobo November 2005 Add processPastTrafficData()
 */

public class Processor {
    private final static Logger log = Logger.getLogger(Processor.class);
    private itransport.oim.intf.kpe.security.SecurityManager manager = null;
    private OIEITClient client = null;
    private KPEEquipFaultManager faultManager = null;
    private DBAdapter adapter = null;
    private final TrafficDataManager trafficManager = BeanFactory.getTrafficDataManager();
    
    public Processor() {
        client = BeanFactory.getOIEITClient();
        manager = itransport.oim.intf.kpe.security.SecurityManager.getInstance();
        faultManager = KPEEquipFaultManager.getInstance();
        adapter = BeanFactory.getDBAdapter();
    }
    
    /**
     * implement KPE Interface sendIncidentData method processing steps :
     * <p>
     * 1. convert received KPE IR to ITransport IR
     * <p>
     * 2. send to OIE
     * <p>
     * 
     * @param incidentData
     *            IncidentData
     * @return short
     * @exception InvalidSessionIdException
     *                Yang xiaobo Exception handling,feb 2006
     */
    
    public short process(IncidentData incidentData) {
        try {
            // version 6.1
            return (short) client.KPE_IR(IRHelper.getITransportIR(incidentData));
        } catch (Exception ex) {
            log.error("[IProcessor]process incidentData error", ex);
            return Constant.FAILURE;
        }
        
        // return Constant.SUCCESS;
        // version 6.1
    }
    
    /**
     * + * implement KPE Interface sendTrafficData method
     * 
     * @param dateTime
     *            long
     * @param trafficData
     *            TrafficData[]
     * @return short
     * @exception InvalidSessionIdException
     */
    
    public short processTrafficData(long dateTime, TrafficData[] trafficData) {
        try {
            trafficManager.add(trafficData); // add to buffer
            
            return (short) client.Traffic_Data(TrafficHelper.getKPETrafficMeasure(dateTime, trafficData));
        } catch (Exception ex) {
            log.error("[IProcessor]process trafficData error", ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * implement KPE Interface sendTravelTimeData method
     * <p>
     * travel time will be handled every 5 minutes, another thread will handle this.
     * 
     * @param dateTime
     *            long
     * @param travelTimeData
     *            TravelTimeData[]
     * @return short
     * @exception InvalidSessionIdException
     */
    
    public short process(long dateTime, TravelTimeData[] travelTimeData) {
        
        int index = travelTimeData.length;
        TravelTime[] travelTimes = new TravelTime[index];
        TravelTime travel = null;
        try {
            for (int i = 0; i < index; i++) {
                
                // if(TemplateHelper.getRefLocDetailMap().containsValue(travelTimeData[i].destination)
                // && TemplateHelper.getRefLocDetailMap().containsValue(travelTimeData[i].origin))
                // {
                travel = new TravelTime();
                travel.setDateTime(dateTime);
                travel.setDestination(travelTimeData[i].destination);
                travel.setOrigin(travelTimeData[i].origin);
                travel.setTravelTime(travelTimeData[i].travelTime);
                travelTimes[i] = travel;
                // }
            }
            
            TravelTimeManager.getInstance().add(travelTimes);
            
            return client.Travel_time(dateTime, travelTimeData);
        } catch (Exception ex) {
            log.error("[IProcessor]process travelTimeData error", ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * implement KPE Interface sendSignBoardDisplay method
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
    
    public short process(int sessionID, String equipmentID, String bitmapDisplay, String textDisplay) {
        // IDBAdapter adapter = BeanFactory.getIDBAdapter();
        try {
            int which = ESignBoardHelper.getSignBoardType(equipmentID);
            // 1. store data into HIST_KPE_MCE_ATTRIBUTE
            adapter.saveHistAttribute(equipmentID, bitmapDisplay, textDisplay);
            // 2. update KPE-related GIS_XXX table
            adapter.saveGIS(equipmentID, bitmapDisplay, textDisplay, which);
            
            if (!this.isInitialDelayTimeout(sessionID))
                return Constant.SUCCESS;
            
            switch (which) {
                case Constant.KPE_AVMS:
                case Constant.KPE_EVMS:
                case Constant.KPE_TVMS:
                case Constant.KPE_TID:
                    return client.Signboard_Display(equipmentID, bitmapDisplay, textDisplay);
                case Constant.INVALID_TYPE:
                    return Constant.FAILURE;
                default:
                    return client.equipment_Refresh(equipmentID);
            }
        } catch (Exception ex) {
            log.error("[IProcessor]process SignBoardDisplay error", ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * implement KPE Interface sendSignBoardStatus
     * 
     * @param sessionID
     *            int
     * @param equipmentID
     *            String
     * @param status
     *            boolean
     * @return short
     * @exception InvalidSessionIdException
     * 
     *                Yang xiaoxbo January 2006
     */
    
    public short process(int sessionID, String equipmentID, boolean status) {
        try {
            
            String _status = String.valueOf(ESignBoardHelper.getEquipmentStatus(status));
            
            // step 1 : save into HIST_KPE_MCE_ATTRIBUTE
            adapter.saveHistAttribute(equipmentID, _status);
            
            // /////////////////////////Do not send Invalid or Unnecessary (e.g. AIDC ) Equipment to OI
			int which = ESignBoardHelper.getSignBoardType(equipmentID);
			if (which == Constant.INVALID_TYPE) {
				which = ESignBoardHelper.getSignBoardImageType(equipmentID);

				if (which == Constant.INVALID_TYPE) {
					return Constant.SUCCESS;
				}
			}
            // ////////////////////////
            
            faultManager.put(equipmentID, status);
            
            // step 2 : save into related GIS table
            adapter.save(equipmentID, _status);
            
            if (!this.isInitialDelayTimeout(sessionID))
                return Constant.SUCCESS;
            
            return client.equipment_Refresh(equipmentID);
        } catch (Exception ex) {
            log.error("[IProcessor]process SignBoardStatus error", ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * implement KPE Interface sendBarriersStatus method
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
    
    public short processBarriersStatus(int sessionID, String barriersID, int status) {
        try {
            faultManager.put(barriersID, ESignBoardHelper.getBarriersStatus(status));
            String _status = String.valueOf(status);
            adapter.saveHistAttribute(barriersID, _status);
            adapter.save(barriersID, _status);
            
            if (!this.isInitialDelayTimeout(sessionID))
                return Constant.SUCCESS;
            
            return client.equipment_Refresh(barriersID);
        } catch (Exception ex) {
            log.error("[IProcessor]process BarrierStatus error", ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * implement KPE Interface sendCameraStatus method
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
    
    public short processCameraStatus(int sessionID, String cameraID, boolean status) {
        try {
            faultManager.put(cameraID, status);
            String _status = String.valueOf(ESignBoardHelper.getEquipmentStatus(status));
            adapter.saveHistAttribute(cameraID, _status);
            adapter.save(cameraID, _status);
            
            if (!this.isInitialDelayTimeout(sessionID))
                return Constant.SUCCESS;
            
            return client.equipment_Refresh(cameraID);
        } catch (Exception ex) {
            log.error("[IProcessor]process CameraStatus error", ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * implement KPE Interface sendPastTrafficData method
     * 
     * @param dateTime
     *            long
     * @param trafficData
     *            TrafficData[]
     * @return short
     * @exception InvalidSessionIdException
     */
    
    public short processPastTrafficData(long dateTime, TrafficData[] trafficData) {
        // pending for final decision
        // throw new UnsupportedOperationException("Operation not supported");
        try {
            // store data into HIST_KPE_MCE_TRAFFIC_MEASURE
            adapter.saveHistPastTrafficMeasure(TrafficHelper.getKPETrafficMeasure(dateTime, trafficData));
            
            // if(!this.isInitialDelayTimeout(sessionID))
            // return Constant.SUCCESS;
        } catch (Exception ex) {
            log.error("[IProcessor]process PastTrafficData error", ex);
            return Constant.FAILURE;
        }
        
        return Constant.SUCCESS;
        
    }
    
    /**
     * implement KPE Interface ackRecommendedAction method
     * 
     * @param incidentID
     *            int
     * @param inferencePlanID
     *            int
     * @param actionTaken
     *            boolean
     * @return short
     * @exception InvalidSessionIdException
     */
    
    public short process(int incidentID, int inferencePlanID, boolean actionTaken) {
        return client
                .Ack_Recommendation(incidentID, inferencePlanID, RecommendActionHelper.getActionTaken(actionTaken));
    }
    
    /**
     * check whether it is initial delay time out
     * 
     * @param _sessionID
     *            int
     * @return boolean
     * */
    private boolean isInitialDelayTimeout(int _sessionID) {
        long timeout = KPEProperties.getInitialDelayTime();
        UserInfo user = manager.getSession(_sessionID);
        return KPEUtil.isTimeout(user.getLoginTime(), timeout);
    }

	/**
	 * implement KPE Interface sendSignBoardDisplayImage method
	 * 
	 * @param equipmentID
	 * @param message
	 * @return
	 */
	public short processSignBoardDisplayImage(int sessionID,
			String equipmentID, byte[] message) {
		try {
			int which = ESignBoardHelper.getSignBoardImageType(equipmentID);
			adapter.saveHistImage(equipmentID, message);

			if (!this.isInitialDelayTimeout(sessionID))
				return Constant.SUCCESS;

			switch (which) {
				case Constant.MCE_AVMM:
				case Constant.MCE_EVMM:
				case Constant.MCE_MVMS:
				case Constant.MCE_TIDM:
					return client.Signboard_Display_Image(equipmentID, message);
				default:
					return Constant.FAILURE;
			}

		} catch (Exception ex) {
			log.error("[IProcessor]process SignBoardDisplayImage error", ex);
			return Constant.FAILURE;
		}
	}
}
