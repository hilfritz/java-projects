package itransport.oim.oie.util;

import java.security.Security;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

import org.apache.log4j.Logger;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/**
 / * Title:        Java Crypto Utilities
 * Description:  This class it for password encryption/decryption
 * Copyright:    Copyright (c) 2004
 * Company:      CET
 * @author Ye Lei
 * @version 1.0
 */

//import java.security.Security;
import itransport.utils.ItptEncoder;

public class JCU {
	private static Logger log = Logger.getLogger(JCU.class);

	private final byte[] salt = { (byte) 0xd4, (byte) 0xa3, (byte) 0xff, (byte) 0x9e, (byte) 0x12, (byte) 0xc7,
			(byte) 0xd0, (byte) 0x84 };

	public JCU() {
		final String password = "iTransport";
		Security.addProvider(new BouncyCastleProvider());
		// Security.addProvider(new com.sun.crypto.provider.SunJCE());
		try {
			new PBEParameterSpec(salt, 20);
			final PBEKeySpec keySpec = new PBEKeySpec(password.toCharArray());
			final SecretKeyFactory kf = SecretKeyFactory.getInstance("PBEWithMD5AndDES");
			kf.generateSecret(keySpec);
			Cipher.getInstance("PBEWithMD5AndDES");
		} catch (final Exception e) {
			log.error(e);
		}
	}

	public String encrypt(final String str) throws Exception {
		ItptEncoder encoder = new ItptEncoder();
		String s = encoder.encode(str);
		return s;
		/*
		 * c.init(Cipher.ENCRYPT_MODE, passwordKey, paramSpec); try { // Encode the
		 * string into bytes using utf-8 byte[] utf8 = str.getBytes("UTF8"); // Encrypt
		 * byte[] enc = c.doFinal(utf8); // Encode bytes to base64 to get a string
		 * return new sun.misc.BASE64Encoder().encode(enc); } catch
		 * (javax.crypto.BadPaddingException e) { } catch (IllegalBlockSizeException e)
		 * { } catch (java.io.IOException e) {} return null;
		 */
	}

	public String decrypt(final String str) throws Exception {
		ItptEncoder encoder = new ItptEncoder();
		String s = encoder.decode(str);
		return s;
		/*
		 * c.init(Cipher.DECRYPT_MODE, passwordKey, paramSpec); try { // Decode base64
		 * to get bytes byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(str); //
		 * Decrypt byte[] utf8 = c.doFinal(dec); // Decode using utf-8 return new
		 * String(utf8, "UTF8"); } catch (javax.crypto.BadPaddingException e) { throw e;
		 * } catch (IllegalBlockSizeException e) { throw e; } catch (java.io.IOException
		 * e) { throw e; }
		 */
	}
}
