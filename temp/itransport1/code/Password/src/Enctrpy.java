
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

import org.bouncycastle.util.encoders.Base64;

public class Enctrpy {

	private static final String CHAR_ENCODING_STD = "UTF8";
	private static final String ENCRYPTION_ALGORITHM = "PBEWithMD5AndDES";

	public static void main(String[] args) {
		Enctrpy password = new Enctrpy();
		password.enctrp("ITPT-UMH p20", "SVRQVC1VTUggSW5pdFN0cmluZw==", "SVRQVC1VTUg=");
		password.enctrp("UMH-ITPT p20", "VU1ILUlUUFQgSW5pdFN0cmluZw==","VU1ILUlUUFQ=" );
		
		password.decrpty("sNdSCo5Fufb67VXhKki36w==", "SVRQVC1VTUggSW5pdFN0cmluZw==", "SVRQVC1VTUg=");
		password.decrpty("dbT8++xfQnSNmAw0WAS4sQ==", "VU1ILUlUUFQgSW5pdFN0cmluZw==","VU1ILUlUUFQ=" );
	}

	public void enctrp(String hashPassword, String initalString, String salts) {
		Cipher cipher = null;

		// Encode the string into byte array
		byte[] strBytes;
		try {
			strBytes = hashPassword.getBytes(CHAR_ENCODING_STD);
			System.out.println("what? ");
			PBEParameterSpec _uiParamSpec = new PBEParameterSpec(Base64.decode(salts), 20);
			String uiInitStr = initalString;
			PBEKeySpec uiKeySpec = new PBEKeySpec(uiInitStr.toCharArray());
			SecretKeyFactory uiSecKeyFac = SecretKeyFactory.getInstance(ENCRYPTION_ALGORITHM);
			SecretKey _uiSecretKey = uiSecKeyFac.generateSecret(uiKeySpec);
			cipher = Cipher.getInstance(ENCRYPTION_ALGORITHM);
			cipher.init(Cipher.ENCRYPT_MODE, _uiSecretKey, _uiParamSpec);
			byte[] encStrBytes = cipher.doFinal(strBytes);
			System.out.println(Base64.encode(encStrBytes));
			// Base-64 encode encrypted bytes into string
			String res = String.valueOf(Base64.encode(encStrBytes));
			System.out.println(res);
		//} catch (UnsupportedEncodingException | NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException | InvalidAlgorithmParameterException | IllegalBlockSizeException | BadPaddingException | InvalidKeySpecException e) {
		} catch (Exception e) {

			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void decrpty(String hashPassword, String initalString, String salts) {
		Cipher cipher = null;
		try {
			// Base-64 decode the string into byte array
			byte[] encStrBytes = Base64.decode(hashPassword);
			PBEParameterSpec _uiParamSpec = new PBEParameterSpec(Base64.decode(salts), 20);

			String uiInitStr = initalString;

			PBEKeySpec uiKeySpec = new PBEKeySpec(uiInitStr.toCharArray());

			SecretKeyFactory uiSecKeyFac = SecretKeyFactory.getInstance(ENCRYPTION_ALGORITHM);
			SecretKey _uiSecretKey = uiSecKeyFac.generateSecret(uiKeySpec);
			cipher = Cipher.getInstance(ENCRYPTION_ALGORITHM);
			cipher.init(Cipher.DECRYPT_MODE, _uiSecretKey, _uiParamSpec);
			byte[] decStrBytes = cipher.doFinal(encStrBytes);
			String res = new String(decStrBytes, CHAR_ENCODING_STD);
			System.out.println(res);
		//} catch (UnsupportedEncodingException | NoSuchAlgorithmException | IllegalBlockSizeException | BadPaddingException | InvalidKeySpecException | NoSuchPaddingException | InvalidKeyException | InvalidAlgorithmParameterException e) {
		} catch (Exception e) {

			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
