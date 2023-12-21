package itransport.sms.staging.server.auth;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

import itransport.sms.staging.common.model.data.User;
import itransport.sms.staging.common.security.AsymmetricCryptography;
import itransport.sms.staging.common.security.SecureHash;

public class AuthendicateHelper {
	private static final AsymmetricCryptography clipher = new AsymmetricCryptography();

	private static final AuthendicateHelper instance = new AuthendicateHelper();

	private AuthendicateHelper() {

	}

	public static AuthendicateHelper getInstance() {
		return instance;
	}

	public String toDBPassword(User user, String value) throws InvalidKeyException, IllegalBlockSizeException, BadPaddingException,
			NoSuchAlgorithmException, InvalidKeySpecException {
		//String originalPassword = new String(clipher.decrypt(value, ServerKey.getServerKey()));
		String originalPassword = new String(clipher.decrypt(value, PublicKeyFactory.getPublicKey(user)));
		String submittedPassword = SecureHash.encrypt(originalPassword);
		return submittedPassword;
	}

	public String toOriginalKey(User user, String encryptedByServerKey)
			throws InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
		//String original = new String(clipher.decrypt(encryptedByServerKey, ServerKey.getServerKey()));
		String original = new String(clipher.decrypt(encryptedByServerKey, PublicKeyFactory.getPublicKey(user)));
		return original;
	}
}
