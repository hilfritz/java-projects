package itransport.tem.common.emas;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.ime.TEMException;

public class KPESign extends Action {

	private static final Log LOG = LogFactory.getLog(KPESign.class);

	private int msgPriority;
	private String apText;

	public KPESign() {
		msgPriority = -1;
		sysID = "KP";
		eqtCtrlType = "KPE";
		eqtSiteID = "KPE";
		this.cmdStatus = "";
	}

	public KPESign(String cmdListText) throws TEMException {
		msgPriority = -1;
		sysID = "KP";
		eqtCtrlType = "KPE";
		eqtSiteID = "KPE";
		this.cmdStatus = "";
		try {
			setAPText(cmdListText);
		} catch (TEMException temEx) {
			LOG.error("Unable to Instantiate KPESign: " + temEx.getMessage());
			throw temEx;
		}
	}

	public String getCommandList() {
		return apText;
	}

	public String getCommandListNoDelay() {
		return apText;
	}

	public void setCommandList(String paramString) throws TEMException {
		setAPText(paramString);

	}

	public void setCommandListNoDelay(String paramString) throws TEMException {
		setAPText(paramString);

	}

	public int getMsgPriority() {
		return msgPriority;
	}

	public String getAPText() {
		return this.apText;
	}

	public void setAPText(String newApText) throws TEMException {

		if (newApText.length() <= 500) {
			this.apText = newApText;
		} else {
			throw new TEMException("Attempted to set APText length out of range: " + newApText.length());
		}

	}

	public void addAPText(String theText) throws TEMException {
		String tempText = null;
		if (this.apText == null || this.apText.equals("")) {
			tempText = theText;
		} else {
			tempText = String.valueOf(new StringBuffer(this.apText).append("  [add]").append(theText));
		}
		if (tempText.length() <= 500) {
			this.apText = tempText;
		} else {
			throw new TEMException("Attempted to set APText length out of range: " + theText.length());
		}
	}

	public void setMsgPriority(int priority) {
		this.msgPriority = priority;

	}

}
