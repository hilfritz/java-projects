package itpt.dissem.pub.client.util;

public class PasswordProcess {
	private static byte shift = 60;
	private static byte mode = 120;

	public PasswordProcess() {
	}

	public static String encrypt(String value) {
		String ret = "";
		char abc = ' ';

		try {
			byte mCode[] = value.getBytes();
			for (int i = 0; i < mCode.length; i++) {
				mCode[i] = (byte) ((mCode[i] + shift) % mode);
				abc = (char) mCode[i];
				ret = String.valueOf(ret) + String.valueOf(abc);
			}

			ret = String.valueOf(String.valueOf((new StringBuffer("9(&1"))
					.append(ret).append("==")));
		} catch (Exception e) {
			ret = null;
		}
		return ret;
	}

	public static String decrypt(String value) {
		String ret = "";
		char abc = ' ';

		try {
			value = value.substring(4);
			value = value.substring(0, value.length() - 2);
			byte mCode[] = value.getBytes();
			for (int i = 0; i < mCode.length; i++) {
				mCode[i] = (byte) ((mCode[i] + shift) % mode);
				abc = (char) mCode[i];
				ret = String.valueOf(ret) + String.valueOf(abc);
			}

		} catch (Exception e) {
			ret = null;
		}
		return ret;
	}

	public static void main(String[] args) {
		String password = "9(&1-i848`lo==";
		String passwordEnc = "9(&1-i848`lo==";
		String passwordDec = decrypt(passwordEnc);
		System.out.println("Plain Text : ".concat(String.valueOf(String
				.valueOf(password))));
		System.out.println("Encrypted : ".concat(String.valueOf(String
				.valueOf(passwordEnc))));
		System.out.println("Decrypted : ".concat(String.valueOf(String
				.valueOf(passwordDec))));

	}

}
