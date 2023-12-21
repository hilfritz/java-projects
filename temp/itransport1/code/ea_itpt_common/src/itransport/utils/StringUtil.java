package itransport.utils;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class StringUtil {
	private static final Log LOG = LogFactory.getLog(StringUtil.class);

	public static String upperFirstChar(String theString) {
		StringTokenizer strTok = new StringTokenizer(theString, " ");
		String formattedStr = "";
		String temp = "";
		int nbToken = strTok.countTokens();

		for (int i = 0; i < nbToken; i++) {
			temp = strTok.nextToken();
			formattedStr = formattedStr + " " + temp.substring(0, 1).toUpperCase() + temp.substring(1).toLowerCase();
		}

		return formattedStr.trim();
	}

	public static String defaultStringValue(String str) {
		if (str == null || str.trim().length() <= 0) {
			return "";
		}
		return str;
	}

	public static int defaultIntValue(String str) throws NumberFormatException {
		if (str == null || str.trim().length() <= 0) {
			return 0;
		}
		return Integer.parseInt(str);
	}

	public static String replace(String source, String pattern, String replace) {
		if (source != null) {
			final int len = pattern.length();
			StringBuffer sb = new StringBuffer();
			int found = -1;
			int start = 0;

			while ((found = source.indexOf(pattern, start)) != -1) {
				sb.append(source.substring(start, found));
				sb.append(replace);
				start = found + len;
			}

			sb.append(source.substring(start));

			return sb.toString();
		} else
			return "";
	}
	
	// Added by Tian He, 02/12/2014
	// for TEMRules to check null/empty string.
	public static boolean isNullOrEmpty(String testString) {
		boolean isNullOrEmpty = false;

		if (testString == null) {
			isNullOrEmpty = true;
		} else {
			if (testString.trim().equals("")) {
				isNullOrEmpty = true;
			}

			if (testString.isEmpty()) {
				isNullOrEmpty = true;
			}

			if (testString.equalsIgnoreCase("null")) {
				isNullOrEmpty = true;
			}
		}
		return isNullOrEmpty;
	}
	
	public static String[] customizedTokenizer(String text, char deliminator){
		int count = 0;
		for(int i=0; i<text.length();i++){
			char currChar = text.charAt(i);
			boolean isDeliminator = currChar==deliminator;
			if(isDeliminator){
				count++;
			}
		}
		
		String[] resultList = new String[count+1];
		
		int startIndex = 0;
		int endIndex = 0;
		int currSubStringCount = 0;

		for(endIndex=0; endIndex<text.length();endIndex++){
			char currChar = text.charAt(endIndex);
			boolean isDeliminator = currChar==deliminator;
			if(isDeliminator){
				resultList[currSubStringCount++] = text.substring(startIndex, endIndex);
				startIndex = endIndex+1;
			}
		}
		
		boolean haventFinished = currSubStringCount!=count+1;
		if(haventFinished){
			resultList[currSubStringCount++] = text.substring(startIndex, endIndex);
		}
		
		return resultList;
	}
}
