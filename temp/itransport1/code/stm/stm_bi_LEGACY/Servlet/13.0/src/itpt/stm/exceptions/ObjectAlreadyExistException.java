package itpt.stm.exceptions;

public class ObjectAlreadyExistException extends Exception
{
	private static final long serialVersionUID = 4162199961137469282L;

	public ObjectAlreadyExistException(String message)
	{
		super(message);
	}

	public ObjectAlreadyExistException(Throwable t)
	{
		super(t);
	}
}
