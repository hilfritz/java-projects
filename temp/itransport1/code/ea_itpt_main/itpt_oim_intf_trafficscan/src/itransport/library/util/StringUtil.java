package itransport.library.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

import org.apache.log4j.Logger;

/**
 * <p>Title: </p>
 * <p>Description: StringUtil class represents string related operation</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public final class StringUtil{
  private static Logger logger = Logger.getLogger(StringUtil.class);
  /**
   * Using the new Sub String to replace all old sub Strings in the inputted String
   *
   * @param original String
   * @param oldSubstring String
   * @param newSubstring String
   *
   * @return String
   *  */
  public static String replaceAll(String original, String oldSubstring, String newSubstring) {

    StringBuffer buffer = new StringBuffer(original);
    int length = oldSubstring.length();

    if (length > 0) {
      for (int i = Integer.MAX_VALUE;
           0 <= (i = original.lastIndexOf(oldSubstring, i));
           i -= length) {
        buffer.delete(i, i + length);
        buffer.insert(i, newSubstring);
      }
    }

    return buffer.toString();
  }

  /**
   * Convert String from normal String to Html Style String.
   *
   * @param original String
   * @return String
   * */

  public static String htmlEncode(String original) {
    original = replaceAll(original, "&", "&amp;");
    original = replaceAll(original, "<", "&lt;");
    original = replaceAll(original, ">", "&gt;");
    original = replaceAll(original, "\"", "&quot;");
    original = replaceAll(original, "\'", "&#39;");
    original = replaceAll(original, "\n", "<br>");
    return original;
  }

  /**
   * Convert String form Html Style to normal.
   * @param original String
   * @return String
   * */

  public static String htmlDecode(String original) {

    original = replaceAll(original, "&amp;", "&");
    original = replaceAll(original, "&lt;", "<");
    original = replaceAll(original, "&gt;", ">");
    original = replaceAll(original, "&quot;", "\"");
    original = replaceAll(original, "&#39;", "\'");
    original = replaceAll(original, "<br>", "\n");
    return original;

  }

  /**
   * Convert byte[] to Hex
   * @param hash byte[]
   * @return String
   * */
  public static String toHex(byte hash[]) {
    StringBuffer buffer = new StringBuffer(hash.length * 2);
    int i;

    for (i = 0; i < hash.length; i++) {
      if ( ( (int) hash[i] & 0xff) < 0x10) {
        buffer.append("0");
      }

      buffer.append(Long.toString( (int) hash[i] & 0xff, 16));
    }

    return buffer.toString();
  }

  /**
   * hash String passed
   *
   * @param data String
   * @return String
   * */
  public static String hash(String data) {
    MessageDigest digest = null;
    try {
      digest = MessageDigest.getInstance("MD5");
    }
    catch (NoSuchAlgorithmException ex) {
      logger.error("Failed to load MD5 MessageDigest", ex);
      return null;
    }

    digest.update(data.getBytes());
    return toHex(digest.digest());
  }

  /**
   * Convert an object to string type
   *
   * @param obj Object
   * @return String
   * */
  public static String toString(Object obj) {
    return (obj == null)? "" : obj.toString();
  }

  /**
   * Convert an integer to String
   *
   * @param i int
   * @return String
   * */
  public static String toString(int i){
    return String.valueOf(i);
  }

  /**
   * Split string with a given delimiter. Spaces are not trimmed
   *
   * @param original String
   * @param delimiter String
   * @return String[]
   *
   */
  public static String[] split(String original, String delimiter) {
    return split(original, delimiter, false);
  }

  /**
   * Split the string passed in with a given delimiter.
   *
   * @param original String
   * @param delimiter String
   * @param trim boolean
   * @return String[]
   */
  public static String[] split(String original, String delimiter, boolean trim){
    if (original == null)
        throw new IllegalArgumentException("Cannot split null string.");
    else if (delimiter == null || delimiter.length() == 0)
        throw new IllegalArgumentException("Delimiter cannot be blank.");

    ArrayList array = new ArrayList();
    int nextIndex = 0;
    int currentIndex = 0;
    int originalLength = original.length();
    int delimiterLength = delimiter.length();

    while (currentIndex < originalLength) {
      nextIndex = original.indexOf(delimiter, currentIndex);

      if (nextIndex < 0) break;                                      // any more token?

      String token = original.substring(currentIndex, nextIndex);

      if(trim == true)
        array.add(token.trim());
      else
        array.add(token);

      currentIndex = nextIndex + delimiterLength;
    }

    array.add(original.substring(currentIndex, original.length()));  // add remaining string;

    return (String[]) array.toArray(new String[0]);
  }

  /**
   * if the object is null return true, else return false
   * @param object Object
   * @return boolean
   */
  public static boolean isNull(Object object){
    return (object == null)? true:false;
  }

  /**
   * if the original string is empty return true, else return false
   *
   * @param original String
   * @return boolean
   * */
  public static boolean isEmpty(String original){
    return (original.length() == 0)? true:false;
  }
  /**
   * if the object is null or empty return true, else return false;
   *
   * @param object Object
   * @return boolean
   * */
  public static boolean isNullOrEmpty(Object object){
    if(isNull(object))
      return true;
    if(isEmpty(object.toString()))
      return true;
    return false;
  }

  /**
   * convert string passed in to one line
   *
   * @param original String
   * @return String
   * */
  public static String convertTo1Line(String original){
    String[] tempArray = split(original, "\n");
    int length = tempArray.length;
    final StringBuffer buffer = new StringBuffer(tempArray[0]);
    for(int i = 1; i < length; i ++)
      buffer.append(tempArray[i]);

    return buffer.toString();
  }
}


