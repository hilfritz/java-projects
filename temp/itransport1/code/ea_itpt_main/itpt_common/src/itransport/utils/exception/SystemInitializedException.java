package itransport.utils.exception;

/**
 * <p>
 * Title: SystemInitializedException
 * </p>
 * <p>
 * Description: The exception caught in the interface initializtion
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

public class SystemInitializedException extends ApplicationException {

	private static final long serialVersionUID = 1L;
	private final static String DEFAULT_EXCEPTION_MESSAGE = "General System Initialization Exception";

	/**
	 * Construct a <code>SystemInitializedException</code> without any parameter
	 * passed in
	 * <p>
	 * Using default message : DEFAULT_EXCEPTION_MESSAGE
	 */
	public SystemInitializedException() {
		super(DEFAULT_EXCEPTION_MESSAGE);
	}

	/**
	 * Construct a <code>SystemInitializedException</code> with the specified
	 * <p>
	 * detail message
	 * 
	 * @param message String
	 */
	public SystemInitializedException(String message) {
		super(message);
	}

	/**
	 * Construct a <code>SystemInitializedException</code> with the specified
	 * <p>
	 * root cause
	 * 
	 * @param cause Throwable
	 */
	public SystemInitializedException(Throwable cause) {
		super(DEFAULT_EXCEPTION_MESSAGE, cause);
	}

	/**
	 * Construct a <code>SystemInitializedException</code> with the specified
	 * <p>
	 * message detail and root cause
	 * 
	 * @param message String
	 * @param cause   Throwable
	 */
	public SystemInitializedException(String message, Throwable cause) {
		super(message, cause);
	}
}