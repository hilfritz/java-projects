package itransportEA.oim.intf.ea.util;

import itransport.utils.security.UserInfo;

/**
 * <p>
 * Title: LockFactory
 * </p>
 * <p>
 * Description: A Factory pattern to store all the thread lock object.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * <p>
 * Company: Steria Asia Pte Ltd
 * </p>
 * 
 * @author Rong Ji Lim
 * @version 1.0
 */

public final class LockFactory {
	private LockFactory() {
	}

	private final static Object _itNamingServiceLock = new Object();
	private final static Object _itORBLock = new Object();
	private final static Object _eaORBLock = new Object();
	private final static Object _eaTimeoutLock = new Object();
	private final static Object _eaNamingServiceLock = new Object();

	/**
	 * Return an object lock for IT Naming service
	 * 
	 * @return an object lock
	 */
	public static Object getITNamingServiceLock() {
		return _itNamingServiceLock;
	}

	/**
	 * Return a n object lock EA Naming service
	 * 
	 * @return an object lock
	 */
	public static Object getEANamingServiceLock() {
		return _eaNamingServiceLock;
	}

	/**
	 * This lock obtained by {@link CorbaUtil} to return an IT ORB lock object
	 * 
	 * @return an object lock
	 */
	public static Object getITORBLock() {
		return _itORBLock;
	}

	/**
	 * This lock obtained by {@link CorbaUtil} to return an EA ORB lock object
	 * 
	 * @return an object lock
	 */
	public static Object getEAORBLock() {
		return _eaORBLock;
	}

	/**
	 * This lock is obtained by {@link UserInfo}, to set last user access
	 * 
	 * @return an object lock
	 */
	public static Object getEATimeoutLock() {
		return _eaTimeoutLock;
	}

}