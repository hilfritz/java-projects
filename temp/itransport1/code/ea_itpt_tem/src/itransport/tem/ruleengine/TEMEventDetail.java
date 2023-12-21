package itransport.tem.ruleengine;

import java.lang.reflect.Field;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.WordUtils;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.TEMEvent;
import itransport.tem.constants.ExpresswayName;
import itransport.tem.constants.LocationCode;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.emas.VMSMsgProcessor;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public class TEMEventDetail extends TEMEvent {

	private static final Log LOG = LogFactory.getLog(TEMEventDetail.class);
	private static DataConfig dataConfig = DataConfig.getDataConfig();

	private int eventEwayType = 0;
	private int multiEventType = 0;
	private float qLength = -99.0F;
	private String typeDetailForVMS = "";
	private float realDnPointKm = 0.00F;
	private float realUpPointKm = -1.0F;
	private float dnPointKmOfUpEvent = -1.0F;
	private float dnPointKmOfDnEvent = -1.0F;
	private String eventType;
	private String eventSubType;
	private int flagOfAffectingKPE = -1;
	private int flagOfAffectingMCE = -1; // WangDa added for MCE version
	private int kpeMultiEventType;
	private int mceMultiEventType; // WangDa added for MCE version
	/** store the eway end reference point - EWAY_CONFIG */
	private float ewayERP;
	/** store the eway road name - EWAY_CONFIG */
	private String ewayRoadName;

	// ST: added for EA
	private String eaId = "";
	private String shortRoadName = "";
	private String slipDesc = "";

	public String getEwayDir() {
		String ewayDir = "not defined";
		final int dir = getDir();
		final String road_name = getRoadName().trim();

		Config config = new Config();
		ewayDir = config.getEwayDir(dir, road_name);

		return ewayDir;
	}

	public final int getMultiEventType() {
		return this.multiEventType;
	}

	public final void setMultiEventType(final int multiEventType) {
		this.multiEventType = multiEventType;
	}

	public int getEventEwayType() {
		return this.eventEwayType;
	}

	public void setEventEwayType(final int eventEwayType) {
		this.eventEwayType = eventEwayType;
	}

	public void setEventTypeVMSMsg() throws TEMException {
		final VMSMsgProcessor vmsMsgProc = new VMSMsgProcessor();
		this.eventType = vmsMsgProc.getEventType(getType());
		this.eventSubType = vmsMsgProc.getEventTypeDetail(getType(), getTypeDetail());
	}

	public TEMEventDetail() throws TEMException {
		final VMSMsgProcessor v = new VMSMsgProcessor();
		this.eventType = v.getEventType(getType());
		this.eventSubType = v.getEventTypeDetail(getType(), getTypeDetail());

		this.setRealDnPointKm(getDnPointKm());
		this.setRealUpPointKm(getUpPointKm());
	}

	public TEMEventDetail(final TEMEvent event) throws TEMException {
		super(event);

		this.setRealDnPointKm(getDnPointKm());
		this.setRealUpPointKm(getUpPointKm());

		try {
			if ((getLocType() == DataConfig.LOC_TYPE_OPEN_EWAY || getLocType() == DataConfig.LOC_TYPE_TUNNEL)
					&& (getLocCode() == LocationCode.EWAY_EXIT || getLocCode() == LocationCode.EWAY_ENTRANCE)) {
				float exitKmOnEway = -99F;
				String exitEntKmMark = "NA";

				if (getLocType() == DataConfig.LOC_TYPE_TUNNEL) {
					exitEntKmMark = dataConfig.getEntExiKmMark(getRoadName(), getLocType(), getLocCode(),
							getLocDetail(), getDir(), Boolean.TRUE);
				} else {
					exitEntKmMark = dataConfig.getEntExiKmMark(getRoadName(), getLocType(), getLocCode(),
							getLocDetail(), getDir(), Boolean.FALSE);
				}

				if (!exitEntKmMark.equals("") && !ExpresswayName.TUN.equals(getRoadName())
						&& getLocCode() == LocationCode.EWAY_EXIT) {
					exitKmOnEway = Float.parseFloat(exitEntKmMark);

					// store the exit or entrance km mark
					setExitEntKmMark(exitKmOnEway);

					setDnPointKm(exitKmOnEway);
					setUpPointKm(exitKmOnEway);
				}

				// Entao 16 May 2014
				// If event happens at Exit, the ewayCongtEndPointKm will be at the down stream of exitKmOnEway
				// 
				////if (getDir() == 1) {
				////	// Add validation on exitKmOnEway to prevent CongtStatus from been set to 0 for "TUN" events
				////	if (getEwayCongtEndPointKm() >= exitKmOnEway && exitKmOnEway > 0.0F) {
				////		setEwayCongtEndPointKm(TEMPpty.notAppKm);
				////		setCongtStatus(0);
				////	}
				////} else if (getEwayCongtEndPointKm() <= exitKmOnEway && getEwayCongtEndPointKm() > 0.0F) {
				////	setEwayCongtEndPointKm(TEMPpty.notAppKm);
				////	setCongtStatus(0);
				////}
			}

			if (event.getCongtStatus() == 0) {
				try {
					setEwayCongtEndPointKm(event.getDnPointKm());
				} catch (Exception e) {
					LOG.error("Error while setting the eway congt end point: " + e.getMessage(), e);
				}
			}

			if (event.getRoadName().equals(ExpresswayName.TUN)) {
				setRoadName(ExpresswayName.CTE);
			}

			setEventTypeVMSMsg();
			setQLength();
		} catch (TEMException e) {
			LOG.error("Error while initializing TEMEventDetail: " + e.getMessage(), e);
		}
	}

	public void setQLength() {
		if (getCongtStatus() == 0) {
			this.setQLength(0.0F);
		} else {
			LOG.debug("dnPoint=" + getDnPointKm() + ", EwayCongtEndPointKm=" + getEwayCongtEndPointKm());
			this.setQLength(Math.abs(getDnPointKm() - getEwayCongtEndPointKm()));
		}

	}

	public void setQLength(final float qLength) {
		this.qLength = qLength;
	}

	public float getQLength() {
		return this.qLength;
	}

	public void setTypeDetailForVMS(final String typeDetailForVMS) {
		this.typeDetailForVMS = typeDetailForVMS;
	}

	public String getTypeDetailForVMS() {
		return this.typeDetailForVMS;
	}

	public int getTotalNumberOfLane() {
		String temp = "not found";
		temp = getLaneBlockage().substring(5, 11);
		final char[] tempChar = temp.toCharArray();
		int k = 0;

		for (int i = 0; i < tempChar.length; ++i) {
			if (tempChar[i] != '9') {
				++k;
			}
		}
		return k;
	}

	// TODO: Need to check this method. Should be "return !((c[5] == '1') || ..."
	public boolean isTotalClosure() {
		char[] c = new char[11];
		c = getLaneBlockage().toCharArray();

		return !((c[5] == '1') || (c[6] == '1') || (c[7] == '1') || (c[8] == '1') || (c[9] == '1') || (c[10] == '1'));
	}

	public boolean isEixtOnTheRight() {
		return TEMPpty.isEwayRightExits(this.getLocDetail());
	}

	public void setRealDnPointKm(final float realDnPointKm) {
		this.realDnPointKm = realDnPointKm;
	}

	public float getRealDnPointKm() {
		return this.realDnPointKm;
	}

	public void setDnPointKmOfUpEvent(final float dnPointKmOfUpEvent) {
		this.dnPointKmOfUpEvent = dnPointKmOfUpEvent;
	}

	public float getDnPointKmOfUpEvent() {
		return this.dnPointKmOfUpEvent;
	}

	public void setDnPointKmOfDnEvent(final float dnPointKmOfDnEvent) {
		this.dnPointKmOfDnEvent = dnPointKmOfDnEvent;
	}

	public float getDnPointKmOfDnEvent() {
		return this.dnPointKmOfDnEvent;
	}

	public void setRealUpPointKm(final float realUpPointKm) {
		this.realUpPointKm = realUpPointKm;
	}

	public float getRealUpPointKm() {
		return this.realUpPointKm;
	}

	public int getFlagOfAffectingKPE() {
		return flagOfAffectingKPE;
	}

	public void setFlagOfAffectingKPE(int flagOfAffectingKPE) {
		this.flagOfAffectingKPE = flagOfAffectingKPE;
	}

	public float getEwayERP() {
		return ewayERP;
	}

	public void setEwayERP(float ewayERP) {
		this.ewayERP = ewayERP;
	}

	public String getEwayRoadName() {
		return this.ewayRoadName;
	}

	public void setEwayRoadName(String ewayRoadName) {
		this.ewayRoadName = ewayRoadName;
	}

	public String toString() {
		final StringBuffer evtDetails = new StringBuffer();

		evtDetails.append("IR_ID=");
		evtDetails.append(getIrId());
		evtDetails.append("; TYPE=");
		evtDetails.append(getType());
		evtDetails.append("; END_TIME=");
		evtDetails.append(getEndTime());
		evtDetails.append("; DIR=");
		evtDetails.append(getDir());
		evtDetails.append("; ROADNAME=");
		evtDetails.append(getRoadName());
		evtDetails.append("; UP_POINT=");
		evtDetails.append(getUpPointKm());
		evtDetails.append("; DN_POINT=");
		evtDetails.append(getDnPointKm());
		evtDetails.append("; REAL_UP_POINT=");
		evtDetails.append(getRealUpPointKm());
		evtDetails.append("; REAL_DN_POINT=");
		evtDetails.append(getRealDnPointKm());
		evtDetails.append("; UP_NODE=");
		evtDetails.append(getUpNodeID());
		evtDetails.append("; DN_NODE=");
		evtDetails.append(getDnNodeID());
		evtDetails.append("; LOC_TYPE=");
		evtDetails.append(getLocType());
		evtDetails.append("; LOC_CODE=");
		evtDetails.append(getLocCode());
		evtDetails.append("; LOC_DETAIL=");
		evtDetails.append(getLocDetail());
		evtDetails.append("; VERISTATE=");
		evtDetails.append(getVerifyState());
		evtDetails.append("; LANE_BLK=");
		evtDetails.append(getLaneBlockage());
		evtDetails.append("; CONGT_STATUS=");
		evtDetails.append(getCongtStatus());
		evtDetails.append("; CONGT_END_TIME=");
		evtDetails.append(getCongtEndTime());
		evtDetails.append("; CONGT_END_PT=");
		evtDetails.append(getEwayCongtEndPointKm());
		evtDetails.append("; CUM_CONGT_END_PT=");
		evtDetails.append(getCumCongtEndPointKm());
		evtDetails.append("; TIME_REMOVE=");
		evtDetails.append(getWreckageRemovalTime());
		evtDetails.append("; LINKED_IR_ID=");
		evtDetails.append(getLinkIRID());
		evtDetails.append("; DISPLAY_IR_ID=");
		evtDetails.append(getDisplayLinkIrId());
		evtDetails.append("; TYPE_DETAIL=");
		evtDetails.append(getTypeDetail());

		return String.valueOf(evtDetails);
	}

	public int getKPEMultiEventType() {
		return kpeMultiEventType;
	}

	public void setKPEMultiEventType(int theType) {
		this.kpeMultiEventType = theType;
	}

	/**
	 * Get MCE Multiple Event Type
	 * 
	 * @author WangDa
	 * @return
	 */
	public int getMceMultiEventType() {
		return mceMultiEventType;
	}

	/**
	 * Set MCE Multiple Event Type
	 * 
	 * @author WangDa
	 * @param mceMultiEventType
	 */
	public void setMceMultiEventType(int mceMultiEventType) {
		this.mceMultiEventType = mceMultiEventType;
	}

	public boolean compareLaneBlockage(String theLaneBlockage) {
		char[] thisLaneBlock = this.getLaneBlockage().toCharArray();
		char[] newLaneBlock = theLaneBlockage.toCharArray();
		boolean isSame = true;

		for (int i = 1; i < thisLaneBlock.length; i++) {
			if (thisLaneBlock[i] == newLaneBlock[i]) {
				continue;
			} else if ((thisLaneBlock[i] == '2' || thisLaneBlock[i] == '3' || thisLaneBlock[i] == '4')
					&& (newLaneBlock[i] == '2' || newLaneBlock[i] == '3' || newLaneBlock[i] == '4')) {
				continue;
			} else {
				isSame = false;
			}
		}
		return isSame;
	}

	// public void FullGraphicRefDir(TEMEvent event, EaObject eaObj) throws SQLException {
	//
	// OracleResultSet rs = null;
	// OracleResultSet rs1 = null;
	// OracleResultSet rs2 = null;
	//
	//
	//
	// int eacId = event.getIrId();
	// float dnPoint = event.getDnPointKm();
	// String kmSign = "";
	//
	// if (event.getDir()==1){ // event dir =1
	// kmSign = "<";
	// }else{ // event dir =2
	// kmSign = ">";
	//
	// }
	//
	// DBConnect dbLive = null;
	//
	// try {
	//
	// // Step 1 - calculate the first reference point at the upstream of the incident
	// // Step 2 - get the direction of the reference point in Step 1
	// // Step 3 - if the IR DIR is 1, the direction got in Step 2 is 1 or 0,
	// // use the left hand side road as ref roads
	// // if the IR DIR is 1, the direction got in Step 2 is 2,
	// // use the right hand side road as ref roads
	//
	//
	// String sql_string = "SELECT DIR FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '" + eacId
	// + "' AND REF_POINT = (SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '" + eacId
	// + "' AND REF_POINT " + kmSign + dnPoint + ")";
	//
	// LOG.trace("yl0000000_refRoadDir_sql_string= " + sql_string);
	//
	// dbLive = DBConnect.getLiveConnection();
	//
	// rs = dbLive.executeQuery(sql_string);
	// rs.next();
	//
	// int getDirValue = rs.getInt(1);
	// LOG.trace("yl000000_getDirValue= " + getDirValue);
	//
	//
	// if (getDirValue == 0 || getDirValue == 1){ // use left hand side road as ref road
	//
	//
	// String sql_string1 = "SELECT OBJ_NAME FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '" + eacId
	// + "' AND REF_POINT = (SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '" + eacId
	// + "' AND REF_POINT " + kmSign + dnPoint +
	// " ) AND OBJ_TYPE IN ('CN','LR','REFPT') AND DIR IN (0,1) ORDER BY REF_POINT DESC";
	//
	// LOG.trace("yl0000000_leftRefRoad_sql_string1= " + sql_string1);
	//
	//
	// rs1 = dbLive.executeQuery(sql_string1);
	// rs1.next(); // get the reference road name upstream of the incident
	// String getUpStreamLeftRefName = rs1.getString(1);
	// LOG.trace("yl000000_getFirstLeftRefName1= " + rs1.getString(1));
	//
	//
	// String sql_string2 = "SELECT OBJ_NAME FROM EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '" + eacId
	// + "' AND REF_POINT > (SELECT MAX(REF_POINT) FROM DBO.EAC_OBJECT_LAYOUT WHERE OBJ_LOCATION_ID = '" + eacId
	// + "' AND REF_POINT " + kmSign + dnPoint +
	// " ) AND OBJ_TYPE IN ('CN','LR','REFPT') AND DIR IN (0,1) ORDER BY REF_POINT ASC";
	//
	// LOG.trace("yl0000000_leftRefRoad_sql_string2= " + sql_string2);
	//
	//
	// rs2 = dbLive.executeQuery(sql_string2);
	// rs2.next(); // get the reference road name downstream of the incident
	//
	// String getDnStreamLeftRefName = rs2.getString(1);
	//
	// LOG.trace("yl000000_getFirstLeftRefName2= " + rs2.getString(1));
	//
	//
	// }
	//
	// } catch (SQLException e) {
	// LOG.error("Error in getRefRoadDirFromDatabase(). " + e.getMessage(), e);
	// } finally {
	// try {
	// if (rs != null) {
	// rs.close();
	// }
	// if (rs1 != null) {
	// rs1.close();
	// }
	// if (rs2 != null) {
	// rs2.close();
	// }
	//
	// dbLive.dbClose();
	// } catch (SQLException e) {
	// LOG.error("Error in initEventMsgCodesFromDatabase(). " + e.getMessage(), e);
	// }
	//
	// }
	//
	// }

	public void setEaId(String eaCorridor) {
		this.eaId = eaCorridor;
	}

	public String getEaId() {
		return eaId;
	}

	public void setShortRoadName(String shortRoadName) {
		this.shortRoadName = shortRoadName;
	}

	public String getShortRoadName() {
		return shortRoadName;
	}

	public void setSlipDesc(String slipDesc) {
		this.slipDesc = slipDesc;
	}

	public String getSlipDesc() {
		return slipDesc;
	}

	/**
	 * Method to get the MCE flag
	 * 
	 * @author WangDa
	 * @return
	 */
	public int getFlagOfAffectingMCE() {
		return flagOfAffectingMCE;
	}

	/**
	 * Method to set the MCE flag
	 * 
	 * @author WangDa
	 * @param flagOfAffectingMCE
	 */
	public void setFlagOfAffectingMCE(int flagOfAffectingMCE) {
		this.flagOfAffectingMCE = flagOfAffectingMCE;
	}

	public synchronized boolean equals(Object obj) {
		boolean result = false;
		if (obj instanceof TEMEventDetail) {
			if (this.getIrId() == ((TEMEventDetail) obj).getIrId()) {
				return result = true;
			}
		}

		return result;
	}

	public int hashCode() {
		return new HashCodeBuilder(17, 31).append(this.getIrId()).toHashCode();
	}

	public final void setRoadName_Capitalize() {
		this.setRoadName(capitalizeEERoadName(this.getRoadName()));
	}

	/**
	 * TO capitalize road name
	 * 
	 * @param roadName
	 *            - the road name
	 * @return the capitalized road name
	 */
	private final String capitalizeEERoadName(final String roadName) {
		final Pattern regexPattern = Pattern.compile("([\\w ']*)\\(([\\w ']*)\\)", Pattern.CASE_INSENSITIVE);

		String output = WordUtils.capitalizeFully(roadName, new char[] { '(', ' ' });

		final Matcher m = regexPattern.matcher(output);
		if (m.find()) {
			Field[] fields = ExpresswayName.class.getDeclaredFields();
			for (int i = 0; i < fields.length; i++) {
				if (ExpresswayName.TUN.equals(fields[i].getName())) {
					continue;
				}

				if (fields[i].getName().equalsIgnoreCase(m.group(1).trim())) {
					output = output.replace(m.group(1), m.group(1).toUpperCase());
				}
				if (fields[i].getName().equalsIgnoreCase(m.group(2).trim())) {
					output = output.replace(m.group(2), m.group(2).toUpperCase());
				}
			}
		}
		else {
			Field[] fields = ExpresswayName.class.getDeclaredFields();
			for (int i = 0; i < fields.length; i++) {
				if (ExpresswayName.TUN.equals(fields[i].getName())) {
					continue;
				}

				if (fields[i].getName().equalsIgnoreCase(output)) {
					output = output.toUpperCase();
				}
			}
		}

		return output;
	}
}