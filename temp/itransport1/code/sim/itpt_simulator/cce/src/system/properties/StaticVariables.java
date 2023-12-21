/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package system.properties;

import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Random;
import org.omg.CORBA.portable.IDLEntity;

/**
 *
 * @author qtp_alm
 */
public class StaticVariables {
    
    public static final Random RAND = new Random();
    
    //DB Connection
    public static final Connection DB_CONN = GlobalVariable.ORA_CONN;
    
    //Adjusted Speed
    public static final String ADJUSTED_SPEED = 
            GlobalVariable.APP_PROPS.getValue("ADJUSTED_SPEED");
    
    //CMS Info
    public static final String CMS_INFO = 
            GlobalVariable.APP_PROPS.getValue("CMS_INFO");
        
    //Corridor ID
    public static final String CORRIDOR_ID = 
            GlobalVariable.APP_PROPS.getValue("CORRIDOR_ID");
    
    //Equipment Status
    public static final String EQUIP_STATUS = 
            GlobalVariable.APP_PROPS.getValue("EQUIP_STATUS");
    
    public static final String EQUIP_STATUS_EQUIP = 
            GlobalVariable.APP_PROPS.getValue("EQUIP_STATUS_EQUIP");
    
    public static final String EQUIP_STATUS_EQUIP_CODE = 
            GlobalVariable.APP_PROPS.getValue("EQUIP_STATUS_ST_CODE");
    
    //LINK ID
    public static final String LINK_ID = 
            GlobalVariable.APP_PROPS.getValue("LINK_ID");
    
    //LOS
    public static final String LOS_INFO = 
            GlobalVariable.APP_PROPS.getValue("LOS_INFO");
    
    //Plant Reading
    public static final String PLANT_READING = 
            GlobalVariable.APP_PROPS.getValue("PLANT_READING");
    
    public static final String PLANT_READING_CODE = 
            GlobalVariable.APP_PROPS.getValue("PLANT_READING_CODE");
    
    //Partner
    public static final String PARTNER = 
            GlobalVariable.APP_PROPS.getValue("PARTNER");
    
    //Reading Alarm
    public static final String READING_ALARM =  
            GlobalVariable.APP_PROPS.getValue("READING_ALARM");
        
    //Technical Alarm
    public static final String TECH_ALARM = 
            GlobalVariable.APP_PROPS.getValue("TECH_ALARM");

    // Traffic Alert
    public static final String TRAFF_ALERT = 
            GlobalVariable.APP_PROPS.getValue("TRAFFIC_ALERT");
    
    //Traffic Measure
    public static final String TRAFFIC_MEASURE = 
            GlobalVariable.APP_PROPS.getValue("TRAFFIC_MEASURE");

    //Travel Time
    public static final String TRAVEL_TIME = 
            GlobalVariable.APP_PROPS.getValue("TRAVEL_TIME");
        
    public static final String KPE_TRAVEL_TIME = 
            GlobalVariable.APP_PROPS.getValue("KPE_TRAVEL_TIME");
    
    //Towing
    public static final String TOWING = 
            GlobalVariable.APP_PROPS.getValue("TOWING");
    
    //VMS Message
    public static final String VMS_MESSAGE = 
            GlobalVariable.APP_PROPS.getValue("VMS_MESSAGE");
    
    public static final String EQUIP_VMS_MESSAGE = 
            GlobalVariable.APP_PROPS.getValue("EQUIP_VMS_MESSAGE_QUERY");
    
    public static final String VMS_MSG_GET_LIBRARY = 
            GlobalVariable.APP_PROPS.getValue("VMS_MESSAGE_GET_LIBRARY");
    
    public static final String VMS_MESSAGE_GET = 
            GlobalVariable.APP_PROPS.getValue("VMS_MESSAGE_GET");                
                        
    public static final String ST_AVMS_LIBRARY = 
            GlobalVariable.APP_PROPS.getValue("ST_AVMS_LIBRARY");
    
    public static final String ST_EVMS_LIBRARY = 
            GlobalVariable.APP_PROPS.getValue("ST_EVMS_LIBRARY");
    
    public static final String ST_TMD_LIBRARY = 
            GlobalVariable.APP_PROPS.getValue("ST_TMD_LIBRARY");
    
    public static final String ST_AVMS_CAT_LIBRARY = 
            GlobalVariable.APP_PROPS.getValue("ST_AVMS_CAT_LIBRARY");
    
    public static final String ST_EVMS_CAT_LIBRARY = 
            GlobalVariable.APP_PROPS.getValue("ST_EVMS_CAT_LIBRARY");
    
    public static final String ST_TMD_CAT_LIBRARY = 
            GlobalVariable.APP_PROPS.getValue("ST_TMD_CAT_LIBRARY");
    
    public static final String GET_SEQ_AVMS_LIBRARY = 
            GlobalVariable.APP_PROPS.getValue("GET_SEQ_AVMS_LIBRARY");
    
    public static final String GET_SEQ_EVMS_LIBRARY = 
            GlobalVariable.APP_PROPS.getValue("GET_SEQ_EVMS_LIBRARY");
    
    public static final String GET_SEQ_TMD_LIBRARY = 
            GlobalVariable.APP_PROPS.getValue("GET_SEQ_TMD_LIBRARY");
        
    public static final String INSERT_AVMS_LIBRARY = 
            GlobalVariable.APP_PROPS.getValue("INSERT_AVMS_LIBRARY");
    
    public static final String INSERT_EVMS_LIBRARY = 
            GlobalVariable.APP_PROPS.getValue("INSERT_EVMS_LIBRARY");
    
    public static final String INSERT_TMD_LIBRARY = 
            GlobalVariable.APP_PROPS.getValue("INSERT_TMD_LIBRARY");
    
    /**
     * Create array of Corba IDL Entity
     * @param arg0
     * @return TrafficMeasureData[]
     */
    public static IDLEntity[] IDLEntity(List<IDLEntity> arg0){
        return ((IDLEntity[])arg0.toArray((new IDLEntity[0])));
    }
    
    
    /**
     * Gets Date or Time in string format
     * @param arg0 - Date or Time format
     * @return Date or Time
     */
    private static String GetDateTime(String arg0){
        return (new SimpleDateFormat(arg0).format(new Date()));
    }
    
}
