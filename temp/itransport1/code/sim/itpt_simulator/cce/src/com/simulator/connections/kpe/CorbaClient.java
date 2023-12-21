/**
 * *************************************************************************
 * STERIA ASIA PTE LTD COPYRIGHT (C) 2011
 *
 * DESCRIPTION: This class contains the threading for EA DEVELOPER: Harvy Torres
 * CREATED: 24 August 2012
 *
 * DEVELOPER DATE DESCRIPTION HLT 8/24/2012 Initialization for the RP147
 * simulator HLT 20/09/2013 Code refactoring for all modules
 *
 **************************************************************************
 */
package com.simulator.connections.kpe;

import ITransportKPE.AuthenticationFailedException;
import ITransportKPE.ITransport_KPE_Interface;
import ITransportKPE.IncidentData;
import ITransportKPE.InvalidSessionIdException;
import ITransportKPE.LabelData;
import ITransportKPE.TrafficData;
import ITransportKPE.TravelTimeData;
import com.simulator.api.TrafficMeasure;
import com.simulator.api.TravelTime;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import org.apache.log4j.Logger;
import system.properties.GlobalVariable;

/**
 *
 * @author htorres
 */
public class CorbaClient {

    public static ITransport_KPE_Interface _INTF = null;

    private final Logger log
            = Logger.getLogger(CorbaClient.class.getName());

    /**
     * Sends sign board image display images
     *
     * @return
     * @throws java.io.IOException
     * 
     * HLT 8/12/2014 Updated the code to include the images.
     * 
     */
    public short sendSignBoardDisplayImage() throws IOException {

        try {
            PreparedStatement preparedStatement = GlobalVariable.ORA_CONN.
                    prepareStatement(GlobalVariable.APP_PROPS.getValue("EQUIP_STATUS_KPE"));

            preparedStatement.setString(1, "KPE");
            preparedStatement.setString(2, "VMS");

            ResultSet getResult = preparedStatement.executeQuery();

            while (getResult.next()) {

                File newFile = null;

                if (getResult.getString("EQUIP_ID").contains("AVMM")
                        || getResult.getString("EQUIP_ID").contains("EVMM")
                        || getResult.getString("EQUIP_ID").contains("TIDM")
                        || getResult.getString("EQUIP_ID").contains("MVMS")) {

                    if (getResult.getString("EQUIP_ID").contains("AVMM")) {
                        newFile = new File(GlobalVariable.APP_PROPS.getValue("AVMMImage"));

                    } else if (getResult.getString("EQUIP_ID").contains("EVMM")) {
                        newFile = new File(GlobalVariable.APP_PROPS.getValue("EVMMImage"));

                    } else if (getResult.getString("EQUIP_ID").contains("TIDM")) {
                        newFile = new File(GlobalVariable.APP_PROPS.getValue("TIDMImage"));

                    } else if (getResult.getString("EQUIP_ID").contains("MVMS")) {
                        newFile = new File(GlobalVariable.APP_PROPS.getValue("MVMSImage"));

                    }

                    _INTF.sendSignBoardDisplayImage(
                            (int) GlobalVariable.APP_SESSION.getKPE_CLIENT_ID(),
                            getResult.getString("EQUIP_ID"), getBytesFromFile(newFile));

                }

            }
            log.info("KPE_ITPT_Sgin_Board_Display_Image Completed!");
            return 0;
        } catch (SQLException e) {
            log.error("SQLException: " + e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setKPE_SESSION(false);
            log.error("InvalidSessionIdException: " + e.getStackTrace());
        }
        return 1;
    }

    /**
     * Translates the file into bytes
     *
     * @param file
     * @return
     * @throws IOException
     */
    public static byte[] getBytesFromFile(File file) throws IOException {
        InputStream is = new FileInputStream(file);

        long length = file.length();

        byte[] bytes = new byte[(int) length];

        int offset = 0;

        int numRead = offset;

        while ((offset < bytes.length)
                && ((numRead = is.read(bytes, offset, bytes.length - offset)) >= 0)) {
            offset += numRead;
        }

        if (offset < bytes.length) {
            throw new IOException("Could not completely read file " + file.getName());
        }

        is.close();
        return bytes;
    }

    /**
     * Update labels and not used
     *
     * @param i
     * @param s
     * @param lds
     * @return
     * @throws InvalidSessionIdException
     */
    public short updateLabels(int i, short s, LabelData[] lds)
            throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    /**
     * Acknowledge Recommended Action and not used
     *
     * @param i
     * @param i1
     * @param i2
     * @param bln
     * @return
     * @throws InvalidSessionIdException
     */
    public short ackRecommendedAction(int i, int i1, int i2, boolean bln)
            throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    /**
     * Send of Recommended Action and not used
     *
     * @param i
     * @param i1
     * @param i2
     * @param string
     * @return
     * @throws InvalidSessionIdException
     */
    public short sendRecommendedAction(int i, int i1, int i2, String string)
            throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    /**
     * Sends past traffic data
     *
     * @param measureType
     * @return Status
     */
    public short sendPastTrafficData(String measureType) {

        TrafficMeasure trafficData = new TrafficMeasure();

        GregorianCalendar getCal = new GregorianCalendar();
        getCal.setTime(new java.util.Date());
        getCal.add(Calendar.DATE, -1);

        try {
            return _INTF.sendPastTrafficData(
                    (int) GlobalVariable.APP_SESSION.getKPE_CLIENT_ID(),
                    getCal.getTimeInMillis(),
                    (TrafficData[]) trafficData.TRAFFIC_MEASURE("KPE", 0,
                            false, measureType));
        } catch (SQLException e) {
            log.error("SQLException: " + e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setKPE_SESSION(false);
            log.error("InvalidSessionIdException: " + e.getStackTrace());
        }

        log.info("KPE_ITPT_TravelTime_Update Completed!");

        return 1;
    }

    /**
     * Sends camera status
     *
     * @return Status
     */
    public short sendCameraStatus() throws InterruptedException {

        try {
            PreparedStatement preparedStatement = GlobalVariable.ORA_CONN.
                    prepareStatement(GlobalVariable.APP_PROPS.getValue("EQUIP_STATUS_KPE"));

            preparedStatement.setString(1, "KPE");
            preparedStatement.setString(2, "CAM");

            ResultSet getResult = preparedStatement.executeQuery();

            while (getResult.next()) {
                _INTF.sendCameraStatus(
                        (int) GlobalVariable.APP_SESSION.getKPE_CLIENT_ID(),
                        getResult.getString("EQUIP_ID"),
                        Boolean.parseBoolean(getResult.getString("STATUS_VALUE")));
            }
            log.info("KPE_ITPT_Camera_Status Completed!");
            return 0;
        } catch (SQLException e) {
            log.error("SQLException: " + e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setKPE_SESSION(false);
            log.error("InvalidSessionIdException: " + e.getStackTrace());
        }

        return 1;
    }

    /**
     * Sends barrier status
     *
     * @return Status
     * @throws java.lang.InterruptedException
     */
    public short sendBarriersStatus() throws InterruptedException {

        try {
            PreparedStatement preparedStatement = GlobalVariable.ORA_CONN.
                    prepareStatement(GlobalVariable.APP_PROPS.getValue("EQUIP_STATUS_KPE"));

            preparedStatement.setString(1, "KPE");
            preparedStatement.setString(2, "BAR");

            ResultSet getResult = preparedStatement.executeQuery();

            while (getResult.next()) {
                _INTF.sendBarriersStatus(
                        (int) GlobalVariable.APP_SESSION.getKPE_CLIENT_ID(),
                        getResult.getString("EQUIP_ID"),
                        Integer.parseInt(getResult.getString("STATUS_VALUE")));
            }
            log.info("KPE_ITPT_Barrier_Status Completed!");
            return 0;
        } catch (SQLException e) {
            log.error("SQLException: " + e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setKPE_SESSION(false);
            log.error("InvalidSessionIdException: " + e.getStackTrace());
        }
        return 1;
    }

    /**
     * Sends sign board status
     *
     * @return Status
     */
    public short sendSignBoardStatus() {

        try {
            PreparedStatement preparedStatement = GlobalVariable.ORA_CONN.
                    prepareStatement(GlobalVariable.APP_PROPS.getValue("EQUIP_STATUS_KPE"));

            preparedStatement.setString(1, "KPE");
            preparedStatement.setString(2, "VMS");

            ResultSet getResult = preparedStatement.executeQuery();

            while (getResult.next()) {
                _INTF.sendSignBoardStatus(
                        (int) GlobalVariable.APP_SESSION.getKPE_CLIENT_ID(),
                        getResult.getString("EQUIP_ID"),
                        Boolean.parseBoolean(getResult.getString("STATUS_VALUE")));
            }
            log.info("KPE_ITPT_Sgin_Board_Status Completed!");
            return 0;
        } catch (SQLException e) {
            log.error("SQLException: " + e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setKPE_SESSION(false);
            log.error("InvalidSessionIdException: " + e.getStackTrace());
        }
        return 1;
    }

    /**
     * Sends sign board display
     *
     * @return Status
     */
    public short sendSignBoardDisplay() {

        try {
            PreparedStatement preparedStatement = GlobalVariable.ORA_CONN.
                    prepareStatement(GlobalVariable.APP_PROPS.getValue("EQUIP_STATUS_KPE"));

            preparedStatement.setString(1, "KPE");
            preparedStatement.setString(2, "SGNDISP");

            ResultSet getResult = preparedStatement.executeQuery();

            while (getResult.next()) {
                _INTF.sendSignBoardDisplay(
                        (int) GlobalVariable.APP_SESSION.getKPE_CLIENT_ID(),
                        getResult.getString("EQUIP_ID"),
                        getResult.getString("BIT_DISPLAY") == null ? ""
                        : getResult.getString("BIT_DISPLAY"),
                        getResult.getString("TEXT_DISPLAY") == null ? ""
                        : getResult.getString("TEXT_DISPLAY"));
            }
            log.info("KPE_ITPT_Sgin_Board_Display Completed!");
            return 0;
        } catch (SQLException e) {
            log.error("SQLException: " + e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setKPE_SESSION(false);
            log.error("InvalidSessionIdException: " + e.getStackTrace());
        }
        return 1;
    }

    /**
     * Sends travel time
     *
     * @return Status
     */
    public short sendTravelTimeData() {

        TravelTime travelTime = new TravelTime();

        try {
            return _INTF.sendTravelTimeData(
                    (int) GlobalVariable.APP_SESSION.getKPE_CLIENT_ID(),
                    (new Date().getTime()),
                    (TravelTimeData[]) travelTime.KPE_TRAVELTIME_INFO());
        } catch (SQLException e) {
            log.error("SQLException: " + e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setKPE_SESSION(false);
            log.error("InvalidSessionIdException: " + e.getStackTrace());
        }

        log.info("KPE_ITPT_TravelTime_Update Completed!");

        return 1;
    }

    /**
     * Sends traffic data
     *
     * @param measureType
     * @return Status
     */
    public short sendTrafficData(String measureType) {

        TrafficMeasure trafficData = new TrafficMeasure();

        try {
            return _INTF.sendTrafficData(
                    (int) GlobalVariable.APP_SESSION.getKPE_CLIENT_ID(),
                    (new Date().getTime()),
                    (TrafficData[]) trafficData.TRAFFIC_MEASURE("KPE", 0,
                            false, measureType));
        } catch (SQLException e) {
            log.error("SQLException: " + e.getStackTrace());
        } catch (InvalidSessionIdException e) {
            GlobalVariable.APP_SESSION.setKPE_SESSION(false);
            log.error("InvalidSessionIdException: " + e.getStackTrace());
        }

        log.info("KPE_ITPT_TravelTime_Update Completed!");

        return 1;
    }

    public short sendIncidentData(int i, IncidentData id)
            throws InvalidSessionIdException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    /**
     * Logout
     *
     * @throws InvalidSessionIdException
     */
    public void logout() throws InvalidSessionIdException {
        try {
            _INTF.logout((int) GlobalVariable.APP_SESSION.getKPE_CLIENT_ID());
        } catch (InvalidSessionIdException e) {
            log.error("InvalidSessionIdException: " + e.getStackTrace());
        }
        log.info("KPE_ITPT_Logout Completed!");
    }

    /**
     * Login
     *
     * @throws AuthenticationFailedException
     */
    public void login() throws AuthenticationFailedException {
        try {
            GlobalVariable.APP_SESSION.
                    setKPE_CLIENT_ID(_INTF.login(
                                    GlobalVariable.APP_PROPS.getValue("KPE_EXTUSERID"),
                                    GlobalVariable.APP_PROPS.getValue("KPE_EXTPASSWORD")));

            log.info("KPE_ITPT_Login Completed! Session ID="
                    + GlobalVariable.APP_SESSION.getKPE_CLIENT_ID());
        } catch (AuthenticationFailedException e) {
            log.error("AuthenticationFailedException: " + e.getStackTrace());
        }

    }

}
