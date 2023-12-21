package itransport.tem.ime;

public class TEMException extends Exception {
	private static final long serialVersionUID = 9157058418388067672L;

	public TEMException() {
		super();
	}

	public TEMException(final String msg) {
		super(msg);
	}

	public TEMException(final String msg, final Throwable throwable) {
		// for java > 1.3
		// super(msg, throwable);

		// java 1.3.1
		super(msg);
	}
}