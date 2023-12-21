package itransport.tpeg.utils;

import org.apache.log4j.Logger;

public class PasswordUtil {
	private static final Logger	log		= Logger.getLogger(PasswordUtil.class);
	private static final byte	SHIFT	= 60;
	private static final byte	MODE	= 120;

	/**
	 * Encrypt the text
	 * 
	 * @param value
	 *            Text to encrypt
	 * @return
	 */
	public static String encrypt(String value) {
		String ret = "";
		char abc = ' ';
		try {
			byte[] mCode = value.getBytes();
			for (int i = 0; i < mCode.length; i++) {
				mCode[i] = (byte) ((mCode[i] + SHIFT) % MODE);
				abc = (char) mCode[i];
				ret = ret + abc;
			}
			ret = "9(&1" + ret + "==";
		} catch (Exception e) {
			log.error("Error in encrypting: " + value, e);
			ret = null;
		}
		return ret;
	}

	/**
	 * Decrypt the text
	 * 
	 * @param value
	 *            Text to decrypt
	 * @return
	 */
	public static String decrypt(String value) {
		String ret = "";
		char abc = ' ';

		try {
			value = value.substring(4);
			value = value.substring(0, value.length() - 2);
			byte[] mCode = value.getBytes();
			for (int i = 0; i < mCode.length; i++) {
				mCode[i] = (byte) ((mCode[i] + SHIFT) % MODE);
				abc = (char) mCode[i];
				ret = ret + abc;
			}
		} catch (Exception e) {
			log.error("Error in dencrypting: " + value, e);
			ret = null;
		}
		return ret;
	}

	public static void main(String[] args) {

		if (args.length == 2) {
			if ("encrypt".equals(args[0])) {
				log.info("After encrypt: " + encrypt(args[1]));
				return;
			} else if ("decrypt".equals(args[0])) {
				System.out.println(decrypt(args[1]));
				log.info("After decrypt: " + decrypt(args[1]));
				return;
			}
		}

		log.info("To encrypt, pass the parameter as: encrypt PasswordToEncrypt");
		log.info("To decrypt, pass the parameter as: decrypt PasswordToDecrypt");
	}
}
