package itransport.tem.ruleengine.emasarterial;

import java.sql.SQLException;
import java.util.StringTokenizer;
import java.util.regex.Pattern;
import oracle.jdbc.OracleResultSet;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import itransport.tem.common.emasarterial.ActionEmasArterial;
import itransport.tem.db.DBConnect;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class AVMSSign extends ActionEmasArterial {
	private static final Log LOG = LogFactory.getLog(AVMSSign.class);
	private String msg = ",";
	private String actionAdvisoryMsg = ",";
	private String flashCode = "";
	private String zoneType = "";
	private int zoneTypeCode = -1;
	private int zoneTypeCodeShared = -1; // WangDa added for EAC full graphic
											// multiple incidents
	private float kmMark = (float) 0.00;
	private String junctionName = "";
	private String picCode = "";
	private int eventNo;
	private boolean shared = false;
	private int locCode = 0;
	private String colorCode = ",";
	private int dir = 0;
	private int isCnLrAvms = 0;
	private String CnLrAvmsRelatedCnLr = ""; // determine the Cn/Lr AVMS located
												// on which Cn/Lr
	private String CnLrRelativeLocOnEac = ""; // determine the Cn/Lr relative
												// location on Eac

	public AVMSSign(final String objId) {
		super();
		setEqtSiteID(objId);
	}

	public AVMSSign(String objId, int locCode, float kmMark, String zoneType,
			int zoneTypeCode) {
		super();

		setLocCode(locCode);
		setEqtSiteID(objId);
		setKmMark(kmMark);
		setZoneType(zoneType);
		setZoneTypeCode(zoneTypeCode);
	}

	public AVMSSign(String objId, int locCode, float kmMark, String zoneType,
			int zoneTypeCode, int direction) {
		super();

		OracleResultSet rs = null;
		OracleResultSet rs1 = null;
		OracleResultSet rs2 = null;

		DBConnect dbLive = null;

		try {

			String sql_string = "SELECT OBJ_TYPE, LOC_CODE FROM EAC_OBJECT_LAYOUT WHERE OBJ_ID= '"
					+ objId + "'";

			// LOG.trace("yl2222_determineWhetherAvmsOnCnLr_string= " +
			// sql_string);

			dbLive = DBConnect.getLiveConnection();

			rs = dbLive.executeQuery(sql_string);
			rs.next();
			String objType = rs.getString(1);
			int locationCode = rs.getInt(2);

			LOG.trace("yl2222_Cn/Lr vms id= " + objId);
			// LOG.trace("yl2222_objType= " + rs.getString(1));
			// LOG.trace("yl2222_locationCode= " + rs.getInt(2));

			if ((objType.equals("RVMS") || objType.equals("CVMS"))
					&& (locationCode == 1 || locationCode == 2)) {
				this.setIsCnLrAvms(1);

				String sql_string1 = "SELECT OBJ_LOCATION_ID FROM EAC_OBJECT_LAYOUT WHERE OBJ_ID= '"
						+ objId + "'";

				rs1 = dbLive.executeQuery(sql_string1);
				rs1.next();
				String objLocationId = rs1.getString(1);
				this.setCnLrAvmsRelatedCnLr(objLocationId);
				this.getCnLrAvmsRelatedCnLr();

				LOG.trace("Cn/Lr vms corresponding Cn/Lr obj: " + objLocationId);

				String sql_string2 = " SELECT REF_POINT FROM EAC_OBJECT_LAYOUT WHERE OBJ_ID= '"
						+ objLocationId + "'";
				rs2 = dbLive.executeQuery(sql_string2);
				rs2.next();
				String refPointOfVmsBaseEac = rs2.getString(1);

				this.setCnLrRelativeLocOnEac(refPointOfVmsBaseEac);
				this.getCnLrRelativeLocOnEac();

				LOG.trace("Cn/Lr vms corresponding Cn/Lr obj reletive location on Eac: "
						+ refPointOfVmsBaseEac);

			} else {
				this.setIsCnLrAvms(0);

			}

			// YL
			// LOG.trace("checkCnLrAvmsFromDatabase_IsCnLrAvms= " +
			// this.getIsCnLrAvms());

		} catch (SQLException e) {
			LOG.error(
					"Error in checkCnLrAvmsFromDatabase(). " + e.getMessage(),
					e);
		} finally {
			try {
				if (rs != null) {
					rs.close();
				}
				if (rs1 != null) {
					rs1.close();
				}
				if (rs2 != null) {
					rs2.close();
				}
				dbLive.dbClose();
			} catch (SQLException e) {
				LOG.error(
						"Error in checkCnLrAvmsFromDatabase(). "
								+ e.getMessage(), e);
			}

		}

		setLocCode(locCode);
		setEqtSiteID(objId);
		setKmMark(kmMark);
		setZoneType(zoneType);
		setZoneTypeCode(zoneTypeCode);
		setDir(direction);
	}

	public AVMSSign() {
		super();
	}

	// YL: 06/21/2012 added for EA full graphic display for AVMS on CN/LR, event
	// on CN/LR
	public final int getIsCnLrAvms() {

		return this.isCnLrAvms;

	}

	public final void setIsCnLrAvms(final int isCnLrAvms) {
		this.isCnLrAvms = isCnLrAvms;
	}

	public final String getCnLrAvmsRelatedCnLr() {

		return this.CnLrAvmsRelatedCnLr;

	}

	public final void setCnLrAvmsRelatedCnLr(final String CnLrAvmsRelatedCnLr) {
		this.CnLrAvmsRelatedCnLr = CnLrAvmsRelatedCnLr;
	}

	public final String getCnLrRelativeLocOnEac() {

		return this.CnLrRelativeLocOnEac;

	}

	public final void setCnLrRelativeLocOnEac(final String CnLrRelativeLocOnEac) {
		this.CnLrRelativeLocOnEac = CnLrRelativeLocOnEac;
	}

	// end of YL adding

	public String getCommandList() {
		if (getPicCode().indexOf(TEMPpty.msgPageDelimiter) > 0) {
			return getCommandListNoDelay().concat(TEMPpty.msgTokenDelimiter)
					.concat(String.valueOf(getDelay()))
					.concat(TEMPpty.msgPageDelimiter)
					.concat(String.valueOf(getDelay()));
		} else {
			String CommandListNoDelay = getCommandListNoDelay();
			return getCommandListNoDelay().concat(TEMPpty.msgTokenDelimiter)
					.concat(String.valueOf(getDelay()));
		}
	}

	public String getCommandListNoDelay() {
		final StringBuffer cmd = new StringBuffer();

		// Format is
		// pg1_template1/pg2_template|pg1_piccode1,pg1_piccode2/pg2_piccode1,pg2_piccode2|pg1_flashcode/pg2_flashcode|7777777,7777777,555555|pg1_msg1,pg_1msg2,pg_1msg3/pg2_msg1,pg2-msg2,pg2_msg3
		cmd.append(getDisplayMode());
		cmd.append(TEMPpty.msgTokenDelimiter).append(getToggleMode());

		// if pic code is toggled and msg not toggled, need to repeat the msg
		// (hence the color code, template id, flash code)
		if (getPicCode().indexOf(TEMPpty.msgPageDelimiter) > 0) {
			if (getTemplateId().indexOf(TEMPpty.msgPageDelimiter) == -1) {
				String doubleTemplate = getTemplateId()
						+ TEMPpty.msgPageDelimiter + getTemplateId();
				cmd.append(TEMPpty.msgTokenDelimiter).append(doubleTemplate);
			} else {
				cmd.append(TEMPpty.msgTokenDelimiter).append(getTemplateId());
			}

			cmd.append(TEMPpty.msgTokenDelimiter).append(getPicCode());

			if (getFlashCode().indexOf(TEMPpty.msgPageDelimiter) == -1) {
				String doubleFlash = getFlashCode() + TEMPpty.msgPageDelimiter
						+ getFlashCode();
				cmd.append(TEMPpty.msgTokenDelimiter).append(doubleFlash);
			} else {
				cmd.append(TEMPpty.msgTokenDelimiter).append(getFlashCode());
			}

			if (getColorCode().indexOf(TEMPpty.msgPageDelimiter) == -1) {
				// the format is : line1Page1<page delimiter>line2Page1<line
				// delimiter>line2Page2<page
				// delimiter>line2Page2
				// 28-Mar-2011: change format of toggling message to: Page1<Page
				// Delimiter>Page2(Jenny)
				String doubledColor = getColorCode() + TEMPpty.msgPageDelimiter
						+ getColorCode();
				cmd.append(TEMPpty.msgTokenDelimiter).append(doubledColor);
			} else {
				cmd.append(TEMPpty.msgTokenDelimiter).append(getColorCode());
			}

			if (getMsg().indexOf(TEMPpty.msgPageDelimiter) == -1) {
				// the format is : line1Page1<page delimiter>line2Page1<line
				// delimiter>line2Page2<page
				// delimiter>line2Page2
				// 28-Mar-2011: change format of toggling message to: Page1<Page
				// Delimiter>Page2(Jenny)
				final String stCmd = getMsg();
				String doubledMsg = stCmd + TEMPpty.msgPageDelimiter + stCmd;
				cmd.append(TEMPpty.msgTokenDelimiter).append(doubledMsg);
			} else {
				cmd.append(TEMPpty.msgTokenDelimiter).append(getMsg());
			}
		} else {
			cmd.append(TEMPpty.msgTokenDelimiter).append(getTemplateId());
			cmd.append(TEMPpty.msgTokenDelimiter).append(getPicCode());
			cmd.append(TEMPpty.msgTokenDelimiter).append(getFlashCode());
			cmd.append(TEMPpty.msgTokenDelimiter).append(getColorCode());
			cmd.append(TEMPpty.msgTokenDelimiter).append(getMsg());
		}
		return cmd.toString();
	}

	public void setCommandList(String paramString) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(paramString,
				TEMPpty.msgTokenDelimiter);

		String displayModeString = "";
		String toggleModeString = "";
		String templateIdString = "";
		String picCodeString = "";
		String newflashCode = "";
		String newmsg = ",";
		int delay = 0;
		String colorCode = "";

		try {
			displayModeString = stCmd.nextToken();
			toggleModeString = stCmd.nextToken();
			templateIdString = stCmd.nextToken();
			picCodeString = stCmd.nextToken();
			newflashCode = stCmd.nextToken();
			colorCode = stCmd.nextToken();
			newmsg = stCmd.nextToken();
			delay = Integer.parseInt(stCmd.nextToken());

			setDisplayMode(displayModeString);
			setToggleMode(toggleModeString);
			setTemplateId(templateIdString);
			setPicCode(picCodeString);
			setFlashCode(newflashCode);
			setColorCode(colorCode);
			setMsg(newmsg);
			setDelay(delay);

		} catch (final Exception e) {
			LOG.error(this.eqtCtrlType + " setCommandList(): " + e.getMessage());
			throw new TEMException(this.eqtCtrlType
					+ " setCommandListNoDelay(): " + e.getMessage(), e);
		}
	}

	public void setCommandListNoDelay(String paramString) throws TEMException {

		// 04-13-2011 modified for the EA Revert IP error (YL)

		// final StringTokenizer stCmd = new StringTokenizer(paramString,
		// TEMPpty.msgTokenDelimiter);
		//
		// String templateIdString = "";
		// String picCodeString = "";
		// int newflashCode = 0;
		// String colorCode = "";
		// String newmsg = ",";
		// try {
		//
		// this.eqtCtrlType = "AVMS";
		//
		// templateIdString = stCmd.nextToken();
		// picCodeString = stCmd.nextToken();
		// newflashCode = Integer.parseInt(stCmd.nextToken());
		// colorCode = stCmd.nextToken();
		// newmsg = stCmd.nextToken();

		final String[] tokens = paramString.split(
				Pattern.quote(TEMPpty.msgTokenDelimiter), -1);
		LOG.debug(paramString+"|(PARAMSTRING END)");

		String displayModeString = "";
		String toggleModeString = "";
		String templateIdString = "";
		String picCodeString = "";
		String flashCode = "";
		String colorCode = "";
		String newmsg = ",";

		try {

			// eqtCtrlType should set outside and not defaulted to "AVMS"
			// this.eqtCtrlType = "AVMS";

			displayModeString = tokens[0];
			LOG.trace("displayModeString= " + displayModeString);

			toggleModeString = tokens[1];
			LOG.trace("toggleModeString= " + toggleModeString);

			templateIdString = tokens[2];
			LOG.trace("templateIdString= " + templateIdString);

			picCodeString = tokens[3];
			LOG.trace("picCodeString= " + picCodeString);

			flashCode = tokens[4];
			LOG.trace("flashCode= " + flashCode);

			colorCode = tokens[5];
			LOG.trace("colorCode= " + colorCode);

			newmsg = tokens[6];
			LOG.trace("newmsg= " + newmsg + "|(END CMD)");

			// END OF MODIFICATION

			setDisplayMode(displayModeString);
			setToggleMode(toggleModeString);
			setTemplateId(templateIdString);
			setPicCode(picCodeString);
			setFlashCode(flashCode);
			setColorCode(colorCode);
			setMsg(newmsg);

		} catch (final Exception e) {
			LOG.error(this.eqtCtrlType + " setCommandListNoDelay(): "
					+ e.getMessage());
			throw new TEMException(this.eqtCtrlType
					+ " setCommandListNoDelay(): " + e.getMessage(), e);
		}
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getMsg() {
		return msg;
	}

	public void setActionAdvisoryMsg(String actionAdvisoryMsg) {
		this.actionAdvisoryMsg = actionAdvisoryMsg;
	}

	public String getActionAdvisoryMsg() {
		return actionAdvisoryMsg;
	}

	public void setFlashCode(String flashCode) {
		this.flashCode = flashCode;
	}

	public String getFlashCode() {
		return flashCode;
	}

	public void setZoneType(String zoneType) {
		this.zoneType = zoneType;
	}

	public String getZoneType() {
		return zoneType;
	}

	public void setZoneTypeCode(int zoneTypeCode) {
		this.zoneTypeCode = zoneTypeCode;
	}

	public int getZoneTypeCode() {
		return zoneTypeCode;
	}

	public void setKmMark(float kmMark) {
		this.kmMark = kmMark;
	}

	public float getKmMark() {
		return kmMark;
	}

	public String getJunctionName() {
		return junctionName;
	}

	public void setJunctionName(String junctionName) {
		this.junctionName = junctionName;
	}

	public String toString() {

		StringBuffer strBuffer = new StringBuffer();
		strBuffer.append(this.getEqtSiteID());
		strBuffer.append(" - ");
		strBuffer.append(this.getZoneTypeCode());
		strBuffer.append(" (");
		strBuffer.append(this.getZoneType());
		strBuffer.append(") - CmdList = ");
		strBuffer.append(this.getCommandList());
		strBuffer.append(" - Junction name = ");
		strBuffer.append(this.getJunctionName());
		return strBuffer.toString();
	}

	public void setPicCode(String picCode) {
		this.picCode = picCode;
	}

	public String getPicCode() {
		return picCode;
	}

	public void setShared(boolean shared) {
		this.shared = shared;
	}

	public boolean isShared() {
		return shared;
	}

	public void setEventNo(int eventNo) {
		this.eventNo = eventNo;
	}

	public int getEventNo() {
		return eventNo;
	}

	public void setLocCode(int locCode) {
		this.locCode = locCode;
	}

	public int getLocCode() {
		return locCode;
	}

	public void setColorCode(String colorCode) {
		this.colorCode = colorCode;
	}

	public String getColorCode() {
		return colorCode;
	}

	public int isSameID(final String ID) {
		int output = 0;
		if (this.eqtSiteID.equals(ID)) {
			output = 1;
		}
		return output;
	}

	public void setDir(int dir) {
		this.dir = dir;
	}

	public int getDir() {
		return dir;
	}

	/**
	 * Get the shared Zone Type Code for EAC multiple incidents.
	 * 
	 * @author WangDa
	 * @return
	 */
	public int getZoneTypeCodeShared() {
		return zoneTypeCodeShared;
	}

	/**
	 * Set the shared Zone Type Code for EAC multiple incidents based on the
	 * Zone Type Code for the 2 EAC IRs.
	 * 
	 * 1 - Alert Zone 2 - Jam Zone 3 - Guide Zone
	 * 
	 * @author WangDa
	 * @param zoneTypeCodeShared
	 */
	public void setZoneTypeCodeShared(int zoneTypeCodeShared) {
		if (zoneTypeCodeShared < this.zoneTypeCode)
			this.zoneTypeCodeShared = zoneTypeCodeShared;
		else
			this.zoneTypeCodeShared = this.zoneTypeCode;

		LOG.trace("zoneTypeCodeShare = " + zoneTypeCodeShared);
	}

}
