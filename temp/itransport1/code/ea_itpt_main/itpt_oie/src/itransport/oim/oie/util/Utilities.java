package itransport.oim.oie.util;

import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: Utilities
 * </p>
 * <p>
 * Description: General utilities
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0
 */

public class Utilities {
	private static Logger log = Logger.getLogger(Utilities.class);

	/**
	 * Converts an integer into a String of defined length. String will be zero at
	 * the front to makeup the length if integer is small, String will be truncated
	 * at the front if value is larger (ie last few digits left)
	 * 
	 * @param value  Integer to be converted
	 * @param digits Number of digits in the String
	 * @return The String containing the value
	 */
	public static String convertToString(int value, int digits) {
		String str = value + "";
		String returnStr;
		int length = str.length();
		if (length > digits) {
			returnStr = str.substring(length - digits);
		} else if (length < digits) {
			StringBuffer sb = new StringBuffer();
			for (int i = 0; i < (digits - length); i++) {
				sb.append("0");
			}
			returnStr = sb.toString() + str;
		} else {
			returnStr = str;
		}

		return returnStr;
	} // end convertToString

	/**
	 * Limits the string's length. If exceed, truncates
	 * 
	 * @param str The input string
	 * @param max Max size
	 * @return String output string, size limited to max.
	 */
	public static String stringTruncate(String str, int max) {
		if (str == null) {
			return null;
		}

		String newString = str;
		if (str.length() > max) {
			newString = str.substring(0, max);
			log.debug("Warning, truncating string:" + str);
		}
		return newString;

	} // end stringTruncate

	/**
	 * Utility to log a list of String to a flatfile.
	 * 
	 * @param fileName File name
	 * @param append   true if to be appended. false => overwrite
	 * @param list     String array to record
	 */
	public static void logToFile(String fileName, boolean append, String[] list) {
		BufferedWriter out = null;
		// check if directory exist. if no, create.
		int index = fileName.lastIndexOf("/");
		if (index != -1) {
			String dir = fileName.substring(0, index);
			File fil = new File(dir);
			if (!fil.exists()) {
				fil.mkdir();
			}
		}

		try {
			out = new BufferedWriter(new FileWriter(fileName, append));
			for (int i = 0; i < list.length; i++) {
				out.write(list[i]);
				out.newLine();
			}
			out.flush();
		} catch (IOException e) {
			log.debug("Unable to create/ open file [" + fileName + "]");
		} finally {
			if (out != null) {
				try {
					out.close();
					out = null;
				} catch (IOException ex) {
				}
			}
		}
	}

	/**
	 * Utility to log a String to a flatfile.
	 * 
	 * @param fileName File name
	 * @param append   true if to be appended. false => overwrite
	 * @param str      The string to record
	 */
	public static void logToFile(String fileName, boolean append, String str) {
		BufferedWriter out = null;
		// check if directory exist. if no, create.
		int index = fileName.lastIndexOf("/");
		if (index != -1) {
			String dir = fileName.substring(0, index);
			File fil = new File(dir);
			if (!fil.exists()) {
				fil.mkdir();
			}
		}

		try {
			out = new BufferedWriter(new FileWriter(fileName, append));
			out.write(str);
			out.newLine();
			out.flush();
		} catch (IOException e) {
			log.debug("Unable to create/ open file [" + fileName + "]");
		} finally {
			if (out != null) {
				try {
					out.close();
					out = null;
				} catch (IOException ex) {
				}
			}
		}
	} // end logToFile()

	public static void logByteToFile(String fileName, byte[] byteArray) {
		FileOutputStream out = null;
		// check if directory exist. if no, create.
		int index = fileName.lastIndexOf("/");
		if (index != -1) {
			String dir = fileName.substring(0, index);
			File fil = new File(dir);
			if (!fil.exists()) {
				fil.mkdir();
			}
		}

		try {
			out = new FileOutputStream(fileName);
			out.write(byteArray);
		} catch (IOException e) {
			log.debug("Unable to create/ open file [" + fileName + "]");
		} finally {
			if (out != null) {
				try {
					out.close();
					out = null;
				} catch (IOException ex) {
				}
			}
		}

	} // end logByteToFile()

	// public static String[] readFromFile(String fileName) {
	// Vector vtr = new Vector();
	// String[] list = null;
	//
	// try {
	// BufferedReader in = new BufferedReader(new FileReader(fileName));
	// boolean eof = false;
	// while (!eof) {
	// String str = in.readLine();
	// if (str != null) {
	// vtr.add(str);
	// }
	// else {
	// eof = true;
	// }
	// }
	// in.close();
	// list = (String[]) vtr.toArray(new String[0]);
	// }
	// catch (Exception e) {
	// e.printStackTrace();
	// }
	// return list;
	// }

	public static byte[] readByteFromFile(String fileName) {
		ByteArrayOutputStream buffer = new ByteArrayOutputStream();
		byte b[] = new byte[1024]; // read in 1k blocks
		FileInputStream fis = null;
		int i = 0;
		int count = 0;
		try {
			fis = new FileInputStream(fileName);
			do {
				i = fis.read(b); // returns -1 when there is no more to read
				buffer.write(b);
				count += i;
			} while (i > 0);
			count += 1; // the last add in the do-while loop will decrease the
						// actual count by 1.
			fis.close();
		} catch (FileNotFoundException e) {
			log.debug("Wrong file name:" + fileName);
		} catch (IOException e) {
			log.debug("Exception in reading from file:" + fileName + " " + e.getMessage());
		} finally {
			if (fis != null) {
				try {
					fis.close();
					fis = null;
				} catch (IOException ex) {
				}
			}
		}

		byte returnArray[] = new byte[count];
		byte fromBuff[] = buffer.toByteArray();
		for (int j = 0; j < (count); j++) {
			returnArray[j] = fromBuff[j];
		}
		return returnArray;
	} // end readByteFromFile()

	public Utilities() {
	}

	// ---testing ---
//	public static void main(String args[]) {
//		byte[] arr = readByteFromFile("errorLog/EMASDBError_2003_10.txt");
//		System.out.println("Read bytes:" + arr.length);
//		logByteToFile("errorLog/backup.txt", arr);
//	}

	public static String join(Collection<? extends Object> s, String delimiter) {
		StringBuilder builder = new StringBuilder();
		Iterator<? extends Object> iter = s.iterator();
		while (iter.hasNext()) {
			builder.append(iter.next());
			if (!iter.hasNext()) {
				break;
			}
			builder.append(delimiter);
		}
		return builder.toString();
	}

	public static String fill(char c, int count) {

		if (count == 0) {
			return "";

		} else {
			char[] fill = new char[count];
			Arrays.fill(fill, c);
			return new String(fill);
		}
	}

	public static String join(String[] s, String delimiter) {
		if (s.length == 0)
			return null;
		if (s.length == 1)
			return s[0];
		StringBuilder builder = new StringBuilder();
		for (int i = 0; i < s.length - 1; ++i) {
			builder.append(s[i]);
			builder.append(delimiter);
		}
		builder.append(s[s.length - 1]);

		return builder.toString();
	}
}
