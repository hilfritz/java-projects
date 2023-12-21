package itransport.sms.staging.common.security;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import itransport.sms.staging.common.util.BinaryHelper;

public class SecureHash {
	private static final String ALGO = "PBKDF2WithHmacSHA1";

	public static String encrypt(String secret) throws NoSuchAlgorithmException, InvalidKeySpecException {

		int iterations = 1000;
		char[] chars = secret.toCharArray();
		byte[] salt = SaltSetting.getGeneralSalt();
		int keyLength = 40*4;

		PBEKeySpec spec = new PBEKeySpec(chars, salt, iterations, keyLength);
		SecretKeyFactory skf = SecretKeyFactory.getInstance(ALGO);
		byte[] hash = skf.generateSecret(spec).getEncoded();
		return BinaryHelper.binaryToHex(hash);
	}
	
	public static void main(String[] args) throws NoSuchAlgorithmException, InvalidKeySpecException{
		String testing = "Password1";
		System.out.println(encrypt(testing));
	}
}
