package itransport.utils.exception;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Itransport and TrafficScan 3 Interface
 * </p>
 * user define checked exception
 * <p>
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

public class ServiceLocatorException extends ApplicationCheckedException {

	private static final long serialVersionUID = 1L;
	private final static String EXCEPTION_SERVICE_GENERAL = "General Service Exception";

	/**
	 * Construct a <code>ServiceLocatorException</code> without any parameter
	 * <p>
	 * passed in. Using default message : EXCEPTION_SERVICE_GENERAL
	 * 
	 */
	public ServiceLocatorException() {
		super(EXCEPTION_SERVICE_GENERAL);
	}

	/**
	 * Construct a <code>ServiceLocatorException</code> with detail message
	 * <p>
	 * 
	 * @param message String
	 * 
	 */
	public ServiceLocatorException(String message) {
		super(message);
	}

	/**
	 * Construct a <code>ServiceLocatorException</code> with root cause
	 * <p>
	 * 
	 * @param cause Throwable
	 */
	public ServiceLocatorException(Throwable cause) {
		super(EXCEPTION_SERVICE_GENERAL, cause);
	}

	/**
	 * Construct a <code>ServiceLocatorException</code> with detail message
	 * <p>
	 * and root cause.
	 * 
	 * @param message String
	 * @param cause   Throwable
	 */
	public ServiceLocatorException(String message, Throwable cause) {
		super(message, cause);
	}
}