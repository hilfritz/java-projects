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

public class NamingServiceException extends ApplicationCheckedException {

	private static final long serialVersionUID = 1L;
	private final static String DEFAULT_EXCEPTION_MESSAGE = "General NamingService Exception";

	/**
	 * Construct a <code>NamingServiceException</code> without any parameter passed
	 * in
	 * <p>
	 * Using default message : DEFAULT_EXCEPTION_MESSAGE
	 */
	public NamingServiceException() {
		super(DEFAULT_EXCEPTION_MESSAGE);
	}

	/**
	 * Construct a <code>NamingServiceException</code> with the specified
	 * <p>
	 * detail message
	 * 
	 * @param message String
	 */
	public NamingServiceException(String message) {
		super(message);
	}

	/**
	 * Construct a <code>NamingServiceException</code> with the specified
	 * <p>
	 * root cause
	 * 
	 * @param cause Throwable
	 */
	public NamingServiceException(Throwable cause) {
		super(DEFAULT_EXCEPTION_MESSAGE, cause);
	}

	/**
	 * Construct a <code>NamingServiceException</code> with the specified
	 * <p>
	 * message detail and root cause
	 * 
	 * @param message String
	 * @param cause   Throwable
	 */
	public NamingServiceException(String message, Throwable cause) {
		super(message, cause);
	}
}
