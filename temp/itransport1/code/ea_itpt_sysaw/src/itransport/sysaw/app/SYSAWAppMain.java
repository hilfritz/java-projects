package itransport.sysaw.app;

import itransport.sysaw.gui.LoginWindow;
import itransport.sysaw.gui.SYSAWGUI;
import itransport.sysaw.useracct.PasswordPolicyEntity;
import itransport.sysaw.useracct.UserAccManager;
import itransport.sysaw.useracct.UserInfoEntity;
import itransport.sysaw.utils.SYSAWPpty;
import itransport.utils.ItptEncoder;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;
import org.apache.log4j.Logger;

/**
 * <p>Title: SYSAW - SYSAW Main class</p>
 * <p>Description: Main class of SYSAW application</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100612  HG     Initial creation
 */
public class SYSAWAppMain {

    private static String propertyFilename;
    private static final Logger LOG = Logger.getLogger(SYSAWAppMain.class);
    private static String msg = null;
    private static UserInfoEntity currentUser = null;
    private final static String defaultPptyFile = "C:/Documents and Settings/kokkuan.ang/My Documents/NetBeansProjects/ea_itpt_sysaw/data/sysaw.properties";
    private final static ItptEncoder encoder = new ItptEncoder();
    private static SYSAWGUI guiMgr;
    private static PasswordPolicyEntity policy;
    private static final long millisPerDay = 86400000;

    public static void main(String args[]) {

        LOG.info("Loading SYSAW properties file...");
        loadPptyFile(args);

        LOG.info("Checking DB connection...");
        validateDBCon();

        LOG.info("Checking CORBA server readiness...");
        checkCORBAreadiness();

        LOG.info("Starting SYSAW GUI...");
        startGUI();

    }

    public static UserInfoEntity getCurrentUser() {
        return currentUser;
    }

    private static void loadPptyFile(String[] pptyFiles) {
        LOG.info("Supplied pptyFiles from command line:" + pptyFiles.length);
        if (pptyFiles.length > 0) {
            propertyFilename = pptyFiles[0];
            LOG.info("Loading properties file found in args: " + propertyFilename);
        } else {
            propertyFilename = getDefaultPptyFile();
            LOG.info("No properties file found in args, default properties file will be used: " + propertyFilename);
        }
        SYSAWPpty.reloadProperties(propertyFilename);
    }

    private static void validateDBCon() {
        if (!SYSAWPpty.isCorrectOpeDBPwd()) {
            msg = "SYSAW couldn't establish connection with OPE DB. \n\n"
                    + "Please contact your IT support.\n";
            JOptionPane.showMessageDialog(null, msg, "Error", JOptionPane.ERROR_MESSAGE);
            LOG.debug("SYSAW failed to establish connection with OPE DB. SYSAW exiting...");
            System.exit(0);
        } else if(!SYSAWPpty.isCorrectHistDBPwd()) {
            msg = "SYSAW couldn't establish connection with HIST DB. \n\n"
                    + "Please contact your IT support.\n";
            JOptionPane.showMessageDialog(null, msg, "Error", JOptionPane.ERROR_MESSAGE);
            LOG.debug("SYSAW failed to establish connection with HIST DB. SYSAW exiting...");
            System.exit(0);
        } else {
            policy = UserAccManager.getPolicy();
        }
    }

    private static void checkCORBAreadiness() {
        if (!TimCorbaClient.getInstance().init()) {
            CorbaWatchDog.corbaTimInitSuccess = false;
        } else {
            CorbaWatchDog.corbaTimInitSuccess = true;
        }

        if (!OieCorbaClient.getInstance().init()) {
            CorbaWatchDog.corbaOieInitSuccess = false;
        } else {
            CorbaWatchDog.corbaOieInitSuccess = true;
        }

        if (!CorbaWatchDog.corbaTimInitSuccess || !CorbaWatchDog.corbaOieInitSuccess) {
            msg = "Corba client initialization failed and some functions will be affected.\n\n";
            msg = msg + "Do you still want to continue to start this application?\n";
            LOG.warn("Corba server not ready. Please check corba settings.");
            int result = JOptionPane.showConfirmDialog(null, msg, "Corba Error", JOptionPane.YES_NO_OPTION);
            if (result == JOptionPane.NO_OPTION) {
                System.exit(0);
            }
        }

        CorbaWatchDog.getInstance().start();
    }

    private static void startGUI() {
        guiMgr = new SYSAWGUI();
        java.awt.EventQueue.invokeLater(new Runnable() {

            @Override
            public void run() {
                getGuiMgr().showGUI();
            }
        });

    }

    public static boolean userLogin(String name, char[] pwd) {
        String pwdStr = getEncryptedString(pwd);
        name = name.trim();

        currentUser = new UserInfoEntity(name);
        boolean successful = UserAccManager.authenticateUserLogin(name, pwdStr, currentUser);

        return successful;
    }

    public static String getEncryptedString(char[] orign) {
        String result = new String(orign);
        try {
            result = SYSAWAppMain.getEncoder().encode(result);
        } catch (Exception e) {
            LOG.error("Exception when trying to encrypt string in "
                    + "getEncryptedString(): " + e.getMessage(), e);
        }
        return result;
    }

    public static boolean isPasswordCorrect(String username, char[] pwd) {
        String pwdStr = getEncryptedString(pwd);
        return UserAccManager.verifyPasswordAgainstDB(username, pwdStr);
    }

    public static int getNumberOfRetriyLeft() {
        return getPolicy().getMaxRetryAllowed() - getCurrentUser().getNumOfFailedPwdEnter();
    }

    public static long getNumberOfDaysPwdToExpire() {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal1.setTime(new Date());
        cal2.setTime(getCurrentUser().getPwdUpdatedDate());
        long daysFromLastUpdate = (cal1.getTimeInMillis() - cal2.getTimeInMillis()) / millisPerDay;
        return getPolicy().getPwdExpiryPeriod() - daysFromLastUpdate;
    }

    public static void exitSYSAW() {
        LOG.debug("GUI disposed");
        System.exit(0);
    }

    public static boolean compareCharArray(char[] c1, char[] c2) {
        String str1 = new String(c1);
        String str2 = new String(c2);
        return str1.equals(str2);
    }

    /**
     * @return the defaultPptyFile
     */
    public static String getDefaultPptyFile() {
        return defaultPptyFile;
    }

    /**
     * @return the encoder
     */
    public static ItptEncoder getEncoder() {
        return encoder;
    }

    /**
     * @return the guiMgr
     */
    public static SYSAWGUI getGuiMgr() {
        return guiMgr;
    }

    /**
     * @return the policy
     */
    public static PasswordPolicyEntity getPolicy() {
        return policy;
    }

    public static void logout() {
        JInternalFrame[] allFrames = SYSAWGUI.desktop.getAllFrames();
        for (JInternalFrame jInternalFrame : allFrames) {
            jInternalFrame.dispose();
        }
        guiMgr.resetMenuBar();
        LoginWindow.getInstance().setVisible(true);
    }
}
