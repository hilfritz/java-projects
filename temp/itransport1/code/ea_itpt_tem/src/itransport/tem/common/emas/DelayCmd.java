package itransport.tem.common.emas;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.ime.TEMException;

public class DelayCmd extends ActionEmas {
	private static final Log LOG = LogFactory.getLog(DelayCmd.class);

	public DelayCmd() {
		super.sysID = "DL";
		super.eqtCtrlType = " ";
		super.eqtSiteID = " ";
	}

	public DelayCmd(int newdelay) throws TEMException {
		try {
			super.sysID = "DL";
			super.eqtCtrlType = " ";
			super.eqtSiteID = " ";
			setDelay(newdelay);
		} catch (TEMException temExc) {
			LOG.error("Unable to Instantiate DelayCmd: " + temExc.getMessage(), temExc);
			throw temExc;
		}
	}

	public String getCommandList() {
		Integer delay = new Integer(super.delay);
		String str = delay.toString();
		return str;
	}

	public String getCommandListNoDelay() {
		Integer delay = new Integer(super.delay);
		String str = delay.toString();
		return str;
	}

	public void setCommandList(String paramString) throws TEMException {
		try {
			int newdelay = Integer.parseInt(paramString);
			setDelay(newdelay);
		} catch (NumberFormatException e) {
			LOG.error("NumberFormatException in setCommandList() " + e.getMessage(), e);
			throw e;
		} catch (TEMException temEx) {
			LOG.error("Unable to set command list: " + temEx.getMessage(), temEx);
			throw temEx;
		}

	}

	public void setCommandListNoDelay(String paramString) throws TEMException {
		try {
			int newdelay = Integer.parseInt(paramString);
			setDelay(newdelay);
		} catch (NumberFormatException e) {
			LOG.error("NumberFormatException in setCommandListNoDelay() " + e.getMessage(), e);
			throw e;
		} catch (TEMException temEx) {
			LOG.error("Unable to set command list without delay: " + temEx.getMessage(), temEx);
			throw temEx;
		}

	}

}
