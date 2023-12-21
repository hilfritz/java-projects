package itransport.tem.common.tunnel;

import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

/**
 * FIS Equipment.
 */
public class FISSign extends ActionTunnel {

	private int picCode;
	private String status;
	private int flashCode;

	public FISSign(final String newEqtSiteID, final String newEptType) {
		picCode = 0;
		status = "OFF";
		flashCode = 0;

		super.sysID = "ST";
		super.eqtCtrlType = newEptType;
		super.eqtSiteID = newEqtSiteID;
	}

	public final void setCommandListNoDelay(final String commandlist) {
		status = commandlist;
	}

	public final String getCommandListNoDelay() {
		return status;
	}

	public final String getCommandList() {
		return status;
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		status = commandlist;
	}

	public final int getPicCode() {
		return picCode;
	}

	public final void setPicCode(final int newPicCode) {
		this.picCode = newPicCode;
	}

	public final int getFlashCode() {
		return this.flashCode;
	}

	public final String getStatus() {
		return this.status;
	}

	public final void setStatus(final String newStatus) {
		this.status = newStatus;
	}

	public final void setFlashCode(final int newflashCode) throws TEMException {
		if (newflashCode >= TEMPpty.flashMin && newflashCode <= TEMPpty.flashMax) {
			flashCode = newflashCode;
		} else {
			throw new TEMException("Attempted to set FLASH CODE out of range: " + newflashCode);
		}
	}

}