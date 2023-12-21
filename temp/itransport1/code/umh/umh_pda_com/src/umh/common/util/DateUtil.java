package umh.common.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;

import umh.common.exception.DateFormatException;


public class DateUtil
{
	public static final String DEFAULT_DATE_FORMAT = "dd/MM/yyyy";
	public static final String MONTHDATEYEAR_FORMAT = "MM/dd/yyyy";
	public static final String DATETIME_FORMAT = "dd/MM/yyyy HH:mm:ss";
	public static final String ORACLE_FORMAT = "MM/dd/yyyy HH:mm:ss a";
	public static final String JAVA_FORMAT = "EEE MMM d HH:mm:ss z yyyy";
	
	public static Date toDate(String dateTextValue) throws DateFormatException
	{
		return toDate(dateTextValue, DEFAULT_DATE_FORMAT);
	}
	
	public static Date toDate(String dateTextValue, String dateFormat) throws DateFormatException
	{
		try
		{
			SimpleDateFormat formatter = new SimpleDateFormat(dateFormat);
			return new Date(formatter.parse(dateTextValue).getTime());
		}
		catch (Exception e)
		{
			throw new DateFormatException("Invalid date format ["+dateFormat+"] exception.");
		}
	}
	
	public static String toString(Date dateTo) throws DateFormatException
	{
		return toString(dateTo, DEFAULT_DATE_FORMAT);
	}
	
	public static String toString(Date dateTo, String dateFormat) throws DateFormatException
	{
		String result = "";
		
		try
		{
			SimpleDateFormat formatter = new SimpleDateFormat(dateFormat);
			result = formatter.format(dateTo);
		}
		catch (Exception e)
		{
			throw new DateFormatException("Invalid date format ["+dateFormat+"] exception.");
		}
		
		return result;
	}
	
	public static Date getCurrentDate() 
	{
	    Calendar cal = Calendar.getInstance();

	    return cal.getTime();
	}
	
	public static String compareDates(String dateStr1, String dateStr2, String format) 
	{
		int result=-2;
		
	    Calendar calDate1 = Calendar.getInstance();
		Calendar calDate2 = Calendar.getInstance();
		
		try
		{
			calDate1.setTime(toDate(dateStr1,format));
			calDate2.setTime(toDate(dateStr2,format));
			
			if (calDate1.before(calDate2)) 
				result=-1;
			
			if (calDate1.after(calDate2)) 
				result=1;
			
			if (calDate1.equals(calDate2)) 
				result=0;
			
		}
		catch (Exception e)
		{
			
		}
		
		
	    return Integer.toString(result);

	  }
	
	public static String compareDates(Date dateStr1, Date dateStr2) 
	{
		//
		int result=-2;
		
	    Calendar calDate1 = Calendar.getInstance();
		Calendar calDate2 = Calendar.getInstance();
		
		try
		{
			calDate1.setTime(dateStr1);
			calDate2.setTime(dateStr2);
			
			if (calDate1.before(calDate2)) 
				result=-1;
			
			if (calDate1.after(calDate2)) 
				result=1;
			
			if (calDate1.equals(calDate2)) 
				result=0;
			
		}
		catch (Exception e)
		{
			
		}
		
		
	    return Integer.toString(result);

	  }



	
}
