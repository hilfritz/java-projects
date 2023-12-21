package itransportEA.oim.intf.ea.util;

import org.apache.log4j.Logger;

public class EAUtil {

	private static boolean _EAtoIT_Link_Status = false;
	private static boolean _EA_NameServer_Status = false;

	private static Boolean _EA_Link_Status_In_OIE = null;

	private static long _dateEALastPing = 0L;

	private static Logger logger = Logger.getLogger(EAUtil.class);

	/**
	 * If OI_IT_LINK is down then deny any invocation from ST Interface
	 */
	public static void eaAccessDenied() {
		if (!BeanFactory.getOIEITClient().isConnected())
			throw new org.omg.CORBA.OBJECT_NOT_EXIST();
	}

	public static synchronized void setEAtoIT_Link_Status(boolean success) {
		if (success) {
			_dateEALastPing = System.currentTimeMillis();
		}
		_EAtoIT_Link_Status = success;
	}

	public static synchronized void setEA_NameServer_Status(boolean success) {
		_EA_NameServer_Status = success;
	}

	public static synchronized boolean isEA_NameServer_Status() {
		return _EA_NameServer_Status;
	}

	public static void updateEAStatusInOie() {

		if (logger.isDebugEnabled()) {
			logger.debug("EA_IT_Link_Status:" + _EAtoIT_Link_Status + ",IT_EA_Link_Status:"
					+ BeanFactory.getEAITClient().isConnected() + ",EA_NameServer_Status:" + _EA_NameServer_Status
					+ ",isEAPingTimeout():" + isEAPingTimeout());
		}

		// If EA link is available ...
		if (isEALinkUp()) {

			// If OIE thinks it is not up
			if (!Boolean.TRUE.equals(_EA_Link_Status_In_OIE)) {
				logger.info("EA_IT_Link_Status:" + _EAtoIT_Link_Status + ",IT_EA_Link_Status:"
						+ BeanFactory.getEAITClient().isConnected() + ",EA_NameServer_Status:" + _EA_NameServer_Status
						+ ",isEAPingTimeout():" + isEAPingTimeout() + " ==> Notify OIE that the link with EA is up");
				BeanFactory.getOIEITClient().send_LinkUp();
				_EA_Link_Status_In_OIE = Boolean.TRUE;
			}
			// If EA link is unavailable ...
		} else {
			// If OIE thinks it is up
			if (Boolean.TRUE.equals(_EA_Link_Status_In_OIE)) {
				logger.info("EA_IT_Link_Status:" + _EAtoIT_Link_Status + ",IT_EA_Link_Status:"
						+ BeanFactory.getEAITClient().isConnected() + ",EA_NameServer_Status:" + _EA_NameServer_Status
						+ " ==> Notify OIE that the link with EA is down");
				BeanFactory.getOIEITClient().send_LinkDown();
				_EA_Link_Status_In_OIE = Boolean.FALSE;
			}
		}
	}

	public static boolean isEALinkUp() {
		return (_EAtoIT_Link_Status && BeanFactory.getEAITClient().isConnected() && _EA_NameServer_Status
				&& !isEAPingTimeout());
	}

	public static boolean isEAPingTimeout() {
		long timeout = EAProperties.getEAPingTimeout();
		if ((System.currentTimeMillis() - _dateEALastPing) > timeout)
			return true;
		else
			return false;
	}

	public static int convertReply2EA(int result) {
		if (result == Constant.SUCCESS)
			return result;
		else
			return Constant.FAILURE_SYSTEM;
	}

}
