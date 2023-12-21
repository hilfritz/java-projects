package itransport.sysaw.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


import itransport.sysaw.db.SYSAWDBConn;
import itransport.utils.ItptEncoder;
import java.util.StringTokenizer;
import java.util.logging.Level;
import org.apache.log4j.Logger;

/**
 * This class loads SYSAS properties from local disk
 */
public class SYSAWPpty {

    private static final Logger LOG = Logger.getLogger(SYSAWPpty.class);
    private final static String defaultPptyFile = "C:/Documents and Settings/kokkuan.ang/My Documents/NetBeansProjects/ea_itpt_sysaw/data/sysaw.properties";
    private static final short defaultShortValue = -99;
    private static Properties prop = null;
    //corba and name service parameters
    public static String nameService;
    public static String nameServerAddress;
    public static String nameServerPort;
    public static int nameSrvPingCycle;
    public static int corbaRetryCycle;
    public static int corbaRetryTimes;
    //db parameters
    public static String jdbcDriver;
    public static String dbURLTest;
    public static String dbUserTest;
    public static String dbPasswordTest;
    public static String dbURLLive;
    public static String dbUserLive;
    public static String dbPasswordLive;
    public static String dbURLHist;
    public static String dbUserHist;
    public static String dbPasswordHist;
    public static String dbURLTidm;
    public static String dbUserTidm;
    public static String dbPasswordTidm;
    public static String sysawIconFile;
    public static String trafficDataHealthyImage;
    public static String trafficDataUnHealthyImage;
    public static final String emptyStr = "";
    public static String oimPptyFiles[];
    public static String timPptyFiles[];
    public static String temPptyFiles[];
    public static String simPptyFiles[];
    public static String dissemPptyFiles[];
    public static String pptyBakDir;
    public static String pptyOutDir;
    public static String pptyInDir;
    public static String pptySavedDir;
    public static String pptyNamingFormat;
    public static String oimAppUpdateDir;
    public static String timAppUpdateDir;
    public static String temAppUpdateDir;
    public static String simAppUpdateDir;
    public static String dissemAppUpdateDir;
    public static String sysawTmpFolder;
    public static short corbaFileTransferSuccess;
    public static short corbaFileTansferFailure_Corba;
    public static short corbaFileTansferFailure_SaveToLocal;
    public static short corbaFileTansferFailure_SaveToRemote;
    public static short corbaFileTansferFailure_Common;
    public static short sysInfoRetrievalInterval;//in seconds
    public static int corbaStatusCheckInterval;
    public static short trafficDataStatusRetrievalInterval;
    public static int trafficDataStatusUnhealthyAfter;
    public static String nsNamingContext;
    public static String timNamingContext;
    public static String sysTimObjectName;
    public static String oieNamingContext;
    public static String sysOieObjectName;
    public static String moduleNameOIM;
    public static String moduleNameTIM;
    public static String moduleNameTEM;
    public static String moduleNameSIM;
    public static String moduleNameEA;
    public static String moduleNameST;
    public static String moduleNameDISSEM;
    public static short minSysawUserNameLen;
    public static short minDissemUserNameLen;
    public static int maxSysawUserNameLen;
    public static int maxDissemUserNameLen;
    public static short minSysawUserPwdLen;
    public static short minDissemUserPwdLen;
    public static String dbResotoreSpTidmToHist;
    public static String sftpUserName;
    public static String sftpPassword;
    public static int sftpPort;
    public static String OIM_1_IP_ADDR;
    public static String OIM_2_IP_ADDR;
    public static String TIM_1_IP_ADDR;
    public static String TIM_2_IP_ADDR;
    public static String TEM_1_IP_ADDR;
    public static String TEM_2_IP_ADDR;
    public static String SIM_1_IP_ADDR;
    public static String SIM_2_IP_ADDR;
    public static String OIM_PROP_LOCATION;
    public static String TIM_PROP_LOCATION;
    public static String TEM_PROP_LOCATION;
    public static String SIM_PROP_LOCATION;

    /**
     * To reload properties file
     * @param propertyFile the location of SYSAW properties files
     */
    public static void reloadProperties(String propertyFile) {
        if (prop == null) {
            prop = new Properties();
        }
        prop.clear();

        FileInputStream fis = null;
        try {
            if ((propertyFile != null) || (propertyFile.length() > 1)) {
                try {
                    fis = new FileInputStream(propertyFile);
                    prop.load(fis);
                    LOG.debug("Loading properties from " + propertyFile + ", Num of ppty loaded: " + prop.size());
                } catch (final Exception e) {
                    LOG.error("Error while opening properties file: " + propertyFile, e);
                }
            }
            assignPptyToVariable();
            assignPwdToVariable();
        } catch (final Exception e) {
            LOG.error("Exception while loading properties", e);
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException ex) {
                    LOG.error("Error in closing FileInputStream", ex);
                }
            }
        }

    }

    /**
     *To read non-password values from properties file and assign to parameters
     */
    private static void assignPptyToVariable() {
        nameService = getStringPpty("NameService");
        nameServerAddress = getStringPpty("NameServerAddress");
        nameServerPort = getStringPpty("NameServerPort");
        jdbcDriver = getStringPpty("jdbcDriver");
        dbURLTest = getStringPpty("dbURLTest");
        dbUserTest = getStringPpty("dbUserTest");
        dbURLLive = getStringPpty("dbURLLive");
        dbUserLive = getStringPpty("dbUserLive");
        dbURLHist = getStringPpty("dbURLHist");
        dbUserHist = getStringPpty("dbUserHist");
        dbURLTidm = getStringPpty("dbURLTidm");
        dbUserTidm = getStringPpty("dbUserTidm");
        pptyNamingFormat = getStringPpty("PPTY_NAMING_TIME_FORMAT");
        sysawIconFile = getStringPpty("SYSAW_ICON_IMAGE");
        trafficDataHealthyImage = getStringPpty("SYSAW_IMAGE_HEALTHY");
        trafficDataUnHealthyImage = getStringPpty("SYSAW_IMAGE_UNHEALTHY");
        oimPptyFiles = agetStringArray(getStringPpty("OIM_PPTY"), ";");
        timPptyFiles = agetStringArray(getStringPpty("TIM_PPTY"), ";");
        temPptyFiles = agetStringArray(getStringPpty("TEM_PPTY"), ";");
        simPptyFiles = agetStringArray(getStringPpty("SIM_PPTY"), ";");
        dissemPptyFiles = agetStringArray(getStringPpty("Dissem_PPTY"), ";");
        pptyBakDir = getStringPpty("PPTY_BAK_DIR");
        pptyInDir = getStringPpty("PPTY_IN_DIR");
        pptyOutDir = getStringPpty("PPTY_OUT_DIR");
        pptySavedDir = getStringPpty("PPTY_SAVED_DIR");
        oimAppUpdateDir = getStringPpty("OIM_Update_DestFolder");
        timAppUpdateDir = getStringPpty("TIM_Update_DestFolder");
        temAppUpdateDir = getStringPpty("TEM_Update_DestFolder");
        simAppUpdateDir = getStringPpty("SIM_Update_DestFolder");
        dissemAppUpdateDir = getStringPpty("Dissem_Update_DestFolder");
        sysawTmpFolder = getStringPpty("SYSAW_TMP_FileHolder");
        corbaFileTransferSuccess = getShortPpty("File_Transfer_Success_Corba");
        corbaFileTansferFailure_SaveToLocal = getShortPpty("File_Transfer_Failure_SaveToLocal");
        corbaFileTansferFailure_SaveToRemote = getShortPpty("File_Transfer_Failure_SaveToRemote");
        corbaFileTansferFailure_Common = getShortPpty("File_Transfer_Failure_Common");
        sysInfoRetrievalInterval = getShortPpty("SYS_Info_Retrieval_Interval");
        corbaStatusCheckInterval = getIntPpty("Corba_Status_Check_Interval");
        trafficDataStatusRetrievalInterval = getShortPpty("TrafficDataStatusCheckPeriod");
        trafficDataStatusUnhealthyAfter = getIntPpty("TrafficDataStatusUnhealthyAfter");

        nsNamingContext = getStringPpty("NS_NAMING_CONTEXT");
        timNamingContext = getStringPpty("TIM_NAMING_CONTEXT");
        sysTimObjectName = getStringPpty("SYSAW_TIM_OBJECT_NAME");
        oieNamingContext = getStringPpty("OIE_NAMING_CONTEXT");
        sysOieObjectName = getStringPpty("SYSAW_OIE_OBJECT_NAME");

        moduleNameOIM = getStringPpty("OIM_NAME");
        moduleNameTIM = getStringPpty("TIM_NAME");
        moduleNameTEM = getStringPpty("TEM_NAME");
        moduleNameSIM = getStringPpty("SIM_NAME");
        moduleNameEA = getStringPpty("EA_NAME");
        moduleNameST = getStringPpty("ST_NAME");
        moduleNameDISSEM = getStringPpty("Dissem_NAME");
        //irTypeList=getIrTypeList(getStringPpty("IR_Types"));
        minSysawUserNameLen = getShortPpty("MIN_SYSAW_USER_NAME_LEN");
        minDissemUserNameLen = getShortPpty("MIN_DISSEM_USER_NAME_LEN");
        maxSysawUserNameLen = getIntPpty("MAX_SYSAW_USER_NAME_LEN");
        maxDissemUserNameLen = getIntPpty("MAX_DISSEM_USER_NAME_LEN");
        minSysawUserPwdLen = getShortPpty("MIN_SYSAW_USER_PWD_LEN");
        minDissemUserPwdLen = getShortPpty("MIN_DISSEM_USER_PWD_LEN");
        dbResotoreSpTidmToHist = getStringPpty("DB_RESTORATION_TIDMtoHIST");
        
        sftpUserName = getStringPpty("SFTP_USERNAME");
        sftpPort = getIntPpty("SFTP_PORT");
        OIM_1_IP_ADDR = getStringPpty("OIM_1_IP_ADDR");
        OIM_2_IP_ADDR = getStringPpty("OIM_2_IP_ADDR");
        TIM_1_IP_ADDR = getStringPpty("TIM_1_IP_ADDR");
        TIM_2_IP_ADDR = getStringPpty("TIM_2_IP_ADDR");
        TEM_1_IP_ADDR = getStringPpty("TEM_1_IP_ADDR");
        TEM_2_IP_ADDR = getStringPpty("TEM_2_IP_ADDR");
        SIM_1_IP_ADDR = getStringPpty("SIM_1_IP_ADDR");
        SIM_2_IP_ADDR = getStringPpty("SIM_2_IP_ADDR");

        OIM_PROP_LOCATION = getStringPpty("OIM_PROP_LOCATION");
        TIM_PROP_LOCATION = getStringPpty("TIM_PROP_LOCATION");
        TEM_PROP_LOCATION = getStringPpty("TEM_PROP_LOCATION");
        SIM_PROP_LOCATION = getStringPpty("SIM_PROP_LOCATION");
    }

    /**
     *To read password values from properties file and assign to variables
     * encryption to be added in production environment
     */
    private static void assignPwdToVariable() {
        try {
            ItptEncoder encoder = new ItptEncoder();
            dbPasswordLive = encoder.decode(getStringPpty("dbPasswordLive"));
            dbPasswordTest = encoder.decode(getStringPpty("dbPasswordTest"));
            dbPasswordHist = encoder.decode(getStringPpty("dbPasswordHist"));
            dbPasswordTidm = encoder.decode(getStringPpty("dbPasswordTidm"));
            sftpPassword = encoder.decode(getStringPpty("SFTP_PASSWORD"));
            // dbGISPasswd = encoder.decode(getStringPpty("dbGISPasswd"));
            // dbGISPasswd2 = encoder.decode(getStringPpty("dbGISPasswd2"));
            // dbPasswordSteria = encoder.decode(getStringPpty("dbPasswordSteria"));
            // Without encryption
            // dbPasswordLive = getStringPpty("dbPasswordLive");
            // dbPasswordTest = getStringPpty("dbPasswordTest");
            // dbPasswordHist = getStringPpty("dbPasswordHist");
            // dbPasswordTidm = getStringPpty("dbPasswordTidm");
        } catch (final Exception e) {
            LOG.error("Exception while assigning pwd to Variables: " + e.getMessage(), e);

        }
    }

    /*
    private static Map<String, String> getIrTypeList(final String irTypeListStr){
    Map<String, String> _map = new Hashtable<String,String>();
    String[] allIrTypes = agetStringArray(irTypeListStr,";");
    for(int k=0; k<allIrTypes.length;k++){
    String[] irType = agetStringArray(allIrTypes[k],"_");
    _map.put(irType[0], irType[1]);
    }
    return _map;
    }
     * 
     */
    private static final String DEFAULT_STRING = null;

    private static String getStringPpty(final String name) {
        try {
            final String value = prop.getProperty(name);
            if (value == null) {
                LOG.error("WARNING: String Property=" + name + " not found. Using default value (" + DEFAULT_STRING
                        + ") instead (may cause error).");
                return DEFAULT_STRING;
            }
            return value.trim();
        } catch (final Exception e) {
            LOG.error("String Property=" + name + " generated exception: " + e.getMessage(), e);
        }
        LOG.error("WARNING: String Property=" + name + " invalid. Using default value (" + DEFAULT_STRING
                + ") instead (may cause error).");
        return DEFAULT_STRING;
    }

    private static String[] agetStringArray(final String tmpStr, final String del) {
        String strArray[];
        if (tmpStr.indexOf(del) < 0) {
            strArray = new String[1];
            strArray[0] = tmpStr;
        } else {
            StringTokenizer st = new StringTokenizer(tmpStr, del);
            strArray = new String[st.countTokens()];
            int i = 0;
            while (st.hasMoreTokens()) {
                strArray[i] = st.nextToken();
                i++;
            }
        }
        return strArray;
    }

    private static short getShortPpty(final String name) {
        String tmpStr = getStringPpty(name);
        short result = defaultShortValue;
        try {
            result = Short.parseShort(tmpStr);
        } catch (Exception e) {
            result = defaultShortValue;
            LOG.error("Non-short value found. Default short value " + defaultShortValue + " is used.");
        } finally {
            return result;
        }
    }

    private static int getIntPpty(final String name) {
        String tmpStr = getStringPpty(name);
        int result = defaultShortValue;
        try {
            result = Integer.parseInt(tmpStr);
        } catch (Exception e) {
            result = defaultShortValue;
            LOG.error("Non-int value found. Default value " + defaultShortValue + " is used.");
        } finally {
            return result;
        }
    }

    public static boolean isCorrectOpeDBPwd() {
        boolean out = true;
        SYSAWDBConn dbLiveConnect = null;

        try {
            LOG.debug("Checking connections to DB; Getting Live Cx");

            dbLiveConnect = new SYSAWDBConn(jdbcDriver, dbURLLive, dbUserLive, dbPasswordLive);
        } catch (final Exception e) {
            LOG.error("Exception in getting DB connections", e);
            out = false;
        } finally {
            try {
                if (dbLiveConnect != null) {
                    dbLiveConnect.dbClose();
                    dbLiveConnect = null;
                }
            } catch (final Exception e) {
                LOG.error("Exception in getting DB connection:  Error in closing the DB: " + e.getMessage(), e);
            }
        }
        return out;
    }

    public static boolean isCorrectHistDBPwd() {
        boolean out = true;
        SYSAWDBConn dbHistConnect = null;

        try {
            LOG.debug("Checking connections to DB; Getting Hist cx");

            dbHistConnect = new SYSAWDBConn(jdbcDriver, dbURLHist, dbUserHist, dbPasswordHist);
        } catch (final Exception e) {
            LOG.error("Exception in getting DB connections", e);
            out = false;
        } finally {
            try {
                if (dbHistConnect != null) {
                    dbHistConnect.dbClose();
                    dbHistConnect = null;
                }

            } catch (final Exception e) {
                LOG.error("Exception in getting DB connection:  Error in closing the DB: " + e.getMessage(), e);
            }
        }
        return out;
    }

    public static void main(String args[]) {
        try {
            ItptEncoder e = new ItptEncoder();
            System.out.println("Encode: " + e.encode("sysaw123$$"));
            System.out.println("Decode: " + e.decode("WbcAMMK+usMi4BKnYDlPVA=="));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
