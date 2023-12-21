package itpt.stm.exceptions;

public class UserException extends Exception
{
	private static final long serialVersionUID = 3914369031635740862L;

	public UserException(String message)
	{
		super(message);
	}

	public UserException(Throwable t)
	{
		super(t);
	}
}
