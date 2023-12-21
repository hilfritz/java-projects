package umh.common.exception;

public class PasswordExpiredException extends Exception 
{
	public PasswordExpiredException(String message) 
	{
		super(message);
	}
}
