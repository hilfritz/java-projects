package itransport.utils.exception;

/**
 * <p>
 * Title: LinkException
 * </p>
 * <p>
 * Description: The exception throwed when link problem occured
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: Steria Asia Pte Ltd
 * </p>
 * 
 * @author Rong Ji Lim
 * @version 0.1
 */

public class LinkException extends ApplicationCheckedException {

	private static final long serialVersionUID = 1L;
	private final static String DEFAULT_EXCEPTION_MESSAGE = "General Link Exception";

	/**
	 * return an defalut general exception
	 */
	public LinkException() {
		super(DEFAULT_EXCEPTION_MESSAGE);
	}

	/**
	 * throw an exception with some messages
	 * 
	 * @param message the message will be shown during the link exception thrown
	 */
	public LinkException(String message) {
		super(message);
	}

	/**
	 * throw an exception with defalut message and cause of this exception
	 * 
	 * @param cause Throwable
	 */
	public LinkException(Throwable cause) {
		super(DEFAULT_EXCEPTION_MESSAGE, cause);
	}

	/**
	 * throw an exception with some message and cause of this exception
	 * 
	 * @param message String
	 * @param cause   Throwable
	 */
	public LinkException(String message, Throwable cause) {
		super(message, cause);
	}
}
