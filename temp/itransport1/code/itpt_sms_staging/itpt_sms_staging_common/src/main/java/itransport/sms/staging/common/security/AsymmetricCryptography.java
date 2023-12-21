package itransport.sms.staging.common.security;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;

import itransport.sms.staging.common.util.BinaryHelper;

public class AsymmetricCryptography {
	private static final String ALGO = "RSA";
	private Cipher cipher;

	public AsymmetricCryptography() {
		try {
			this.cipher = Cipher.getInstance(ALGO);
		} catch (Exception e) {
			e.printStackTrace();
			this.cipher = null;
		}
	}

	public PrivateKey convertToPrivateKey(byte[] keyBytes) throws NoSuchAlgorithmException, InvalidKeySpecException {
		PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(keyBytes);
		KeyFactory kf = KeyFactory.getInstance(ALGO);
		return kf.generatePrivate(spec);
	}

	public PrivateKey convertToPrivateKey(String encoded) throws NoSuchAlgorithmException, InvalidKeySpecException {
		return convertToPrivateKey(BinaryHelper.encodeToBase64Binary(encoded));
	}

	public PublicKey convertToPublicKey(byte[] keyBytes) throws NoSuchAlgorithmException, InvalidKeySpecException {
		X509EncodedKeySpec spec = new X509EncodedKeySpec(keyBytes);
		KeyFactory kf = KeyFactory.getInstance(ALGO);
		return kf.generatePublic(spec);
	}

	public PublicKey convertToPublicKey(String encoded) throws NoSuchAlgorithmException, InvalidKeySpecException {
		return convertToPublicKey(BinaryHelper.encodeToBase64Binary(encoded));
	}

	public Key getServerKey(String encoded) throws NoSuchAlgorithmException, InvalidKeySpecException {
		return convertToPrivateKey(encoded);
	}

	public Key getClientKey(String encoded) throws NoSuchAlgorithmException, InvalidKeySpecException {
		return convertToPublicKey(encoded);
	}

	public String encrypt(byte[] input, Key key)
			throws InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
		this.cipher.init(Cipher.ENCRYPT_MODE, key);
		return BinaryHelper.binaryToBase64Encode(this.cipher.doFinal(input));
	}

	public byte[] decrypt(String input, Key key)
			throws InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
		this.cipher.init(Cipher.DECRYPT_MODE, key);
		return this.cipher.doFinal(BinaryHelper.encodeToBase64Binary(input));
	}

	public static void main(String[] args) throws Exception {
		AsymmetricCryptography ac = new AsymmetricCryptography();

		byte[] privateKeyContent = BinaryHelper.readFromFile("./testPrivateKey");
		byte[] publicKeyContent = BinaryHelper.readFromFile("./testPublicKey");
		PrivateKey pvtk = ac.convertToPrivateKey(privateKeyContent);
		PublicKey pubk = ac.convertToPublicKey(publicKeyContent);

		String testText = "This is awasome!";

		System.out.println("original: " + testText);
		System.out.println("pubk -> pvtk :" + new String(ac.decrypt(ac.encrypt(testText.getBytes(), pubk), pvtk)));
		System.out.println("pvtk -> pubk :" + new String(ac.decrypt(ac.encrypt(testText.getBytes(), pvtk), pubk)));
	}
}
