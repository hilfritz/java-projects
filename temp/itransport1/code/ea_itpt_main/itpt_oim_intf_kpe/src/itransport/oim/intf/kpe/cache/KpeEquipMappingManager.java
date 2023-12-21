package itransport.oim.intf.kpe.cache;

import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.utils.exception.SystemInitializedException;

import java.util.HashMap;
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

public class KpeEquipMappingManager {
    // key : Equip_ID, value : Link_ID
    private final static Map<String, Integer> mappingCache = new HashMap<String, Integer>();
    private final static KpeEquipMappingManager manager = new KpeEquipMappingManager();
    
    private KpeEquipMappingManager() {
        this.load();
    }
    
    public static KpeEquipMappingManager getInstance() {
        return manager;
    }
    
    public synchronized void load() {
        try {
            if (mappingCache.size() > 0)
                mappingCache.clear();
            BeanFactory.getOpeSearchDAO().listAllKPEEqtMapping(mappingCache);
        } catch (Exception ex) {
            throw new SystemInitializedException(ex.getMessage());
        }
    }
    
    public synchronized int getLinkID(String key) {
        Integer linkID = mappingCache.get(key);
        return linkID.intValue();
    }
    
}