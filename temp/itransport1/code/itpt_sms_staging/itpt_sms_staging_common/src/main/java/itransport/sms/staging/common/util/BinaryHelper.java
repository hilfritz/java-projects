package itransport.sms.staging.common.util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;

import org.apache.commons.codec.binary.Base64;

public class BinaryHelper {
	
	public static String binaryToBase64Encode(byte[] binary){
		return Base64.encodeBase64String(binary);
	}
	
	public static byte[] encodeToBase64Binary(String encode){
		return Base64.decodeBase64(encode);
	}
	
	public static String binaryToHex(byte[] binary){
		StringBuilder sb = new StringBuilder();
	    for (byte b : binary) {
	        sb.append(String.format("%02X", b));
	    }
	    return sb.toString();
	}
	
	public static byte[] hexToBinary(String s){
		int len = s.length();
	    byte[] data = new byte[len / 2];
	    for (int i = 0; i < len; i += 2) {
	        data[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) << 4)
	                             + Character.digit(s.charAt(i+1), 16));
	    }
	    return data;
	}

	public static void writeToFile(String path, byte[] content) throws IOException {
		File f = new File(path);
		f.getParentFile().mkdirs();

		FileOutputStream fos = new FileOutputStream(f);
		fos.write(binaryToBase64Encode(content).getBytes());
		fos.flush();
		fos.close();
	}
	
	public static byte[] readFromFile(String path) throws IOException{
		String recodedKey = new String(Files.readAllBytes(new File(path).toPath()));
		byte[] keyBytes = encodeToBase64Binary(recodedKey);
		return keyBytes;
	}
}
