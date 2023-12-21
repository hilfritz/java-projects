package itransport.oim.intf.simints.schedule;

import itransport.utils.PropertiesUtil;
import itransport.utils.run.Sched.SchedJob;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.apache.log4j.Logger;
import org.omg.CORBA.OBJECT_NOT_EXIST;

import JE_ITPT.JEtoITPT;
import JE_ITPT.JEtoITPTHelper;

public class JEyesPingTask extends SchedJob {
    
    private final Logger log = Logger.getLogger(this.getClass());
    
    private static JEtoITPT intf = null;
    static String sessionID = null;
    
    @Override
    public void exec() {
        
        try {
            if (sessionID == null) {
                log.info("Logging in ..");
                
                // Initialize the ORB.
                org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init(new String[0], null);
                
                // Specify the timeout in 100s of Nanosecs.
                // e.g. To set a timeout of 10 secs, set 10 * 10^7 nanosecs
                int rttTimeout = 10;
                org.omg.CORBA.Any policyValue = orb.create_any();
                policyValue.insert_long(rttTimeout * 10000000);
                
                // Read the object reference (IOR) from a file
                String fname = PropertiesUtil.getApplicationProperty("itransport.jeyesintf.iorFile");
                
                // LineNumberReader input = new LineNumberReader(new FileReader(fname));
                BufferedReader input = null;
                try {
                    input = new BufferedReader(new FileReader(fname));
                    org.omg.CORBA.Object object = orb.string_to_object(input.readLine());
                    intf = JEtoITPTHelper.narrow(object);
                } catch (FileNotFoundException e) {
                    throw e;
                } catch (IOException e) {
                    throw e;
                } finally {
                    if (input != null)
                        try {
                            input.close();
                        } catch (IOException e) {
                        }
                }
                
                sessionID = intf.Login(PropertiesUtil.getApplicationProperty("itransport.jeyesintf.login"),
                        PropertiesUtil.getApplicationProperty("itransport.jeyesintf.password"));
                log.info("SessionID=" + sessionID);
            }
            
            int res = intf.Ping(sessionID);
            if (res < 0) {
                log.info("Ping Failed with result " + res);
                sessionID = null;
            }
            
        } catch (OBJECT_NOT_EXIST ex) {
            log.warn("Interface not found ? : " + ex.getMessage());
            sessionID = null;
            
        } catch (Exception ex) {
            log.error("Ping Failed !", ex);
            sessionID = null;
        }
    }
    
    public static void init() throws FileNotFoundException, IOException {
        
        // Initialize the ORB.
        org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init(new String[0], null);
        
        // Specify the timeout in 100s of Nanosecs.
        // e.g. To set a timeout of 10 secs, set 10 * 10^7 nanosecs
        int rttTimeout = 10;
        org.omg.CORBA.Any policyValue = orb.create_any();
        policyValue.insert_long(rttTimeout * 10000000);
        
        // Read the object reference (IOR) from a file
        String fname = PropertiesUtil.getApplicationProperty("itransport.jeyes.iorFile");
        
        // LineNumberReader input = new LineNumberReader(new FileReader(fname));
        BufferedReader input = null;
        try {
            input = new BufferedReader(new FileReader(fname));
            org.omg.CORBA.Object object = orb.string_to_object(input.readLine());
            intf = JEtoITPTHelper.narrow(object);
        } catch (FileNotFoundException e) {
            throw e;
        } catch (IOException e) {
            throw e;
        } finally {
            if (input != null)
                try {
                    input.close();
                } catch (IOException e) {
                }
        }
    }
    
}
