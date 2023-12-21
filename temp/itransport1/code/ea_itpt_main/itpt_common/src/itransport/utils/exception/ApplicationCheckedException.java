package itransport.utils.exception;

import java.io.PrintStream;
import java.io.PrintWriter;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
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

public abstract class ApplicationCheckedException extends Exception {

	private static final long serialVersionUID = 1L;

	private Throwable rootCause = null;

	/**
	 * Construct a <code>ApplicationCheckedException</code> with the specified
	 * detail message.
	 * 
	 * @param message String the detail message
	 */
	public ApplicationCheckedException(String message) {
		this(message, null);
	}

	/**
	 * Construct a <code>ApplicationCheckedException</code> with the specified
	 * detail message and the root cause
	 * 
	 * @param message String the detail message
	 * @param cause   Throwable the root cause
	 */
	public ApplicationCheckedException(String message, Throwable cause) {
		super(message);
		this.rootCause = cause;
	}

	/**
	 * get the Exception root cause
	 * 
	 * @return Throwable
	 */
	public Throwable getRootCause() {
		return rootCause;
	}

	/**
	 * set the Exception root cause
	 * 
	 * @param rootCause Throwable
	 */
	public void setRootCause(Throwable rootCause) {
		this.rootCause = rootCause;
	}

	/**
	 * Return the detail message, including the message from the nested exception if
	 * there is one.
	 */
	@Override
	public void printStackTrace() {
		printStackTrace(System.err);
	}

	/**
	 * Print the composite message and the embedded stack trace to the specified
	 * stream.
	 * 
	 * @param ps PrintStream the print stream
	 */
	@Override
	public void printStackTrace(PrintStream ps) {
		super.printStackTrace(ps);

		if (this.rootCause != null) {
			ps.println("::Caused by");
			this.rootCause.printStackTrace(ps);
		}
	}

	/**
	 * Print the composite message and the embedded stack trace to the specified
	 * writer.
	 * 
	 * @param pw PrintWriter the print writer
	 */
	@Override
	public void printStackTrace(PrintWriter pw) {
		super.printStackTrace(pw);

		if (this.rootCause != null) {
			pw.println("::Caused by");
			this.rootCause.printStackTrace(pw);
		}
	}

	/**
	 * Returns the error message string of this throwable object
	 * 
	 * @return String
	 */
	@Override
	public String getMessage() {
		String result = super.getMessage();

		if (this.rootCause != null)
			result += "{" + rootCause.getMessage() + "}";

		return result;
	}
}
