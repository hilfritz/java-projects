package com.itransport.dissem;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

import java.util.Date;
import java.text.SimpleDateFormat;
import java.math.BigInteger;
import java.security.*;

public class genWebSUtility
{
  public genWebSUtility()
  {
  }

  protected static String getDTString()
  {
    SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
    String dateStr = sdf.format(new Date());

    return dateStr;
  }

  protected static String getMD5(String str)
  {
    String temp = "";
    try
    {
      MessageDigest md = MessageDigest.getInstance("MD5");
      byte[] msgDigest = md.digest(str.getBytes());
      temp = new BigInteger(1, msgDigest).toString(16);
    }
    catch(Exception e)
    {
      genWebSFiles.InfoLog.write(e);
    }
    return temp.substring(0,6);
  }
}