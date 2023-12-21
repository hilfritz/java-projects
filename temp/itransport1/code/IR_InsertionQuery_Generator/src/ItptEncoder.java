

import java.io.IOException;
//import org.bouncycastle.util.encoders.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

import org.bouncycastle.util.encoders.Base64;

public class ItptEncoder {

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
		
		} catch (final IllegalBlockSizeException e2) {
		
		} catch (final IOException ioexception) {
	
		}
		return null;
	}

	public final String encode(final String str) throws Exception {
		this.cipher.init(Cipher.ENCRYPT_MODE, this.passwordKey, this.paramSpec);
		try {
			final byte[] utf8 = str.getBytes(utf8Format);
			final byte[] enc = this.cipher.doFinal(utf8);
			final String strBase = new String(Base64.encode(enc), utf8Format);
			return strBase;
		} catch (final BadPaddingException e1) {

		} catch (final IllegalBlockSizeException e2) {
		
		} catch (final IOException ioexception) {
			
		}
		return null;
	}

    public static void main(String[] args) throws Exception {
        byte[] salt = { (byte) 0xd4, (byte) 0xa3, (byte) 0xff, (byte) 0x9e, (byte) 0x12, (byte) 0xc7, (byte) 0xd0,
                (byte) 0x84 };
        
        ItptEncoder glideOpe = new ItptEncoder();
        System.out.println("Glide Ope" +  glideOpe.encode("JHR2sqd5P_Dn"));
        ItptEncoder glideHist = new ItptEncoder();
        System.out.println("Glide Hist" +  glideHist.encode("hcQf8PHV_BNh"));
        ItptEncoder glideHis = new ItptEncoder();
        System.out.println("Glide Gis" +  glideHis.encode("W4Q6KK7_GURa"));
        
        ItptEncoder jeyesOpe = new ItptEncoder();
        System.out.println("Jeye Ope" +  jeyesOpe.encode("5c5MeNk9_vBm"));
        ItptEncoder jeyesStg = new ItptEncoder();
        System.out.println("Jeye Stg" +  jeyesStg.encode("GHYhtHd_Lhtt"));
        
        ItptEncoder umhStg = new ItptEncoder();
        System.out.println("Umh Stg" +  umhStg.encode("tLXj92E7_2Mk"));
        ItptEncoder umhOpe = new ItptEncoder();
        System.out.println("Umh Ope" +  umhOpe.encode("gT54ZXz4_jeT"));
        /// OOLLLLDDDD
        
        
        ItptEncoder glideOpeOld = new ItptEncoder();
        System.out.println("Glide Ope Old" +  glideOpeOld.encode("pV5eq_5wu_HM"));
        ItptEncoder glideHistOld = new ItptEncoder();
        System.out.println("Glide Hist Old" +  glideHistOld.encode("6UnJ_QTn_3ty"));
        ItptEncoder glideHisOld = new ItptEncoder();
        System.out.println("Glide Gis Old" +  glideHisOld.encode("pV5eq_5wu_HM"));
        
        ItptEncoder jeyesOpeOld = new ItptEncoder();
        System.out.println("Jeye Ope Old" +  jeyesOpeOld.encode("fJ_b2cj_F1GX"));
        ItptEncoder jeyesStgOld = new ItptEncoder();
        System.out.println("Jeye Stg Old" +  jeyesStgOld.encode("YQ4tR^Tk_fkt"));
        
        ItptEncoder umhStgOld = new ItptEncoder();
        System.out.println("Umh Stg Old" +  umhStgOld.encode("Z9_ms58Hh_Qy"));
        ItptEncoder umhOpeOld = new ItptEncoder();
        System.out.println("Umh Ope Old" +  umhOpeOld.encode("ne_Dg26_Me4r"));
        
////        salt = .getBytes();
//        System.out.println("UMH-ITPT".getBytes("UTF8").length);
//        ItptEncoder e = new ItptEncoder("UMH-ITPT", 20, "UMH-ITPT InitString");
//        System.out.println(e.encode("UMH-ITPT p20"));
////        System.out.println(e.decode("sNdSCo5Fufb67VXhKki36w=="));
//        System.out.println(e.decode(e.encode("UMH-ITPT p20")));
//        ItptEncoder e2 = new ItptEncoder("ITPT-UMH", 20, "ITPT-UMH InitString");
////        System.out.println(e2.decode("kLi4SHm/MvVTrgNKuGFA6Q=="));
//        System.out.println(e2.encode("ITPT-UMH p20"));
//        System.out.println(e2.decode(e2.encode("ITPT-UMH p20")));
//        ItptEncoder encoder = new ItptEncoder();
//        
//        System.out.println(encoder.decode("7OdpiNWYmKpIsBQ8VlEWpA=="));
//        ItptEncoder encoder2 = new ItptEncoder();
//        encoder2.setJeyes();
//        
//        ItptEncoder glide = new ItptEncoder();
//        System.out.println(glide.decode("H9PkA7nGP5vd1JwHixUn+w=="));
//        
//        ItptEncoder erp = new ItptEncoder();
//        System.out.println(erp.encode("sdmKorea#3726"));
//        System.out.println(erp.decode(erp.encode("sdmKorea#3726")));
//		
//		System.out.println((double)0xf4240);
    }
    
    private void setJeyes() {
    	ItptEncoder jeyes = new ItptEncoder("my salty", 10, "only time");
    	String salt;
		try {
			salt = jeyes.decode("Al5yVIiqvKLozaHImOXxWw==");
			String init = jeyes.decode("AisAFjCLDILoJJMzeSkSrg==");
	    	ItptEncoder decodePw = new ItptEncoder(salt, 20, init);
	    	System.out.println(jeyes.decode("X0HZndWjaWduv35IbfLDxQ=="));
	    	System.out.println(decodePw.encode(jeyes.decode("X0HZndWjaWduv35IbfLDxQ==")+"2020"));
	    	System.out.println(decodePw.decode("ei8UYIY5zPFNVBZnO2jKZWwY/vF50yrQ"));
	    	System.out.println(jeyes.encode("jeye_=18PAss2020"));
	    	System.out.println(jeyes.decode(jeyes.encode("jeye_=18PAss2020")));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    }
}
