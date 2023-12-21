package itransport.sms.staging.server.util;

import java.io.IOException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import itransport.sms.staging.common.util.BinaryHelper;

public class ItptEncoder {
	private static final Logger logger = LoggerFactory.getLogger(ItptEncoder.class);
	private PBEParameterSpec paramSpec = null;
	private SecretKey passwordKey = null;
	private Cipher cipher = null;
	private final String utf8Format = "UTF8";

	public ItptEncoder() {
		this(new byte[] { -44, -93, -1, -98, 18, -57, -48, -124 }, "iTransport", 20);
	}

	public ItptEncoder(byte salt[], String password, int iterationCnt) {
		try {
			paramSpec = new PBEParameterSpec(salt, iterationCnt);
			SecretKeyFactory secKeyFact = SecretKeyFactory.getInstance("PBEWithMD5AndDES");
			PBEKeySpec keySpec = new PBEKeySpec(password.toCharArray());
			passwordKey = secKeyFact.generateSecret(keySpec);
			cipher = Cipher.getInstance("PBEWithMD5AndDES");
		} catch (Exception e) {
			logger.error("JCE exception : ", e);
		}
	}

	public ItptEncoder(String salt, int iterationCnt, String initString) {
		paramSpec = null;
		passwordKey = null;
		cipher = null;
		try {
			byte saltBytes[] = salt.getBytes("UTF8");
			paramSpec = new PBEParameterSpec(saltBytes, iterationCnt);
			String s = BinaryHelper.binaryToBase64Encode(initString.getBytes("UTF8"));
			PBEKeySpec keySpec = new PBEKeySpec(s.toCharArray());
			SecretKeyFactory secKeyFact = SecretKeyFactory.getInstance("PBEWithMD5AndDES");
			passwordKey = secKeyFact.generateSecret(keySpec);
			cipher = Cipher.getInstance("PBEWithMD5AndDES");
		} catch (Exception e) {
			logger.error("JCE exception : ", e);
		}
	}

	public final String decode(final String str) throws Exception {
		cipher.init(2, passwordKey, paramSpec);
		try {
			final byte[] dec = BinaryHelper.encodeToBase64Binary(str);
			final byte[] utf8 = this.cipher.doFinal(dec);
			final String strUTF = new String(utf8, utf8Format);
			return strUTF;
		} catch (final BadPaddingException e1) {
			logger.error("String Decoder BadPaddingException: ", e1);
		} catch (final IllegalBlockSizeException e2) {
			logger.error("String Decoder IllegalBlockSizeException: ", e2);
		} catch (final IOException ioexception) {
			logger.error("String Decoder IOException: ", ioexception);
		}
		return null;
	}

	public final String encode(final String str) throws Exception {
		this.cipher.init(1, this.passwordKey, this.paramSpec);
		try {
			final byte[] utf8 = str.getBytes(utf8Format);
			final byte[] enc = this.cipher.doFinal(utf8);
			final String strBase = BinaryHelper.binaryToBase64Encode(enc);
			return strBase;
		} catch (final BadPaddingException e1) {
			logger.error("String encoder BadPaddingException: " + e1.getMessage());
		} catch (final IllegalBlockSizeException e2) {
			logger.error("String encoder IllegalBlockSizeException: " + e2.getMessage());
		} catch (final IOException ioexception) {
			logger.error("String encoder IOException: " + ioexception.getMessage());
		}
		return null;
	}

//	public static void main(String[] args) {
//		try {
//			ItptEncoder e2 = new ItptEncoder();
//			
//			String testStr = "akt008$$";
//			String encodedStr = e2.encode(testStr);
//			System.out.println(encodedStr);
//			System.out.println(e2.decode(encodedStr));
//			System.out.println(e2.encode(e2.decode(encodedStr)));
//			
//		} catch (Exception e) {
//			logger.error("Exception: ", e);
//		}
//	}

}
