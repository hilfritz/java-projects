package itransport.utils;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

import org.apache.log4j.Logger;
import org.bouncycastle.util.encoders.Base64;
/**
 * Log usage:
 * - 20220323 - used for ERP DB password annual reset
 * @author hcamallere
 * 
 */
public class ItptEncoder {

	private static final Logger LOG = Logger.getLogger(ItptEncoder.class);
	private PBEParameterSpec paramSpec = null;
	private SecretKey passwordKey = null;
	private Cipher cipher = null;
	private final String utf8Format = "UTF8";

	public ItptEncoder() {
		this(new byte[] { -44, -93, -1, -98, 18, -57, -48, -124 }, "iTransport", 20);
	}

	public ItptEncoder(byte salt[], String password, int iterationCnt) {
		try {
			paramSpec = new PBEParameterSpec(salt, iterationCnt);
			SecretKeyFactory secKeyFact = SecretKeyFactory.getInstance("PBEWithMD5AndDES");
			PBEKeySpec keySpec = new PBEKeySpec(password.toCharArray());
			passwordKey = secKeyFact.generateSecret(keySpec);
			cipher = Cipher.getInstance("PBEWithMD5AndDES");
		} catch (Exception e) {
			LOG.error("JCE exception : ", e);
		}
	}

	public ItptEncoder(String salt, int iterationCnt, String initString) {
		paramSpec = null;
		passwordKey = null;
		cipher = null;
		try {
			byte saltBytes[] = salt.getBytes("UTF8");
			paramSpec = new PBEParameterSpec(saltBytes, iterationCnt);
			String s = new String(Base64.encode(initString.getBytes("UTF8")), "UTF8");
			PBEKeySpec keySpec = new PBEKeySpec(s.toCharArray());
			SecretKeyFactory secKeyFact = SecretKeyFactory.getInstance("PBEWithMD5AndDES");
			passwordKey = secKeyFact.generateSecret(keySpec);
			cipher = Cipher.getInstance("PBEWithMD5AndDES");
		} catch (Exception e) {
			LOG.error("JCE exception : ", e);
		}
	}

	public final String decode(final String str) throws Exception {
		cipher.init(2, passwordKey, paramSpec);
		try {
			final byte[] dec = Base64.decode(str);
			final byte[] utf8 = this.cipher.doFinal(dec);
			final String strUTF = new String(utf8, utf8Format);
			return strUTF;
		} catch (final BadPaddingException e1) {
			LOG.error("String Decoder BadPaddingException: ", e1);
		} catch (final IllegalBlockSizeException e2) {
			LOG.error("String Decoder IllegalBlockSizeException: ", e2);
		} catch (final IOException ioexception) {
			LOG.error("String Decoder IOException: ", ioexception);
		}
		return null;
	}

	public final String encode(final String str) throws Exception {
		this.cipher.init(1, this.passwordKey, this.paramSpec);
		try {
			final byte[] utf8 = str.getBytes(utf8Format);
			final byte[] enc = this.cipher.doFinal(utf8);
			final String strBase = new String(Base64.encode(enc), utf8Format);
			return strBase;
		} catch (final BadPaddingException e1) {
			LOG.error("String encoder BadPaddingException: " + e1.getMessage());
		} catch (final IllegalBlockSizeException e2) {
			LOG.error("String encoder IllegalBlockSizeException: " + e2.getMessage());
		} catch (final IOException ioexception) {
			LOG.error("String encoder IOException: " + ioexception.getMessage());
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
        		ItptEncoder encoder = new ItptEncoder();
        		String retVal = null;
        		if (mode==1) {//MODE = 1 ENCRYPT
        			try {
        				retVal = "encoded/encrypted value: "+ encoder.encode(value);
        			}catch(Exception e) {
        				e.printStackTrace();
        			}
        		}else if (mode==2) {//MODE = 2 DECRYPT
        			try {
        				retVal = "decoded/decrypted value: "+ encoder.decode(value);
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
        byte[] salt = { (byte) 0xd4, (byte) 0xa3, (byte) 0xff, (byte) 0x9e, (byte) 0x12, (byte) 0xc7, (byte) 0xd0,
                (byte) 0x84 };
        
        processArgs("itpt_common:ItptEncoder.java", args, "itpt-password.properties");
        /*
        ItptEncoder e = new ItptEncoder();
        System.out.println("encode: "+e.encode("4$L$&FgNRp4t"));  
        ItptEncoder e2 = new ItptEncoder();
        System.out.println("decode: "+e2.decode("xw0rfnWb+tTRP4mzR278SQ=="));
        ItptEncoder e3 = new ItptEncoder();
        String erpPassword2022 = "LTAitms#032022";
        String erpPassword2022Encoded = e3.encode("LTAitms#032022");
        String erpPassword2022Decoded = e3.decode(erpPassword2022Encoded);
        System.out.println("erppassword: normal: "+erpPassword2022);
        System.out.println("erppassword: encode: LTAitms#032022: result: "+erpPassword2022Encoded);
        System.out.println("erppassword: decode: LTAitms#032022: result: "+erpPassword2022Decoded);
         
        ItptEncoder e4 = new ItptEncoder();
            
		String stInterfacePassword = "52VUmGv_G@6zbJ!";	//from stintf.properties
		System.out.println("2022/05/12 - stintf.properties [key: STIntfPassword]: "+stInterfacePassword);
		String stInterfacePasswordEncoded = e4.encode(stInterfacePassword);	
		System.out.println("2022/05/12 - stintf.properties [key: STIntfPassword] [encoded]: "+stInterfacePasswordEncoded);
		String stInterfacePasswordDecoded = e4.decode(stInterfacePasswordEncoded);
		System.out.println("2022/05/12 - stintf.properties [key: STIntfPassword] [decoded]: "+stInterfacePasswordDecoded);
        */
    }
    
    //public static String getPasswordFromProperties() {
    //	File passwordProperties = new File(currentDir,"itpt-password.properties"); 
    //}
}
