package itransport.sms.staging.common.security;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

import itransport.sms.staging.common.util.BinaryHelper;

public class SaltSetting {
	public static final String GENERAL_SALT = "vu+890PvUVmn4RXVD9nqNA==";

	public static byte[] getNewSalt() throws NoSuchAlgorithmException {
		SecureRandom sr = SecureRandom.getInstance("SHA1PRNG");
		byte[] salt = new byte[16];
		sr.nextBytes(salt);
		return salt;
	}
	
	public static byte[] getGeneralSalt(){
		return BinaryHelper.encodeToBase64Binary(GENERAL_SALT);
	}

	public static void main(String[] args) throws NoSuchAlgorithmException {
		System.out.println(BinaryHelper.binaryToBase64Encode(getNewSalt()));
	}
}
