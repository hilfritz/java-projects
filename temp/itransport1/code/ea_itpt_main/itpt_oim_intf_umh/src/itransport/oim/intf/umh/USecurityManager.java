package itransport.oim.intf.umh;

import itransport.utils.security.JCU;

import java.io.IOException;
import java.security.Provider;
import java.security.Security;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.encoders.Base64;

/**
 * <p>
 * Title: UMH Interface - USecurityManager
 * </p>
 * <p>
 * Description: Handle all cryptographic activities within UMH Interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2004
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Tok Meng Yong
 * @version 6.0.1
 * 
 *          Version Date Author Remarks -------------------------------------- 3.0 20050323 TMY added support for
 *          retrieving encrypted DB access UserID & password from properties file 3.1 20050401 TMY in line with current
 *          practice for other ITS modules, encrypt/decrypt DB username/pwd using JCU only 5.2 20050426 TMY log
 *          exception stack trace to file 5.4 20050505 TMY added methods for decrypting fallback database UserID &
 *          password 5.5 20050511 TMY added startManager() & stopManager() 5.5 20050511 TMY use a static Provider object
 *          to store provider info 5.5 20050511 TMY moved Security.addProvider() to startManager() 5.5 20050511 TMY
 *          display field name for values in log message 6.0.1 20050815 TMY modified log message for Security Manager
 *          startup
 */

public class USecurityManager {
	private static ULogger _log = ULogger.getLogger(USecurityManager.class);

	private static final String CHAR_ENCODING_STD = "UTF8";
	private static final String ENCRYPTION_ALGORITHM = "PBEWithMD5AndDES";
	public static final int SRCTYPE_UI = 0;
	public static final int SRCTYPE_IU = 1;

	private static ULocator _locator = null;
	private static Cipher _uiCipher = null;
	private static Cipher _iuCipher = null;
	private static PBEParameterSpec _uiParamSpec = null;
	private static PBEParameterSpec _iuParamSpec = null;
	private static SecretKey _uiSecretKey = null;
	private static SecretKey _iuSecretKey = null;

	// [20050511] TMY: use static Provider object to store provider info
	private static Provider _provider = null;

	public USecurityManager(ULocator locator) {
		_locator = locator;
	}

	// [20050511] TMY: added method for performing initialisation
	// [20050511] TMY: moved adding of provider to startManager()
	// [20050815] TMY: modified log message for Security Manager startup
	public void startManager() throws Exception {
		_log.info("", "", UConsts.ERRCODE_SECURITYMGR_START_START);
		try {
			_provider = new BouncyCastleProvider();
			// _provider = new com.sun.crypto.provider.SunJCE();
			Security.addProvider(_provider);
			_log.info("", "", UConsts.ERRCODE_SECURITYMGR_START_DONE);
		} catch (Exception ex) {
			_log.error(ex.toString(), "", UConsts.ERRCODE_SECURITYMGR_START_FAIL);
			throw ex;
		}
	}

	// [20050511] TMY: added method for performing shutdown preparations
	public void stopManager() throws Exception {
		_log.info("", "", UConsts.ERRCODE_SECURITYMGR_STOP_START);
		try {
			String providerName = _provider.getName();
			Security.removeProvider(providerName);
			_log.info("", "", UConsts.ERRCODE_SECURITYMGR_STOP_DONE);
		} catch (Exception ex) {
			_log.error(ex.toString(), "", UConsts.ERRCODE_SECURITYMGR_STOP_FAIL);
			throw ex;
		}
	}

	public boolean uiValidateLogin(String id, String userID, String encPwd) {
		boolean userIDOk = false;
		boolean encPwdOk = false;
		try {
			_log.debug("", id + " userID=" + userID + " encPwd=" + encPwd,
					UConsts.ERRCODE_SECURITYMGR_UI_VALIDATELOGIN_START);
			if (userID.compareTo(UConfigs.getAuthUIUserID()) == 0)
				userIDOk = true;
			else
				_log.warn("", id + " userID=" + userID, UConsts.ERRCODE_SECURITYMGR_UI_VALIDATELOGIN_INVALID_USERID);

			String decRecvUIPwd = decrypt(id, encPwd, SRCTYPE_UI);
			String decRefUIPwd = decrypt(id, UConfigs.getAuthUIEncPwd(), SRCTYPE_IU);
			if (decRecvUIPwd.compareTo(decRefUIPwd) == 0)
				// if (encPwd.compareTo(UConfigs.getAuthUIEncPwd()) == 0)
				encPwdOk = true;
			else
				_log.error("", id + " encPwd=" + encPwd, UConsts.ERRCODE_SECURITYMGR_UI_VALIDATELOGIN_INVALID_PWD);

			if (userIDOk && encPwdOk)
				_log.debug("", id + " userID=" + userID + " encPwd=" + encPwd,
						UConsts.ERRCODE_SECURITYMGR_UI_VALIDATELOGIN_DONE);
			else
				_log.error("", id + " userID=" + userID + " encPwd=" + encPwd,
						UConsts.ERRCODE_SECURITYMGR_UI_VALIDATELOGIN_FAIL);

			return (userIDOk && encPwdOk);
		} catch (Exception ex) {
			_log.error(ex.toString(), id + " userID=" + userID + " encPwd=" + encPwd,
					UConsts.ERRCODE_SECURITYMGR_UI_VALIDATELOGIN_FAIL);

			// [20050426] TMY: log exception stack trace
			_log.exception(ex);

			return false;
		}
	}

	public String iuGetUserID() {
		return UConfigs.getAuthIUUserID();
	}

	public String iuGetEncPwd() {
		return UConfigs.getAuthIUEncPwd();
	}

	// [20050323] TMY: decrypt operational DB user ID in properties file
	// [20050401] TMY: in line with current practice for other ITS modules, encrypt/decrypt DB username/pwd using JCU
	// only
	// [20050511] TMY: display field names for values in log message
	public static String getOpDBUserID() {
		String decUserID = "";
		String encUserID = UConfigs.getDB_OpUser();
		String id = _log.getFormattedIncidentID();
		String extraInfo = id + " encUserID=" + encUserID;
		_log.debug("", extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_OPDB_USERID_START);
		try {
			// [20050401] TMY: use JCU.decrypt() instead of SecurityManager.decrypt() for decryption
			JCU jcu = new JCU();
			decUserID = jcu.decrypt(encUserID);

			// decUserID = decrypt(id, encUserID, SRCTYPE_IU);
			_log.debug("", extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_OPDB_USERID_DONE);
		} catch (Exception ex) {
			_log.error(ex.toString(), extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_OPDB_USERID_FAIL);

			// [20050426] TMY: log exception stack trace
			_log.exception(ex);
		}
		return decUserID;
	}

	// [20050323] TMY: decrypt operational DB password in properties file
	// [20050401] TMY: in line with current practice for other ITS modules, encrypt/decrypt DB username/pwd using JCU
	// only
	// [20050511] TMY: display field names for values in log message
	public static String getOpDBDecPwd() {
		String decPwd = "";
		String encPwd = UConfigs.getDB_OpPwd();
		String id = _log.getFormattedIncidentID();
		String extraInfo = id + " encPwd=" + encPwd;
		_log.debug("", extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_OPDB_PWD_START);
		try {
			// [20050401] TMY: use JCU.decrypt() instead of SecurityManager.decrypt() for decryption
			JCU jcu = new JCU();
			decPwd = jcu.decrypt(encPwd);

			// decPwd = decrypt(id, encPwd, SRCTYPE_IU);
			_log.debug("", extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_OPDB_PWD_DONE);
		} catch (Exception ex) {
			_log.error(ex.toString(), extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_OPDB_PWD_FAIL);

			// [20050426] TMY: log exception stack trace
			_log.exception(ex);
		}
		return decPwd;
	}

	// [20050323] TMY: decrypt staging server DB user ID in properties file
	// [20050401] TMY: in line with current practice for other ITS modules, encrypt/decrypt DB username/pwd using JCU
	// only
	// [20050511] TMY: display field names for values in log message
	public static String getStgSrvDBUserID() {
		String decUserID = "";
		String encUserID = UConfigs.getDB_StgUser();
		String id = _log.getFormattedIncidentID();
		String extraInfo = id + " encUserID=" + encUserID;
		_log.debug("", extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_STGDB_USERID_START);
		try {
			// [20050401] TMY: use JCU.decrypt() instead of SecurityManager.decrypt() for decryption
			JCU jcu = new JCU();
			decUserID = jcu.decrypt(encUserID);

			// decUserID = decrypt(id, encUserID, SRCTYPE_IU);
			_log.debug("", extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_STGDB_USERID_DONE);
		} catch (Exception ex) {
			_log.error(ex.toString(), extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_STGDB_USERID_FAIL);

			// [20050426] TMY: log exception stack trace
			_log.exception(ex);
		}
		return decUserID;
	}

	// [20050323] TMY: decrypt staging server DB password in properties file
	// [20050401] TMY: in line with current practice for other ITS modules, encrypt/decrypt DB username/pwd using JCU
	// only
	// [20050511] TMY: display field names for values in log message
	public static String getStgSrvDBDecPwd() {
		String decPwd = "";
		String encPwd = UConfigs.getDB_StgPwd();
		String id = _log.getFormattedIncidentID();
		String extraInfo = id + " encPwd=" + encPwd;
		_log.debug("", extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_STGDB_PWD_START);
		try {
			// [20050401] TMY: use JCU.decrypt() instead of SecurityManager.decrypt() for decryption
			JCU jcu = new JCU();
			decPwd = jcu.decrypt(encPwd);

			// decPwd = decrypt(id, encPwd, SRCTYPE_IU);
			_log.debug("", extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_STGDB_PWD_DONE);
		} catch (Exception ex) {
			_log.error(ex.toString(), extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_STGDB_PWD_FAIL);

			// [20050426] TMY: log exception stack trace
			_log.exception(ex);
		}
		return decPwd;
	}

	// [20050505] TMY: decrypt fallback db user ID
	// [20050511] TMY: display field names for values in log message
//	@Deprecated
//	public static String getFbDBUserID() {
//		String decUserID = "";
//		String encUserID = UConfigs.getDB_FbUser();
//		String id = _log.getFormattedIncidentID();
//		String extraInfo = id + " encUserID=" + encUserID;
//		_log.debug("", extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_FBDB_USERID_START);
//		try {
//			JCU jcu = new JCU();
//			decUserID = jcu.decrypt(encUserID);
//
//			// decUserID = decrypt(id, encUserID, SRCTYPE_IU);
//			_log.debug("", extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_FBDB_USERID_DONE);
//		} catch (Exception ex) {
//			_log.error(ex.toString(), extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_FBDB_USERID_FAIL);
//			_log.exception(ex);
//		}
//		return decUserID;
//	}

	// [20050505] TMY: decrypt fallback db password
	// [20050511] TMY: display field name for values in log message
//	@Deprecated
//	public static String getFbDBDecPwd() {
//		String decPwd = "";
//		String encPwd = UConfigs.getDB_FbPwd();
//		String id = _log.getFormattedIncidentID();
//		String extraInfo = id + " encPwd=" + encPwd;
//		_log.debug("", extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_FBDB_PWD_START);
//		try {
//			JCU jcu = new JCU();
//			decPwd = jcu.decrypt(encPwd);
//
//			// decPwd = decrypt(id, encPwd, SRCTYPE_IU);
//			_log.debug("", extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_FBDB_PWD_DONE);
//		} catch (Exception ex) {
//			_log.error(ex.toString(), extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_FBDB_PWD_FAIL);
//			_log.exception(ex);
//		}
//		return decPwd;
//	}

	private static byte[] getSalt(int srcType) throws IOException {
		String base64EncSalt = "";
		switch (srcType) {
		case SRCTYPE_UI:
			base64EncSalt = UConfigs.getAuthUIEncSalt();
			break;
		case SRCTYPE_IU:
			base64EncSalt = UConfigs.getAuthIUEncSalt();
			break;
		default:
			return null;
		}
		return base64Decode(base64EncSalt);
	}

	private static Cipher getIUCipher() throws Exception {
		if (_iuCipher == null) {
			// Create cipher object for IU authentication
			_iuParamSpec = new PBEParameterSpec(getSalt(SRCTYPE_IU), UConfigs.getAuthIUIterationCnt());
			String iuInitStr = UConfigs.getAuthIUInitString();
			PBEKeySpec iuKeySpec = new PBEKeySpec(iuInitStr.toCharArray());
			SecretKeyFactory iuSecKeyFac = SecretKeyFactory.getInstance(ENCRYPTION_ALGORITHM);
			_iuSecretKey = iuSecKeyFac.generateSecret(iuKeySpec);
			_iuCipher = Cipher.getInstance(ENCRYPTION_ALGORITHM);
		}
		return _iuCipher;
	}

	private static Cipher getUICipher() throws Exception {
		if (_uiCipher == null) {
			// Create cipher object for UI authentication
			_uiParamSpec = new PBEParameterSpec(getSalt(SRCTYPE_UI), UConfigs.getAuthUIIterationCnt());
			String uiInitStr = UConfigs.getAuthUIInitString();
			PBEKeySpec uiKeySpec = new PBEKeySpec(uiInitStr.toCharArray());
			SecretKeyFactory uiSecKeyFac = SecretKeyFactory.getInstance(ENCRYPTION_ALGORITHM);
			_uiSecretKey = uiSecKeyFac.generateSecret(uiKeySpec);
			_uiCipher = Cipher.getInstance(ENCRYPTION_ALGORITHM);
		}
		return _uiCipher;
	}

	public static String encrypt(String id, String str, int srcType) throws Exception {
		_log.debug("", id, UConsts.ERRCODE_SECURITYMGR_ENCRYPT_START);
		try {
			Cipher cipher = null;

			// Encode the string into byte array
			byte[] strBytes = str.getBytes(CHAR_ENCODING_STD);

			// Initialise cipher and encrypt byte array
			switch (srcType) {
			case SRCTYPE_UI:
				cipher = getUICipher();
				cipher.init(Cipher.ENCRYPT_MODE, _uiSecretKey, _uiParamSpec);
				break;
			case SRCTYPE_IU:
				cipher = getIUCipher();
				cipher.init(Cipher.ENCRYPT_MODE, _iuSecretKey, _iuParamSpec);
				break;
			default:
				_log.error("", id, UConsts.ERRCODE_SECURITYMGR_ENCRYPT_FAIL);
				return null;
			}

			byte[] encStrBytes = cipher.doFinal(strBytes);

			// Base-64 encode encrypted bytes into string
			String res = base64Encode(encStrBytes);

			_log.debug("", id, UConsts.ERRCODE_SECURITYMGR_ENCRYPT_DONE);
			return res;
		} catch (Exception ex) {
			_log.error(ex.toString(), id, UConsts.ERRCODE_SECURITYMGR_ENCRYPT_FAIL);
			throw ex;
		}
	}

	public static String decrypt(String id, String str, int srcType) throws Exception {
		String extraInfo = "EncStr=" + str;
		_log.debug("", id + " " + extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_START);
		try {
			Cipher cipher = null;

			// Base-64 decode the string into byte array
			byte[] encStrBytes = base64Decode(str);

			// Initialise cipher and decrypt byte array
			switch (srcType) {
			case SRCTYPE_UI:
				cipher = getUICipher();
				cipher.init(Cipher.DECRYPT_MODE, _uiSecretKey, _uiParamSpec);
				break;
			case SRCTYPE_IU:
				cipher = getIUCipher();
				cipher.init(Cipher.DECRYPT_MODE, _iuSecretKey, _iuParamSpec);
				break;
			default:
				_log.error("", id + " " + extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_FAIL);
				return null;
			}
			byte[] decStrBytes = cipher.doFinal(encStrBytes);

			// Convert decrypted byte array back to string
			String res = new String(decStrBytes, CHAR_ENCODING_STD);
			_log.debug("", id + " " + extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_DONE);
			return res;
		} catch (Exception ex) {
			_log.error(ex.toString(), id + " " + extraInfo, UConsts.ERRCODE_SECURITYMGR_DECRYPT_FAIL);
			throw ex;
		}
	}

	public static String base64Encode(byte[] byteArray) {
		_log.debug("", "Encoding :" + byteArray, 0);
		String enc = String.valueOf(Base64.encode(byteArray));
		_log.debug("", "Encoded :" + enc, 0);
		return enc;
	}

	public static byte[] base64Decode(String str) throws IOException {
		return Base64.decode(str);
	}

	public static String base64DecodeToString(String str) throws IOException {
		_log.debug("", "Decoding :" + str, 0);
		byte[] byteArray = base64Decode(str);
		String dec = new String(byteArray, CHAR_ENCODING_STD);
		_log.debug("", "Decoded value :" + dec, 0);
		return dec;
	}

	// public String encrypt(String str) throws Exception {
	// ItptEncoder encoder = new ItptEncoder();
	// String s = encoder.encode(str);
	// return s;
	// }
	//
	// public String decrypt(String str) throws Exception {
	// ItptEncoder encoder = new ItptEncoder();
	// String s = encoder.decode(str);
	// return s;
	// }
}