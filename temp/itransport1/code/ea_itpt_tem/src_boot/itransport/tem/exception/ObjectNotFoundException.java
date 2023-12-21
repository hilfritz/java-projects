package itransport.tem.exception;

public class ObjectNotFoundException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6543833284336286978L;

	public ObjectNotFoundException() {
		super();
	}

	public ObjectNotFoundException(final String msg) {
		super(msg);
	}

	public ObjectNotFoundException(final String msg, final Throwable throwable) {
		// for java > 1.3.1
		// super(msg, throwable);

		// java 1.3.1
		super(msg);
	}
}
