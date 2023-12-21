package itransport.tem.common.glide;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

/**
 * Glide Action List.
 */
public class GActionList extends ActionGlide {
	private static final Log LOG = LogFactory.getLog(GActionList.class);

	private String regionName;
	private int actionListNo;

	public GActionList() {
		this.eqtCtrlType = "AL";
		this.eqtSiteID = " ";
	}

	public GActionList(final String newregionName, final int newactionListNo, final int newdelay) throws TEMException {
		try {
			this.eqtCtrlType = "AL";
			this.eqtSiteID = "";
			setRegionName(newregionName);
			setActionListNo(newactionListNo);
			setDelay(newdelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate GActionList: " + teme.getMessage());
			throw teme;
		}
	}

	public final String getRegionName() {
		return this.regionName;
	}

	public final int getActionListNo() {
		return this.actionListNo;
	}

	public final void setRegionName(final String newregionName) {
		this.regionName = newregionName;
	}

	public final void setActionListNo(final int newactionListNo) throws TEMException {
		if ((newactionListNo >= TEMPpty.actionListMin) && (newactionListNo <= TEMPpty.actionListMax)) {
			this.actionListNo = newactionListNo;
		} else {
			throw new TEMException("Attempted to set ACTION_LIST out of range: " + newactionListNo);
		}
	}

	public final String getCommandList() {
		final StringBuffer strBuf = new StringBuffer(50);
		strBuf.append(getCommandListNoDelay());
		strBuf.append(Action.DELIMETER).append(this.delay);
		return strBuf.toString();
	}

	public final String getCommandListNoDelay() {
		final StringBuffer strBuf = new StringBuffer(50);
		strBuf.append(this.regionName);
		strBuf.append(Action.DELIMETER).append(this.actionListNo);
		return strBuf.toString();
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		if (commandlist == null) {
			final String errorMsg = "setCommandList(): invalid parameter: commandlist is null";
			LOG.error(errorMsg);
			throw new TEMException(errorMsg);
		}
		final StringTokenizer strTok = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = strTok.countTokens();
		String newregionName = " ";
		int newactionListNo = 0;
		int newdelay = 0;
		try {
			if (numTokens == 3) {
				newregionName = strTok.nextToken();
				newactionListNo = Integer.parseInt(strTok.nextToken());
				newdelay = Integer.parseInt(strTok.nextToken());
			} else {
				LOG.warn("setCommandList(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setRegionName(newregionName);
			setActionListNo(newactionListNo);
			setDelay(newdelay);
		} catch (final Exception e) {
			LOG.error("setCommandList(): " + e.getMessage(), e);
			throw new TEMException("setCommandList(): " + e.getMessage(), e);
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		if (commandlist == null) {
			final String errorMsg = "setCommandListNoDelay(): invalid parameter: commandlist is null";
			LOG.error(errorMsg);
			throw new TEMException(errorMsg);
		}
		final StringTokenizer st = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = st.countTokens();
		String newregionName = " ";
		int newactionListNo = 0;
		try {
			if (numTokens == 2) {
				newregionName = st.nextToken();
				newactionListNo = Integer.parseInt(st.nextToken());
			} else {
				LOG.warn("setCommandListNoDelay(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setRegionName(newregionName);
			setActionListNo(newactionListNo);
		} catch (final Exception e) {
			LOG.error("setCommandListNoDelay(): " + e.getMessage(), e);
			throw new TEMException("setCommandListNoDelay(): " + e.getMessage(), e);
		}
	}
}