package itpt.stm.exceptions;

public class LoginException extends Exception 
{
	private static final long serialVersionUID = 712123441946709444L;

	public LoginException(String message)
	{
		super(message);
	}

	public LoginException(Throwable t)
	{
		super(t);
	}
}
