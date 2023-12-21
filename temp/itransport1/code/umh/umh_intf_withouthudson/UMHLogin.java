import java.io.*;
import UMH.*;
import org.omg.CORBA.*;
import java.util.*;
import org.omg.CosNaming.*;
import java.security.*;
import javax.crypto.*;
import javax.crypto.spec.*;

public class UMHLogin{
	
	/*
	 *	This function is to login to i-transport
	 *
	 *	@Author				Thien Thau Huang
	 *	@Date Created		01 Nov 2005
	 *
	 *	@CVS $Revision: 1.1.1.1 $
 	 *	@Date Modified $Date: 2005/12/19 03:54:39 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: UMHLogin.java,v $
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/07 03:33:17  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,date modified, modify by author and revision history log information.
 	 *	@Revision History
	 *
	 *	
	 */
	 
	
	static String salt = new String();
	static String umhInitString = new String();
	static int iterationCount;
	static String encUMHPw= new String();
	//public static void main(String []args){	
	public static boolean UMHLoginITPT(String []args,ORB orb)
	{
		//orb = ORB.init(args,null);
		
		String nameService = new String();
		String serverObject = new String();
		String UserID = new String();
 		try{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
 		
	 		nameService = pt.getProperty("PTY_NAMINGSERVICE");
	 		serverObject = pt.getProperty("PTY_ITPTSERVEROBJECT");
	 		umhInitString= pt.getProperty("PTY_ENCUMHINITSTRING");
	 		salt=pt.getProperty("PTY_ENCUMHSALT");
	 		String iterationCountString = pt.getProperty("PTY_UMHITERATIONCOUNT");
	 		encUMHPw=pt.getProperty("PTY_ENCUMHPW");
	 		UserID = pt.getProperty("PTY_UMHUSERID");
	 		iterationCount = Integer.parseInt(iterationCountString);
		}
 		catch(IOException ioe)
		{
			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			// Initialize the ORB
			//ORB orb = ORB.init(args,null);
			System.out.println("(LOGIN) :Resolving the root Naming Context");
			org.omg.CORBA.Object obj = 
				orb.resolve_initial_references(nameService);
			NamingContextExt context =
				NamingContextExtHelper.narrow(obj);
			
			String name = serverObject;
			System.out.println("(LOGIN) :Resolving name: ");
			System.out.println("(LOGIN) :"+name);
			org.omg.CORBA.Object object = context.resolve_str(name);
			System.out.println("(LOGIN) :Object resolved");
			UMH.UMH_ITPT UMHitpt = UMH.UMH_ITPTHelper.narrow(object);
			
			// Login to UMH
			byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(umhInitString);
			String decUMHInitString = new String(dec, "UTF8");
			
			//System.out.println(decUMHInitString);
			UMHLogin pbe = new UMHLogin( decUMHInitString );
			//System.out.println("(LOGIN) :Generate Key: "+pbe);
			
			//String UserID ="umh";	
			//String EncPwd = pbe.encrypt("UMH-ITPT Password");
			
			System.out.println("(LOGIN) UserID :"+UserID);
			System.out.println("(LOGIN) EncPwd :"+encUMHPw);

			boolean login = UMHitpt.UMH_ITPT_LOGIN(UserID, encUMHPw);

			System.out.println("(LOGIN) "+login);

			return login;
			
		}catch(SystemException e)
		{
			System.err.println(e);
			return false;
		}
		catch (UserException e)
		{
			System.err.println("We have a problem..." + e);
			return false;
		}
		catch (Exception e) 
		{
			System.out.println("PBEExample1.main() caught exception '" + e +
									 "' with message '" + e.getMessage() + "'.");
			e.printStackTrace();
			return false;
		}
	}
	
	public static boolean UMHLoginVerify(String EncPwd)
	{
		try{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
 		
	 		//nameService = pt.getProperty("PTY_NAMINGSERVICE");
	 		//serverObject = pt.getProperty("PTY_ITPTSERVEROBJECT");
	 		umhInitString= pt.getProperty("PTY_ENCUMHINITSTRING");
	 		salt=pt.getProperty("PTY_ENCUMHSALT");
	 		String iterationCountString = pt.getProperty("PTY_UMHITERATIONCOUNT");
	 		encUMHPw=pt.getProperty("PTY_ENCUMHPW");
	 		
	 		iterationCount = Integer.parseInt(iterationCountString);
	 		
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(umhInitString);
			String decUMHInitString = new String(dec, "UTF8");
			
			System.out.println(decUMHInitString);
			UMHLogin pbe = new UMHLogin( decUMHInitString );
			//System.out.println("(LOGIN) :Generate Key: "+pbe);
			
			String UserID ="umh";	
			String DecPwd = pbe.decrypt(EncPwd);
			
			if(DecPwd.equalsIgnoreCase(encUMHPw)){
				System.out.println(DecPwd);
				return true;	
			}
			else{
				return false;
			}
//			return true;
			
	 		
		}catch(Exception ioe){
			System.out.println("Exception :"+ioe);
			return false;
		}
		
		
	}
	
	
//	byte[] salt = { (byte)0xd4, (byte)0xa3, (byte)0xff, (byte)0x9e, 
//						  (byte)0x12, (byte)0xc7, (byte)0xd0, (byte)0x84 };
	 
	static javax.crypto.Cipher c;
	static PBEParameterSpec paramSpec;
	static javax.crypto.SecretKey passwordKey;

	public UMHLogin(String password) {
		try {
		  		
			paramSpec = new PBEParameterSpec( new sun.misc.BASE64Decoder().decodeBuffer(salt) , iterationCount );
			PBEKeySpec keySpec = new PBEKeySpec( password.toCharArray() );
			javax.crypto.SecretKeyFactory kf = SecretKeyFactory.getInstance("PBEWithMD5AndDES");
			passwordKey = kf.generateSecret( keySpec );
			c = javax.crypto.Cipher.getInstance("PBEWithMD5AndDES");
		 }catch (Exception e) {
			System.out.println("PBEExample1() caught exception '" + e +
								 "' with message '" + e.getMessage() + "'.");
			e.printStackTrace();
		 }
	}

	public static  String encrypt(String str) 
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

	public static String decrypt(String str) throws Exception {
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
}