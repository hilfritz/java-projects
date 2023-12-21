package itransport.sms.staging.client.util;

import java.security.PrivateKey;

import itransport.sms.staging.common.security.AsymmetricCryptography;

public class PrivateKeyProvider {
	private static AsymmetricCryptography ac = new AsymmetricCryptography();
	private static PrivateKey key = null;

	public static PrivateKey getPrivateKey(String keyValue) {
		if (key == null) {
			//System.out.println("Key is null, need to convert it");
			
			try {
				key = ac.convertToPrivateKey(keyValue);
			} catch (Exception e) {}
		} else {
			//System.out.println("private key is not null, return");
		}

		return key;
	}
	
	public static void resetPrivateKey() {
		key = null;
	}
}
