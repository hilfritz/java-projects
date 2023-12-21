package itransport.utils.security;

import java.security.Security;

import org.bouncycastle.jce.provider.BouncyCastleProvider;

/**
 * Title:        Java Crypto Utilities
 * Description:
 * Copyright:    Copyright (c) 2004
 * Company:      CET
 * @author Ye Lei
 * @version 1.0
 */

import itransport.utils.ItptEncoder;

public class JCU {

	static {
		Security.addProvider(new BouncyCastleProvider());
	}

	private ItptEncoder encoder = null;

	public JCU() {
		encoder = new ItptEncoder();
	}

	public JCU(String salt, int iterationCnt, String initString) {
		encoder = new ItptEncoder(salt, iterationCnt, initString);
	}

	public String encrypt(String str) throws Exception {
		String s = encoder.encode(str);
		return s;
	}

	public String decrypt(String str) throws Exception {
		String s = encoder.decode(str);
		return s;
	}
}