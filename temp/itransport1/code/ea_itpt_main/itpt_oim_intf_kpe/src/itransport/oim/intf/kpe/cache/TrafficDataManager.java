package itransport.oim.intf.kpe.cache;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import ITransportKPE.TrafficData;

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
 * @author Yang xiaobo
 * @version 1.1
 */

public class TrafficDataManager {
    
    private final static Logger log = Logger.getLogger(KPEEquipFaultManager.class);
    
    private final static Hashtable<String, List<TrafficData>> traffic_buffer = new Hashtable<String, List<TrafficData>>();
    
    public TrafficDataManager() {
    }
    
    public synchronized Hashtable<String, List<TrafficData>> getCache() {
        return traffic_buffer;
    }
    
    public synchronized void clear() {
        traffic_buffer.clear();
    }
    
    public synchronized void add(TrafficData[] TMList) {
        
        for (int index = 0; index < TMList.length; index++) {
            TrafficData tmData = TMList[index];
            List<TrafficData> list = new LinkedList<TrafficData>();
            String key = tmData.equipmentID;
            if (traffic_buffer.containsKey(key)) {
                list = traffic_buffer.get(key);
            }
            list.add(tmData);
            traffic_buffer.put(key, list);
            log.info("[TrafficDataManager] Traffic data - " + key + " loaded into buffer, len = " + list.size());
            
        }
    }
    
    public synchronized TrafficData[] populate() {
        
        Enumeration<List<TrafficData>> tmList = traffic_buffer.elements();
        TrafficData[] tmDataList = new TrafficData[traffic_buffer.size()];
        int count = 0;
        while (tmList.hasMoreElements()) {
            List<TrafficData> list = tmList.nextElement();
            TrafficData tmData = calculate(list);
            tmDataList[count] = tmData;
            count++;
        }
        log.info("[TrafficDataManager] populate() done! ");
        
        return tmDataList;
    }
    
    private final static void dataFillter(TrafficData tmData, TrafficData data, int[] quantity) {
        
        if (data.averageSpeed != 999) {
            tmData.averageSpeed += data.averageSpeed;
            quantity[0] = quantity[0] + 1;
        }
        if (data.averageOccupancy != 9999) {
            tmData.averageOccupancy += data.averageOccupancy;
            quantity[1] = quantity[1] + 1;
        }
        if (data.averageHeadway != 999) {
            tmData.averageHeadway += data.averageHeadway;
            quantity[2] = quantity[2] + 1;
        }
        if (data.totalVolume != 29999) {
            tmData.totalVolume += data.totalVolume;
            quantity[3] = quantity[3] + 1;
        }
        if (data.class1Volume != 29999) {
            tmData.class1Volume += data.class1Volume;
            quantity[4] = quantity[4] + 1;
        }
        if (data.class2Volume != 29999) {
            tmData.class2Volume += data.class2Volume;
            quantity[5] = quantity[5] + 1;
        }
        if (data.class3Volume != 29999) {
            tmData.class3Volume += data.class3Volume;
            quantity[6] = quantity[6] + 1;
        }
        if (data.class4Volume != 29999) {
            tmData.class4Volume += data.class4Volume;
            quantity[7] = quantity[7] + 1;
        }
        if (data.class5Volume != 29999) {
            tmData.class5Volume += data.class5Volume;
            quantity[8] = quantity[8] + 1;
        }
        
    }
    
    public final static TrafficData calculate(List<TrafficData> list) {
        TrafficData tmData = new TrafficData();
        int[] quantity = new int[9];
        for (int j = 0; j < 9; j++) {
            quantity[j] = 0;
        }
        
        for (int i = 0; i < list.size(); i++) {
            TrafficData data = list.get(i);
            tmData.equipmentID = data.equipmentID;
            dataFillter(tmData, data, quantity);
        }
        
        log.info("[TrafficDataManager]  ========averageSpeed=======" + tmData.averageSpeed + "/" + quantity[0]);
        log.info("[TrafficDataManager]  ========averageOccupancy===" + tmData.averageOccupancy + "/" + quantity[1]);
        log.info("[TrafficDataManager]  ========averageHeadway=====" + tmData.averageHeadway + "/" + quantity[2]);
        log.info("[TrafficDataManager]  ========totalVolume========" + tmData.totalVolume + "/" + quantity[3]);
        log.info("[TrafficDataManager]  ========class1Volume=======" + tmData.class1Volume + "/" + quantity[4]);
        log.info("[TrafficDataManager]  ========class2Volume=======" + tmData.class2Volume + "/" + quantity[5]);
        log.info("[TrafficDataManager]  ========class3Volume=======" + tmData.class3Volume + "/" + quantity[6]);
        log.info("[TrafficDataManager]  ========class4Volume=======" + tmData.class4Volume + "/" + quantity[7]);
        log.info("[TrafficDataManager]  ========class5Volume=======" + tmData.class5Volume + "/" + quantity[8]);
        
        // calculate average
        if (quantity[0] != 0)
            tmData.averageSpeed = (short) (tmData.averageSpeed / quantity[0]);
        else
            tmData.averageSpeed = 999;
        
        if (quantity[1] != 0)
            tmData.averageOccupancy = (float) (tmData.averageOccupancy / quantity[1]);
        else
            tmData.averageOccupancy = 9999;
        
        if (quantity[2] != 0)
            tmData.averageHeadway = (float) (tmData.averageHeadway / quantity[2]);
        else
            tmData.averageHeadway = 999;
        
        if (quantity[3] != 0) {
            tmData.totalVolume = (short) (tmData.totalVolume / quantity[3]);
        } else
            tmData.totalVolume = 29999;
        
        if (quantity[4] != 0)
            tmData.class1Volume = (short) (tmData.class1Volume / quantity[4]);
        else
            tmData.class1Volume = 29999;
        
        if (quantity[5] != 0)
            tmData.class2Volume = (short) (tmData.class2Volume / quantity[5]);
        else
            tmData.class2Volume = 29999;
        
        if (quantity[6] != 0)
            tmData.class3Volume = (short) (tmData.class3Volume / quantity[6]);
        else
            tmData.class3Volume = 29999;
        
        if (quantity[7] != 0)
            tmData.class4Volume = (short) (tmData.class4Volume / quantity[7]);
        else
            tmData.class4Volume = 29999;
        
        if (quantity[8] != 0)
            tmData.class5Volume = (short) (tmData.class5Volume / quantity[8]);
        else
            tmData.class5Volume = 29999;
        
        return tmData;
    }
    
}