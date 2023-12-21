package itransport.utils.exception;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Itransport and TrafficScan 3 Interface
 * </p>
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

public class IORServiceException extends ApplicationCheckedException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final static String DEFAULT_EXCEPTION_MESSAGE = "General IOR Exception";

	/**
	 * Construct a <code>IORServiceException</code> without any parameter passed in
	 * <p>
	 * Using default message : DEFAULT_EXCEPTION_MESSAGE
	 */
	public IORServiceException() {
		super(DEFAULT_EXCEPTION_MESSAGE);
	}

	/**
	 * Construct a <code>IORServiceException</code> with the specified
	 * <p>
	 * detail message
	 *
	 * @param message String
	 */
	public IORServiceException(String message) {
		super(message);
	}

	/**
	 * Construct a <code>IORServiceException</code> with the specified
	 * <p>
	 * root cause
	 *
	 * @param cause Throwable
	 */
	public IORServiceException(Throwable cause) {
		super(DEFAULT_EXCEPTION_MESSAGE, cause);
	}

	/**
	 * Construct a <code>IORServiceException</code> with the specified
	 * <p>
	 * message detail and root cause
	 *
	 * @param message String
	 * @param cause   Throwable
	 */
	public IORServiceException(String message, Throwable cause) {
		super(message, cause);
	}

}
