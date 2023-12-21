package itransport.utils;

import java.io.File;
import java.io.FileReader;
import java.util.Scanner;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.log4j.Logger;
import org.bouncycastle.util.encoders.Base64;

public class ItptAesEncoder {

	private static final Logger log = Logger.getLogger(ItptAesEncoder.class);

	private static final String UTF8 = "UTF8";
	private static final String KEY = "iTran$p0rt-RP147";

	private Cipher encryptCipher = null;
	private Cipher decryptCipher = null;

	public ItptAesEncoder() {
		try {
			SecretKeySpec key = new SecretKeySpec(KEY.getBytes(), "AES");
			IvParameterSpec keySpec = new IvParameterSpec(KEY.getBytes(UTF8));

			decryptCipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
			decryptCipher.init(Cipher.DECRYPT_MODE, key, keySpec);

			encryptCipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
			encryptCipher.init(Cipher.ENCRYPT_MODE, key, keySpec);

		} catch (Exception ex) {
			log.error("Error in ItptAesEncoder", ex);
		}
	}

	public String encrypt(String plainText) {
		byte[] encrypted;
		try {
			encrypted = encryptCipher.doFinal(plainText.getBytes("UTF-8"));
			return new String(Base64.encode(encrypted), UTF8);
		} catch (Exception ex) {
			log.error("Error in encrypt", ex);
		}

		return null;
	}

	public String decrypt(String cipherText) {
		byte[] decrypted;
		try {
			decrypted = decryptCipher.doFinal(Base64.decode(cipherText));
			return new String(decrypted, UTF8);
		} catch (Exception ex) {
			log.error("Error in decrypt", ex);
		}

		return null;
	}

	
	public static void processArgs(String tag, String[] args, String filename) throws Exception{
		if (!StringUtil.isNullOrEmpty(args) && args.length==1) {
        	System.out.println(tag+": starting");	
        	String currentDir = System.getProperty("user.dir");
            System.out.println(tag+": Current Dir"+currentDir);
            File passwordProperties = new File(currentDir,filename);
        	String passwordPropertiesAbsolutePath = passwordProperties.getAbsolutePath();
        	System.out.println(tag+": Properties file path "+passwordPropertiesAbsolutePath);
            String value = null;
        	if (passwordProperties!=null && passwordProperties.exists()) {
            	Scanner in = new Scanner(new FileReader(passwordPropertiesAbsolutePath));
            	value = in.next();
            	value = value.trim();
            }
        	String modeStr = args[0];
        	int mode = Integer.valueOf(modeStr);
        	
        	boolean validMode = mode==1 || mode==2;
        	if (!validMode) {
        		System.out.println(tag+": Mode argument index[0] INVALID");	
        	}
        	boolean validValue = !StringUtil.isNullOrEmpty(value);
        	if (!validValue) {
        		System.out.println(tag+": Password argument index[1] INVALID");
        	}
            
        	if (validMode==true && validValue==true) {
        		
        		ItptAesEncoder encoder = new ItptAesEncoder();
        		String retVal = null;
        		if (mode==1) {//MODE = 1 ENCRYPT
        			try {
        				retVal = "encoded/encrypted value: "+ encoder.encrypt(value);
        			}catch(Exception e) {
        				e.printStackTrace();
        			}
        		}else if (mode==2) {//MODE = 2 DECRYPT
        			try {
        				retVal = "decoded/decrypted value: "+ encoder.decrypt(value);
        			}catch(Exception e) {
        				e.printStackTrace();
        			}
        		}
        		System.out.println(tag+": input: "+value);
        		System.out.println(tag+": output: "+retVal);
        	}
        	
        }
	}
	
	public static void main(String[] args) throws Exception {
		processArgs("itpt_common:ItptAesEncoder.java",args, "itpt-aes-password.properties");
		/*
		ItptAesEncoder it = new ItptAesEncoder();
		System.out.println("Text: " + "itpt");
		System.out.println("Encrypt: " + it.encrypt("itpt"));
		System.out.println("Decrypt: " + it.decrypt(it.encrypt("itpt")));
		ItptAesEncoder e3 = new ItptAesEncoder();
		String erpPassword2022 = "LTAitms#032022";
        String erpPassword2022Encoded = e3.encrypt("LTAitms#032022");
        String erpPassword2022Decoded = e3.decrypt(erpPassword2022Encoded);
        System.out.println("erppassword2: normal: "+erpPassword2022);
        System.out.println("erppassword2: encode: LTAitms#032022: result: "+erpPassword2022Encoded);
        System.out.println("erppassword2: decode: LTAitms#032022: result: "+erpPassword2022Decoded);

        ItptAesEncoder e4 = new ItptAesEncoder();  
        String stInterfacePassword = "qYT9KHL/37m/0PinPCazSwdH9Qo=";	//from stintf.properties
		System.out.println("2022/05/12 - stintf.properties [key: STIntfPassword]: "+stInterfacePassword);
		String stInterfacePasswordDecoded = e4.decrypt(stInterfacePassword);
		System.out.println("2022/05/12 - stintf.properties [key: STIntfPassword] [decoded]: "+stInterfacePasswordDecoded);
        */
	}
}
