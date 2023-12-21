package umh.motion.exceptions;

public class UpdateWorkorderException extends Exception {
	private static final long serialVersionUID = -2774145997993275380L;
	private String wonum;

	public UpdateWorkorderException(final String message) {
		super(message);
	}
}
