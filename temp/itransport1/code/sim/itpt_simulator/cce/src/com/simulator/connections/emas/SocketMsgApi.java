package com.simulator.connections.emas;

import com.simulator.base.DatabaseImplement;
import com.simulator.base.DatabaseStruct;
import com.simulator.properties.AppConstants;
import java.io.BufferedWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.Vector;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import system.properties.GlobalVariable;

public class SocketMsgApi {

    private static Logger logger = Logger.getLogger("Emas");

    private static Random getRandom = new Random();

    private static Vector<String> setVectorElement = new Vector<String>();

    private static DatabaseImplement db = new DatabaseImplement();

    private static Vector<String> setVectorElementTraffic = new Vector<String>();
    
    private static PriorityQueue<String> pq3 = new PriorityQueue<String>();
    
    private static HashMap<String,String> pq4 = new HashMap<String,String>();

    /**
     * Sends end of 1 minute traffic message
     *
     * @throws IOException
     */
    public synchronized static void sendEndOf1minTrafficMessage() throws IOException {

        String setDataMessageStruct = "";

        if (GlobalVariable.IS_EMAS_SYSTEM_NEW == true) {
            setDataMessageStruct = dataEmasToItransportWrapper(
                    AppConstants.EMAS_CMD_EO_NEW_1_TRAFF_MEASURE,
                    "|" + getDateTime("dd/MM/yyyy")
                    + "|" + getDateTime("kk:mm:ss") + "|at|\n",
                    switchConverter("|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss") + "|at|\n"));

        } else {
            setDataMessageStruct = dataEmasToItransportWrapper(AppConstants.EMAS_CMD_EO_OLD_1_TRAFF_MEASURE,
                    "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss") + "|at|\n",
                    switchConverter("|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss") + "|at|\n"));
        }

        setVectorElementTraffic.add(setDataMessageStruct);

        logger.info("EM=>IT: End of 1 min Traffic: " + setDataMessageStruct.replace("\n", ""));
    }

    /**
     * Sends end of 5 minutes traffic message
     *
     * @throws IOException
     */
    public synchronized static void sendEndOf5minTrafficMessage() throws IOException {

        String setDataMessageStruct = dataEmasToItransportWrapper(
                AppConstants.EMAS_CMD_EO_NEW_5_TRAFF_MEASURE,
                "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss") + "|at|\n",
                switchConverter("|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss") + "|at|\n"));

        logger.info("EM=>IT: End of 5 min Traffic: " + setDataMessageStruct.replace("\n", ""));

        setVectorElement.add(setDataMessageStruct);
    }

    /**
     * Sends end of rt attribute value
     *
     * @throws IOException
     */
    public synchronized static void sendEndOfRtAttributeValueInit() throws IOException {

        String setDataMessageStruct = "";

        if (GlobalVariable.IS_EMAS_SYSTEM_NEW) {
            setDataMessageStruct = "000104ccai\n";
        } else {
            setDataMessageStruct = "00104ccai\n";
        }

        logger.info("EM=>IT: End Of Rt Attr: " + setDataMessageStruct.replace("\n", ""));

        setVectorElement.add(setDataMessageStruct);
    }

    /**
     * Sends ping message
     *
     * @param arg0
     * @throws IOException
     */
    public synchronized static void sendPingMessage() throws IOException {
        String setDataMessageStruct = "";

        if (GlobalVariable.IS_EMAS_SYSTEM_NEW) {
            setDataMessageStruct = "000100ccai\n";
        } else {
            setDataMessageStruct = "00100ccai\n";
        }

        logger.info("EM=>IT: Ping: " + setDataMessageStruct.replace("\n", ""));

        setVectorElement.add(setDataMessageStruct);
    }

    /**
     * Sends time message to emas interface
     *
     * @throws IOException
     */
    public synchronized static void sendTimeMessage() throws IOException {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {

                    while (true) {

                        if (!Thread.interrupted()) {

                            String setDataMessageStruct = dataEmasToItransportWrapper(
                                    AppConstants.EMAS_CMD_TIME_MESSAGE,
                                    "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss") + "|\n",
                                    switchConverter("|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss") + "|\n"));

                            logger.info("EM=>IT: Time Message: " + setDataMessageStruct.replace("\n", ""));

                            setVectorElement.add(setDataMessageStruct);

                            TimeUnit.HOURS.sleep(1);

                        }
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    /**
     * Sends traffic level message
     *
     * @param arg0	-	message sent by UI
     * @throws Exception
     */
    public synchronized static int sendTrafficLevelMessage(String arg0) throws Exception {

        String setDataMessageStruct = dataEmasToItransportWrapper(
                AppConstants.EMAS_CMD_TRAFF_LEVEL_MESSAGE,
                arg0, switchConverter(arg0));

        setVectorElement.add(setDataMessageStruct);

        logger.info("EM=>IT: Traffic Level Sent!");

        return 0;
    }

    /**
     * Sends all traffic level message
     *
     * @throws Exception
     */
    public synchronized static void sendAllTrafficLevelMessage() throws Exception {

        List<HashMap<String, Object>> getEmasTrafficData = db.
                getList("SELECT * FROM EMAS_TRAFFIC_DATA",
                        DatabaseImplement.DBType.ORACLE);

        for (HashMap<?, ?> getEachData : getEmasTrafficData) {

            String getData = "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm")
                    + "|" + (String) getEachData.get("1") + (String) getEachData.get("2")
                    + "_" + (String) getEachData.get("3") + getRandom.nextInt(1 + 1200)
                    + getRandom.nextInt(1 + 1200) + "|\n";

            String setDataMessageStruct = dataEmasToItransportWrapper(
                    AppConstants.EMAS_CMD_TRAFF_LEVEL_MESSAGE,
                    getData, switchConverter(getData));

            setVectorElementTraffic.add(setDataMessageStruct);
        }

        logger.info("EM=>IT: All Traffic Level Sent!");
    }

    /**
     * Sends travel time
     *
     * @param arg0	-	message sent by UI
     * @throws Exception
     */
    public synchronized static int sendTravelTimeMessage(String arg0) throws Exception {

        String setDataMessageStruct = dataEmasToItransportWrapper(
                AppConstants.EMAS_CMD_TRAVEL_TIME, arg0,
                switchConverter(arg0));

        setVectorElement.add(setDataMessageStruct);

        logger.info("EM=>IT: Travel Time Sent!");

        return 0;
    }

    /**
     * Sends all travel time
     *
     * @throws Exception
     */
    public synchronized static void sendAllTravelTimeMessage() throws Exception {
        List<HashMap<String, Object>> getEmasTravelTime = db.
                getList("SELECT * FROM EMAS_TRAVEL_TIME",
                        DatabaseImplement.DBType.ORACLE);

        for (HashMap<?, ?> getEachData : getEmasTravelTime) {

            String getData = "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm") + "|"
                    + (String) getEachData.get("3") + "|" + getRandom.nextInt(1 + 50)
                    + "|" + getRandom.nextInt(1 + 10) + "|\n";

            String setDataMessageStruct = dataEmasToItransportWrapper(
                    AppConstants.EMAS_CMD_TRAVEL_TIME, getData,
                    switchConverter(getData));

            setVectorElementTraffic.add(setDataMessageStruct);
        }

        logger.info("EM=>IT: All Travel Time Sent!");
    }

    /**
     * Sends all traffic attr messages
     *
     * @param arg0	-	message sent by UI
     * @throws Exception
     */
    public synchronized static int sendTrafficAttrMessage(String arg0) throws Exception {

        String setDataMessageStruct = dataEmasToItransportWrapper(
                AppConstants.EMAS_CMD_TRAFFIC_ATTR, arg0,
                switchConverter(arg0));

        setVectorElement.add(setDataMessageStruct);

        logger.info("EM=>IT: Traffic Attr Value Sent! " + setDataMessageStruct);

        return 0;

    }

    /**
     * Sends lus attr messages
     *
     * @param arg0	-	message sent by UI
     * @throws Exception
     */
    public synchronized static int sendLusAttrMessage(String arg0) throws Exception {

        String setDataMessageStruct = dataEmasToItransportWrapper(
                AppConstants.EMAS_CMD_TRAFFIC_ATTR, arg0,
                switchConverter(arg0));

        setVectorElement.add(setDataMessageStruct);

        logger.info("EM=>IT: LUS Value Sent! " + setDataMessageStruct);

        return 0;

    }

    /**
     * Sends all traffic attr messages
     *
     * @param arg0	-	message sent by UI
     * @throws Exception
     */
    public synchronized static int sendPmcsMessage(String arg0) throws Exception {

        String setDataMessageStruct = dataEmasToItransportWrapper(
                AppConstants.EMAS_CMD_PMCS_MEASURE, arg0,
                switchConverter(arg0));

        setVectorElement.add(setDataMessageStruct);

        logger.info("EM=>IT: PMCS Measures Sent!");

        return 0;

    }

    /**
     * Sends all traffic attr messages
     *
     * @param arg0	-	message sent by UI
     * @throws Exception
     */
    public synchronized static int sendPmcsMeasureMessage(String arg0) throws Exception {

        String setDataMessageStruct = dataEmasToItransportWrapper(
                AppConstants.EMAS_CMD_PMCS_MEASURE, arg0,
                switchConverter(arg0));

        setVectorElement.add(setDataMessageStruct);

        logger.info("EM=>IT: PMCS Measures Sent!");

        return 0;

    }

    /**
     * Sends all pmcs measures message
     *
     * @throws Exception
     */
    public synchronized static void sendAllPmcsMeasuresMessage() throws Exception {

        String queryMsg = "SELECT DISTINCT * FROM ("
                + "SELECT CASE "
                + "WHEN (SUBSTR(A.EQUIP_ID,3,3) LIKE 'ane') THEN '1' "
                + "WHEN (SUBSTR(A.EQUIP_ID,3,3) LIKE 'cot') OR (SUBSTR(A.EQUIP_ID,3,3) LIKE 'coe') THEN '2' "
                + "WHEN (SUBSTR(A.EQUIP_ID,3,3) LIKE 'vis') THEN '3' "
                + "WHEN (SUBSTR(A.EQUIP_ID,3,3) LIKE 'rtp') THEN '4' "
                + "WHEN (SUBSTR(A.EQUIP_ID,3,3) LIKE 'pho') OR (SUBSTR(A.EQUIP_ID,3,3) LIKE 'coe') THEN '5' "
                + "WHEN (SUBSTR(A.EQUIP_ID,3,3) LIKE 'hiv') OR (SUBSTR(A.EQUIP_ID,3,3) LIKE 'hvf')  "
                + "  OR (SUBSTR(A.EQUIP_ID,3,3) LIKE 'gen') THEN '6' "
                + "WHEN (SUBSTR(A.EQUIP_ID,3,3) LIKE 'hic') THEN '7' "
                + "WHEN (SUBSTR(A.EQUIP_ID,3,3) LIKE 'hip') THEN '8' "
                + "WHEN (SUBSTR(A.EQUIP_ID,3,3) LIKE 'blg') THEN '9' "
                + "WHEN (SUBSTR(A.EQUIP_ID,3,3) LIKE 'air') OR (SUBSTR(A.EQUIP_ID,3,3) LIKE 'jfa') OR  "
                + "  (SUBSTR(A.EQUIP_ID,3,3) LIKE 'tmp') OR (SUBSTR(A.EQUIP_ID,3,3) LIKE 'dwp') OR  "
                + "  (SUBSTR(A.EQUIP_ID,3,3) LIKE 'clp') OR (SUBSTR(A.EQUIP_ID,3,3) LIKE 'pfa') OR  "
                + "  (SUBSTR(A.EQUIP_ID,3,3) LIKE 'nfa') THEN '10' "
                + "ELSE null "
                + "END AS MEASURE_TYPE "
                + ", A.* FROM EMAS_PMCS_ATTR A, EMAS_PMCS_CLASS_ATTR B WHERE A.EQUIP_TYPE LIKE 'PMCS' AND B.ATTR LIKE 'm%' AND A.EQUIP_ID LIKE 'ax%' "
                + ") WHERE MEASURE_TYPE IS NOT NULL";

        List<HashMap<String, Object>> getEmasRtAttr = db.
                getList(queryMsg,
                        DatabaseImplement.DBType.ORACLE);

        for (HashMap<?, ?> getEachData : getEmasRtAttr) {

            String getData = "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm")
                    + "|" + (String) getEachData.get("3") + "|" + (String) getEachData.get("1")
                    + "|" + String.valueOf(getRandom.nextFloat()) + "|\n";

            String setDataMessageStruct = dataEmasToItransportWrapper(
                    AppConstants.EMAS_CMD_PMCS_MEASURE, getData,
                    switchConverter(getData));

            setVectorElementTraffic.add(setDataMessageStruct);
        }

        logger.info("EM=>IT: All Traffic Attr Value Sent!");

    }

    /**
     * Sends all traffic attr messages
     *
     * @throws Exception
     */
    public synchronized static void sendAllTrafficAttrMessage() throws Exception {

        String[] queryMsg = {"SELECT * FROM EMAS_RT_ATTR WHERE EQUIP_ID_ATTR LIKE '%_ope'",
            "SELECT * FROM EMAS_PMCS_ATTR WHERE EQUIP_ID_ATTR LIKE '%_ope'",
            "SELECT * FROM EMAS_RT_ATTR WHERE EQUIP_ID_ATTR LIKE '%_sst'"};

        for (String eachMsg : queryMsg) {

            List<HashMap<String, Object>> getEmasRtAttr = db.
                    getList(eachMsg,
                            DatabaseImplement.DBType.ORACLE);

            for (HashMap<?, ?> getEachData : getEmasRtAttr) {

                String getData = "|" + (String) getEachData.get("4") + "|" + (String) getEachData.get("3") + "|\n";

                String setDataMessageStruct = dataEmasToItransportWrapper(
                        AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData,
                        switchConverter(getData));

                setVectorElementTraffic.add(setDataMessageStruct);
            }
        }

        logger.info("EM=>IT: All Traffic Attr Value Sent!");

    }

    /**
     * Sends individual traffic attribute message
     *
     * @param arg0
     * @throws Exception
     */
    public synchronized static void sendIndTrafficAttrMessage(
            final String arg1, final String arg2, final String arg3) throws Exception {

        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    List<HashMap<String, Object>> getEmasVmsType = db.
                            getList("SELECT * FROM EMAS_EQUIP_CLASS_MAPPING WHERE EQUIP_CAT LIKE '"
                                    + arg1.substring(0, 5) + "' AND CTRL_CMD LIKE '" + arg2 + "'",
                                    DatabaseImplement.DBType.ORACLE);

                    for (HashMap<?, ?> getEachData : getEmasVmsType) {

                        if (arg1.contains("amvms") || arg1.contains("antmd") || arg1.contains("asasi")) {
                            if ("sst".equals((String) getEachData.get("3"))) {
                                String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|"
                                        + arg3.replace(arg3.split(",")[0] + "," + arg3.split(",")[1] + ",", "") + "|\n";
                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData, switchConverter(getData));
                                logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                                setVectorElement.add(setDataMessageStruct);

                            } else if ("stg".equals((String) getEachData.get("3"))) {
                                String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|" + arg3.split(",")[0] + "|\n";
                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData, switchConverter(getData));
                                logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                                setVectorElement.add(setDataMessageStruct);

                            } else if ("stf".equals((String) getEachData.get("3"))) {
                                String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|" + arg3.split(",")[1] + "|\n";
                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData, switchConverter(getData));
                                logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                                setVectorElement.add(setDataMessageStruct);

                            } else if ("stl".equals((String) getEachData.get("3"))) {
                                String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|" + arg3 + "|\n";
                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData, switchConverter(getData));
                                logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                                setVectorElement.add(setDataMessageStruct);

                            }

                        } else if (arg1.contains("tatip") || arg1.contains("tbtep") || arg1.contains("tcttp") || arg1.contains("tdtsp") || arg1.contains("tdtic")) {
                            if ("sst".equals((String) getEachData.get("3"))) {
                                String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|"
                                        + arg3 + "|\n";
                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData, switchConverter(getData));
                                logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                                setVectorElement.add(setDataMessageStruct);

                            } else if ("stm".equals((String) getEachData.get("3"))) {
                                String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|" + arg3.split(",")[0] + "|\n";
                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData, switchConverter(getData));
                                logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                                setVectorElement.add(setDataMessageStruct);

                            } else if ("stl".equals((String) getEachData.get("3"))) {
                                String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|" + arg3.split(",")[1] + "|\n";
                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData, switchConverter(getData));
                                logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                                setVectorElement.add(setDataMessageStruct);

                            }
                        } else if (arg1.contains("abted")) {
                            String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|" + arg3 + "|\n";
                            String setDataMessageStruct = dataEmasToItransportWrapper("03", getData, switchConverter(getData));
                            logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                            setVectorElement.add(setDataMessageStruct);

                        } else if (arg1.contains("aattd")) {
                            if ("ssl".equals((String) getEachData.get("3"))) {
                                String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|" + arg3.split(",")[1] + "|\n";
                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData, switchConverter(getData));
                                logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                                setVectorElement.add(setDataMessageStruct);

                            } else if ("sst".equals((String) getEachData.get("3"))) {
                                String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|Braddel^10^00/ECP^28^05|\n";
                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData, switchConverter(getData));
                                logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                                setVectorElement.add(setDataMessageStruct);

                            } else if ("stf".equals((String) getEachData.get("3"))) {
                                String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|" + arg3.split(",")[0] + "|\n";
                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData, switchConverter(getData));
                                logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                                setVectorElement.add(setDataMessageStruct);

                            } else if ("stl".equals((String) getEachData.get("3"))) {
                                String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|" + arg3 + "|\n";
                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData, switchConverter(getData));
                                logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                                setVectorElement.add(setDataMessageStruct);

                            }
                        } else if (arg1.contains("axjfa") || arg1.contains("axtmp") || arg1.contains("allus")) {
                            DatabaseImplement arg0 = new DatabaseImplement();
                            String _q = "SELECT ENABLEDVAL FROM STARTUP_CONFIG WHERE ENABLEDSYSTEM='"+arg1.substring(2, 5).toUpperCase()+"'";

                            int getVal = Integer.parseInt(arg0.getData(_q, DatabaseImplement.DBType.ORACLE)[0]);

                            if (getVal==1){
                                String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|" + arg3 + "|\n";
                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData, switchConverter(getData));
                                logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                                setVectorElement.add(setDataMessageStruct);
                                
                                if (arg3.equals("0")){
                                    pq3.remove(arg1);
                                    pq4.remove(arg1);
                                }else if(!pq3.contains(arg1)){
                                    pq3.add(arg1);
                                    pq4.put(arg1,"0");
                                }
                                
                            }else{
                                String getData = "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm") + "|" + arg1.substring(0, 5)
                                        + "|dsz||\n";
                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_TECH_ALARM, getData,
                                        switchConverter(getData));

                                setVectorElement.add(setDataMessageStruct);
                            }
                        } else {
                            String getData = "|" + arg1 + "_" + (String) getEachData.get("3") + "|" + arg3 + "|\n";
                            String setDataMessageStruct = dataEmasToItransportWrapper(
                                    AppConstants.EMAS_CMD_TRAFFIC_ATTR, getData, switchConverter(getData));
                            logger.info("EM=>IT: Individual Traffic Attr: " + setDataMessageStruct.replace("\n", ""));
                            setVectorElement.add(setDataMessageStruct);
                        }
                    }
                } catch (Exception e) {

                }
            }
        }).start();
    }

    /**
     * Sends traffic message
     *
     * @throws Exception
     */
    public synchronized static int sendTrafficMessage(String arg0,
            boolean isEachMin, boolean isNew) throws Exception {
        if (isNew) {
            if (isEachMin) {
                String setDataMessageStruct = dataEmasToItransportWrapper(
                        AppConstants.EMAS_CMD_NEW_1_TRAFF_MEASURE,
                        arg0, switchConverter(arg0));

                setVectorElement.add(setDataMessageStruct);

                setDataMessageStruct = dataEmasToItransportWrapper(AppConstants.EMAS_CMD_EO_NEW_1_TRAFF_MEASURE,
                        "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss") + "|at|\n",
                        switchConverter("|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss") + "|at|\n"));

                setVectorElement.add(setDataMessageStruct);

                logger.info("EM=>IT: 1 min New Traffic Measure Sent!");

            } else {
                String setDataMessageStruct = dataEmasToItransportWrapper(
                        AppConstants.EMAS_CMD_NEW_5_TRAFF_MEASURE,
                        arg0, switchConverter(arg0));

                setVectorElement.add(setDataMessageStruct);

                setDataMessageStruct = dataEmasToItransportWrapper(AppConstants.EMAS_CMD_EO_NEW_5_TRAFF_MEASURE,
                        "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss") + "|at|\n",
                        switchConverter("|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss") + "|at|\n"));

                setVectorElement.add(setDataMessageStruct);

                logger.info("EM=>IT: 5 min New Traffic Measure Sent!");

            }
        } else {
            String setDataMessageStruct = dataEmasToItransportWrapper(
                    AppConstants.EMAS_CMD_OLD_1_TRAFF_MEASURE,
                    arg0, switchConverter(arg0));

            setVectorElement.add(setDataMessageStruct);

            setDataMessageStruct = dataEmasToItransportWrapper(AppConstants.EMAS_CMD_EO_OLD_1_TRAFF_MEASURE,
                    "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss") + "|at|\n",
                    switchConverter("|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss") + "|at|\n"));

            setVectorElement.add(setDataMessageStruct);

            logger.info("EM=>IT: 1 min Old Traffic Measure Sent!");

        }

        return 0;
    }

    /**
     * Sends 1 min traffic message
     *
     * @throws Exception
     */
    public synchronized static void send1minTrafficMessage() throws Exception {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {

                    while (true) {
                        if (!Thread.interrupted()) {
                            List<HashMap<String, Object>> getEmasTrafficData = db.
                                    getList("SELECT * FROM EMAS_TRAFFIC_DATA",
                                            DatabaseImplement.DBType.ORACLE);

                            for (HashMap<?, ?> getEachData : getEmasTrafficData) {

                                String getData = "";

                                if (GlobalVariable.IS_EMAS_SYSTEM_NEW == true) {
                                    getData = "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm") + "|" + (String) getEachData.get("1")
                                            + (String) getEachData.get("2") + "_" + (String) getEachData.get("3") + "|"
                                            + String.valueOf(getEachData.get("17"))
                                            + "|" + String.valueOf(getEachData.get("6")) + "|" + String.valueOf(getEachData.get("7"))
                                            + "|" + String.valueOf(getEachData.get("8")) + "|" + String.valueOf(getEachData.get("9"))
                                            + "|" + String.valueOf(getEachData.get("10")) + "|" + String.valueOf(getEachData.get("11"))
                                            + "|" + String.valueOf(getEachData.get("12")) + "|" + String.valueOf(getEachData.get("13"))
                                            + "|" + String.valueOf(getEachData.get("14")) + "|" + String.valueOf(getEachData.get("15"))
                                            + "|" + String.valueOf(getEachData.get("16"));
                                } else {
                                    getData = "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm") + "|" + (String) getEachData.get("1")
                                            + (String) getEachData.get("2") + "_" + (String) getEachData.get("3")
                                            + "|" + String.valueOf(getEachData.get("6")) + "|" + String.valueOf(getEachData.get("7"))
                                            + "|" + String.valueOf(getEachData.get("8")) + "|" + String.valueOf(getEachData.get("9"))
                                            + "|" + String.valueOf(getEachData.get("10")) + "|" + String.valueOf(getEachData.get("11"))
                                            + "|" + String.valueOf(getEachData.get("12")) + "|" + String.valueOf(getEachData.get("13"))
                                            + "|" + String.valueOf(getEachData.get("14")) + "|" + String.valueOf(getEachData.get("15"))
                                            + "|" + String.valueOf(getEachData.get("16"));
                                }

                                getData = getData + "|\n";

                                String setDataMessageStruct = "";

                                if (GlobalVariable.IS_EMAS_SYSTEM_NEW == true) {
                                    setDataMessageStruct = dataEmasToItransportWrapper(
                                            AppConstants.EMAS_CMD_NEW_1_TRAFF_MEASURE,
                                            getData, switchConverter(getData));

                                } else {
                                    setDataMessageStruct = dataEmasToItransportWrapper(
                                            AppConstants.EMAS_CMD_OLD_1_TRAFF_MEASURE,
                                            getData, switchConverter(getData));

                                }

                                setVectorElementTraffic.add(setDataMessageStruct);
                            }

                            // Sends End of Traffic Message for 1 minute
                            sendEndOf1minTrafficMessage();

                            // Sends Travel Time Message
                            sendAllTravelTimeMessage();

                            // Sends the traffic level message
                            sendAllTrafficLevelMessage();

//                            SocketMsgApi.sendAllTrafficAttrMessage();
//                            SocketMsgApi.sendAllPmcsMeasuresMessage();
                            Thread.sleep(60000);
                        }
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public synchronized static void send5minTrafficMessage() throws Exception {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {

                    while (true) {
                        if (!Thread.interrupted()) {
                            List<HashMap<String, Object>> getEmasTrafficData = db.
                                    getList("SELECT * FROM EMAS_TRAFFIC_DATA",
                                            DatabaseImplement.DBType.ORACLE);

                            for (HashMap<?, ?> getEachData : getEmasTrafficData) {

                                String getData = "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm") + "|" + (String) getEachData.get("1")
                                        + (String) getEachData.get("2") + "_" + (String) getEachData.get("3") + "|"
                                        + String.valueOf(getEachData.get("17"))
                                        + "|" + String.valueOf(getEachData.get("6")) + "|" + String.valueOf(getEachData.get("7"))
                                        + "|" + String.valueOf(getEachData.get("8")) + "|" + String.valueOf(getEachData.get("9"))
                                        + "|" + String.valueOf(getEachData.get("10")) + "|" + String.valueOf(getEachData.get("11"))
                                        + "|" + String.valueOf(getEachData.get("12")) + "|" + String.valueOf(getEachData.get("13"))
                                        + "|" + String.valueOf(getEachData.get("14")) + "|" + String.valueOf(getEachData.get("15"))
                                        + "|" + String.valueOf(getEachData.get("16"));

                                getData = getData + "|\n";

                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_NEW_5_TRAFF_MEASURE,
                                        getData, switchConverter(getData));

                                setVectorElement.add(setDataMessageStruct);
                            }

                            // Sends End of Traffic Message for 5 minutes
                            sendEndOf5minTrafficMessage();

                            Thread.sleep(60000);
                        }
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    /**
     * Sends traffic alert messages
     *
     * @param arg0	-	message sent by UI
     * @throws Exception
     */
    public synchronized static int sendTrafficAlertMessage(String arg0) throws Exception {

        String setDataMessageStruct = dataEmasToItransportWrapper(
                AppConstants.EMAS_CMD_TRAFFIC_ALERT, arg0, switchConverter(arg0));

        setVectorElement.add(setDataMessageStruct);

        logger.info("EM=>IT: Traffic Alert Sent!");

        return 0;
    }

    /**
     * Sends all traffic alert messages
     *
     * @throws Exception
     */
    public synchronized static void sendAllTrafficAlertMessage() throws Exception {

        List<HashMap<String, Object>> getEmasTrafficData = db.
                getList("SELECT * FROM EMAS_TRAFFIC_ALERT WHERE ISACTIVATE = '1'",
                        DatabaseImplement.DBType.ORACLE);

        for (HashMap<?, ?> getEachData : getEmasTrafficData) {
            String getData = "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm:ss")
                    + "|" + (String) getEachData.get("1") + "|" + String.valueOf(getEachData.get("2"))
                    + "|" + String.valueOf(getEachData.get("3")) + "|\n";

            String setDataMessageStruct = dataEmasToItransportWrapper(
                    AppConstants.EMAS_CMD_TRAFFIC_ALERT, getData, switchConverter(getData));

            setVectorElement.add(setDataMessageStruct);
        }

        logger.info("EM=>IT: Traffic Alert Sent!");
    }

    public synchronized static void sendAllTrafficAlertMessage(String arg0) throws Exception {

        String setDataMessageStruct = dataEmasToItransportWrapper(
                AppConstants.EMAS_CMD_TRAFFIC_ALERT, arg0, switchConverter(arg0));

        setVectorElement.add(setDataMessageStruct);

        logger.info("EM=>IT: Traffic Alert Sent!");
    }

    /**
     * Sends technical alarm messages
     *
     * @param arg0	-	message sent by UI
     * @throws Exception
     */
    public synchronized static int sendTechnicalAlarmMessage(String arg0) throws Exception {
        String setDataMessageStruct = dataEmasToItransportWrapper(
                AppConstants.EMAS_CMD_TECH_ALARM, arg0,
                switchConverter(arg0));

        setVectorElement.add(setDataMessageStruct);

        logger.info("EM=>IT: Tech Alarm Sent!");

        return 0;
    }

    /**
     * Sends all technical alarm messages
     *
     * @param arg0
     * @throws Exception
     */
    public synchronized static void sendAllTechnicalAlarmMessage() throws Exception {
        List<HashMap<String, Object>> getEmasTrafficData = db.
                getList("SELECT * FROM EMAS_TECHNICAL_ALARM WHERE ISACTIVATE = '1'",
                        DatabaseImplement.DBType.ORACLE);

        for (HashMap<?, ?> getEachData : getEmasTrafficData) {
            try {
                String getFreeText = String.valueOf(getEachData.get("3")) == null ? "" : String.valueOf(getEachData.get("3"));
                String getData = "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm") + "|" + (String) getEachData.get("1")
                        + "|" + String.valueOf(getEachData.get("2")) + "|" + getFreeText
                        + "|\n";
                String setDataMessageStruct = dataEmasToItransportWrapper(
                        AppConstants.EMAS_CMD_TECH_ALARM, getData,
                        switchConverter(getData));

                setVectorElement.add(setDataMessageStruct);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        logger.info("EM=>IT: All Tech Alarm Sent!");
    }

    /**
     * Acknowledgement of the CLAID Control Message
     *
     * @param arg1 - message sent by i-transport
     * @throws Exception
     */
    public synchronized static void acknowledgeClaidControlMessage(final String arg1) throws Exception {
        String setDataMessageStruct = dataEmasToItransportWrapper(
                AppConstants.EMAS_CMD_ACK_CLAID_CTRL, "|" + arg1.split("\\|")[1] + "|0|\n",
                switchConverter("|" + arg1.split("\\|")[1] + "|0|\n"));

        setVectorElement.add(setDataMessageStruct);

        logger.info("EM=>IT: Acknowledge CLAID Control: " + setDataMessageStruct);
    }

    /**
     * Sends the acknowledgement of the remote control
     *
     * @param arg1	-	remote control message sent by i-transport
     * @throws Exception
     */
    public synchronized static void acknowledgeRemoteControl(final String arg1) throws Exception {

        DatabaseImplement arg0 = new DatabaseImplement();
        String _q = "SELECT TIMERVALUE FROM EMAS_ACK WHERE TIMERSYSTEM='EMAS'";
        int getTimerVal = Integer.parseInt(arg0.getData(_q, DatabaseImplement.DBType.ORACLE)[0]);
        TimeUnit.SECONDS.sleep(getTimerVal);
        
        String setDataMessageStruct = dataEmasToItransportWrapper(
                AppConstants.EMAS_CMD_ACK_REMOTE_CTL,
                "|" + arg1.split("\\|")[1] + "|0|\n",
                switchConverter("|" + arg1.split("\\|")[1] + "|0|\n"));

        setVectorElement.add(setDataMessageStruct);

        logger.info("EM=>IT: Acknowledge Remote Control From EMAS: " + setDataMessageStruct);
        
        _q = "SELECT TIMERVALUE FROM EMAS_ACK WHERE TIMERSYSTEM='FELS'";
        
        getTimerVal = Integer.parseInt(arg0.getData(_q, DatabaseImplement.DBType.ORACLE)[0]);
        TimeUnit.SECONDS.sleep(getTimerVal);
        
        setDataMessageStruct = dataEmasToItransportWrapper(
                AppConstants.FELS_CMD_ACK_REMOTE_CTL,
                "|" + arg1.split("\\|")[1] + "|0|\n",
                switchConverter("|" + arg1.split("\\|")[1] + "|0|\n"));

        setVectorElement.add(setDataMessageStruct);

        logger.info("EM=>IT: Acknowledge Remote Control From FELS: " + setDataMessageStruct);
    }

    /**
     * Switches the conversion depends on the emas interface system
     *
     * @param arg0	-	message to convert to decimal or hexadecimal
     * @return
     */
    public static String switchConverter(String arg0) {
        if (GlobalVariable.IS_EMAS_SYSTEM_NEW == false) {
            return decLength(arg0);
        } else {
            return hexLength(arg0);
        }
    }

    /**
     * Converts length in hex to be used for new Emas Interface
     *
     * @param arg0	-	message to be converted
     * @return
     */
    public static String hexLength(String arg0) {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(arg0.length()));
        if (sb.length() < 2) {
            sb.insert(0, '0');
            sb.insert(0, '0');
            sb.insert(0, '0');
        } else if (sb.length() < 3) {
            sb.insert(0, '0');
            sb.insert(0, '0');
        } else if (sb.length() < 4) {
            sb.insert(0, '0');
        }

        String getConvertedData = sb.toString();
//		System.out.println("Dec = "+arg0.length()+", Hex = "+getConvertedData);
        return getConvertedData.toUpperCase();
    }

    /**
     * Converts length in dec to be used for old Emas Interface
     *
     * @param arg0	-	message to be converted
     * @return
     */
    public static String decLength(String arg0) {
        StringBuilder sb = new StringBuilder();
        sb.append(arg0.length());
        if (sb.length() < 2) {
            sb.insert(0, '0');
            sb.insert(0, '0');
        } else if (sb.length() < 3) {
            sb.insert(0, '0');
        }

        return sb.toString();
    }

    /**
     * Wraps the data for Emas to send to i-transport
     *
     * @param code	-	EMAS command code
     * @param data	-	data to be sent
     * @param length	-	length of the data
     * @return	Wrapped code
     */
    public static String dataEmasToItransportWrapper(String code, String data, String length) {
        return length + code + "ccai" + data;
    }

    /**
     * Gets Date or Time in string format
     *
     * @param arg0 - Date or Time format
     * @return Date or Time
     */
    private static String getDateTime(String arg0) {
        return (new SimpleDateFormat(arg0).format(new Date()));
    }

    /**
     * Sends the buffer message
     *
     * @param arg0 - a buffered writer
     */
    synchronized static void sendBufferStream(final BufferedWriter arg0) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (true) {
                    try {
                        if (setVectorElement.size() > 0) {
                            while (setVectorElement.size() > 0) {
                                arg0.write((String) setVectorElement.firstElement());
                                arg0.flush();
                                setVectorElement.removeElement(setVectorElement.firstElement());
                            }
                        }
                        Thread.sleep(1000);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }).start();
    }

    /**
     * Sends the buffer message
     *
     * @param arg0 - a buffered writer
     */
    synchronized static void sendBufferSecondStream(final BufferedWriter arg0) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (true) {
                    try {
                        if (setVectorElementTraffic.size() > 0) {
                            while (setVectorElementTraffic.size() > 0) {
                                arg0.write((String) setVectorElementTraffic.firstElement());
                                arg0.flush();
                                setVectorElementTraffic.removeElement(setVectorElementTraffic.firstElement());
                            }
                        }
                        Thread.sleep(1000);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }).start();
    }

    synchronized static void sendMERStream() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                
                while (true) {
                                        
                    try {
                        Thread.sleep(60000);
                        
                        if(pq3.size()>0){
                            for(Object ar1:pq3.toArray()){
                                int getValue = Integer.parseInt(pq4.get(ar1));
                                getValue++;
                                String getData = "|" + getDateTime("dd/MM/yyyy") + "|" + getDateTime("kk:mm")
                                    + "|" + ar1 + "|11|" + String.valueOf(getValue) + "|\n";

                                String setDataMessageStruct = dataEmasToItransportWrapper(
                                        AppConstants.EMAS_CMD_PMCS_MEASURE, getData,
                                        switchConverter(getData));

                                setVectorElementTraffic.add(setDataMessageStruct);
                                pq4.put((String) ar1, String.valueOf(getValue));
                            }
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }).start();
    }

    
}
