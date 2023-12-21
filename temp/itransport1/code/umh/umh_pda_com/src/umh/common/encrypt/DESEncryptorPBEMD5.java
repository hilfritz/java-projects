package umh.common.encrypt;

import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.KeySpec;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.common.util.UMHUtil;

public class DESEncryptorPBEMD5 extends DESEncryptorBase implements DESEncrypt
{
	private static Log logger = LogFactory.getLog(DESEncryptorPBEMD5.class);

	private static Cipher ecipher = null; 
	private static Cipher dcipher = null; 

	// 8-byte Salt 
	private byte[] salt = {1, 2, 3, 4, 5, 6, 7, 8}; 

	// Iteration count 
	int iterationCount = 103; 

	private void init(String passPhrase)
	{
		try 
		{ 
			// Create the key 
			KeySpec keySpec = new PBEKeySpec(passPhrase.toCharArray()); 
			SecretKey key = SecretKeyFactory.getInstance("PBEWithMD5AndDES").generateSecret(keySpec); 
			ecipher = Cipher.getInstance(key.getAlgorithm()); 
			dcipher = Cipher.getInstance(key.getAlgorithm());

			// Prepare the parameter to the ciphers 
			AlgorithmParameterSpec paramSpec = new PBEParameterSpec(salt, iterationCount); 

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
