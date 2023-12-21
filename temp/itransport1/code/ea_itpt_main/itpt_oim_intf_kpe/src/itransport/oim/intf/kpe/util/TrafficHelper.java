package itransport.oim.intf.kpe.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import itransport.KPEMCETrafficMeasure;
import itransport.oim.intf.kpe.cache.KpeEquipMappingManager;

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
 * @author Tao Xuesong
 * @version 1.0
 * 
 *          Modified : Yang xiaobo November 2005
 */

public class TrafficHelper {
    private TrafficHelper() {
    }
    
    private final static Logger log = Logger.getLogger(TrafficHelper.class);
    
    public static KPEMCETrafficMeasure getKPETrafficMeasure(long dateTime, TrafficData trafficData) {
        
    	KPEMCETrafficMeasure measure = new KPEMCETrafficMeasure();
        try {
            measure.dateTime = dateTime;
            measure.headway = trafficData.averageHeadway;
            measure.speed = trafficData.averageSpeed;
            measure.occ = trafficData.averageOccupancy;
            measure.linkID = KpeEquipMappingManager.getInstance().getLinkID(trafficData.equipmentID);
            measure.vol = trafficData.totalVolume;
            measure.vol1 = trafficData.class1Volume;
            measure.vol2 = trafficData.class2Volume;
            measure.vol3 = trafficData.class3Volume;
            measure.vol4 = trafficData.class4Volume;
            measure.vol5 = trafficData.class5Volume;
        } catch (Exception ex) {
            log.error("[TrafficHelper]getKPETrafficMeasure() Equipement not found in Mapping cache", ex);
            measure.linkID = -1;
        }
        return measure;
    }
    
    public static KPEMCETrafficMeasure[] getKPETrafficMeasure(long dateTime, TrafficData[] _traffics) {
    	
		HashMap<Integer, ArrayList<KPEMCETrafficMeasure>> tempBuffer = new HashMap<Integer, ArrayList<KPEMCETrafficMeasure>>();

		for (TrafficData temp : _traffics) {
			KPEMCETrafficMeasure data = getKPETrafficMeasure(dateTime, temp);
			if (data.linkID > 0) {
				if (tempBuffer.containsKey(data.linkID)) {
					tempBuffer.get(data.linkID).add(data);
				} else {
					ArrayList<KPEMCETrafficMeasure> list = new ArrayList<KPEMCETrafficMeasure>();
					list.add(data);
					tempBuffer.put(data.linkID, list);
				}
			}
		}

		ArrayList<KPEMCETrafficMeasure> averagedBuffer = new ArrayList<KPEMCETrafficMeasure>();

		for (Iterator<Integer> iterator = tempBuffer.keySet().iterator(); iterator.hasNext();) {
			ArrayList<KPEMCETrafficMeasure> tempList = tempBuffer.get(iterator.next());
			KPEMCETrafficMeasure averagedData = new KPEMCETrafficMeasure();

			for (int i = 0; i < tempList.size(); i++) {
				averagedData.linkID = tempList.get(i).linkID;
				averagedData.dateTime = tempList.get(i).dateTime;
				averagedData.speed += tempList.get(i).speed;
				averagedData.occ += tempList.get(i).occ;
				averagedData.vol += tempList.get(i).vol;
				averagedData.vol1 += tempList.get(i).vol1;
				averagedData.vol2 += tempList.get(i).vol2;
				averagedData.vol3 += tempList.get(i).vol3;
				averagedData.vol4 += tempList.get(i).vol4;
				averagedData.vol5 += tempList.get(i).vol5;
				averagedData.headway += tempList.get(i).headway;
			}
			
			averagedData.speed /= tempList.size();
			averagedData.occ /= tempList.size();
			averagedData.headway /= tempList.size();
			
			averagedBuffer.add(averagedData);
		}

		return averagedBuffer.toArray(new KPEMCETrafficMeasure[0]);
	}
    
    public static TrafficData getTrafficData(KPEMCETrafficMeasure measure) {
        TrafficData traffic = new TrafficData();
        traffic.averageSpeed = (short) measure.speed;
        traffic.averageOccupancy = Constant.TRAFFICDATA_NO_OCCUPANCY;
        traffic.averageHeadway = Constant.TRAFFICDATA_NO_HEADWAY;
        traffic.totalVolume = (short) measure.vol;
        traffic.class1Volume = Constant.TRAFFICDATA_NO_VOLUME;
        traffic.class2Volume = Constant.TRAFFICDATA_NO_VOLUME;
        traffic.class3Volume = Constant.TRAFFICDATA_NO_VOLUME;
        traffic.class4Volume = Constant.TRAFFICDATA_NO_VOLUME;
        traffic.class5Volume = Constant.TRAFFICDATA_NO_VOLUME;
        traffic.equipmentID = String.valueOf(measure.linkID);
        return traffic;
    }
    
    public static TrafficData[] getTrafficData(KPEMCETrafficMeasure[] measures) {
        int index = measures.length;
        TrafficData[] traffic = new TrafficData[index];
        for (int i = 0; i < index; i++)
            traffic[i] = getTrafficData(measures[i]);
        return traffic;
    }
}