package itransport.stm.rpt.exceptions;

public class DBException extends Exception 
{
	private static final long serialVersionUID = 8757444662778922496L;

	public DBException(String message)
	{
		super(message);
	}
	
	public DBException(Throwable t)
	{
		super(t);
	}
}
