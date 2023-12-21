package itransport.library.crypto;

import itransport.utils.ItptEncoder;

import java.security.Security;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/**
 * <p>Title: </p>
 * <p>Description: Implement encryption and decryption of the string passed in</p>
 *
 * Using Algorithm : <code>PBEWithMD5AndDES</code> <p>
 * Using provider  : <code>com.sun.crypto.provider.SunJCE</code><p>
 *
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class JCU{
  private Cipher cipher;
  private PBEParameterSpec paramSpec;
  private SecretKey passwordKey;
  private Logger logger = LogManager.getLogger(JCU.class);

  private final static String ALGORITHM = "PBEWithMD5AndDES";

  /**
   * Create a <code>JCU </code> constructor with String identifier, <p>
   * byte array salt and int iterationCount passed in
   *
   * @param identifier String
   * @param salt byte[]
   * @param iterationCount int
   *
   * */
  public JCU(String identifier, byte[] salt, int iterationCount){
//    Security.addProvider(new SunJCE());
	  Security.addProvider(new BouncyCastleProvider());
    try {
      paramSpec = new PBEParameterSpec(salt, iterationCount);
      PBEKeySpec keySpec = new PBEKeySpec(identifier.toCharArray());
      SecretKeyFactory kf = SecretKeyFactory.getInstance(this.ALGORITHM);
      passwordKey = kf.generateSecret(keySpec);
      cipher = Cipher.getInstance(this.ALGORITHM);
    }catch (Exception ex) {
      logger.error("Constructor Error", ex);
    }
  }

  /**
   * encryption of the string passed in
   *
   * @param origin String
   * @return String
   * @throws Exception
   * */
  public String encrypt(String origin) throws Exception{
	ItptEncoder encoder = new ItptEncoder();
	String s = encoder.encode(origin);
	return s;	
/*    
 	cipher.init(Cipher.ENCRYPT_MODE, passwordKey, paramSpec);
    try {
      byte[] utf8 = origin.getBytes("UTF8");  // Encode the string into bytes using utf-8
      byte[] enc = cipher.doFinal(utf8);      // Encrypt
      return new BASE64Encoder().encode(enc); // Encode bytes to base64 to get a string
    }
    catch (BadPaddingException ex) {
      logger.error("Encrypt Error", ex);
    }
    catch (IllegalBlockSizeException ex) {
      logger.error("Encrypt Error", ex);
    }
    catch (IOException ex) {
      logger.error("Encrypt Error", ex);
    }catch(NullPointerException ex){
      logger.error("Encrypt Error", ex);
    }
    return null;
*/
  }

  /**
   * decryption of the string passed in
   *
   * @param origin String
   * @return String
   * @throws Exception
   * */
  public String decrypt(String origin) throws Exception
  {
		ItptEncoder encoder = new ItptEncoder();
		String s = encoder.decode(origin);
		return s;	 
/*	  
    cipher.init(Cipher.DECRYPT_MODE, passwordKey, paramSpec);

    try {
      byte[] dec = new BASE64Decoder().decodeBuffer(origin); // Decode base64 to get bytes
      byte[] utf8 = cipher.doFinal(dec);                     // Decrypt
      return new String(utf8, "UTF8");                       // Decode using utf-8
    }catch (javax.crypto.BadPaddingException ex) {
      throw ex;
    }catch (IllegalBlockSizeException ex) {
      throw ex;
    }catch (java.io.IOException ex) {
      throw ex;
    }
*/
  }

//  public static void main(String[] args) {
//
//    Logger log = LogManager.getLogger(JCU.class);
//
//    byte[] salt = {(byte) 0xd4, (byte) 0xa3, (byte) 0xff,
//                   (byte) 0x9e, (byte) 0x12, (byte) 0xc7,
//                   (byte) 0xd0, (byte) 0x84};
//
//    JCU jcu = new JCU("library", salt, 20);
//    String sOut = "";
//    //if (args.length > 0) {
//    //  if ((args.length == 2) && (args[0].equalsIgnoreCase("-e") == true) && (args[1].length() > 0)) {
//        try {
//
//          sOut = jcu.encrypt("cET Library");
//          System.out.println("++++++++++++++++++++++++++++++++++++++++++++++");
//          if (sOut == null) {
//            System.out.println("Encrypt failed !");
//          }
//          else {
//            System.out.println(" => " + sOut);
//          }
//
//          //System.out.println(sOut + "=>" + jcu.decrypt(sOut));
//          System.out.println("++++++++++++++++++++++++++++++++++++++++++++++");
//        }
//        catch (Exception e) {
//          log.error("Main Error", e);
//          //System.out.println("Caught exception '" + e + "' with message '" + e.getMessage() + "'.");
//        }
//        //jcu = new JCU("sasd", salt, 20);
//        try {
//          System.out.println(sOut + "=>" + jcu.decrypt(sOut));
//       }
//       catch (Exception e) {
//         log.error(e);
//         System.out.println("Caught exception '" + e + "' with message '" + e.getMessage() + "'.");
//       }
//
//      /*}
//      else {
//        System.out.println("Usage: [-e] [password]");
//      }
//    }*/
//  }
}

