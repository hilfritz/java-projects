package itransport.stm;

import java.util.Properties;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import java.io.*;

public class SMconstant {
    /** keep all the TI-Hub properties */
    public static
    //protected static Properties _TiHubPro = new Properties();
    String WEBSERVER_IPADDRESS = null;
    public static String GLIDE_UPLOAD_SERVER_DIRECTOR = null;
    public static String MANUALCOUNT_UPLOAD_SERVER_DIRECTOR = null;
    public static String ORACLE_DRIVER = null;
    public static String ORACLE_URL = null;
    public static String ORACLE_GIS_URL = null;
    public static String ORACLE_DBO_USERNAME = null;
    public static String ORACLE_DBO_PASSWORD = null;
    public static String ORACLE_GISUSR_USERNAME = null;
    public static String ORACLE_GISUSR_PASSWORD = null;
    public static String WEBSESSION_TOUT = null;

    private static int ORACLE_MAX_OPE_POOL;
    private static int ORACLE_MAX_HIST_POOL;
    private static String fout_name = "prop_check.txt";


    static /** read in the TI-Hub property flie when class loading */
    {
        SMconstant.readProperties();
    }

    /** read the TI-Hub property file */
    protected static synchronized void readProperties() {
        //String prop_filename = "/usr/local/oracle/ora9ias/bi/j2ee/home/default-web-app/WEB-INF/StatModule.pro";
        //String prop_filename = "/usr/oracle/bi/j2ee/home/default-web-app/WEB-INF/StatModule.pro";
    	String prop_filename = "C:\\oracle\\bi\\j2ee\\home\\default-web-app\\WEB-INF\\StatModule.pro";
        FileInputStream fis = null;
        Properties pro = null;
        OutputStreamWriter fout = null;

        try {

            //added for prop checking, to remove later
            fout = 
new OutputStreamWriter(new FileOutputStream(fout_name, true));
            String str = "check\n";
            fout.write(str, 0, str.length());


            pro = new Properties();
            fis = new FileInputStream(prop_filename);
            pro.load(fis);
            fis.close();
            System.out.println("property file read");
            ORACLE_DRIVER = pro.getProperty("ORACLE_DRIVER");
            System.out.println(ORACLE_DRIVER);
            ORACLE_URL = pro.getProperty("ORACLE_URL");
            System.out.println(ORACLE_URL);
            ORACLE_GIS_URL = pro.getProperty("ORACLE_GIS_URL");
            System.out.println(ORACLE_GIS_URL);
            ORACLE_DBO_USERNAME = pro.getProperty("ORACLE_DBO_USERNAME");
            System.out.println(ORACLE_DBO_USERNAME);
            ORACLE_DBO_PASSWORD = pro.getProperty("ORACLE_DBO_PASSWORD");
            System.out.println(ORACLE_DBO_PASSWORD);
            ORACLE_GISUSR_USERNAME = pro.getProperty("ORACLE_GISUSR_USERNAME");
            System.out.println(ORACLE_GISUSR_USERNAME);
            ORACLE_GISUSR_PASSWORD = pro.getProperty("ORACLE_GISUSR_PASSWORD");
            System.out.println(ORACLE_GISUSR_PASSWORD);


            WEBSERVER_IPADDRESS = pro.getProperty("WEBSERVER_IPADDRESS");
            System.out.println(WEBSERVER_IPADDRESS);
            WEBSESSION_TOUT = pro.getProperty("WEBSESSION_TOUT");
            System.out.println(WEBSESSION_TOUT);
            GLIDE_UPLOAD_SERVER_DIRECTOR = 
                    pro.getProperty("GLIDE_UPLOAD_SERVER_DIRECTOR");
            System.out.println(GLIDE_UPLOAD_SERVER_DIRECTOR);
            MANUALCOUNT_UPLOAD_SERVER_DIRECTOR = 
                    pro.getProperty("MANUALCOUNT_UPLOAD_SERVER_DIRECTOR");
            System.out.println(MANUALCOUNT_UPLOAD_SERVER_DIRECTOR);

            String str_out = 
                ORACLE_DRIVER + ",\n" + ORACLE_URL + ",\n" + ORACLE_DBO_USERNAME + 
                ",\n" + ORACLE_DBO_PASSWORD + ",\n" + WEBSERVER_IPADDRESS;
            fout.write(str_out, 0, str_out.length());
            fout.close();
        } catch (Exception e) {
            e.printStackTrace();
            // TiHubApp._errorLog.write("TiHubConstant.readProperties "+e.toString());
        } finally {
            fis = null;
            pro = null;
        }
    }

    /** get Oracle operational database tns name */
    public static synchronized String getGLIDE_UPLOAD_SERVER_DIRECTOR() {
        return GLIDE_UPLOAD_SERVER_DIRECTOR;
    }

    /** get Oracle historical database tns name */
    public static synchronized String getMANUALCOUNT_UPLOAD_SERVER_DIRECTOR() {
        return MANUALCOUNT_UPLOAD_SERVER_DIRECTOR;
    }
}

