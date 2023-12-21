package unit.test;

import ste.umh.crypt.AESCrypt;

public class EncryptTest {
	public static void main(String[] args) {

		try {
			System.out.println(AESCrypt.encrypt("motion123$$", "P@$$w0rd"));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
