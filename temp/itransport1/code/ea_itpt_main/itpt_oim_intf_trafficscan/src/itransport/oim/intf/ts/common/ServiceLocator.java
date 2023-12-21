package itransport.oim.intf.ts.common;

import itransport.library.common.exception.ServiceLocatorException;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.PropertiesTSIntf;
import itransport.oim.ts.corba.TS_OIE_Interface;
import itransport.oim.ts.corba.TS_OIE_InterfaceHelper;
import itransport.utils.NamingService;

import java.util.HashMap;
import java.util.Map;

import IT2TS.sendTSObject;
import IT2TS.sendTSObjectHelper;
import TS2IT.sendITObject;
import TS2IT.sendITObjectHelper;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Itransport and TrafficScan 3 Interface
 * </p>
 * Service Locator. Used to locate services' object.
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET Singapore Technologies
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */
public class ServiceLocator {

	private static Map _remoteObjCache = null;

	private ServiceLocator() {
		_remoteObjCache = new HashMap();
	}

	/**
	 * private static inner class, only for initializing the ServiceLocator Object
	 * */
	private static class ServiceLocatorHolder {
		static final ServiceLocator locator = new ServiceLocator();
	}

	/**
	 * get instance of class ServiceLocator, only one instance exists in the whole system
	 * 
	 * @return ServiceLocator
	 * @exception ServiceLocatorException
	 * */
	public static ServiceLocator getInstance() {
		return ServiceLocatorHolder.locator;
	}

	/**
	 * get remote object reference. If the object don't exist inside
	 * <p>
	 * the remoteObjCache lookup the object and put it into the remoteObjCache
	 * 
	 * @return sendITObject
	 * @exception ServiceLocatorException
	 * */
	public sendITObject getSendITObject() throws ServiceLocatorException {
		sendITObject object = null;
		String name = PropertiesTSIntf.getNameContextTSIT();
		try {
			synchronized (_remoteObjCache) {
				if (_remoteObjCache.containsKey(name)) {
					object = (sendITObject) _remoteObjCache.get(name);
				} else {
					NamingService service = BeanFactory.getNamingServiceTS();
					object = sendITObjectHelper.narrow(service.lookup(name)); // lookup the object
					_remoteObjCache.put(name, object);
				}
			}
		} catch (Exception ex) {
			throw new ServiceLocatorException(ex);
		}
		return object;
	}

	/**
	 * get remote object reference. If the object don't exist inside
	 * <p>
	 * the remoteObjCache lookup the object and put it into the remoteObjCache
	 * 
	 * @return sendTSObject
	 * @exception ServiceLocatorException
	 * */
	public sendTSObject getSendTSObject() throws ServiceLocatorException {
		sendTSObject object = null;
		String name = PropertiesTSIntf.getNameContextITTS();
		try {
			synchronized (_remoteObjCache) {
				if (_remoteObjCache.containsKey(name)) {
					object = (sendTSObject) _remoteObjCache.get(name);
				} else {
					NamingService service = BeanFactory.getNamingServiceTS();
					object = sendTSObjectHelper.narrow(service.lookup(name)); // lookup the object
					_remoteObjCache.put(name, object);
				}
			}
		} catch (Exception ex) {
			throw new ServiceLocatorException(ex);
		}
		return object;
	}

	/**
	 * get the remote object reference based on the name passed in
	 * 
	 * @return TS_OIE_Interface
	 * @exception ServiceLocatorException
	 * */
	public TS_OIE_Interface getTSOIEInterface() throws ServiceLocatorException {
		TS_OIE_Interface object = null;
		String name = PropertiesTSIntf.getNameContextITOIE();
		try {
			synchronized (_remoteObjCache) {
				if (_remoteObjCache.containsKey(name)) {
					object = (TS_OIE_Interface) _remoteObjCache.get(name);
				} else {
					NamingService service = BeanFactory.getNamingServiceITPT();
					object = TS_OIE_InterfaceHelper.narrow(service.lookup(name)); // lookup the object
					_remoteObjCache.put(name, object);
				}
			}
		} catch (Exception ex) {
			throw new ServiceLocatorException(ex);
		}
		return object;
	}

	/**
	 * if TS side Naming Server down then clear TS side Service Object reference
	 * <p>
	 * from cache
	 * */
	public void clearTSService() {
		synchronized (_remoteObjCache) {
			_remoteObjCache.remove(PropertiesTSIntf.getNameContextITTS());
			_remoteObjCache.remove(PropertiesTSIntf.getNameContextTSIT());
		}
	}

	/**
	 * if IT side Naming Server down then clear IT Side Service Object reference
	 * <p>
	 * from cache
	 * */
	public void clearOIEService() {
		synchronized (_remoteObjCache) {
			_remoteObjCache.remove(PropertiesTSIntf.getNameContextITOIE());
		}
	}

	/**
	 * clear the Map remoteObjCache and can reload object from remote server
	 * 
	 * @exception ServiceLocatorException
	 * */
	public void clear() {
		synchronized (_remoteObjCache) {
			_remoteObjCache.clear();
		}
	}
}
