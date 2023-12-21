package itransport.oim.intf.erp;

/**
 * Title:        Java Crypto Utilities
 * Description:
 * Copyright:    Copyright (c) 2004
 * Company:      CET
 * @author Ye Lei
 * @version 1.0
 */

import itransport.utils.ItptEncoder;

import java.security.Security;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

import org.apache.log4j.Logger;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class JCU 
{
	private static Logger log = Logger.getLogger(JCU.class);
	private byte[] salt = {(byte)0xd4, (byte)0xa3, (byte)0xff, (byte)0x9e, (byte)0x12, (byte)0xc7, (byte)0xd0, (byte)0x84};
	private Cipher c;
	private PBEParameterSpec paramSpec;
	private SecretKey passwordKey;

	public static void main(String[] args) throws Exception {
		JCU jcu = new JCU();

		if (args.length != 2) {
			System.out.println("Pass in parameter: 'encrypt password' or 'decrypt password'");
		} else if (args[0].equalsIgnoreCase("encrypt")) {
			System.out.println("Encrypted password: " + jcu.encrypt(args[1]));
		} else if (args[0].equalsIgnoreCase("decrypt")) {
			System.out.println("Decrypted password: " + jcu.decrypt(args[1]));
		} else {
			System.out.println("Syntax error, Pass in parameter: 'encrypt password' or 'decrypt password'");
		}
	}
	
	public JCU() 
	{
		String password = "iTransport";
		//    Security.addProvider(new com.sun.crypto.provider.SunJCE());
		Security.addProvider(new BouncyCastleProvider());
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
			log.error("Caught exception '" + e + "' with message '" + e.getMessage() + "'.",e);
		}
	}

	public String encrypt(String str) throws Exception 
	{
		ItptEncoder encoder = new ItptEncoder();
		String s = encoder.encode(str);
		return s;	
		/*	  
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
		 */
	}

	public String decrypt(String str) throws Exception 
	{
		ItptEncoder encoder = new ItptEncoder();
		String s = encoder.decode(str);
		return s;		  
		/*	  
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
		 */    
	}

//	public static void main(String[] args) 
//	{
//		JCU jcu = new JCU();
//
//		if (args.length > 0) 
//		{
//			if ((args.length == 2) && (args[0].equalsIgnoreCase("-e") == true) && (args[1].length() > 0)) 
//			{
//				try 
//				{
//					String sOut = "";
//					sOut = jcu.encrypt(args[1]);
//					System.out.println("-----------------------------------------");
//					if (sOut == null) 
//					{
//						System.out.println("Encrypt failed !");
//					}
//					else 
//					{
//						System.out.println(args[1] + " => " + sOut);
//					}
//					System.out.println("-----------------------------------------");
//				}
//				catch (Exception e) 
//				{
//					System.out.println("Caught exception '" + e + "' with message '" + e.getMessage() + "'.");
//				}
//			}
//			else 
//			{
//				System.out.println("Usage: [-e] [password]");
//			}
//		}
//	}
}