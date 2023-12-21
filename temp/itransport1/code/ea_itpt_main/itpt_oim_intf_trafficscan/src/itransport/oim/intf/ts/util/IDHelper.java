package itransport.oim.intf.ts.util;

import itransport.library.util.StringUtil;
import itransport.oim.intf.ts.common.exception.IDHelperException;
import TS2IT.T_Alarm;
import TS2IT.T_FilterStatus;
import TS2IT.T_ListPastAlarm;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * id helper class to generate different kinds of IDs <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class IDHelper {

    private IDHelper() {
    }

    private final static String PREFIX = "TS_";
    private final static String SEPERATOR = "_";
    private final static String CLASS_ID = "classID";
    private final static String INSTANCE_ID = "instanceID";
    private final static String ATTRIBUTE_CODE = "attributeCode";
    private final static String TRIGGERING_DATE = "triggeringDate";
    private final static String NULL_MESSAGE = " is null";
    private final static String EMPTY_MESSAGE = " is empty";
    private final static String DETECTION_DATE = "detectionDate";
    /**
     * throw an IDHelperException
     *
     * @param object Object
     * @param message String
     * @throws IDHelperException
     * */
    private static void throwIDHelperException(Object object, String message) throws
        IDHelperException {
        if (object == null) {
            throw new IDHelperException(message + NULL_MESSAGE);
        }

        if (object instanceof String && StringUtil.isEmpty(object.toString())) {
            throw new IDHelperException(message + EMPTY_MESSAGE);
        }
    }

    /**
     * generate a new alarm ID based on the T_Alarm object passed in
     *
     * @param alarm T_Alarm
     * @return String
     * @throws IDHelperException
     * */
    public static String getAlarm_ID(T_Alarm alarm) throws IDHelperException {
        throwIDHelperException(alarm, T_Alarm.class.getName());

        String classID = alarm.classID;
        String instanceID = alarm.instanceID;
        String attributeCode = alarm.attributeCode;

        throwIDHelperException(classID, CLASS_ID);
        throwIDHelperException(instanceID, INSTANCE_ID);
        throwIDHelperException(attributeCode, ATTRIBUTE_CODE);

        return (PREFIX + classID + SEPERATOR +
                instanceID + SEPERATOR + attributeCode);
    }

    /**
     * generate a CurrentAlarmCache based on the T_Alarm passed in <p>
     * string format is : TS_<classID>_<instanceID>_<attributeCode>_<attributeValue>
     *
     * @param alarm T_Alarm
     * @return String
     * @exception IDHelperException
     * */
    public static String getAlarmCache_ID(T_Alarm alarm) throws IDHelperException {
        String alarmID = getAlarm_ID(alarm);
        return (alarmID + SEPERATOR + alarm.attributeValue);
    }

    /**
     * generate a new filter status id based on the T_FilterStatus object passed in
     *
     * @param filter T_FilterStatus
     * @return String
     * @exception IDHelperException
     * */
    public static String getFilterStatus_ID(T_FilterStatus filter) throws IDHelperException {
        throwIDHelperException(filter, T_FilterStatus.class.getName());

        String classID = filter.classID;
        String instanceID = filter.instanceID;
        String attributeCode = filter.attributeCode;

        throwIDHelperException(classID, CLASS_ID);
        throwIDHelperException(instanceID, INSTANCE_ID);
        throwIDHelperException(attributeCode, ATTRIBUTE_CODE);

        return (PREFIX + classID + SEPERATOR + instanceID + SEPERATOR + attributeCode);
    }

    /**
     * generate a new equipment id based on the T_Alarm object passed in
     *
     * @param alarm T_Alarm
     * @return String
     * @exception IDHelperException
     * */
    public static String getEquip_ID(T_Alarm alarm) throws IDHelperException {
        throwIDHelperException(alarm, T_Alarm.class.getName());

        String classID = alarm.classID;
        String instanceID = alarm.instanceID;

        throwIDHelperException(classID, CLASS_ID);
        throwIDHelperException(instanceID, INSTANCE_ID);

        return classID + SEPERATOR + instanceID;
    }

    /**
     * generate a new alarm id based on the T_ListPastAlarm object passed in
     *
     * @param alarm T_ListPastAlarm
     * @return String
     * @exception IDHelperException
     * */
    public static String getPastAlarm_ID(T_ListPastAlarm alarm) throws IDHelperException {
        throwIDHelperException(alarm, T_ListPastAlarm.class.getName());

        String classID = alarm.classID;
        String instanceID = alarm.instanceID;
        String attributeCode = alarm.attributeCode;

        throwIDHelperException(classID, CLASS_ID);
        throwIDHelperException(instanceID, INSTANCE_ID);
        throwIDHelperException(attributeCode, ATTRIBUTE_CODE);

        return PREFIX + classID + SEPERATOR + instanceID + SEPERATOR + attributeCode;
    }

    /**
     * generate a new past equipment id based on the T_ListPastAlarm object passed in
     *
     * @param alarm T_ListPastAlarm
     * @return String
     * @exception IDHelperException
     * */
    public static String getPastEquip_ID(T_ListPastAlarm alarm) throws IDHelperException {
        throwIDHelperException(alarm, T_ListPastAlarm.class.getName());

        String classID = alarm.classID;
        String instanceID = alarm.instanceID;

        throwIDHelperException(classID, CLASS_ID);
        throwIDHelperException(instanceID, INSTANCE_ID);

        return classID + SEPERATOR + instanceID;
    }
}