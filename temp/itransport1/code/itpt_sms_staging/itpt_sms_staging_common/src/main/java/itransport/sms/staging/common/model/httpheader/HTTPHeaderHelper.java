package itransport.sms.staging.common.model.httpheader;

import java.security.PrivateKey;
import java.security.PublicKey;

import itransport.sms.staging.common.model.constant.RequestAction;
import itransport.sms.staging.common.security.AsymmetricCryptography;

public class HTTPHeaderHelper {
	private static HTTPHeaderHelper instance = new HTTPHeaderHelper();
	private static AsymmetricCryptography ac = new AsymmetricCryptography();
	private static final String delimiter = "::";

	private HTTPHeaderHelper() {}

	public static HTTPHeaderHelper getInstance() {
		return instance;
	}

	public String encryptHeaderContent(String userPW, RequestAction action, String time, PrivateKey key) {
		String result = "";

		try {
			String authorization = userPW + delimiter + action + delimiter + time;
			String encryption = ac.encrypt(authorization.getBytes(), key);

			result = authorization + delimiter + encryption;

			//System.out.println("result:" + result);
		} catch (Exception e) {
			//System.out.println("encryptHeaderContent: Exception");
		}

		return result;
	}

	public boolean isAuthorized(String encodedHeader, String password, PublicKey key) {
		//System.out.println("encodedHeader:" + encodedHeader);

		String[] strArray = encodedHeader.split(delimiter);

//		System.out.println(strArray[0]);
//		System.out.println(strArray[1]);
//		System.out.println(strArray[2]);
//		System.out.println(strArray[3]);
//
//		System.out.println(strArray.length);

		if (strArray.length != 4) {
			return false;
		}

		try {
			String decodedStr = new String(ac.decrypt(strArray[3], key));
//			System.out.println("decodedStr:" + decodedStr);
			String[] decryptedStrArray = decodedStr.split(delimiter);

//			System.out.println(decryptedStrArray[0]);
//			System.out.println(decryptedStrArray[1]);
//			System.out.println(decryptedStrArray[2]);

			if (decryptedStrArray.length != 3) {
				return false;
			}

			return (strArray[0].compareTo(decryptedStrArray[0]) == 0)
					&& (strArray[1].compareTo(decryptedStrArray[1]) == 0)
					&& (strArray[2].compareTo(decryptedStrArray[2]) == 0);

		} catch (Exception e) {
			System.out.println("isAuthorized: Exception");
		}

		return false;
	}
}
