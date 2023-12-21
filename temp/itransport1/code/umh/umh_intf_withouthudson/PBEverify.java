import java.io.*;
import java.security.*;
import javax.crypto.*;
import javax.crypto.spec.*;
import java.util.Properties;
import java.text.SimpleDateFormat;


public class PBEverify {
	
	/*
	 *	This function is to decrypt the password for login by i-transport
	 *
	 *
	 *	@Author				Thien Thau Huang
	 *	@Date Created		01 Nov 2004
	 *
	 *	@CVS $Revision: 1.1.1.1 $
 	 *	@Date Modified $Date: 2005/12/19 03:54:39 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: PBEverify.java,v $
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/07 03:28:35  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,date modified, modify by author and revision history log information.
 	 *	@Revision History
 	 *
	 */

//	 byte[] salt = { (byte)0xd4, (byte)0xa3, (byte)0xff, (byte)0x9e, 
//						  (byte)0x12, (byte)0xc7, (byte)0xd0, (byte)0x84 };
	 
 	javax.crypto.Cipher c;
 	PBEParameterSpec paramSpec;
 	javax.crypto.SecretKey passwordKey;
 
 
	static String salt = new String();
	static String umhInitString = new String();
	static int iterationCount;
	static String encUMHPw= new String();
	
	// Constructor to generate the Secret Key /Initialisation Key
	 public PBEverify(String password) {
		  try {
		  		
				paramSpec = new PBEParameterSpec( new sun.misc.BASE64Decoder().decodeBuffer(salt) , iterationCount );
				PBEKeySpec keySpec = new PBEKeySpec( password.toCharArray() );
				javax.crypto.SecretKeyFactory kf = SecretKeyFactory.getInstance("PBEWithMD5AndDES");
				passwordKey = kf.generateSecret( keySpec );
				c = javax.crypto.Cipher.getInstance("PBEWithMD5AndDES");
		  } catch (Exception e) {
				System.out.println("PBEExample1() caught exception '" + e +
										 "' with message '" + e.getMessage() + "'.");
				e.printStackTrace();
		  }
	 }

	// Encrypt password
	 public String encrypt(String str) 
		  throws Exception {
		  	
		  	try{
	
			  c.init(Cipher.ENCRYPT_MODE, passwordKey, paramSpec);
			  //CipherInputStream cis = new CipherInputStream( dis, c );
	
			  // Encode the string into bytes using utf-8
	                byte[] utf8 = str.getBytes("UTF8");
	          
	          // Encrypt
	                byte[] enc = c.doFinal(utf8);
	          
	          // Encode bytes to base64 to get a string
	                return new sun.misc.BASE64Encoder().encode(enc);
        	
        	}catch (javax.crypto.BadPaddingException e) {
            } catch (IllegalBlockSizeException e) {
            } catch (UnsupportedEncodingException e) {
            } catch (java.io.IOException e) {
            }
            return null;
	 }

	// Decrypt password
	 public String decrypt(String str) 
		  throws Exception {
		try {
			  c.init(Cipher.DECRYPT_MODE, passwordKey, paramSpec);
			  //CipherInputStream cis = new CipherInputStream( dis, c );

		  
                // Decode base64 to get bytes
                byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(str);
    
                // Decrypt
                byte[] utf8 = c.doFinal(dec);
    
                // Decode using utf-8
                return new String(utf8, "UTF8");
            } catch (javax.crypto.BadPaddingException e) {
            } catch (IllegalBlockSizeException e) {
            } catch (UnsupportedEncodingException e) {
            } catch (java.io.IOException e) {
            }
            return null;

	 }

	 public static boolean verifyPwd(String userID,String EncPwd) {
	 	String decp = new String();
		String ITPTUserID = new String();
		String dirLog = new String();
//		System.out.println("PBEverify, A Password Based Encryptor.");
		 
		try {
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			
			
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
 										
 			ITPTUserID= pt.getProperty("PTY_ITPTUSERID");
	 		umhInitString= pt.getProperty("PTY_ENCITPTINITSTRING");
	 		salt=pt.getProperty("PTY_ENCITPTSALT");
	 		String iterationCountString = pt.getProperty("PTY_ITPTITERATIONCOUNT");
	 		encUMHPw=pt.getProperty("PTY_ENCITPTPW");
	 		
	 		iterationCount = Integer.parseInt(iterationCountString);
	 		
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(umhInitString);
			String decUMHInitString = new String(dec, "UTF8");
			dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
	 		
			FileWriter fileItptLogin = new FileWriter(dirLog+"ITPT_LOGIN"+dailylogDate+".txt",true);
			PrintWriter fileOutputLogin = new PrintWriter(fileItptLogin);
			
			PBEverify pbe = new PBEverify( umhInitString );
			//System.out.println(pbe);
				
//			String UserID ="umh";	
			
			String DecPwd = pbe.decrypt(EncPwd);
			
			String OrgDecPwd = pbe.decrypt(encUMHPw);
			
//			System.out.println(DecPwd);
//			System.out.println(OrgDecPwd);
			fileOutputLogin.println("Decrptyed pwd :" +DecPwd);
			fileOutputLogin.println("orignal Decrptyed pwd :"+OrgDecPwd);
			fileOutputLogin.println("orignal user id :"+ITPTUserID);
			fileOutputLogin.println("user id "+userID);
//			System.out.println("Decrptyed pwd" +DecPwd);
//			System.out.println("user id "+userID);
//			System.out.println("orignal user id"+ITPTUserID);
			fileOutputLogin.close();
			if(DecPwd.equals(OrgDecPwd) && userID.equals(ITPTUserID.trim() ) ){
				return true;
			}
			else{
				return false;
			}
				
		} catch (Exception e) {
			System.out.println("PBEExample1.main() caught exception '" + e +
										 "' with message '" + e.getMessage() + "'.");
			e.printStackTrace();
			
			return false;
		}
		  // return the decrypted password for verification
		
	 }
}



