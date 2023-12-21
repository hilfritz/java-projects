/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Traffic measure structure for different system
 * DEVELOPER:   Harvy Torres
 * CREATED:	24 August 2012
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           9/4/2013        Initialize for enhanced structure
 *
 ***************************************************************************/

package com.simulator.data.struct;

import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import org.omg.CORBA.portable.IDLEntity;

/**
 *
 * @author qtp_alm
 */
public class TrafficMeasure {
    
    private final long DATE_TIME;
    private final String EQUIP_ID;
    private final String LANE_ID;
    private final String LANE_TYPE;
    private final String MEASURE_TYPE;
    private final String VOL;
    private final String OCC;
    private final String SPEED;
    private final String HEADWAY;
    private final String DELAY;
    private final String VEH_LENGTH;
    private final String CLASS1;
    private final String CLASS2;
    private final String CLASS3;
    private final String CLASS4;
    private final String CLASS5;
    private final String DIR;
    private final String INTERVAL;

    private final itransportEA.TrafficMeasureData EA_MEASURE = 
                            new itransportEA.TrafficMeasureData();
    
    private final ITransportKPE.TrafficData KPE_MCE_MEASURE = 
                            new ITransportKPE.TrafficData();
    
    private final itransportITPMS.TrafficMeasureData ITPMS_MEASURE = 
                            new itransportITPMS.TrafficMeasureData();
    
    List<IDLEntity> EA_LIST = new LinkedList<IDLEntity>();
    
    List<IDLEntity> KPE_MCE_LIST = new LinkedList<IDLEntity>();
    
    List<IDLEntity> ITPMS_LIST = new LinkedList<IDLEntity>();
    
    /**
     * Initialize Traffic Measure
     * @param equip_id
     * @param lane_id
     * @param lane_type
     * @param measure_type
     * @param vol
     * @param occ
     * @param speed
     * @param headway
     * @param delay
     * @param veh_length
     * @param class1
     * @param class2
     * @param class3
     * @param class4
     * @param class5
     * @param dir
     * @param interval 
     */
    public TrafficMeasure(String equip_id, String lane_id, 
            String lane_type, String measure_type, String vol, String occ, 
            String speed, String headway, String delay, String veh_length, 
            String class1, String class2, String class3, String class4, 
            String class5, String dir, String interval){
        
        this.EQUIP_ID = equip_id; 
        this.DATE_TIME = (new Date().getTime()); 
        this.LANE_ID = lane_id; 
        this.LANE_TYPE = lane_type; 
        this.MEASURE_TYPE = measure_type; 
        this.VOL = vol; 
        this.OCC = occ; 
        this.SPEED = speed; 
        this.HEADWAY = headway; 
        this.DELAY = delay; 
        this.VEH_LENGTH = veh_length; 
        this.CLASS1 = class1; 
        this.CLASS2 = class2; 
        this.CLASS3 = class3; 
        this.CLASS4 = class4; 
        this.CLASS5 = class5; 
        this.DIR = dir; 
        this.INTERVAL = interval; 

    }
    
    /**
     * Get Traffic Measure in EA structure
     * @return EA Traffic Measure
     */
    public itransportEA.TrafficMeasureData Get_Ea_Traffic_Measure(){
        EA_MEASURE.equipID = EQUIP_ID; 
        EA_MEASURE.detTime = DATE_TIME; 
        EA_MEASURE.laneID = Short.parseShort(LANE_ID); 
        EA_MEASURE.laneType = Short.parseShort(LANE_TYPE); 
        EA_MEASURE.measureType = Short.parseShort(MEASURE_TYPE); 
        EA_MEASURE.volume = Integer.parseInt(VOL); 
        EA_MEASURE.averageHeadway = Float.parseFloat(HEADWAY); 
        EA_MEASURE.averageOccupancy = Short.parseShort(OCC); 
        EA_MEASURE.averageSpeed = Float.parseFloat(SPEED);
        EA_MEASURE.classCount1 = Short.parseShort(CLASS1); 
        EA_MEASURE.classCount2 = Short.parseShort(CLASS2); 
        EA_MEASURE.classCount3 = Short.parseShort(CLASS3); 
        EA_MEASURE.classCount4 = Short.parseShort(CLASS4); 
        EA_MEASURE.classCount5 = Short.parseShort(CLASS5); 
        return EA_MEASURE;
    }
    
    /**
     * Gets the array list of the traffic measure
     * @param arg0
     * @return Array List of Traffic Measure
     */
    public itransportEA.TrafficMeasureData[] Get_Array_Traffic_Measure(
            itransportEA.TrafficMeasureData arg0){
        
        EA_LIST.add(arg0);
        
        itransportEA.TrafficMeasureData[] arrList =
            ((itransportEA.TrafficMeasureData[])EA_LIST.toArray(
                            (new itransportEA.TrafficMeasureData[0])));
        
        return arrList;
    }
    
    /**
     * Get Traffic Measure in KPE/MCE structure
     * @return KPE MCE Traffic Data
     */
    public ITransportKPE.TrafficData Get_Kpe_Mce_Traffic_Measure(){
        KPE_MCE_MEASURE.equipmentID = EQUIP_ID; 
        KPE_MCE_MEASURE.totalVolume = Short.parseShort(VOL); 
        KPE_MCE_MEASURE.averageHeadway = Short.parseShort(HEADWAY); 
        KPE_MCE_MEASURE.averageOccupancy = Short.parseShort(OCC); 
        KPE_MCE_MEASURE.averageSpeed = Short.parseShort(SPEED);
        KPE_MCE_MEASURE.class1Volume = Short.parseShort(CLASS1); 
        KPE_MCE_MEASURE.class2Volume = Short.parseShort(CLASS2); 
        KPE_MCE_MEASURE.class3Volume = Short.parseShort(CLASS3); 
        KPE_MCE_MEASURE.class4Volume = Short.parseShort(CLASS4); 
        KPE_MCE_MEASURE.class5Volume = Short.parseShort(CLASS5); 
        return KPE_MCE_MEASURE;
    }
    
    /**
     * Gets the array list of the traffic measure
     * @param arg0
     * @return Array List of Traffic Measure
     */
    public ITransportKPE.TrafficData[] Get_Array_Traffic_Measure(
            ITransportKPE.TrafficData arg0){
        
        KPE_MCE_LIST.add(arg0);
        
        ITransportKPE.TrafficData[] arrList =
            ((ITransportKPE.TrafficData[])KPE_MCE_LIST.toArray(
                            (new ITransportKPE.TrafficData[0])));
        
        return arrList;
    }
    
    
    /**
     * Get Traffic Measure in ITPMS structure
     * @return ITPMS Traffic Measure
     */
    public itransportITPMS.TrafficMeasureData Get_Itpms_Traffic_Measure(){
        ITPMS_MEASURE.equipID = EQUIP_ID; 
        ITPMS_MEASURE.laneID = Short.parseShort(EQUIP_ID);
        ITPMS_MEASURE.detTime = DATE_TIME; 
        ITPMS_MEASURE.totalVolume = Short.parseShort(VOL); 
        ITPMS_MEASURE.averageHeadway = Short.parseShort(HEADWAY); 
        ITPMS_MEASURE.averageOccupancy = Short.parseShort(OCC); 
        ITPMS_MEASURE.averageSpeed = Short.parseShort(SPEED);
        ITPMS_MEASURE.class1Volume = Short.parseShort(CLASS1); 
        ITPMS_MEASURE.class2Volume = Short.parseShort(CLASS2); 
        ITPMS_MEASURE.class3Volume = Short.parseShort(CLASS3); 
        ITPMS_MEASURE.class4Volume = Short.parseShort(CLASS4); 
        ITPMS_MEASURE.class5Volume = Short.parseShort(CLASS5); 
        return ITPMS_MEASURE;
    }
    
    /**
     * Gets the array list of the traffic measure
     * @param arg0
     * @return Array List of Traffic Measure
     */
    public itransportITPMS.TrafficMeasureData[] Get_Array_Traffic_Measure(
            itransportITPMS.TrafficMeasureData arg0){
        
        ITPMS_LIST.add(arg0);
        
        itransportITPMS.TrafficMeasureData[] arrList =
            ((itransportITPMS.TrafficMeasureData[])ITPMS_LIST.toArray(
                            (new itransportITPMS.TrafficMeasureData[0])));
        
        return arrList;
    }
    
}
