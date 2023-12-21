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
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET Singapore Technologies
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public class InvalidValueException extends ApplicationCheckedException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final static String EXCEPTION_GENERAL_MESSAGE = "Invalid Value Found";

	/**
	 * Construct a <code>InvalidValueException</code> without any parameter passed
	 * in
	 * <p>
	 * using default message : EXCEPTION_GENERAL_MESSAGE
	 * <P>
	 */
	public InvalidValueException() {
		super(EXCEPTION_GENERAL_MESSAGE);
	}

	/**
	 * Construct a <code>InvalidValueException</code> with the specified
	 * <p>
	 * detail message
	 *
	 * @param message String
	 */
	public InvalidValueException(String message) {
		super(message);
	}

	/**
	 * Construct a <code>InvalidValueException</code> with the specified
	 * <p>
	 * root cause
	 *
	 * @param cause Throwable
	 */
	public InvalidValueException(Throwable cause) {
		super(EXCEPTION_GENERAL_MESSAGE, cause);
	}

	/**
	 * Construct a <code>InvalidValueException</code> with the specified
	 * <p>
	 * detail message and root cause
	 *
	 * @param message String
	 * @param cause   Throwable
	 */
	public InvalidValueException(String message, Throwable cause) {
		super(message, cause);
	}
}