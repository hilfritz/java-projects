package itransport.stm.rpt.utils;

import java.io.PrintWriter;
import java.io.StringWriter;

public class ExceptionUtil 
{
	public static String getStackTrace(Exception ex)
	{
		StringWriter sw = new StringWriter();
		ex.printStackTrace(new PrintWriter(sw));
		String stacktrace = sw.toString();

		return stacktrace;
	}
}
