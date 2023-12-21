package itransport.oim.intf.kpe.functions;

import itransport.IR;
import itransport.KPEEqtStatusSeqHolder;
import itransport.oim.intf.kpe.KPEInterface;
import itransport.oim.intf.kpe.cache.KPEEquipFaultManager;
import itransport.oim.intf.kpe.corba.client.KPEITClient;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.KPEUtil;
import itransport.oim.intf.kpe.util.LockFactory;

import org.apache.log4j.Logger;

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
 * 
 *          Modified Yang xiaobo November 2005
 */

public class InternalProcessor {
    private final KPEITClient client = BeanFactory.getKPEITClient();
    private final static Logger log = Logger.getLogger(InternalProcessor.class);
    
    /**
     * 
     * implements OI_KPE_Interface long OK_Ping () method when receiving ping from oie, the first thing is to modify the
     * <p>
     * last ping time. the second thing is to notify monitor .
     * 
     * @return int
     */
    public int processPing() {
        KPEUtil.setOILastPing();
        Object lock = LockFactory.getOIETimeoutLock();
        synchronized (lock) {
            lock.notifyAll();
        }
        return Constant.SUCCESS;
    }
    
    /**
     * implements OI_KPE_Interface void OK_ShutDown () method
     * <p>
     */
    public void processShutDown() {
        log.info("[InternalProcessor]KPE Interface shutdown");
        KPEInterface.exit();
    }
    
    /**
     * implements OI_KPE_Interface OK_IR (in itransport.IR ir) method
     * 
     * @param ir
     *            IR
     * @return int
     */
    public int process(IR ir) {
        return client.sendIncidentData(ir);
    }
    
    /**
     * implements OI_KPE_Interface long OK_VMS_Display (in string equipmentID, in string bitmapDisplay,
     * <p>
     * in string textDisplay) method
     * 
     * @param equipmentID
     *            String
     * @param bitmapDisplay
     *            String
     * @param textDisplay
     *            String
     * @return int
     */
    
    public int process(String equipmentID, String bitmapDisplay, String textDisplay) {
        return client.sendSignBoardDisplay(equipmentID, bitmapDisplay, textDisplay);
    }
    
    /**
     * implements OI_KPE_Interface long OK_VMS_Status (in string equipmentID, in boolean status) method
     * 
     * @param equipmentID
     *            String
     * @param status
     *            boolean
     * @return int
     */
    
    public int processVMSStatus(String equipmentID, boolean status) {
        return client.sendSignBoardStatus(equipmentID, status);
    }
    
    /**
     * implements OI_KPE_Interface long OK_PTZ_Status (in string cameraID, in boolean status) method
     * 
     * @param cameraID
     *            String
     * @param status
     *            boolean
     * @return int
     */
    
    public int processPTZStatus(String cameraID, boolean status) {
        return client.sendSignBoardStatus(cameraID, status);
    }
    
    /**
     * implements OI_KPE_Interface long OK_IR_Recommended_Action (in long irID, in long ipID, in string action) method
     * 
     * @param irID
     *            int
     * @param ipID
     *            int
     * @param action
     *            String
     * @return int
     */
    
    public int process(int irID, int ipID, String action) {
        return client.sendRecommendedAction(irID, ipID, action);
    }
    
    /**
     * implements OI_KPE_Interface long OK_Update_Label_Config (in short labelCategory,
     * <p>
     * in ITransportKPE.LabelDataSeq labelData) method
     * 
     * @param labelCategory
     *            short
     * @param labelData
     *            LabelData[]
     * @return int
     */
    
    public int process(short labelCategory, LabelData[] labelData) {
        return client.updateLabels(labelCategory, labelData);
    }
    
    /**
     * implements OI_KPE_Interface long OK_TravelTime (in long long dateTime,
     * <p>
     * in ITransportKPE.TravelTimeDataSeq travelTimeList) method
     * 
     * @param dateTime
     *            long
     * @param travelTimeList
     *            TravelTimeData[]
     * @return int
     */
    
    public int process(long dateTime, TravelTimeData[] travelTimeList) {
        return client.sendTravelTimeData(dateTime, travelTimeList);
    }
    
    /**
     * implements OI_KPE_Interface long OK_FusedTrafficData (in long long dateTime,
     * <p>
     * in ITransportKPE.TrafficDataSeq fusedData) method
     * 
     * @param dateTime
     *            long
     * @param fusedData
     *            TrafficData[]
     * @return int
     */
    
    public int process(long dateTime, TrafficData[] fusedData) {
        return client.sendTrafficData(dateTime, fusedData);
    }
    
    /**
     * implements OI_KPE_Interface long OK_GetEqtStatus (out itransport.KPEEqtStatusSeq statusList) method
     * 
     * @param statusList
     *            KPEEqtStatusSeqHolder
     * @return int
     */
    
    public int process(KPEEqtStatusSeqHolder statusList) {
        try {
            statusList.value = KPEEquipFaultManager.getInstance().getCache();
            return Constant.SUCCESS;
        } catch (Exception ex) {
            log.error("[InternalProcessor]process GetEqtStatus error", ex);
            return Constant.FAILURE;
        }
    }
}