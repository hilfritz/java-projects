package umh.common.encrypt;

import java.security.Security;
import java.security.spec.AlgorithmParameterSpec;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.common.util.UMHUtil;

/**
 * See http://download.oracle.com/javase/1.4.2/docs/api/javax/crypto/CipherSpi.html
 * @author suharman.djaja
 *
 */
public class DESEncryptorPKCS extends DESEncryptorBase implements DESEncrypt 
{
	private static Log logger = LogFactory.getLog(DESEncryptorPKCS.class);

	private static Cipher ecipher = null; 
	private static Cipher dcipher = null; 

	// 8-byte Salt 
	private String salt = "whatthat"; 

	// Iteration count 
	int iterationCount = 19; 

	private void init(String passPhrase)
	{
		try 
		{ 
			Security.addProvider(new com.sun.crypto.provider.SunJCE());

			// Create the key 
			DESKeySpec keySpec = new DESKeySpec(passPhrase.getBytes("UTF-8")); 
			SecretKey key = SecretKeyFactory.getInstance("DES").generateSecret(keySpec); 

			ecipher = Cipher.getInstance("DES/CBC/PKCS5Padding"); 
			dcipher = Cipher.getInstance("DES/CBC/PKCS5Padding"); 

			// Prepare the parameter to the ciphers 
			AlgorithmParameterSpec paramSpec = new IvParameterSpec(salt.getBytes("UTF-8"));

			// Create the ciphers 
			ecipher.init(Cipher.ENCRYPT_MODE, key, paramSpec); 
			dcipher.init(Cipher.DECRYPT_MODE, key, paramSpec); 
		} 
		catch (Exception e)
		{
           	String stacktrace = UMHUtil.getStackTrace(e);
           	logger.error("Encountered exception = " + stacktrace);
		}
	}

	public String encrypt(String text) 
	{
		return encrypt(text, "");
	}
	
	public String encrypt(String text, String passPhrase) 
	{
		if (passPhrase == null)
		{
			return null;
		}

		try 
		{
			init(passPhrase);

			// Encode the string into bytes using utf-8 
			byte[] utf8 = text.getBytes("UTF8"); 
			// Encrypt 
			byte[] enc = ecipher.doFinal(utf8); 
			// Encode bytes to base64 to get a string 
			//return new sun.misc.BASE64Encoder().encode(enc);
			return new String(Base64.encodeBase64(enc));
		} 
		catch (Exception e)
		{
           	String stacktrace = UMHUtil.getStackTrace(e);
           	logger.error("Encountered exception = " + stacktrace);
		}

		return null;
	}

	public String decrypt(String text) 
	{
		return decrypt(text, "");
	}

	public String decrypt(String text, String passPhrase) 
	{
		//System.out.println(passPhrase);

		if (passPhrase == null)
		{
			return null;
		}
		
		try 
		{ 
			init(passPhrase);

			// Decode base64 to get bytes 
			//byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(text);
			byte[] dec = Base64.decodeBase64(text.getBytes()); 
			//System.out.println("BBB = "+ new String(dec));

			//System.out.println("CCC = "+ dcipher);

			// Decrypt 
			byte[] utf8 = dcipher.doFinal(dec); 

			// Decode using utf-8 
			return new String(utf8, "UTF8"); 
		} 
		catch (Exception e)
		{
           	String stacktrace = UMHUtil.getStackTrace(e);
           	logger.error("Encountered exception = " + stacktrace);
		}

		return null;
	}
}
