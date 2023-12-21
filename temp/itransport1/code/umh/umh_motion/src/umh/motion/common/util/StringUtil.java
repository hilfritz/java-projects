package umh.motion.common.util;

import java.util.ArrayList;

public class StringUtil {
	public static String replace(final String source, final String pattern, final String replace) {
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

	// strToPad : string to be padded
	// lengthOfPaddedStr : length of the padded string
	// charToPad : the character to be used for padding
	// padToLeft -> True : LEFT PAD
	// False : RIGHT PAD
	// result : padded string to be returned
	// if strToPad length is 0, empty string returned
	// if strToPad > lengthOfPaddedStr, strToPad is truncate to lengthOfPaddedStr and return
	// if strToPad < lengthOfPaddedStr, strToPad is left/right padded based on sideToPad with charToPad to
	// lengthOfPaddedStr and return

	public static String strPadding(final String strToPad, final int lengthOfPaddedStr, final String charToPad,
			final boolean padToLeft) {
		String result = "";

		if (strToPad.length() == 0) {
			return result;
		}

		if (strToPad.length() > lengthOfPaddedStr) {
			result = strToPad.substring(0, lengthOfPaddedStr);
		} else if (strToPad.length() < lengthOfPaddedStr) {
			int numCharToPad = lengthOfPaddedStr - strToPad.length();
			final StringBuffer sb = new StringBuffer();

			if (padToLeft) {
				for (int i = 0; i < numCharToPad; i++) {
					sb.append(charToPad);
				}

				sb.append(strToPad);
			} else {
				sb.append(strToPad);

				for (int i = 0; i < numCharToPad; i++) {
					sb.append(charToPad);
				}
			}

			result = sb.toString();
		} else {
			result = strToPad;
		}

		return result;
	}

	public static String generateStr(String prefix, String strToPad, int lengthOfPaddedStr, String charToPad,
			boolean padToLeft) {
		String result = "";

		String suffix = strPadding(strToPad, lengthOfPaddedStr, charToPad, padToLeft);

		result = prefix + suffix;

		return result;
	}

	public static String trim(String value) {
		return value = (value != null) ? value.trim() : "";
	}

	public static boolean isEmptyString(final String s) {
		return s == null || s.length() == 0 || isWhitespace(s);
	}

	public static boolean isWhitespace(final String s) {
		for (int i = 0; i < s.length(); i++)
			if (!Character.isWhitespace(s.charAt(i)))
				return false;

		return true;
	}

	public static String[] split(String s, char c) {
		final ArrayList returnList = new ArrayList();
		int i = s.indexOf(c);
		while (i != -1 && s != null) {
			String subStr = s.substring(0, i);
			// System.out.println(subStr);
			returnList.add(subStr.trim());
			s = s.substring(i + 1);
			i = s.indexOf(c);
		}

		if (i == -1) {
			returnList.add(s);
		}

		return (String[]) returnList.toArray(new String[returnList.size()]);
	}

	public static final String replaceSpecialChars(final String s) {
		String str = s;
		// Control characters
		str = str.replace((char) 0x1, ' ');
		str = str.replace((char) 0x2, ' ');
		str = str.replace((char) 0x3, ' ');
		str = str.replace((char) 0x4, ' ');
		str = str.replace((char) 0x5, ' ');
		str = str.replace((char) 0x6, ' ');
		str = str.replace((char) 0x7, ' ');
		str = str.replace((char) 0x8, ' ');
		str = str.replace((char) 0x9, ' ');
		str = str.replace((char) 0xa, ' ');
		str = str.replace((char) 0xb, ' ');
		str = str.replace((char) 0xc, ' ');
		str = str.replace((char) 0xd, ' ');
		str = str.replace((char) 0xe, ' ');
		str = str.replace((char) 0xf, ' ');
		str = str.replace((char) 0x10, ' ');
		str = str.replace((char) 0x11, ' ');
		str = str.replace((char) 0x12, ' ');
		str = str.replace((char) 0x13, ' ');
		str = str.replace((char) 0x14, ' ');
		str = str.replace((char) 0x15, ' ');
		str = str.replace((char) 0x16, ' ');
		str = str.replace((char) 0x17, ' ');
		str = str.replace((char) 0x18, ' ');
		str = str.replace((char) 0x19, ' ');
		str = str.replace((char) 0x1a, ' ');
		str = str.replace((char) 0x1b, ' ');
		str = str.replace((char) 0x1c, ' ');
		str = str.replace((char) 0x1d, ' ');
		str = str.replace((char) 0x1e, ' ');
		str = str.replace((char) 0x1f, ' ');
		/** bug fixed */
		str = replace(str, ">", "&gt;");
		str = replace(str, "<", "&lt;");

		return str;
	}
}
