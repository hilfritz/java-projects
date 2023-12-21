package itransport.utils.exception;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Itransport and TrafficScan 3 Interface
 * </p>
 * user define runtime exception
 * <p>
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

public class InternalLogicalException extends ApplicationException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final static String DEFAULT_EXCEPTION_MESSAGE = "Encount an internal logical error, please check the log file";

	/**
	 * Construct a <code>InternalLogicalException</code> without any parameter
	 * passed in
	 * <p>
	 * Using default message : DEFAULT_EXCEPTION_MESSAGE
	 */
	public InternalLogicalException() {
		super(DEFAULT_EXCEPTION_MESSAGE);
	}

	/**
	 * Construct a <code>InternalLogicalException</code> with the specified
	 * <p>
	 * detail message
	 *
	 * @param message String
	 */
	public InternalLogicalException(String message) {
		super(message);
	}

	/**
	 * Construct a <code>InternalLogicalException</code> with the specified
	 * <p>
	 * root cause
	 * 
	 * @param cause Throwable
	 */
	public InternalLogicalException(Throwable cause) {
		super(DEFAULT_EXCEPTION_MESSAGE, cause);
	}

	/**
	 * Construct a <code>InternalLogicalException</code> with the specified
	 * <p>
	 * message detail and root cause
	 *
	 * @param message String
	 * @param cause   Throwable
	 */
	public InternalLogicalException(String message, Throwable cause) {
		super(message, cause);
	}
}
