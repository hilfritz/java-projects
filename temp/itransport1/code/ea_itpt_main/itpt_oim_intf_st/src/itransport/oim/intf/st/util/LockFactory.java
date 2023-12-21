package itransport.oim.intf.st.util;

/**
 * <p>
 * Title: LockFactory
 * </p>
 * <p>
 * Description: A Factory pattern to store all the thread lock object.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public final class LockFactory {
	private LockFactory() {
	}

	private final static Object _itNamingServiceLock = new Object();
	private final static Object _itORBLock = new Object();
	private final static Object _stORBLock = new Object();
	private final static Object _stNamingServiceLock = new Object();

	/**
	 * Return an object lock for IT Naming service
	 * 
	 * @return an object lock
	 */
	public static Object getITNamingServiceLock() {
		return _itNamingServiceLock;
	}

	/**
	 * Return a n object lock ST Naming service
	 * 
	 * @return an object lock
	 */
	public static Object getSTNamingServiceLock() {
		return _stNamingServiceLock;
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
	 * This lock obtained by {@link CorbaUtil} to return an ST ORB lock object
	 * 
	 * @return an object lock
	 */
	public static Object getSTORBLock() {
		return _stORBLock;
	}

}