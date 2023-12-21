package itransport.oim.intf.ts.util;

import java.io.IOException;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import TS2IT.T_Alarm;
import TS2IT.T_FilterStatus;
import TS2IT.T_ListPastAlarm;
import TS2IT.T_PastAlarm;
import TS2IT.T_RoadSegment;
import TS2IT.T_Speed;

/**
 * <p>Title: LogAdapter</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>LogAdapter: Class for formatting object structures into readable strings</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 1.3
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050921  TMY       Renamed LogHelper to LogAdapter
 * 1.1        20050921  TMY       Added description to class
 * 1.1        20050926  TMY       Added obj2Str() methods to convert object structures to string
 * 1.1        20050926  TMY       Added objArray2Str() to convert an array of objects to string
 * 1.1        20050926  TMY       Added getObjArrayName() to get the name of an array of objects
 * 1.2        20051006  TMY       Added primArray2Str() to convert an array of primitive data types to string
 * 1.2        20051006  TMY       Added getPrimArrayName() to get the name of an array of primitive data types
 * 1.2        20051006  TMY       Added isArrayOfObject() & isArrayOfPrimitives() to determine the array type
 * 1.2        20051006  TMY       Modified obj2Str(Object, boolean, boolean) to convert any object/array to string
 * 1.3        20051122  TMY       Added tSpeed2Str(T_Speed, boolean) to ensure no. of T_RoadSegment (max 55,000) in T_Speed is safe for conversion to string
 * 1.3        20051122  TMY       Added tPastAlarm2Str(T_PastAlarm, boolean) to ensure no. of T_ListPastAlarm (max 10,000) in T_PastAlarm is safe for conversion to string
 * 1.3        20051122  TMY       Modified obj2Str(Object, boolean, boolean) to prevent logging of sub-structures once the logging threshold is reached
 * 1.3        20051122  TMY       Modified obj2Str(Object[], boolean, boolean) to prevent logging of array elements once the logging threshold is reached
 * 1.3        20051122  TMY       Modified obj2Str(Object) & obj2Str(Object, boolean) to use dedicated helper methods for handling T_Speed & T_PastAlarm object structures, as their inner object array may cause obj2Str() to raise an OutOfMemory exception.
 */

public class LogAdapter {
    private final static String DELIM = ",";
	private static Logger log = Logger.getLogger(LogAdapter.class);

    /**
     * Convert an object structure to string.
     * Sub-structures will be displayed if showSubStruct is TRUE.
     * Each sub-structure is displayed on a new line if allowLineBreaks is TRUE.
     * allowLineBreaks is ignored if showSubStruct is FALSE.
     *
     * @param obj Object
     * @param showSubStruct boolean
     * @param allowLineBreaks boolean
     * @return String
     */
    // [20051122] TMY: Prevent logging of sub-structures once the logging threshold is reached
    private static String obj2Str(Object obj, boolean showSubStruct, boolean allowLineBreaks) {
        if (obj.getClass().isArray()) {
            /* obj is an array */
            if (isArrayOfObjects(obj))
                return objArray2Str((Object[]) obj, showSubStruct, allowLineBreaks);
            else if (isArrayOfPrimitives(obj))
                return primArray2Str(obj, showSubStruct, allowLineBreaks);
            else
                return "";
        }
        else {
            /* obj is not an array */
            final String lineSep = System.getProperty("line.separator", "\n");
            final String subStructMatchPatternStart = "},struct"; //string tokens starting with this pattern indicates the beginning of a sub-structure within the structure
            final String subStructMatchPatternEnd = "={struct"; //string tokens ending with this pattern indicates the beginning of a sub-structure within the structure

            final String orgStr = obj.toString();
            final StringBuffer strBuf = new StringBuffer(orgStr.length());
            final StringTokenizer tokens = new StringTokenizer(orgStr);
            String token = "";

            // [20051122] TMY: Added counter to keep track of the no. of 1st level sub-structures logged
            int logSubStructThreshold = getLogSubStructThreshold();
            int loggedObjCnt = 0;
            if (logSubStructThreshold == 0)
                showSubStruct = false;

            while (tokens.hasMoreTokens()) {
                token = tokens.nextToken();

                if (strBuf.length() > 0) {
                    // inserting 2nd token onwards
                    if (showSubStruct) {
                        // display sub-structures
                        if (allowLineBreaks) {
                            // sub-structures to be displayed on new lines
                            if (token.startsWith(subStructMatchPatternStart)) {
                                if (++loggedObjCnt < logSubStructThreshold) {
                                    // detected beginning of next sub-structure
                                    strBuf.append("}," + lineSep + "\tstruct");
                                }
                                else {
                                    strBuf.append("}," + lineSep + "\t...}}");
                                    break;
                                }
                            }
                            else if (token.endsWith(subStructMatchPatternEnd)) {
                                // detected beginning of a new sub-structure
                                strBuf.append("={" + lineSep + "\tstruct");
                            }
                            else {
                                // not the beginning of a sub-structure
                                strBuf.append(" " + token);
                            }
                        }
                        else {
                            // sub-structures not to be displayed on new lines
                            if (token.startsWith(subStructMatchPatternStart)) {
                                if (++loggedObjCnt < logSubStructThreshold)
                                    strBuf.append(" " + token);
                                else {
                                    strBuf.append("}, ...}}");
                                    break;
                                }
                            }
                            else {
                                strBuf.append(" " + token);
                            }
                        }
                    }
                    else {
                        // do not display sub-structures
                        if (token.endsWith(subStructMatchPatternEnd)) {
                            // detected beginning of a sub-structure, exit
                            strBuf.append("={...}}");
                            break;
                        }
                        else {
                            strBuf.append(" " + token);
                        }
                    }
                }
                else {
                    // inserting 1st token
                    if (showSubStruct) {
                        strBuf.append(token);
                    }
                    else {
                        // do not display sub-structures
                        if (token.endsWith(subStructMatchPatternEnd)) {
                            // detected beginning of a sub-structure, exit
                            strBuf.append("={...}}");
                            break;
                        }
                        else {
                            strBuf.append(token);
                        }
                    }
                }
            }
            return strBuf.toString();
        }
    }

    /**
     * Convert an object structure to string.
     * Display sub-structures (if any) on a new line.
     *
     * @param obj Object
     * @return String
     */
    // [20051122] TMY: Use dedicated helper methods for handling T_Speed & T_PastAlarm object structures, as their inner object array may cause obj2Str() to raise an OutOfMemory exception.
    public static String obj2Str(Object obj) {
        if (obj instanceof T_Speed) {
            return tSpeed2Str((T_Speed) obj, true);
        }
        else if (obj instanceof T_PastAlarm) {
            return tPastAlarm2Str((T_PastAlarm) obj, true);
        }
        else {
            return obj2Str(obj, true, true);
        }
    }

    /**
     * Convert an object structure to string.
     * Sub-structures will be displayed if showSubStruct is TRUE.
     * Each sub-structure is displayed on a new line.
     * By default, the obj2Str(Object, boolean, boolean) helper method is used for formatting the string.
     * If obj is a T_Speed object, the tSpeed2Str(T_Speed, boolean) helper method is used instead.
     * If obj is a T_PastAlarm object, the tPastAlarm2Str(T_PastAlarm, boolean) helper method is used instead.
     *
     * @param obj Object
     * @param showSubStruct boolean
     * @return String
     */
    // [20051122] TMY: Use dedicated helper methods for handling T_Speed & T_PastAlarm object structures, as their inner object array may cause obj2Str() to raise an OutOfMemory exception.
    public static String obj2Str(Object obj, boolean showSubStruct) {
        if (obj instanceof T_Speed) {
            return tSpeed2Str((T_Speed) obj, showSubStruct);
        }
        else if (obj instanceof T_PastAlarm) {
            return tPastAlarm2Str((T_PastAlarm) obj, showSubStruct);
        }
        else {
            return obj2Str(obj, showSubStruct, true);
        }
    }

    /**
     * Checks whether an array is an array of objects.
     * Return TRUE if array is an array of objects.
     * Return FALSE if array is an array of primitive data types.
     *
     * @param array Object
     * @return boolean
     */
    private static boolean isArrayOfObjects(Object array) {
        String fqArrayName = array.getClass().getName();
        if (fqArrayName.endsWith(";") && (fqArrayName.startsWith("[")))
            return true;
        else
            return false;
    }

    /**
     * Checks whether an array is an array of primitive data types.
     * Return TRUE if array is an array of primitive data types.
     * Return FALSE if array is an array of objects.
     *
     * @param array Object
     * @return boolean
     */
    private static boolean isArrayOfPrimitives(Object array) {
        String fqArrayName = array.getClass().getName();
        if (!fqArrayName.endsWith(";") && (fqArrayName.startsWith("[")))
            return true;
        else
            return false;
    }

    /**
     * Get the name of an array of primitive data types
     *
     * @param obj Object
     * @return String
     */
    private static String getPrimArrayName(Object obj) {

        /* get fully-qualified name of array in the form "[...[x" for array of primitive data types,
          where x can be
           B            byte
           C            char
           D            double
           F            float
           I            int
           J            long
           S            short
           Z            boolean
         */
        String fqArrayName = obj.getClass().getName();

        String arrayName = "unknown";
        if (!fqArrayName.endsWith(";")) {
            /* array is an array of primitive data types */
            char dataType = fqArrayName.charAt(fqArrayName.length() - 1);
            if (dataType == 'B')
                arrayName = "byte";
            else if (dataType == 'C')
                arrayName = "char";
            else if (dataType == 'D')
                arrayName = "double";
            else if (dataType == 'F')
                arrayName = "float";
            else if (dataType == 'I')
                arrayName = "int";
            else if (dataType == 'J')
                arrayName = "long";
            else if (dataType == 'S')
                arrayName = "short";
            else if (dataType == 'Z')
                arrayName = "boolean";
        }
        return arrayName;
    }


    /**
     * Get the name of an array of object.
     *
     * @param objs Object[]
     * @return String
     */
    private static String getObjArrayName(Object[] objs) {
        final char ARRAY_DIM_INDICATOR = '['; // indicator for dimension of array

        /* get fully-qualified classname of array in the form "[...[Lclassname;" */
        String fqArrayClassName = objs.getClass().getName();

        char[] chars = fqArrayClassName.toCharArray();
        int len = fqArrayClassName.length();
        int index = 0;

        /* get index of first non-"[" char */
        for (int i = 0; i < len; i++) {
            if (chars[i] == ARRAY_DIM_INDICATOR) {
                index++;
            }
            else
                break;
        }

        String arrayName = "unknown";
        if (fqArrayClassName.endsWith(";")) {
            /* array is an array of object/interface */
            arrayName = fqArrayClassName.substring(index + 1, fqArrayClassName.length() - 1);
        }
        return arrayName;
    }

    /**
     * Convert an array of objects to string.
     * Sub-structures will be displayed if showSubStruct is TRUE.
     * Each sub-structure is displayed on a new line if allowLineBreaks is TRUE.
     * allowLineBreaks is ignored if showSubStruct is FALSE.
     *
     * @param objs Object[]
     * @param showSubStruct boolean
     * @param allowLineBreaks boolean
     * @return String
     */
    // [20051122] TMY: Prevent logging of array elements once the logging threshold is reached
    private static String objArray2Str(Object[] objs, boolean showSubStruct, boolean allowLineBreaks) {
        final String lineSep = System.getProperty("line.separator", "\n");

        int arrayLen = objs.length;

        String delim = " ";
        if (allowLineBreaks)
            delim = lineSep + "\t";

        if (showSubStruct) {
            /* Reserve space in string buffer based on estimated length of string */
            StringBuffer strBuf = null;
            if (objs.length > 0) {
                int resvLen = objs.length * objs[0].toString().length();
                strBuf = new StringBuffer(resvLen);
            }
            else {
                strBuf = new StringBuffer();
            }

            /* get max no. of objects to log */
            int logSubStructThreshold = getLogSubStructThreshold();
            int maxCnt = Math.min(arrayLen, logSubStructThreshold);

            /* append converted string to string buffer */
            strBuf.append(getObjArrayName(objs) + "[]={");

            if (maxCnt == 0) {
                strBuf.append("...");
            }
            else {
                for (int i = 0; i < maxCnt; i++)
                    strBuf.append(delim + obj2Str(objs[i], showSubStruct, allowLineBreaks));
                if (maxCnt < arrayLen)
                    strBuf.append(delim + " ...");
            }
            strBuf.append("}");

            return strBuf.toString();
        }
        else {
            return getObjArrayName(objs) + "[]={...}";
        }
    }

    /**
     * Convert an array of primitive data types to string.
     * Array elements will be displayed if showElts is TRUE.
     * Each array element is displayed on a new line if allowLineBreaks is TRUE.
     * allowLineBreaks is ignored if showElts is FALSE.
     *
     * @param obj Object
     * @param showElts boolean
     * @param allowLineBreaks boolean
     * @return String
     */
    private static String primArray2Str(Object obj, boolean showElts, boolean allowLineBreaks) {
        final String lineSep = System.getProperty("line.separator", "\n");

        String delim = " ";
        if (allowLineBreaks)
            delim = lineSep + "\t";

        if (showElts) {
            /* get amt of space to reserve in string buffer */
            int resvLen = obj.toString().length();
            StringBuffer strBuf = new StringBuffer(resvLen);

            /* append converted string to string buffer */
            String arrayName = getPrimArrayName(obj);
            strBuf.append(arrayName + "[]={");

            Object[] newArray = null;
            if (arrayName.compareToIgnoreCase("byte") == 0) {
                byte[] oldArray = (byte[]) obj;
                int arrayLen = oldArray.length;
                newArray = new Byte[arrayLen];
                for (int i=0; i<arrayLen; i++)
                    newArray[i] = new Byte(oldArray[i]);
                oldArray = null;
            }
            else if (arrayName.compareToIgnoreCase("char") == 0) {
                char[] oldArray = (char[]) obj;
                int arrayLen = oldArray.length;
                newArray = new Character[arrayLen];
                for (int i=0; i<arrayLen; i++)
                    newArray[i] = new Character(oldArray[i]);
                oldArray = null;
            }
            else if (arrayName.compareToIgnoreCase("double") == 0) {
                double[] oldArray = (double[]) obj;
                int arrayLen = oldArray.length;
                newArray = new Double[arrayLen];
                for (int i=0; i<arrayLen; i++)
                    newArray[i] = new Double(oldArray[i]);
                oldArray = null;
            }
            else if (arrayName.compareToIgnoreCase("float") == 0) {
                float[] oldArray = (float[]) obj;
                int arrayLen = oldArray.length;
                newArray = new Float[arrayLen];
                for (int i=0; i<arrayLen; i++)
                    newArray[i] = new Float(oldArray[i]);
                oldArray = null;
            }
            else if (arrayName.compareToIgnoreCase("int") == 0) {
                int[] oldArray = (int[]) obj;
                int arrayLen = oldArray.length;
                newArray = new Integer[arrayLen];
                for (int i=0; i<arrayLen; i++)
                    newArray[i] = new Integer(oldArray[i]);
                oldArray = null;
            }
            else if (arrayName.compareToIgnoreCase("long") == 0) {
                long[] oldArray = (long[]) obj;
                int arrayLen = oldArray.length;
                newArray = new Long[arrayLen];
                for (int i=0; i<arrayLen; i++)
                    newArray[i] = new Long(oldArray[i]);
                oldArray = null;
            }
            else if (arrayName.compareToIgnoreCase("short") == 0) {
                short[] oldArray = (short[]) obj;
                int arrayLen = oldArray.length;
                newArray = new Short[arrayLen];
                for (int i=0; i<arrayLen; i++)
                    newArray[i] = new Short(oldArray[i]);
                oldArray = null;
            }
            else if (arrayName.compareToIgnoreCase("boolean") == 0) {
                boolean[] oldArray = (boolean[]) obj;
                int arrayLen = oldArray.length;
                newArray = new Boolean[arrayLen];
                for (int i=0; i<arrayLen; i++)
                    newArray[i] = new Boolean(oldArray[i]);
                oldArray = null;
            }
            else {
                strBuf.append("...}");
                return strBuf.toString();
            }

            int newArrayLen = newArray.length;
            if (allowLineBreaks)
                strBuf.append(delim + obj2Str(newArray[0], showElts, allowLineBreaks));
            else
                strBuf.append(obj2Str(newArray[0], showElts, allowLineBreaks));
            for (int i = 1; i < newArrayLen; i++)
                strBuf.append(delim + obj2Str(newArray[i], showElts, allowLineBreaks));
            strBuf.append("}");
            return strBuf.toString();
        }
        else {
            return getPrimArrayName(obj) + "[]={...}";
        }
    }


    /**
     * printing received T_Speed information
     *
     * @param speed T_Speed
     * @return String
     * @deprecated This method is replaced by obj2Str() which can handle any object structure<p>
     * */
    public static String log(T_Speed speed) {
        return obj2Str(speed);
    }

    /**
     * printing received T_PastAlarm information
     *
     * @param alarm T_PastAlarm
     * @return String
     * @deprecated This method is replaced by obj2Str() which can handle any object structure<p>
     * */
    public static String log(T_PastAlarm alarm) {
        return obj2Str(alarm);
    }

    /**
     * printing received T_FilterStatus information
     *
     * @param filter T_FilterStatus
     * @return String
     * @deprecated This method is replaced by obj2Str() which can handle any object structure<p>
     * */
    public static String log(T_FilterStatus filter) {
        return obj2Str(filter);
    }

    /**
     * printing received T_Alarm information
     *
     * @param alarm T_Alarm
     * @return String
     * @deprecated This method is replaced by obj2Str() which can handle any object structure<p>
     * */
    public static String log(T_Alarm alarm) {
        return obj2Str(alarm);
    }

    /**
     * printing received T_ListPastAlarm information
     *
     * @param alarm T_ListPastAlarm
     * @return String
     * @deprecated This method is replaced by obj2Str() which can handle any object structure<p>
     * */
    public static String log(T_ListPastAlarm alarm) {
        return obj2Str(alarm);
    }


    private static String ex2Str(Exception ex) {
        java.io.ByteArrayOutputStream byteArrayOut = new java.io.ByteArrayOutputStream();
        java.io.BufferedOutputStream bufferedOut = new java.io.BufferedOutputStream(byteArrayOut);
        java.io.PrintStream printStream = new java.io.PrintStream(bufferedOut);

        String str = "";
        try {
            ex.printStackTrace(printStream);
            bufferedOut.flush();
            str = byteArrayOut.toString();
        }
        catch (IOException ex1) {
            log.error(ex1);
        }
        finally {
            printStream.close();
            try {
                bufferedOut.close();
            }
            catch (IOException ex2) {
                log.error(ex2);
            }

            try {
                byteArrayOut.close();
            }
            catch (IOException ex3) {
                log.error(ex3);
            }
        }

        return str;
    }

    // [20051122] TMY: Added method to ensure no. of T_RoadSegment (max 55,000) in T_Speed is safe for conversion to string
    private static String tSpeed2Str(T_Speed speed, boolean showSubStruct) {
        int threshold = getLogSubStructThreshold();
        int orgRoadSegmentLen = speed.roadSegment.length;
        if (orgRoadSegmentLen > threshold) {
            // truncate T_RoadSegment array to size of (threshold + 1)
            T_RoadSegment[] newRoadSegments = new T_RoadSegment[threshold + 1];
            int truncatedSize = threshold + 1;
            for (int i=0; i<truncatedSize; i++)
                newRoadSegments[i] = speed.roadSegment[i];
            T_Speed newSpeed = new T_Speed(speed.sendingDate, speed.currentPacket, speed.totalPacket, speed.roadSegmentNumber, newRoadSegments);
            return obj2Str(newSpeed, showSubStruct, true);
        }
        else
            return obj2Str(speed, showSubStruct, true);
    }

    // [20051122] TMY: Added method to ensure no. of T_ListPastAlarm (max 10,000) in T_PastAlarm is safe for conversion to string
    private static String tPastAlarm2Str(T_PastAlarm pastAlarm, boolean showSubStruct) {
        int threshold = getLogSubStructThreshold();
        int orgListPastAlarmLen = pastAlarm.listPastAlarm.length;
        if (orgListPastAlarmLen > threshold) {
            // truncate T_ListPastAlarm array to size of (threshold + 1)
            T_ListPastAlarm[] newListPastAlarms = new T_ListPastAlarm[threshold + 1];
            int truncatedSize = threshold + 1;
            for (int i=0; i<truncatedSize; i++)
                newListPastAlarms[i] = pastAlarm.listPastAlarm[i];
            T_PastAlarm newPastAlarm = new T_PastAlarm(pastAlarm.sendingDate, pastAlarm.currentPacket, pastAlarm.totalPacket, pastAlarm.pastAlarmNumber, newListPastAlarms);
            return obj2Str(newPastAlarm, showSubStruct, true);
        }
        else
            return obj2Str(pastAlarm, showSubStruct, true);
    }

    private static int getLogSubStructThreshold() {
        return Math.max(PropertiesTSIntf.getLogSubStructThreshold(),0);
    }

//    public static void main(String[] args) {
//        T_RoadSegment[] roads = new T_RoadSegment[4];
//        roads[0] = new T_RoadSegment(10000, 1000000000L, 1.1f, 1.2f, 1.3f, 1.4f, 10, 1.1f, 1.0f,
//                                     (short) 1);
//        roads[1] = new T_RoadSegment(11111, 23232323232L, 1.1f, 1.2f, 1.3f, 1.4f, 10, 1.1f, 1.0f,
//                                     (short) 1);
//        roads[2] = new T_RoadSegment(22222, 55555555555L, 1.1f, 1.2f, 1.3f, 1.4f, 10, 1.1f, 1.0f,
//                                     (short) 1);
//        roads[3] = new T_RoadSegment(33333, 63645454545L, 1.1f, 1.2f, 1.3f, 1.4f, 10, 1.1f, 1.0f,
//                                     (short) 1);
//
//        T_Speed speed = new T_Speed(13493493849L, 1, 1, 4, roads);
//        //log(speed);
//
//        long curTime = System.currentTimeMillis();
//        System.out.println(obj2Str(speed, true, true));
//        System.out.println("Time taken: " + (System.currentTimeMillis() - curTime) + "msec");
//
//        System.out.println("");
//
//        curTime = System.currentTimeMillis();
//        System.out.println(obj2Str(speed, false, true));
//        System.out.println("Time taken: " + (System.currentTimeMillis() - curTime) + "msec");
//
//        System.out.println("");
//
//        curTime = System.currentTimeMillis();
//        System.out.println(speed.toString());
//        System.out.println("Time taken: " + (System.currentTimeMillis() - curTime) + "msec");
//
//
/////// array testing
//        System.out.println("");
//        curTime = System.currentTimeMillis();
//        System.out.println(obj2Str(roads));
//        System.out.println("Time taken: " + (System.currentTimeMillis() - curTime) + "msec");
//
//        int[] intArray = new int[10];
//        for (int i=0; i< intArray.length; i++)
//            intArray[i] = i;
//
//        System.out.println("");
//        curTime = System.currentTimeMillis();
//        System.out.println(obj2Str(intArray));
//        System.out.println("Time taken: " + (System.currentTimeMillis() - curTime) + "msec");
//////
//
//        System.out.println("");
//
//        curTime = System.currentTimeMillis();
//        java.io.IOException ex = new java.io.IOException();
//        System.out.println(ex2Str(ex));
//        ex = null;
//        System.out.println("Time taken: " + (System.currentTimeMillis() - curTime) + "msec");
//
//        System.exit(0);
//    }
}