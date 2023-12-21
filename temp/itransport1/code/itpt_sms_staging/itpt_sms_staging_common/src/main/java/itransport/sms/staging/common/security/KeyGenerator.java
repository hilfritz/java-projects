package itransport.sms.staging.common.security;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;

import itransport.sms.staging.common.util.BinaryHelper;

public class KeyGenerator {

	private KeyPairGenerator keyGen;
	private KeyPair pair;
	private PrivateKey privateKey;
	private PublicKey publicKey;

	public KeyGenerator(int keylength) throws NoSuchAlgorithmException, NoSuchProviderException {
		this.keyGen = KeyPairGenerator.getInstance("RSA");
		this.keyGen.initialize(keylength);
	}
	
	public KeyGenerator() throws NoSuchAlgorithmException, NoSuchProviderException{
		this(2048);
	}

	public void createKeys() {
		this.pair = this.keyGen.generateKeyPair();
		this.privateKey = pair.getPrivate();
		this.publicKey = pair.getPublic();
	}

	public PrivateKey getPrivateKey() {
		return this.privateKey;
	}

	public PublicKey getPublicKey() {
		return this.publicKey;
	}

	public static void main(String[] args) {
		KeyGenerator gk;
		try {
			gk = new KeyGenerator(2048);
			gk.createKeys();
			BinaryHelper.writeToFile("./testPublicKey", gk.getPublicKey().getEncoded());
			BinaryHelper.writeToFile("./testPrivateKey", gk.getPrivateKey().getEncoded());
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}

}
