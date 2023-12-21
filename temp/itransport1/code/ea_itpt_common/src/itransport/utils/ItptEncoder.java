package itransport.utils;

import java.io.IOException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.bouncycastle.util.encoders.Base64;

public class ItptEncoder {

	private static final Log LOG = LogFactory.getLog(ItptEncoder.class);
	private final String password = "iTransport";
	private final byte[] salt = { -44, -93, -1, -98, 18, -57, -48, -124 };
	private final PBEParameterSpec paramSpec = new PBEParameterSpec(salt, 20);
	private final PBEKeySpec keySpec = new PBEKeySpec(password.toCharArray());
	private SecretKey passwordKey = null;
	private Cipher cipher = null;
	private final String utf8Format = "UTF8";

	public ItptEncoder() {

		try {

			final SecretKeyFactory secKeyFact = SecretKeyFactory.getInstance("PBEWithMD5AndDES");
			passwordKey = secKeyFact.generateSecret(keySpec);
			this.cipher = Cipher.getInstance("PBEWithMD5AndDES");
		} catch (final Exception e) {
			LOG.error("JCE exception : " + e.getMessage(), e);
		}
	}

	public final String decode(final String str) throws Exception {
		cipher.init(2, passwordKey, paramSpec);
		try {
			final byte[] dec = Base64.decode(str);
			final byte[] utf8 = this.cipher.doFinal(dec);
			final String strUTF = new String(utf8, utf8Format);
			return strUTF;
		} catch (final BadPaddingException e1) {
			LOG.error("String Decoder BadPaddingException: " + e1.getMessage());
		} catch (final IllegalBlockSizeException e2) {
			LOG.error("String Decoder IllegalBlockSizeException: " + e2.getMessage());
		} catch (final IOException ioexception) {
			LOG.error("String Decoder IOException: " + ioexception.getMessage());
		}
		return null;
	}

	public final String encode(final String str) throws Exception {
		this.cipher.init(1, this.passwordKey, this.paramSpec);
		try {
			final byte[] utf8 = str.getBytes(utf8Format);
			final byte[] enc = this.cipher.doFinal(utf8);
			final String strBase = new String(Base64.encode(enc), utf8Format);
			return strBase;
		} catch (final BadPaddingException e1) {
			LOG.error("String encoder BadPaddingException: " + e1.getMessage());
		} catch (final IllegalBlockSizeException e2) {
			LOG.error("String encoder IllegalBlockSizeException: " + e2.getMessage());
		} catch (final IOException ioexception) {
			LOG.error("String encoder IOException: " + ioexception.getMessage());
		}
		return null;
	}

	public static void main(final String[] args) throws Exception {
		ItptEncoder encoder = new ItptEncoder();
		String theEncode;
		String theDecoder; 
		theEncode = encoder.encode("DBO");
		theDecoder = encoder.decode("7VD0Ssu3ZLsIHVE3VQpqnWal0VF0LRdP");
		LOG.info("The encoded string is " + theEncode);
		LOG.info("The decoded string is "+theDecoder);
		
		System.out.println("The encoded string is " + theEncode);
		System.out.println("The decoded string is "+theDecoder);
		
		
		
		
		
		String stInterfacePassword = "qYT9KHL/37m/0PinPCazSwdH9Qo=";	//from stintf.properties
		System.out.println("2022/05/12 - stintf.properties [key: STIntfPassword]: "+stInterfacePassword);
		String stInterfacePasswordDecoded = encoder.decode(stInterfacePassword);
		System.out.println("2022/05/12 - stintf.properties [key: STIntfPassword] [decoded]: "+stInterfacePasswordDecoded);
		
		/*
		if (stInterfacePasswordDecoded!=null) {
			String stInterfacePasswordEncoded = encoder.encode(stInterfacePasswordDecoded);	//original
			System.out.println("2022/05/12 - stintf.properties [key: STIntfPassword] [encoded]: "+encoder.encode(stInterfacePassword));
		}
		*/
		
		/*
		
		String stInterfacePassword = "52VUmGv_G@6zbJ!";	//from stintf.properties
		System.out.println("2022/05/12 - stintf.properties [key: STIntfPassword]: "+stInterfacePassword);
		String stInterfacePasswordEncoded = encoder.encode(stInterfacePassword);	
		System.out.println("2022/05/12 - stintf.properties [key: STIntfPassword] [encoded]: "+stInterfacePasswordEncoded);
		String stInterfacePasswordDecoded = encoder.decode(stInterfacePasswordEncoded);
		System.out.println("2022/05/12 - stintf.properties [key: STIntfPassword] [decoded]: "+stInterfacePasswordDecoded);
		*/
		
		
		
	}

}
