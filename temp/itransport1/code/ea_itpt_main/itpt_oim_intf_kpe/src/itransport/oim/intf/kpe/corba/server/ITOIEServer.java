package itransport.oim.intf.kpe.corba.server;

import itransport.IR;
import itransport.KPEEqtStatusSeqHolder;
import itransport.oim.intf.kpe.functions.InternalProcessor;
import itransport.oim.intf.kpe.link.Link;
import itransport.oim.intf.kpe.link.LinkManager;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.KPEUtil;
import itransport.oim.kpeintf.corba.OI_KPE_InterfacePOA;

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
 */

public class ITOIEServer extends OI_KPE_InterfacePOA {
    private final InternalProcessor processor = BeanFactory.getInternalProcessor();
    private final static Logger log = Logger.getLogger(ITOIEServer.class);
    
    /**
     * <pre>
     * long OK_Ping();
     * </pre>
     * 
     * @return int
     */
    @Override
    public int OK_Ping() {
        // KPEUtil.oiAccessDenied();
        try {
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_Ping()");
            processor.processPing();
            
            // ***********************Return 99 for Interface - KPE Link Down ***************************
            
            Link link = LinkManager.getInstance().getLink(Constant.KPE_IT_LINK);
            boolean _up = false;
            _up = link.isLinkUp();
            if (_up) {
                log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_Ping() done, KPE external link up.");
                return Constant.SUCCESS;
            } else {
                log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_Ping() done, KPE external link down.");
                return 99;
            }
            
        } catch (Exception ex) {
            log.error("ITOIEServer.OK_Ping() Exception", ex);
            return Constant.OIE_FAILURE;
        }
        // *****************Yang xiaobo Feb 2006
    }
    
    /**
     * <pre>
     *   oneway void OK_ShutDown ();
     * </pre>
     */
    @Override
    public void OK_ShutDown() {
        try {
            KPEUtil.oiAccessDenied();
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_ShutDown() started");
            processor.processShutDown();
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_ShutDown() end");
        } catch (Exception ex) {
            log.error("ITOIEServer.OK_ShutDown() Exception", ex);
        }
        // *****************Yang xiaobo Feb 2006
        
    }
    
    /**
     * <pre>
     *   long OK_IR (in itransport.IR ir);
     * </pre>
     * 
     * @param ir
     *            IR
     * @return int
     */
    @Override
    public int OK_IR(IR ir) {
        try {
            KPEUtil.oiAccessDenied();
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_IR() started");
            int result = processor.process(ir);
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_IR() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITOIEServer.OK_IR() Exception", ex);
            return Constant.OIE_FAILURE;
        }
        
    }
    
    /**
     * <pre>
     *   long OK_VMS_Display (in string equipmentID, in string bitmapDisplay,
     *                        in string textDisplay);
     * </pre>
     * 
     * @param equipmentID
     *            String
     * @param bitmapDisplay
     *            String
     * @param textDisplay
     *            String
     * @return int
     */
    @Override
    public int OK_VMS_Display(String equipmentID, String bitmapDisplay, String textDisplay) {
        try {
            KPEUtil.oiAccessDenied();
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_VMS_Display() started. Parameters passed in : "
                    + "equipmentID=" + equipmentID + ", bitmapDisplay=" + bitmapDisplay + ", textDisplay="
                    + textDisplay);
            if (bitmapDisplay.equalsIgnoreCase("0"))
                bitmapDisplay = "00"; // 00 means off base according to ICD
            int result = processor.process(equipmentID, bitmapDisplay, textDisplay);
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_VMS_Display() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITOIEServer.OK_VMS_Display() Exception", ex);
            return Constant.OIE_FAILURE;
        }
        // *****************Yang xiaobo Feb 2006
        
    }
    
    /**
     * <pre>
     *   long OK_VMS_Status (in string equipmentID, in boolean status);
     * </pre>
     * 
     * @param equipmentID
     *            String
     * @param status
     *            boolean
     * @return int
     */
    @Override
    public int OK_VMS_Status(String equipmentID, boolean status) {
        try {
            KPEUtil.oiAccessDenied();
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_VMS_Status() started. Parameters passed in : "
                    + "equipmentID=" + equipmentID + ", status=" + status);
            int result = processor.processVMSStatus(equipmentID, status);
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_VMS_Status() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITOIEServer.OK_VMS_Status() Exception", ex);
            return Constant.OIE_FAILURE;
        }
        // *****************Yang xiaobo Feb 2006
        
    }
    
    /**
     * <pre>
     *   long OK_PTZ_Status (in string cameraID, in boolean status);
     * </pre>
     * 
     * @param cameraID
     *            String
     * @param status
     *            boolean
     * @return int
     */
    @Override
    public int OK_PTZ_Status(String cameraID, boolean status) {
        try {
            KPEUtil.oiAccessDenied();
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_PTZ_Status() started. Parameters passed in : "
                    + "cameraID=" + cameraID + ", status=" + status);
            int result = processor.processPTZStatus(cameraID, status);
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_PTZ_Status() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITOIEServer.OK_PTZ_Status() Exception", ex);
            return Constant.OIE_FAILURE;
        }
        // *****************Yang xiaobo Feb 2006
        
    }
    
    /**
     * <pre>
     *   long OK_IR_Recommended_Action (in long irID, in long ipID, in string action);
     * </pre>
     * 
     * @param irID
     *            int
     * @param ipID
     *            int
     * @param action
     *            String
     * @return int
     */
    @Override
    public int OK_IR_Recommended_Action(int irID, int ipID, String action) {
        try {
            KPEUtil.oiAccessDenied();
            log.info(Constant.OI_IT_DIRECTION
                    + "ITOIEServer.OK_IR_Recommended_Action() started. Parameters passed in : " + "irID=" + irID
                    + ", ipID=" + ipID + ", action=" + action);
            int result = processor.process(irID, ipID, action);
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_IR_Recommended_Action() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITOIEServer.OK_IR_Recommended_Action() Exception", ex);
            return Constant.OIE_FAILURE;
        }
        // *****************Yang xiaobo Feb 2006
        
    }
    
    /**
     * <pre>
     *   long OK_Update_Label_Config (in short labelCategory,
     *                                in ITransportKPE.LabelDataSeq labelData);
     * </pre>
     * 
     * @param labelCategory
     *            short
     * @param labelData
     *            LabelData[]
     * @return int
     */
    @Override
    public int OK_Update_Label_Config(short labelCategory, LabelData[] labelData) {
        try {
            KPEUtil.oiAccessDenied();
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_Update_Label_Config() started");
            int result = processor.process(labelCategory, labelData);
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_Update_Label_Config() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITOIEServer.OK_Update_Label_Config() Exception", ex);
            return Constant.OIE_FAILURE;
        }
        // *****************Yang xiaobo Feb 2006
        
    }
    
    /**
     * <pre>
     *   long OK_TravelTime (in long long dateTime,
     *                       in ITransportKPE.TravelTimeDataSeq travelTimeList);
     * </pre>
     * 
     * @param dateTime
     *            long
     * @param travelTimeList
     *            TravelTimeData[]
     * @return int
     */
    @Override
    public int OK_TravelTime(long dateTime, TravelTimeData[] travelTimeList) {
        try {
            KPEUtil.oiAccessDenied();
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_TravelTime() started");
            int result = processor.process(dateTime, travelTimeList);
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_TravelTime() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITOIEServer.OK_TravelTime() Exception", ex);
            return Constant.OIE_FAILURE;
        }
        // *****************Yang xiaobo Feb 2006
        
    }
    
    /**
     * <pre>
     *   long OK_FusedTrafficData (in long long dateTime,
     *                             in ITransportKPE.TrafficDataSeq fusedData);
     * </pre>
     * 
     * @param dateTime
     *            long
     * @param fusedData
     *            TrafficData[]
     * @return int
     */
    @Override
    public int OK_FusedTrafficData(long dateTime, TrafficData[] fusedData) {
        try {
            KPEUtil.oiAccessDenied();
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_FusedTrafficData() started");
            int result = processor.process(dateTime, fusedData);
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_FusedTrafficData() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITOIEServer.OK_FusedTrafficData() Exception", ex);
            return Constant.OIE_FAILURE;
        }
        // *****************Yang xiaobo Feb 2006
        
    }
    
    /**
     * <pre>
     *   long OK_GetEqtStatus (out itransport.KPEEqtStatusSeq statusList);
     * </pre>
     * 
     * @param statusList
     *            KPEEqtStatusSeqHolder
     * @return int
     */
    @Override
    public int OK_GetEqtStatus(KPEEqtStatusSeqHolder statusList) {
        try {
            KPEUtil.oiAccessDenied();
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_GetEqtStatus() started");
            int result = processor.process(statusList);
            log.info(Constant.OI_IT_DIRECTION + "ITOIEServer.OK_GetEqtStatus() end - " + result);
            return result;
        } catch (Exception ex) {
            log.error("ITOIEServer.OK_GetEqtStatus() Exception", ex);
            return Constant.OIE_FAILURE;
        }
        
    }
}