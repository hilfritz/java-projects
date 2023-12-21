package itransport.oim.intf.kpe.util;

import itransport.library.corba.RemoteService;
import itransport.oim.intf.kpe.corba.services.ITNamingService;
import itransport.utils.PropertiesUtil;
import itransport.utils.exception.IORServiceException;
import itransport.utils.exception.NamingServiceException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.omg.CORBA.Any;
import org.omg.CORBA.ORB;
import org.omg.CORBA.Policy;
import org.omg.CORBA.PolicyManager;
import org.omg.CORBA.PolicyManagerHelper;
import org.omg.CORBA.SetOverrideType;
import org.omg.Messaging.RELATIVE_RT_TIMEOUT_POLICY_TYPE;
import org.omg.PortableServer.IdAssignmentPolicyValue;
import org.omg.PortableServer.LifespanPolicyValue;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import org.omg.PortableServer.POAPackage.AdapterAlreadyExists;
import org.omg.PortableServer.POAPackage.InvalidPolicy;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public class KPECorbaUtil {
    private KPECorbaUtil() {
    }
    
    private final static Logger log = Logger.getLogger(KPECorbaUtil.class);
    
    private static RemoteService itNaming = null;
    private static ORB it_orb = null;
    private static ORB kpe_orb = null;
    private static ORB client_orb = null;
    private final static Object lock = new Object();
    
    private static POA _rootPOA = null;
    private static org.omg.PortableServer.POA _myPOA = null;
    
    /**
     * get ITNamingService
     * 
     * @return RemoteService
     * */
    public static RemoteService getITNamingService() {
        synchronized (LockFactory.getITNamingServiceLock()) {
            try {
                if (itNaming == null)
                    itNaming = new ITNamingService();
            } catch (NamingServiceException naming) {
                log.debug("[KPECorbaUtil]create ITNamingService Error", naming);
                itNaming = null;
            }
            return itNaming;
        }
    }
    
    /**
     * Destroy ITNamingService
     * */
    public static void destroyITNaming() {
        synchronized (LockFactory.getITNamingServiceLock()) {
            if (itNaming == null)
                return;
            
            try {
                itNaming.destroy();
            } catch (Exception ex) {
                log.debug("[KPECorbaUtil]Destory TSNamingService Error", ex);
            }
            itNaming = null;
        }
    }
    
    /**
     * get orb object
     * 
     * @return ORB
     * */
    public static ORB getITORB() {
        synchronized (LockFactory.getITORBLock()) {
            if (it_orb == null)
                it_orb = initITORB();
            return it_orb;
        }
    }
    
    /**
     * reset it_orb
     * */
    public static void resetITORB() {
        synchronized (LockFactory.getITORBLock()) {
            if (it_orb != null) {
                it_orb.shutdown(false);
                it_orb.destroy();
                it_orb = null;
            }
        }
    }
    
    /**
     * return an initialized IT ORB object
     * 
     * @return ORB
     * */
    public static ORB initITORB() {
        
        log.info("[KPECorbaUtil]IT ORB Init Reference is : " + KPEProperties.getITORBInitRef());
        Properties props = new Properties();
        props.putAll(PropertiesUtil.getVbrokerProperties());
        props.put(Constant.ORB_INIT_REF, KPEProperties.getITORBInitRef());
        ORB _orb = ORB.init((String[]) null, props);
        return _orb;
    }
    
    public static ORB initKPEORB() {
        
        log.info("[KPECorbaUtil]KPE ORB Init Reference is : " + KPEProperties.getITORBInitRef());
        Properties props = new Properties();
        props.putAll(PropertiesUtil.getVbrokerProperties());
        props.put(Constant.ORB_INIT_REF, KPEProperties.getITORBInitRef());
        props.put(Constant.HOST_ADDRESS, KPEProperties.getHost_Address());
        props.put(Constant.LISTENER_PORT, KPEProperties.getListener_Port());
        
        ORB _orb = ORB.init((String[]) null, props);
        return _orb;
        
    }
    
    /*
     * get orb object
     * 
     * @return ORB
     */
    public static ORB getKPEORB() {
        synchronized (LockFactory.getKPEORBLock()) {
            if (kpe_orb == null)
                kpe_orb = initKPEORB();
            return kpe_orb;
        }
    }
    
    /**
     * reset kpe_orb
     * */
    public static void resetKPEORB() {
        synchronized (LockFactory.getKPEORBLock()) {
            if (kpe_orb != null) {
                kpe_orb.shutdown(false);
                kpe_orb.destroy();
                kpe_orb = null;
            }
        }
    }
    
    public static ORB initClientORB() throws Exception {
        Properties props = new Properties();
        props.putAll(PropertiesUtil.getVbrokerProperties());
        ORB _orb = ORB.init((String[]) null, props);
        // Specify the RequestTimeOut in 100s of Nanosecs.
        Any policyValue = _orb.create_any();
        policyValue.insert_long(KPEProperties.getRequestTimeOut());
        // Create Policy
        org.omg.CORBA.Policy rttPolicy = _orb.create_policy(RELATIVE_RT_TIMEOUT_POLICY_TYPE.value, policyValue);
        PolicyManager orbManager = PolicyManagerHelper.narrow(_orb.resolve_initial_references("ORBPolicyManager"));
        orbManager.set_policy_overrides(new Policy[] { rttPolicy }, SetOverrideType.SET_OVERRIDE);
        return _orb;
    }
    
    /*
     * get orb object
     * 
     * @return ORB
     */
    public static ORB getClientORB() throws Exception {
        synchronized (lock) {
            if (client_orb == null)
                client_orb = initClientORB();
            return client_orb;
        }
    }
    
    /**
     * reset kpe_orb
     * */
    public static void resetClientORB() {
        synchronized (lock) {
            if (client_orb != null) {
                client_orb.shutdown(false);
                client_orb.destroy();
                client_orb = null;
            }
        }
    }
    
    public static org.omg.PortableServer.POA getMyPOA(String poa_name) {
        
        ORB orb = KPECorbaUtil.getKPEORB();
        _rootPOA = getRootPOA(orb);
        
        if (_myPOA == null) {
            Policy[] policies = { _rootPOA.create_lifespan_policy(LifespanPolicyValue.PERSISTENT),
                    _rootPOA.create_id_assignment_policy(IdAssignmentPolicyValue.SYSTEM_ID) };
            
            try {
                
                _myPOA = _rootPOA.create_POA(poa_name, _rootPOA.the_POAManager(), policies);
            } catch (AdapterAlreadyExists e) {
                log.error("Fatal error, program exit:" + e.getMessage(), e);
                System.exit(0);
            } catch (InvalidPolicy e) {
                log.error("Fatal error, program exit:" + e.getMessage(), e);
                System.exit(0);
            }
        }
        return _myPOA;
    }
    
    public static org.omg.PortableServer.POA getRootPOA(ORB orb) {
        if (_rootPOA == null) {
            try {
                _rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
                
            } catch (org.omg.CORBA.ORBPackage.InvalidName e) {
                log.error("GlobalVars.getRootPOA(), Fatal error, program exit:" + e.getMessage(), e);
                System.exit(0);
            } catch (Exception e) {
                log.error("GlobalVars.getRootPOA(), Fatal error, program exit:" + e.getMessage(), e);
                System.exit(0);
            }
        }
        return _rootPOA;
    }
    
    /**
     * get ior string based on the filePath passed in
     * 
     * @param filePath
     *            String
     * @return String
     * @exception Exception
     * */
    private static String getIORString(String filePath) throws Exception {
        String iorStr = null;
        BufferedReader input = new BufferedReader(new FileReader(filePath));
        iorStr = input.readLine();
        return iorStr;
    }
    
    /**
     * lookup object based on the name passed in
     * 
     * @param filePath
     *            String ior string
     * @param _orb
     *            ORB
     * @return org.omg.CORBA.Object
     * @exception IORServiceException
     * */
    public static org.omg.CORBA.Object lookup(String filePath, ORB _orb) throws IORServiceException {
        try {
            org.omg.CORBA.Object object = _orb.string_to_object(getIORString(filePath));
            return object;
        } catch (Exception ex) {
            throw new IORServiceException(ex);
        }
    }
    
    public static void simulateTimeout() {
        if (KPEProperties.getImplementTimeOut()) {
            log.info("[KPECorbaUtil]Simulate Timeout .......");
            try {
                Thread.sleep((KPEProperties.getRequestTimeOut() + 1));
            } catch (Exception ex) {
                log.error("[KPECorbaUtil]simulateTimeout() error", ex);
            }
        }
    }
}
