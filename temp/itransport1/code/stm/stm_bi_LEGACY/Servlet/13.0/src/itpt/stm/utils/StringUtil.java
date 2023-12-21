package itpt.stm.utils;

import java.text.MessageFormat;

import org.apache.commons.lang.StringUtils;

public class StringUtil 
{
	public static String replace(String source, String pattern, String replace)
	{
        if (source!=null)
        {
	        final int len = pattern.length();
	        StringBuffer sb = new StringBuffer();
	        int found = -1;
	        int start = 0;
	
	        while( (found = source.indexOf(pattern, start) ) != -1) 
	        {
	            sb.append(source.substring(start, found));
	            sb.append(replace);
	            start = found + len;
	        }

	        sb.append(source.substring(start));
	
	        return sb.toString();
        }
        else return "";
    }

	public static String formatWithArguments(String message, Object[] agrs)
	{
		return MessageFormat.format(message, agrs);
	}
	
	public static String generateChecksum(final String str)
	{
		CRC32 crc32 = new CRC32();
		crc32.reset();
		crc32.update(str.getBytes());
		long genChecksum = crc32.getValue();

		return StringUtils.leftPad(Integer.toHexString(new Long(genChecksum).intValue()), 8, '0');
	}
}
