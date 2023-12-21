package itransport.oim.intf.kpe.corba.client;

import itransport.IR;
import itransport.KPEMCETrafficMeasure;
import itransport.oim.intf.kpe.ServiceLocator;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.ErrorHandler;
import itransport.oim.oie.corba.KPE_OI_Interface;

import org.apache.log4j.Logger;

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
public class OIEITClient {
    private final ServiceLocator locator = ServiceLocator.getInstance();
    private String errMsg;
    private final static Logger log = Logger.getLogger(OIEITClient.class);
    
    /**
     * <pre>
     *  call corba servant method: KO_Ping ();
     * </pre>
     * 
     * @return int
     */
    public int Ping() {
        try {
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Ping() starting...");
            KPE_OI_Interface object = locator.getKPE_OI_Interface();
            int result = object.KO_Ping();
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Ping() end");
            
            if (result == Constant.OIE_FAILURE)
                result = Constant.FAILURE;
            
            return result;
            
        } catch (Exception ex) {
            errMsg = Constant.IT_OI_DIRECTION + " OIEITClient.KO_Ping() failure";
            ErrorHandler.handleOIKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     *   call corba servant method:  KO_LinkDown ();
     * </pre>
     * 
     * 
     * @return int
     */
    public int LinkDown() {
        try {
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_LinkDown() started");
            KPE_OI_Interface object = locator.getKPE_OI_Interface();
            int result = object.KO_LinkDown();
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_LinkDown() end");
            
            if (result == Constant.OIE_FAILURE)
                result = Constant.FAILURE;
            
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_OI_DIRECTION + " OIEITClient.KO_LinkDown() failure";
            ErrorHandler.handleOIKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     *   call corba servant method:  KO_LinkUp ();
     * </pre>
     * 
     * @return int
     */
    public int LinkUp() {
        try {
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_LinkUp() started");
            KPE_OI_Interface object = locator.getKPE_OI_Interface();
            int result = object.KO_LinkUp();
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_LinkUp() end");
            
            if (result == Constant.OIE_FAILURE)
                result = Constant.FAILURE;
            
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_OI_DIRECTION + " OIEITClient.KO_LinkUp() failure";
            ErrorHandler.handleOIKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     *   call corba servant method:  KO_Ack_Recommendation (in long irID, in long ipID, in short actionTaken);
     * </pre>
     * 
     * @param irID
     *            int
     * @param ipID
     *            int
     * @param actionTaken
     *            short
     * @return int
     */
    public short Ack_Recommendation(int irID, int ipID, short actionTaken) {
        try {
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Ack_Recommendation() started");
            KPE_OI_Interface object = locator.getKPE_OI_Interface();
            short result = (short) object.KO_Ack_Recommendation(irID, ipID, actionTaken);
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Ack_Recommendation() end");
            
            if (result == Constant.OIE_FAILURE)
                result = Constant.FAILURE;
            
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_OI_DIRECTION + " OIEITClient.KO_Ack_Recommendation() failure";
            ErrorHandler.handleOIKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     *   call corba servant method:  KO_KPE_IR (in itransport.IR ir);
     * </pre>
     * 
     * @param ir
     *            IR
     * @return int
     */
    public int KPE_IR(IR ir) {
        try {
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_KPE_IR() started");
            KPE_OI_Interface object = locator.getKPE_OI_Interface();
            int result = object.KO_KPE_IR(ir);
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_KPE_IR() end");
            
            if (result == Constant.OIE_FAILURE)
                result = Constant.FAILURE;
            
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_OI_DIRECTION + " OIEITClient.KO_KPE_IR() failure";
            ErrorHandler.handleOIKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     *   call corba servant method:  KO_Traffic_Data (in itransport.KPETrafficMeasureSeq trafficData);
     * </pre>
     * 
     * @param trafficData
     *            KPETrafficMeasure[]
     * @return int
     */
    public int Traffic_Data(KPEMCETrafficMeasure[] trafficData) {
        try {
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Traffic_Data() started");
            
            KPE_OI_Interface object = locator.getKPE_OI_Interface();
            int result = object.KO_Traffic_Data(trafficData);
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Traffic_Data() end");
            
            if (result == Constant.OIE_FAILURE)
                result = Constant.FAILURE;
            
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_OI_DIRECTION + " OIEITClient.KO_Traffic_Data() failure";
            ErrorHandler.handleOIKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     *   call corba servant method:  KO_Signboard_Display (in string equipmentID, in string bitmapDisplay,
     *                              in string textDisplay);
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
    public short Signboard_Display(String equipmentID, String bitmapDisplay, String textDisplay) {
        try {
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Signboard_Display() started");
            KPE_OI_Interface object = locator.getKPE_OI_Interface();
            short result = (short) object.KO_Signboard_Display(equipmentID, bitmapDisplay, textDisplay);
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Signboard_Display() end");
            
            if (result == Constant.OIE_FAILURE)
                result = Constant.FAILURE;
            
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_OI_DIRECTION + " OIEITClient.KO_Signboard_Display() failure";
            ErrorHandler.handleOIKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     *   call corba servant method: KO_Equipment_Refresh(in string equipmentID);
     * </pre>
     * 
     * @param equipmentID
     *            String
     * @return int
     * 
     *         Yang xiaobo 2005
     * */
    public short equipment_Refresh(String equipmentID) {
        try {
            
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Equipment_Refresh() started");
            KPE_OI_Interface object = locator.getKPE_OI_Interface();
            short result = (short) object.KO_Equipment_Refresh(equipmentID);
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Equipment_Refresh() end");
            
            if (result == Constant.OIE_FAILURE)
                result = Constant.FAILURE;
            
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_OI_DIRECTION + " OIEITClient.KO_Equipment_Refresh() failure";
            ErrorHandler.handleOIKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
    
    /**
     * <pre>
     * long KO_Data_Ready();
     * </pre>
     * 
     * @return int
     */
    public int Data_Ready() {
        try {
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Data_Ready() started");
            KPE_OI_Interface object = locator.getKPE_OI_Interface();
            int result = object.KO_Data_Ready();
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Data_Ready() end");
            
            if (result == Constant.OIE_FAILURE)
                result = Constant.FAILURE;
            
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_OI_DIRECTION + " OIEITClient.KO_Data_Ready() failure";
            ErrorHandler.handleOIKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }

    /**
     * 
     * @param equipmentID
     * @param message
     * @return
     */
	public short Signboard_Display_Image(String equipmentID, byte[] message) {
		try {
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Signboard_Display_Image() started");
            KPE_OI_Interface object = locator.getKPE_OI_Interface();
            short result = (short) object.KO_Signboard_Display_Image(equipmentID, message);
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Signboard_Display_Image() end");
            
            if (result == Constant.OIE_FAILURE)
                result = Constant.FAILURE;
            
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_OI_DIRECTION + " OIEITClient.KO_Signboard_Display_Image() failure";
            ErrorHandler.handleOIKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
	}
	
	public short Travel_time(long dateTime, TravelTimeData[] travelTimes) {
        try {
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Travel_time() started");
            
            KPE_OI_Interface object = locator.getKPE_OI_Interface();
            short result = (short) object.KO_Travel_Time(dateTime, travelTimes);
            log.info(Constant.IT_OI_DIRECTION + " OIEITClient.KO_Travel_time() end");
            
            if (result == Constant.OIE_FAILURE)
                result = Constant.FAILURE;
            
            return result;
        } catch (Exception ex) {
            errMsg = Constant.IT_OI_DIRECTION + " OIEITClient.KO_Travel_time() failure";
            ErrorHandler.handleOIKPEInterface(errMsg, ex);
            return Constant.FAILURE;
        }
    }
}