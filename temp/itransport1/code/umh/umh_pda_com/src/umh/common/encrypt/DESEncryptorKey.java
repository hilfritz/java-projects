package umh.common.encrypt;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.apache.commons.codec.binary.Base64;

public class DESEncryptorKey extends DESEncryptorBase implements DESEncrypt 
{
	private static Cipher ecipher = null; 
	private static Cipher dcipher = null; 

	private void init(SecretKey key)
	{
		try { 
			ecipher = Cipher.getInstance("DES"); 
			dcipher = Cipher.getInstance("DES");

			ecipher.init(Cipher.ENCRYPT_MODE, key); 
			dcipher.init(Cipher.DECRYPT_MODE, key); 
		} 
		catch (javax.crypto.NoSuchPaddingException e) { } 
		catch (java.security.NoSuchAlgorithmException e) { } 
		catch (java.security.InvalidKeyException e) { } 
	}

	public String decrypt(String text) 
	{
		try 
		{
			SecretKey key = KeyGenerator.getInstance("DES").generateKey(); 
			init(key);

			// Decode base64 to get bytes 
			//byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(text); 
			byte[] dec = Base64.decodeBase64(text.getBytes()); 
			// Decrypt 
			byte[] utf8 = dcipher.doFinal(dec); 
			// Decode using utf-8 
			return new String(utf8, "UTF8"); 
		}
		catch (NoSuchAlgorithmException nos) {}
		catch (javax.crypto.BadPaddingException e) { } 
		catch (IllegalBlockSizeException e) { } 
		catch (UnsupportedEncodingException e) { } 
		//catch (java.io.IOException e) { } 
		
		return null; 
	}

	public String decrypt(String text, String passPhrase) 
	{
		return decrypt(text);
	}

	public String encrypt(String text) 
	{
		try 
		{
			SecretKey key = KeyGenerator.getInstance("DES").generateKey(); 
			init(key);

			// Encode the string into bytes using utf-8 
			byte[] utf8 = text.getBytes("UTF8"); 
			// Encrypt 
			byte[] enc = ecipher.doFinal(utf8); 
			// Encode bytes to base64 to get a string 
			//return new sun.misc.BASE64Encoder().encode(enc);
			return new String(Base64.encodeBase64(enc));
		} 
		catch (NoSuchAlgorithmException nos) {}
		catch (javax.crypto.BadPaddingException e) { } 
		catch (IllegalBlockSizeException e) { } 
		catch (UnsupportedEncodingException e) { } 
		
		return null; 
	}

	public String encrypt(String text, String passPhrase) 
	{
		return encrypt(text);
	}
	
}
