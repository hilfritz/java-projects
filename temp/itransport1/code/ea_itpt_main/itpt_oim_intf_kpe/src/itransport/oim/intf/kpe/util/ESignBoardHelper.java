package itransport.oim.intf.kpe.util;

import itransport.utils.StringUtil;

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

public class ESignBoardHelper {
    private ESignBoardHelper() {
    }
    
    private final static String ATTRIBUTE_SEPERATOR = "#";
    private final static String SEPERATOR = "/";
    
    public static String getEquipIDPrefix(String equipID) {
        equipID = equipID.trim();
        int index = equipID.indexOf(Constant.EQUIP_ID_SEPERATOR);
        if (index > 0)
            return equipID.substring(0, index).trim();
        return equipID;
    }
    
    public static boolean isKPE_LUS(String equipID) {
        String prefix = getEquipIDPrefix(equipID);
        if (prefix.equalsIgnoreCase(Constant.LUS_PREFIX))
            return true;
        return false;
    }
    
    public static int getSignBoardType(String equipID) {
        String prefix = getEquipIDPrefix(equipID);
        if (prefix.equalsIgnoreCase(Constant.LUS_PREFIX))
            return Constant.KPE_LUS;
        if (prefix.equalsIgnoreCase(Constant.TID_PREFIX))
            return Constant.KPE_TID;
        if (prefix.equalsIgnoreCase(Constant.AVMS_PREFIX))
            return Constant.KPE_AVMS;
        if (prefix.equalsIgnoreCase(Constant.EVMS_PREFIX))
            return Constant.KPE_EVMS;
        if (prefix.equalsIgnoreCase(Constant.TVMS_PREFIX))
            return Constant.KPE_TVMS;
        if (prefix.equalsIgnoreCase(Constant.TLED_PREFIX))
            return Constant.KPE_TLED;
        if (prefix.equalsIgnoreCase(Constant.TFS_PREFIX))
            return Constant.KPE_TFS;
        if (prefix.equalsIgnoreCase(Constant.VSL_PREFIX))
            return Constant.KPE_VSL;
        if (prefix.equalsIgnoreCase(Constant.CCTC_PREFIX))
            return Constant.KPE_CCTC;
        if (prefix.equalsIgnoreCase(Constant.BARRIER_PREFIX))
            return Constant.KPE_BARRIER;
        if (prefix.equalsIgnoreCase(Constant.BARRIER_MCE_PREFIX))
            return Constant.MCE_BARRIER;
        if (prefix.equalsIgnoreCase(Constant.LUSA_PREFIX))
            return Constant.MCE_LUSA;
        if (prefix.equalsIgnoreCase(Constant.LUSM_PREFIX))
            return Constant.MCE_LUSM;
        if (prefix.equalsIgnoreCase(Constant.TFSM_PREFIX))
            return Constant.MCE_TFSM;
        if (prefix.equalsIgnoreCase(Constant.VSLM_PREFIX))
            return Constant.MCE_VSLM;
        if (prefix.equalsIgnoreCase(Constant.VSLR_PREFIX))
            return Constant.MCE_VSLR;
        if (prefix.equalsIgnoreCase(Constant.TCLS_PREFIX))
            return Constant.KPE_TCLS;
        if (prefix.equalsIgnoreCase(Constant.TCLM_PREFIX))
            return Constant.MCE_TCLM;
        return Constant.INVALID_TYPE;
    }
    
	public static int getSignBoardImageType(String equipID) {
		String prefix = getEquipIDPrefix(equipID);
		if (prefix.equalsIgnoreCase(Constant.TIDM_PREFIX))
			return Constant.MCE_TIDM;
		if (prefix.equalsIgnoreCase(Constant.EVMM_PREFIX))
			return Constant.MCE_EVMM;
		if (prefix.equalsIgnoreCase(Constant.MVMS_PREFIX))
			return Constant.MCE_MVMS;
		if (prefix.equalsIgnoreCase(Constant.AVMM_PREFIX))
			return Constant.MCE_AVMM;
		return Constant.INVALID_TYPE;
	}
    
    public static boolean getEquipmentSatus(int status) {
        switch (status) {
            case Constant.TRUE_VALUE:
                return true;
            case Constant.FALSE_VALUE:
                return false;
            default:
                return true;
        }
    }
    
    public static boolean getBarriersStatus(int status) {
        if (status == 2)
            return false;
        return true;
    }
    
    public static int getEquipmentStatus(boolean status) {
        if (status)
            return Constant.TRUE_VALUE;
        return Constant.FALSE_VALUE;
    }
    
    public static String[] getBitmaps(String bitmaps) {
        return StringUtil.split(bitmaps, SEPERATOR, true);
    }
    
    public static String[] getTextDisplays(String textDisplay) {
        return StringUtil.split(textDisplay, SEPERATOR, true);
    }
    
    /*
     * public static boolean getOpeStatus(short ope){ switch(ope){ case 1: return true; default: return false; } }
     */
    public static boolean getOpeStatus(short ope) {
        switch (ope) {
            case 2:
                return true;
            default:
                return false;
        }
    }
    
    public static String getAttribute(String bitmaps, String textDisplay) {
        StringBuffer buffer = new StringBuffer(bitmaps);
        buffer.append(ATTRIBUTE_SEPERATOR);
        buffer.append(textDisplay);
        return buffer.toString();
    }
}