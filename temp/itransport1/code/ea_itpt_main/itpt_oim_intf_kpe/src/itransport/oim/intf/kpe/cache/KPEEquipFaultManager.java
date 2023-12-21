package itransport.oim.intf.kpe.cache;

import itransport.KPEEqtStatus;

import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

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

public class KPEEquipFaultManager {
    // key : Equip_ID, value : KPEEqtStatus Object
    private final static Map<String, KPEEqtStatus> maps = new HashMap<String, KPEEqtStatus>();
    private final static KPEEquipFaultManager manager = new KPEEquipFaultManager();
    
    private KPEEquipFaultManager() {
    }
    
    private final static Logger log = Logger.getLogger(KPEEquipFaultManager.class);
    
    public static KPEEquipFaultManager getInstance() {
        return manager;
    }
    
    public synchronized KPEEqtStatus[] getCache() {
        return maps.values().toArray(new KPEEqtStatus[0]);
    }
    
    public synchronized void put(String equipID, boolean status) {
        if (status) {
            this.remove(equipID);
            log.info("KPEEquipFaultManager ---- > remove: (" + status + ") remove:  " + equipID + " , buffer size = "
                    + maps.size());
        } else {
            this.put(equipID);
            log.info("KPEEquipFaultManager ---- > add: (" + status + ") " + equipID + " , buffer size = " + maps.size());
        }
        
    }
    
    public synchronized void clear() {
        maps.clear();
    }
    
    private void put(String equipID) {
        KPEEqtStatus equip = new KPEEqtStatus(equipID, System.currentTimeMillis());
        maps.put(equipID, equip);
        log.info("KPEEquipFaultManager.put() -> " + equipID + " , buffer size = " + maps.size());
    }
    
    private KPEEqtStatus remove(String equipID) {
        return maps.remove(equipID);
    }
}