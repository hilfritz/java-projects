package umh.common.util;

import java.io.PrintWriter;
import java.io.StringWriter;

import org.apache.commons.lang.StringUtils;

import umh.constants.WorkorderStatus;

import com.eaio.uuid.UUID;

public class UMHUtil 
{
	public static synchronized String genUUID()
	{
		UUID uuid = new UUID();
		
		return StringUtil.replace(uuid.toString(), "-", "");
	}
	
	public static String objToString(Object text)
	{
		if (text == null)
			return "";
		
		return text.toString();
	}
	
	public static void print(String text)
	{
		System.out.print(text);
	}

	public static void println(String text)
	{
		System.out.println(text);
	}

	public static String getStackTrace(Exception ex)
	{
		StringWriter sw = new StringWriter();
		ex.printStackTrace(new PrintWriter(sw));
		String stacktrace = sw.toString();

		return stacktrace;
	}
	
	public static String convertYNToNumber(String str)
	{
		if ("Y".equalsIgnoreCase(str))
			return "1";
		
		return "0";
	}
	
	public static String convertStatusToString(Integer status)
	{
		if (status != null)
		{
			if (status.intValue() == 0)
				return WorkorderStatus.APPR;
			else if (status.intValue() == 1)
				return WorkorderStatus.ACK;
			else if (status.intValue() == 2)
				return WorkorderStatus.INPRG;
			else if (status.intValue() == 3)
				return WorkorderStatus.EOT;
			else if (status.intValue() == 4)
				return WorkorderStatus.RJEOT;
			else if (status.intValue() == 5)
				return WorkorderStatus.REJECT;
			else if (status.intValue() == 6)
				return WorkorderStatus.FAULTFOUND;
			else if (status.intValue() == 7)
				return WorkorderStatus.JOBDONE;
		}

		return "";
	}

	public static Integer convertStatusToNumber(String status)
	{
		if (WorkorderStatus.APPR.equalsIgnoreCase(status))
			return new Integer("0");
		else if (WorkorderStatus.ACK.equalsIgnoreCase(status))
			return new Integer("1");
		else if (WorkorderStatus.INPRG.equalsIgnoreCase(status))
			return new Integer("2");
		else if (WorkorderStatus.EOT.equalsIgnoreCase(status))
			return new Integer("3");
		else if (WorkorderStatus.RJEOT.equalsIgnoreCase(status))
			return new Integer("4");
		else if (WorkorderStatus.REJECT.equalsIgnoreCase(status))
			return new Integer("5");
		else if (WorkorderStatus.FAULTFOUND.equalsIgnoreCase(status))
			return new Integer("6");
		else if (WorkorderStatus.JOBDONE.equalsIgnoreCase(status))
			return new Integer("7");
		
		return new Integer(-1);
	}
	
	public static String generateChecksum(final String str)
	{
		CRC32 crc32 = new CRC32();
		crc32.reset();
		crc32.update(str.getBytes());
		long genChecksum = crc32.getValue();

		return StringUtils.leftPad(Integer.toHexString(new Long(genChecksum).intValue()), 8, '0');
	}
	
	public static String getWeathers(String weathers, int index)
	{
		try
		{
			char weather = weathers.charAt(index);
			if (weather == '1')
				return "Y";
		}
		catch(java.lang.StringIndexOutOfBoundsException e)
		{
		}
		
		return "N";
	}
}
