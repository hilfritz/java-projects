package itransport.tem.exception;

public class DAORuntimeException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = -7282294094408578997L;

	public DAORuntimeException() {
		super();
	}

	public DAORuntimeException(final String msg) {
		super(msg);
	}

	public DAORuntimeException(final String msg, final Throwable throwable) {
		// for java > 1.3.1
		// super(msg, throwable);

		// java 1.3.1
		super(msg);
	}

}
