/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Traffic measure structure
 * DEVELOPER:   Harvy Torres
 * CREATED:	14 April 2014
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           4/14/2014       Initialization to synchronize the structure
 *                                  message
 *
 ***************************************************************************/

package com.simulator.api;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;
import system.properties.StaticVariables;


public class TrafficMeasure {
    
    private static final Logger log = 
        Logger.getLogger(TrafficMeasure.class.getName());
    
    public TrafficMeasure(){
        log.info("Initializing the traffic measure structure...");
    }
    
    /**
     * Get System Traffic Measure
     * @param system
     * @param timeStamp
     * @param isPast
     * @param measureType
     * @return TrafficMeasureData[]
     * @throws java.sql.SQLException 
     */
    public IDLEntity[] TRAFFIC_MEASURE(String system, long timeStamp, 
            boolean isPast, String measureType) throws SQLException{
 
        List<IDLEntity> CORBA_LIST = new LinkedList<IDLEntity>();
            
        PreparedStatement pStmt = StaticVariables.DB_CONN.prepareStatement(
                StaticVariables.TRAFFIC_MEASURE);

        try{
            
            pStmt.setString(1, system);

            ResultSet getResult = pStmt.executeQuery();

            while (getResult.next()) {

                if(system.equals("EA")){

                    CORBA_LIST.add(EA_TRAFFIC_MEASURE(
                        String.valueOf(Math.round(
                                0 + (Math.random() * ((1 + 65535.9) - 0)))),
                        String.valueOf(StaticVariables.RAND.nextInt(0+100)),
                        String.valueOf(Math.round(
                                0 + (Math.random() * ((1 + 255.9) - 0)))),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        getResult.getString("EQUIP_ID"),
                        "0","0",measureType,
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        timeStamp));
                    
                    log.debug(CORBA_LIST.get(CORBA_LIST.size()-1));

                }else if(system.equals("ST")){
                    CORBA_LIST.add(ST_TRAFFIC_MEASURE(
                        String.valueOf(StaticVariables.RAND.nextInt(0+500)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+500)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+500)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        getResult.getString("EQUIP_ID"),"-99",
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000))));
                    
                    log.debug(CORBA_LIST.get(CORBA_LIST.size()-1));
                }else if(system.equals("KPE")){
                    CORBA_LIST.add(KPE_TRAFFIC_MEASURE(
                        String.valueOf(StaticVariables.RAND.nextInt(0+500)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+500)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+500)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000)),
                        getResult.getString("EQUIP_ID"),
                        String.valueOf(StaticVariables.RAND.nextInt(0+1000))));
                    
                    log.debug(CORBA_LIST.get(CORBA_LIST.size()-1));
                }
            }
            pStmt.close();
            log.info("Initializing the traffic measure structure... Created!");
            if(system.equals("EA")){
                return EA_TRAFFIC_MEASURE(CORBA_LIST);
            }else if(system.equals("KPE")){
                return KPE_TRAFFIC_MEASURE(CORBA_LIST);
            }else if(system.equals("ST")){
                return ST_TRAFFIC_MEASURE(CORBA_LIST);
            }
            return null;
        }catch(SQLException e){
            pStmt.close();
            log.error("SQLException on TRAFFIC_MEASURE! "+e.getStackTrace());
            return null;
        }
    }

    /**
     * Create traffic measure for EA
     * @param averageHeadway
     * @param averageOccupancy
     * @param averageSpeed
     * @param classCount1
     * @param classCount2
     * @param classCount3
     * @param classCount4
     * @param classCount5
     * @param equipID
     * @param laneID
     * @param laneType
     * @param measureType
     * @param volume
     * @return TrafficMeasureData
     */
    public itransportEA.TrafficMeasureData EA_TRAFFIC_MEASURE(
            String averageHeadway, String averageOccupancy,
            String averageSpeed, String classCount1,
            String classCount2, String classCount3,
            String classCount4, String classCount5,
            String equipID, String laneID,String laneType, 
            String measureType, String volume, long timeStamp){
        
        itransportEA.TrafficMeasureData arg0 = 
                                        new itransportEA.TrafficMeasureData();
        
        arg0.averageHeadway = Float.parseFloat(averageHeadway);
        arg0.averageOccupancy = Short.parseShort(averageOccupancy);
        arg0.averageSpeed = Float.parseFloat(averageSpeed);
        arg0.classCount1 = Short.parseShort(classCount1);
        arg0.classCount2 = Short.parseShort(classCount2);
        arg0.classCount3 = Short.parseShort(classCount3);
        arg0.classCount4 = Short.parseShort(classCount4);
        arg0.classCount5 = Short.parseShort(classCount5);
        arg0.detTime = timeStamp == 0 ? (new Date().getTime()) : timeStamp;
        arg0.equipID = equipID;
        arg0.laneID = Short.parseShort(laneID);
        arg0.laneType = Short.parseShort(laneType);
        arg0.measureType = Short.parseShort(measureType);
        arg0.volume = Short.parseShort(volume);
        return arg0;
    }
    
    /**
     * Create traffic measure for ST
     * @param averageHeadway
     * @param averageOccupancy
     * @param averageSpeed
     * @param classCount1
     * @param classCount2
     * @param classCount3
     * @param classCount4
     * @param classCount5
     * @param equipID
     * @param laneID
     * @param volume
     * @return TrafficMeasureData
     */
    public itransportITPMS.TrafficMeasureData ST_TRAFFIC_MEASURE(
            String averageHeadway, String averageOccupancy,
            String averageSpeed, String classCount1,
            String classCount2, String classCount3,
            String classCount4, String classCount5,
            String equipID, String laneID, String volume){
        
        itransportITPMS.TrafficMeasureData arg0 = 
                                    new itransportITPMS.TrafficMeasureData();
        
        arg0.averageHeadway = Short.parseShort(averageHeadway);
        arg0.averageOccupancy = Short.parseShort(averageOccupancy);
        arg0.averageSpeed = Short.parseShort(averageSpeed);
        arg0.class1Volume = Short.parseShort(classCount1);
        arg0.class2Volume = Short.parseShort(classCount2);
        arg0.class3Volume = Short.parseShort(classCount3);
        arg0.class4Volume = Short.parseShort(classCount4);
        arg0.class5Volume = Short.parseShort(classCount5);
        arg0.detTime = (new Date().getTime());
        arg0.equipID = equipID;
        arg0.laneID = Short.parseShort(laneID);
        arg0.totalVolume = Short.parseShort(volume);
        return arg0;
    }

    
    /**
     * Create traffic measure for ST
     * @param averageHeadway
     * @param averageOccupancy
     * @param averageSpeed
     * @param classCount1
     * @param classCount2
     * @param classCount3
     * @param classCount4
     * @param classCount5
     * @param equipID
     * @param laneID
     * @param volume
     * @return TrafficData
     */
    public ITransportKPE.TrafficData KPE_TRAFFIC_MEASURE(
            String averageHeadway, String averageOccupancy,
            String averageSpeed, String classCount1,
            String classCount2, String classCount3,
            String classCount4, String classCount5,
            String equipID, String volume){
        
        ITransportKPE.TrafficData arg0 = 
                                        new ITransportKPE.TrafficData();
        
        arg0.averageHeadway = Short.parseShort(averageHeadway);
        arg0.averageOccupancy = Short.parseShort(averageOccupancy);
        arg0.averageSpeed = Short.parseShort(averageSpeed);
        arg0.class1Volume = Short.parseShort(classCount1);
        arg0.class2Volume = Short.parseShort(classCount2);
        arg0.class3Volume = Short.parseShort(classCount3);
        arg0.class4Volume = Short.parseShort(classCount4);
        arg0.class5Volume = Short.parseShort(classCount5);
        arg0.equipmentID = equipID;
        arg0.totalVolume = Short.parseShort(volume);
        return arg0;
    }

    /**
     * Create array of Corba IDL Entity
     * @param arg0
     * @return TrafficMeasureData[]
     */
    public static itransportEA.TrafficMeasureData[] EA_TRAFFIC_MEASURE(
            List<IDLEntity> arg0){
        return ((itransportEA.TrafficMeasureData[])arg0.toArray((
                new itransportEA.TrafficMeasureData[0])));
    }
    
    /**
     * Create array of Corba IDL Entity
     * @param arg0
     * @return TrafficMeasureData[]
     */
    public static itransportITPMS.TrafficMeasureData[] ST_TRAFFIC_MEASURE(
            List<IDLEntity> arg0){
        return ((itransportITPMS.TrafficMeasureData[])arg0.toArray((
                new itransportITPMS.TrafficMeasureData[0])));
    }
    
    /**
     * Create array of Corba IDL Entity
     * @param arg0
     * @return TrafficMeasureData[]
     */
    public static ITransportKPE.TrafficData[] KPE_TRAFFIC_MEASURE(
            List<IDLEntity> arg0){
        return ((ITransportKPE.TrafficData[])arg0.toArray((
                new ITransportKPE.TrafficData[0])));
    }

}
