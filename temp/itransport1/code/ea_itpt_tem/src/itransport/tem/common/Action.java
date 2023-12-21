package itransport.tem.common;

import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public abstract class Action {
	protected String cmdID;
	protected String sysID;
	protected String eqtCtrlType;
	protected String eqtSiteID;
	protected int delay;
	protected String cmdStatus;
	protected boolean isRevert;
	protected String rawCmdList;
	public static final String DELIMETER = "|";
	public static final String LINE_DELIMETER = ",`";
	public static final String PAGE_DELIMETER = "/";
	public static final String SPLIT_DELIMETER = ",";

	// ST: for EA
	protected String templateId;
	protected String displayMode;
	protected String toggleMode;

	public final String getCmdID() {
		return this.cmdID;
	}

	public final String getSysID() {
		return this.sysID;
	}

	public final String getEqtCtrlType() {
		return this.eqtCtrlType;
	}

	public final String getEqtSiteID() {
		return this.eqtSiteID;
	}

	public final String getCmdStatus() {
		return this.cmdStatus;
	}

	public final boolean isRevertStatus() {
		return this.isRevert;
	}

	public final void setCmdID(final String newcmdID) {
		this.cmdID = newcmdID;
	}

	public final void setSysID(final String newsysID) {
		this.sysID = newsysID;
	}

	public final void setEqtCtrlType(final String neweqtCtrlType) {
		this.eqtCtrlType = neweqtCtrlType;
	}

	public final void setEqtSiteID(final String neweqtSiteID) {
		this.eqtSiteID = neweqtSiteID;
	}

	public final void setCmdStatus(final String newCmdStatus) {
		this.cmdStatus = newCmdStatus;
	}

	public final void setRevertStatus(final boolean newRevertStatus) {
		this.isRevert = newRevertStatus;
	}

	public final void setRawCmdList(final String newCmdList) {

		this.rawCmdList = newCmdList;
	}

	public String getRawCmdList() {
		return this.rawCmdList;
	}

	public final int getDelay() {
		return this.delay;
	}

	public final void setDelay(final int newdelay) throws TEMException {
		if ((newdelay <= TEMPpty.delayMax) && (newdelay >= TEMPpty.delayMin)) {
			this.delay = newdelay;
		} else {
			throw new TEMException("Attempted to set DELAY out of range: " + newdelay);
		}
	}

	public abstract String getCommandList();

	public abstract void setCommandList(String paramString) throws TEMException;

	public abstract String getCommandListNoDelay();

	public abstract void setCommandListNoDelay(String paramString) throws TEMException;

	public String getTemplateId() {
		return templateId;
	}

	public void setTemplateId(String templateId) {
		this.templateId = templateId;
	}

	public String getDisplayMode() {
		return displayMode;
	}

	public void setDisplayMode(String displayMode) {
		this.displayMode = displayMode;
	}

	public String getToggleMode() {
		return toggleMode;
	}

	public void setToggleMode(String toggleMode) {
		this.toggleMode = toggleMode;
	}

	protected String getDefaultTokenDelimiter() {
		if (TEMPpty.msgTokenDelimiter == null || TEMPpty.msgTokenDelimiter.isEmpty()) {
			return DELIMETER;
		}
		return TEMPpty.msgTokenDelimiter;
	}

	protected String getDefaultLineDelimiter() {
		if (TEMPpty.msgLineDelimiter == null || TEMPpty.msgLineDelimiter.isEmpty()) {
			return LINE_DELIMETER;
		}
		return TEMPpty.msgLineDelimiter;
	}

	protected String getDefaultPageDelimiter() {
		if (TEMPpty.msgPageDelimiter == null || TEMPpty.msgPageDelimiter.isEmpty()) {
			return PAGE_DELIMETER;
		}
		return TEMPpty.msgPageDelimiter;
	}

	/**
	 * For picture in full graphic
	 * @return the delimiter
	 */
	protected String getDefaultSplitDelimiter() {
		if (TEMPpty.msgSplitDelimiter == null || TEMPpty.msgSplitDelimiter.isEmpty()) {
			return SPLIT_DELIMETER;
		}
		return TEMPpty.msgSplitDelimiter;
	}
}