package itransport.oim.intf.kpe;

import itransport.library.corba.RemoteService;
import itransport.oim.intf.kpe.util.KPECorbaUtil;
import itransport.oim.intf.kpe.util.KPEProperties;
import itransport.oim.oie.corba.KPE_OI_Interface;
import itransport.oim.oie.corba.KPE_OI_InterfaceHelper;
import itransport.utils.exception.ServiceLocatorException;

import java.util.HashMap;
import java.util.Map;

import ITransportKPE.ITransport_KPE_Interface;
import ITransportKPE.ITransport_KPE_InterfaceHelper;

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

public class ServiceLocator {
    private static Map<String, Object> remoteObjCache = null;
    private static final ServiceLocator locator = new ServiceLocator();
    
    private ServiceLocator() {
        remoteObjCache = new HashMap<String, Object>();
    }
    
    /**
     * get instance of class ServiceLocator, only one instance exists in the whole system
     * 
     * @return ServiceLocator
     * @exception ServiceLocatorException
     * */
    public static ServiceLocator getInstance() {
        return locator;
    }
    
    /**
     * get KPE_OI_INTERFACE reference from Name Server and cache it in remoteObjCache
     * <p>
     * if it exists in cache then just return the value, if not then obtain the reference
     * <p>
     * from name server and cache it.
     * 
     * @return KPE_OI_Interface
     * @exception ServiceLocatorException
     * */
    public KPE_OI_Interface getKPE_OI_Interface() throws ServiceLocatorException {
        KPE_OI_Interface object = null;
        String name = KPEProperties.getFullOIEContextName();
        try {
            synchronized (remoteObjCache) {
                if (remoteObjCache.containsKey(name)) {
                    object = (KPE_OI_Interface) remoteObjCache.get(name);
                } else {
                    RemoteService service = KPECorbaUtil.getITNamingService();
                    object = KPE_OI_InterfaceHelper.narrow(service.lookup(name)); // lookup the object
                    remoteObjCache.put(name, object);
                }
            }
        } catch (Exception ex) {
            throw new ServiceLocatorException(ex);
        }
        return object;
    }
    
    /**
     * get ITransport_KPE_Interface reference from IOR file
     * 
     * @return ITransport_KPE_Interface
     * @exception ServiceLocatorException
     * */
    public ITransport_KPE_Interface getITransport_KPE_Interface() throws ServiceLocatorException {
        ITransport_KPE_Interface object = null;
        String name = KPEProperties.getKpeItpmsIor();
        
        try {
            synchronized (remoteObjCache) {
                if (remoteObjCache.containsKey(name)) {
                    object = (ITransport_KPE_Interface) remoteObjCache.get(name);
                } else {
                    org.omg.CORBA.Object narrowObject = KPECorbaUtil.lookup(name, KPECorbaUtil.getClientORB());// service.lookup(KPEProperties.getKpeItpmsIor());
                    object = ITransport_KPE_InterfaceHelper.narrow(narrowObject);
                    remoteObjCache.put(name, object);
                }
            }
        } catch (Exception ex) {
            throw new ServiceLocatorException(ex);
        }
        return object;
    }
    
    public void clear() {
        remoteObjCache.clear();
    }
}
