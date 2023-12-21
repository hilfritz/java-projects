package itransport.erprates;

/**
 * Title:        Java Crypto Utilities
 * Description: This calss is used to encrypt or decrypt the password.
 * Copyright:    Copyright (c) 2004
 * Company:      CET
 * @author Ye Lei
 * @version 1.0
 */

import java.io.*;
import java.security.*;
import javax.crypto.*;
import javax.crypto.spec.*;

public class JCU
{
  private byte[] salt = {(byte)0xd4, (byte)0xa3, (byte)0xff, (byte)0x9e, (byte)0x12, (byte)0xc7, (byte)0xd0, (byte)0x84};
  private Cipher c;
  private PBEParameterSpec paramSpec;
  private SecretKey passwordKey;

  /** constructor, generate necessary key */
  public JCU()
  {
    String password = "iTransport";
    Security.addProvider(new com.sun.crypto.provider.SunJCE());
    try
    {
      paramSpec = new PBEParameterSpec(salt, 20);
      PBEKeySpec keySpec = new PBEKeySpec(password.toCharArray());
      SecretKeyFactory kf = SecretKeyFactory.getInstance("PBEWithMD5AndDES");
      passwordKey = kf.generateSecret(keySpec);
      c = Cipher.getInstance("PBEWithMD5AndDES");
    }
    catch (Exception e)
    {
      System.out.println("Caught exception '" + e + "' with message '" + e.getMessage() + "'.");
      e.printStackTrace();
    }
  }

  /** encrypt the password */
  public String encrypt(String str) throws Exception
  {
    c.init(Cipher.ENCRYPT_MODE, passwordKey, paramSpec);
    try
    {
      // Encode the string into bytes using utf-8
      byte[] utf8 = str.getBytes("UTF8");
      // Encrypt
      byte[] enc = c.doFinal(utf8);
      // Encode bytes to base64 to get a string
      return new sun.misc.BASE64Encoder().encode(enc);
    }
    catch (javax.crypto.BadPaddingException e)
    {}
    catch (IllegalBlockSizeException e)
    {}
    catch (java.io.IOException e)
    {}
    return null;
  }

  /** decrypt the password */
  public String decrypt(String str) throws Exception
  {
    c.init(Cipher.DECRYPT_MODE, passwordKey, paramSpec);
    try
    {
      // Decode base64 to get bytes
      byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(str);
      // Decrypt
      byte[] utf8 = c.doFinal(dec);
      // Decode using utf-8
      return new String(utf8, "UTF8");
    }
    catch (javax.crypto.BadPaddingException e)
    {}
    catch (IllegalBlockSizeException e)
    {}
    catch (java.io.IOException e)
    {}
    return null;
  }

  public static void main(String[] args)
  {
    JCU jcu = new JCU();

    if (args.length > 0)
    {
      //if ((args.length == 2) && (args[0].equalsIgnoreCase("-e") == true) && (args[1].length() > 0))
      if ((args.length == 2) && (args[1].length() > 0))
      {
        try
        {
          String sOut = "";
          if (args[0].equalsIgnoreCase("-e") == true)
          {
            sOut = jcu.encrypt(args[1]);
          }
          else
          {
            sOut = jcu.decrypt(args[1]);
          }
          System.out.println("----------------------------------------");
          if (sOut == null)
          {
            System.out.println("Encrypt failed !");
          }
          else
          {
            System.out.println(args[1] + " => " + sOut);
          }
          System.out.println("-----------------------------------------");
        }
        catch (Exception e)
        {
          System.out.println("Caught exception '" + e + "' with message '" + e.getMessage() + "'.");
        }
      }
      else
      {
        System.out.println("Usage: [-e] [password]");
      }
    }
  }
}