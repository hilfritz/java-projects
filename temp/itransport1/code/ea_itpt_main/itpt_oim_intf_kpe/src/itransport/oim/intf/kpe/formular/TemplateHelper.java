package itransport.oim.intf.kpe.formular;

import itransport.utils.StringUtil;

import java.util.Hashtable;
import java.util.Map;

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

final class TemplateHelper {
    private final static String SEPERATOR = ",";
    // key : reference, value : KPE Location Code
    private final static Map<String, String> refLocDetailMapping = new Hashtable<String, String>();
    
    /**
     * split passed string into a string array
     * 
     * @param original
     *            String
     * @return String[]
     * */
    static String[] split(String original) {
        return StringUtil.split(original, SEPERATOR, true);
    }
    
    /**
     * get kpe location detail based on reference passed in
     * 
     * @param reference
     *            String
     * @return String
     * */
    static String getLocDetail(String reference) {
        return String.valueOf(refLocDetailMapping.get(reference));
    }
    
    /**
     * get reference location detail mapping map
     * 
     * @return Map
     * */
    static Map<String, String> getRefLocDetailMap() {
        return refLocDetailMapping;
    }
}