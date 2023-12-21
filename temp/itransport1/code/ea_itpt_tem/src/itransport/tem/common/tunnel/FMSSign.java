package itransport.tem.common.tunnel;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

/**
 * FMS Equipment.
 */
public class FMSSign extends ActionTunnel {
	private static final Log LOG = LogFactory.getLog(FMSSign.class);

	private String type;
	private String msg;
	private int picCode = 0;
	private int flashCode = 0;
	private String eqtSlipDesc;
	private String commandList;

	FMSSign() {
		// TODO Auto-generated constructor stub
		super();
	}

	public FMSSign(final String newEqtSiteID, final String newEptType) {
		this.type = "T";
		this.msg = "";
		this.flashCode = 0;
		this.eqtSlipDesc = "";
		this.commandList = "";
		super.eqtCtrlType = newEptType;
		super.eqtSiteID = newEqtSiteID;
		super.sysID = "ST";
	}

	public FMSSign(final String newEqtSiteID, final String newEptType, final String newSlipDesc) {
		this.type = "T";
		this.picCode = 0;
		this.msg = "";
		this.flashCode = 0;
		this.eqtSlipDesc = newSlipDesc;
		this.commandList = "";
		super.eqtCtrlType = newEptType;
		super.eqtSiteID = newEqtSiteID;
		super.sysID = "ST";

	}

	public int getFlashCode() {
		return this.flashCode;
	}

	public void setPicCode(final int newPicCode) throws TEMException {
		if (newPicCode >= getPicCodeMin() && newPicCode <= getPicCodeMax()) {
			this.picCode = newPicCode;
		} else {
			throw new TEMException("Attempted to set PICCODE out of range: " + newPicCode);
		}
	}

	public void setMsg(final String newmsg) throws TEMException {
		StringTokenizer tk_line = new StringTokenizer(newmsg, Action.LINE_DELIMETER);
		int lineMax = 0;
		int pageMax = 0;
		int charMax = 0;
		this.msg = newmsg;
			
		if (super.eqtCtrlType.equals("TMD")) {
			lineMax = TEMPpty.stTmdLineMax;
			pageMax = TEMPpty.stTmdPageMax;
			charMax = TEMPpty.stTmdCharMax;
		} else if (super.eqtCtrlType.equals("AVMS")) {
			lineMax = TEMPpty.stAvmsLineMax;
			pageMax = TEMPpty.stAvmsPageMax;
			charMax = TEMPpty.stAvmsCharMax;
		}
		
		// YL for WVT Tunnel		
		else if (super.eqtCtrlType.equals("EVMS")) {
			lineMax = TEMPpty.wsvAvmsLineMax;
			pageMax = TEMPpty.wsvAvmsPageMax;
			charMax = TEMPpty.wsvAvmsCharMax;
		}
		
		
		
		
		
// need to set for WSV AVMS, currently not set because the same equipment type as FCT AVMS		
//		else if (super.eqtCtrlType.equals("AVMS")) {
//			lineMax = TEMPpty.wsvAvmsLineMax;
//			pageMax = TEMPpty.wsvAvmsPageMax;
//			charMax = TEMPpty.wsvAvmsCharMax;
//		}
		
		
		
		// end of adding
		
		else {
			LOG.error("MSG > max num of lines: " + newmsg);
			throw new TEMException("MSG > max num of lines: " + newmsg);
		}
		
		
		
		
		
	}

	public void setFlashCode(final int newFlashCode) throws TEMException {
		if (newFlashCode >= TEMPpty.flashMin && newFlashCode <= TEMPpty.flashMax) {
			this.flashCode = newFlashCode;
		} else {
			throw new TEMException("Attempted to set FLASH CODE out of range: " + newFlashCode);
		}
	}

	public String getCommandList() {
		if (this.msg != "") {
			String str;
			if (type.equals("T")) {
				str = String.valueOf(new StringBuffer("T,").append(msg).append(",").append(flashCode));
			} else if (type.equals("C")) {
				str = String.valueOf(new StringBuffer("C,").append(picCode).append(Action.DELIMETER).append(msg).append(
						",").append(flashCode));
			} 
			
			// YL added for WSV multiple events scenario
			
			else if (type.equals("M")) {
				str = String.valueOf(new StringBuffer("M,").append(msg).append(
						",").append(flashCode));
			} 
			
			else {
				str = String.valueOf(new StringBuffer("G,").append(picCode).append(",").append(flashCode));
			}
			return str;
		} else {
			return commandList;
		}
	}

	public String getCommandListNoDelay() {
		return getCommandList();
	}

	public void setCommandList(final String newCommandlist) throws TEMException {
		this.commandList = newCommandlist;
	}

	public void setCommandListNoDelay(final String newCommandlist) throws TEMException, NumberFormatException {
		this.commandList = newCommandlist;
	}

	public String getSlipDesc() {
		return eqtSlipDesc;
	}

	public String getMsg() {
		return this.msg;
	}

	public int getPicCode() {
		return this.picCode;
	}

	public void setType(final String type) {
		this.type = type;
	}

	public String getType() {
		return this.type;
	}

}