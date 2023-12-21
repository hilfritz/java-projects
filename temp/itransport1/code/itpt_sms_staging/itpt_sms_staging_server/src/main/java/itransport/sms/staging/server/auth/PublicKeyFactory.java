package itransport.sms.staging.server.auth;

import java.security.PublicKey;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import itransport.sms.staging.common.model.data.User;
import itransport.sms.staging.common.security.AsymmetricCryptography;

public class PublicKeyFactory {
	private final static Logger logger = LoggerFactory.getLogger(PublicKeyFactory.class);
	private static final ConcurrentHashMap<String, PublicKey> keyMap = new ConcurrentHashMap<String, PublicKey>();
	private static AsymmetricCryptography ac = new AsymmetricCryptography();

	public static PublicKey getPublicKey(User user) {
		PublicKey key = keyMap.get(user.getUser_Name());

		if (key == null) {
			try {
				key = ac.convertToPublicKey(user.getPublicKey());
			} catch (Exception e) {
				logger.error("Exception when get user's public key: ", e);
			}

			keyMap.put(user.getUser_Name(), key);
		}

		return key;
	}

	public static void updatePublicKey(String userName, String keyValue) {
		try {
			keyMap.put(userName, ac.convertToPublicKey(keyValue));
		} catch (Exception e) {
			logger.error("Exception when update user's public key: ", e);
		}
	}
}
