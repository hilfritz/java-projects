package itransport.oim.intf.jeyes.crypto;

import itransport.utils.ItptEncoder;

/**
 * <p>Title: Cryptographic Utilities</p>
 * <p>Description: Encryption/decryption utilities</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: </p>
 * @author Tok Meng Yong
 * @version 1.0
 */

public class CryptoCore {
  private ItptEncoder _encoder;

  public CryptoCore(String salt, int iterationCnt, String initStr) throws
      Exception {
    _encoder = new ItptEncoder(salt, iterationCnt, initStr);
  }


  public String encrypt(String pwd) throws Exception {
		String s = _encoder.encode(pwd);
		return s;	
  }

  public String decrypt(String pwd) throws Exception {
		String s = _encoder.decode(pwd);
		return s;	
  }
}
