package umh.motion.exceptions;

public class WorkflowStatusNotMatchException extends Exception {
	private static final long serialVersionUID = 5910301325353253822L;

	public WorkflowStatusNotMatchException(final String message) {
		super(message);
	}

}
