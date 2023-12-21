package itransport.tem.common;

import itransport.tem.ime.TEMException;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

public abstract class TEMBase {
	private static DataConfig dataConf = DataConfig.getDataConfig();

	String[] irTypeList = dataConf.getAllCodes(1);

	public static final int LOCATION_TYPE_MIN = dataConf.getCodeMin(7);
	public static final int LOCATION_TYPE_MAX = dataConf.getCodeMax(7);

	public static final int LOCATION_CODE_MIN = dataConf.getCodeMin(17);
	public static final int LOCATION_CODE_MAX = dataConf.getCodeMax(17);

	String[] irLaneList = dataConf.getAllCodes(9);

	public static final int TYPE_DETAIL_MAX = dataConf.getCodeMaxForTypeDetail();
	private int type;
	private int dir;
	private String roadName;
	private float upPointKm;
	private float dnPointKm;
	private int upNodeID;
	private int dnNodeID;
	private int locType;
	private int locCode;
	private String locDetail;
	private String laneBlockage;
	private float ewayCongtEndPointKm;
	private int typeDetail;
	private int dangerType;

	public int getType() {
		return this.type;
	}

	public int getDir() {
		return this.dir;
	}

	public String getRoadName() {
		return this.roadName;
	}

	public float getUpPointKm() {
		return this.upPointKm;
	}

	public float getDnPointKm() {
		return this.dnPointKm;
	}

	public int getUpNodeID() {
		return this.upNodeID;
	}

	public int getDnNodeID() {
		return this.dnNodeID;
	}

	public int getLocType() {
		return this.locType;
	}

	public int getLocCode() {
		return this.locCode;
	}

	public String getLocDetail() {
		return this.locDetail;
	}

	public String getLaneBlockage() {
		return this.laneBlockage;
	}

	public float getEwayCongtEndPointKm() {
		return this.ewayCongtEndPointKm;
	}

	public int getTypeDetail() {
		return this.typeDetail;
	}
	
	public int getDangerType() {
		return this.dangerType;
	}

	public void setType(final int newType) throws TEMException {
		boolean isTypeFound = false;
		for (int i = 0; i < this.irTypeList.length; ++i) {
			if (newType == Integer.parseInt(this.irTypeList[i])) {
				this.type = newType;
				isTypeFound = true;
				break;
			}
		}
		if (isTypeFound == false) {
			throw new TEMException("Attempted to set an unknown TYPE: " + newType);
		}
	}

	public void setDir(final int newDir) throws TEMException {
		if ((newDir >= TEMPpty.notAppDir) && (newDir <= TEMPpty.dirMax)) {
			this.dir = newDir;
		} else {
			throw new TEMException("Attempted to set an unknown DIR: ".concat(String.valueOf(newDir)));
		}
	}

	public void setRoadName(final String newRoadName) {
		if (newRoadName.length() > TEMPpty.roadnameMaxLength) {
			this.roadName = newRoadName.substring(0, TEMPpty.roadnameMaxLength + 1);
		} else {
			this.roadName = newRoadName;
		}
	}

	public void setUpPointKm(final float newUpPointKm) throws TEMException {
		if ((newUpPointKm >= TEMPpty.notAppKm) && (newUpPointKm <= TEMPpty.kmMarkMax)) {
			this.upPointKm = newUpPointKm;
		} else {
			throw new TEMException("Attempted to set UP_POINT out of range: ".concat(String.valueOf(newUpPointKm)));
		}
	}

	public void setDnPointKm(final float newDnPointKm) throws TEMException {
		if ((newDnPointKm >= TEMPpty.notAppKm) && (newDnPointKm <= TEMPpty.kmMarkMax)) {
			this.dnPointKm = newDnPointKm;
		} else {
			throw new TEMException("Attempted to set DN_POINT out of range: ".concat(String.valueOf(newDnPointKm)));
		}
	}

	public void setUpNodeID(final int newUpNodeID) throws TEMException {
		if ((newUpNodeID >= TEMPpty.notAppNodeId) && (newUpNodeID <= TEMPpty.nodeIdMax)) {
			this.upNodeID = newUpNodeID;
		} else {
			throw new TEMException("Attempted to set UP_NODE_ID out of range: ".concat(String.valueOf(newUpNodeID)));
		}
	}

	public void setDnNodeID(final int newDnNodeID) throws TEMException {
		if ((newDnNodeID >= TEMPpty.notAppNodeId) && (newDnNodeID <= TEMPpty.nodeIdMax)) {
			this.dnNodeID = newDnNodeID;
		} else {
			throw new TEMException("Attempted to set DN_NODE_ID out of range: ".concat(String.valueOf(newDnNodeID)));
		}
	}

	public void setLocType(final int newLocType) throws TEMException {
		if ((newLocType >= LOCATION_TYPE_MIN) && (newLocType <= LOCATION_TYPE_MAX)) {
			this.locType = newLocType;
		} else {
			throw new TEMException("Attempted to set LOC_TYPE out of range: ".concat(String.valueOf(newLocType)));
		}

	}

	public void setLocCode(final int newLocCode) throws TEMException {
		if ((newLocCode >= LOCATION_CODE_MIN) && (newLocCode <= LOCATION_CODE_MAX)) {
			this.locCode = newLocCode;
		} else {
			throw new TEMException("Attempted to set LOC_CODE out of range: ".concat(String.valueOf(newLocCode)));
		}

	}

	public void setLocDetail(final String newLocDetail) {
		if (newLocDetail.length() > TEMPpty.locDetailMaxLength) {
			this.locDetail = newLocDetail.substring(0, TEMPpty.locDetailMaxLength + 1);
		} else {
			this.locDetail = newLocDetail;
		}
	}

	public void setLaneBlockage(final String newLaneBlockage) throws TEMException {
		if (newLaneBlockage.length() != TEMPpty.laneBlockageSize) {
			throw new TEMException("Attempted to set LANE_BLOCKAGE with incorrect number of lanes: "
					+ newLaneBlockage.length() + " with string: " + newLaneBlockage);
		}

		for (int i = 0; i < newLaneBlockage.length(); ++i) {
			boolean foundLaneType = false;
			final int laneStatus = Integer.parseInt(newLaneBlockage.substring(i, i + 1));

			for (int j = 0; j < this.irLaneList.length; ++j) {
				if (laneStatus == Integer.parseInt(this.irLaneList[j])) {
					foundLaneType = true;

					break;
				}
			}

			if (!(foundLaneType)) {
				throw new TEMException("Attempted to set LANE_BLOCKAGE with unknown status: " + laneStatus
						+ " with string: " + newLaneBlockage);
			}
		}

		this.laneBlockage = newLaneBlockage;
	}

	public void setEwayCongtEndPointKm(final float newEwayCongtEndPointKm) throws TEMException {
		if ((newEwayCongtEndPointKm >= TEMPpty.notAppKm) && (newEwayCongtEndPointKm <= TEMPpty.kmMarkMax)) {
			this.ewayCongtEndPointKm = newEwayCongtEndPointKm;
		} else {
			throw new TEMException("Attempted to set CONGT_END_POINT out of range: ".concat(String
					.valueOf(newEwayCongtEndPointKm)));
		}
	}

	public void setTypeDetail(final int newTypeDetail) throws TEMException {
		if ((newTypeDetail >= TEMPpty.notAppTypeDetail) && (newTypeDetail <= TYPE_DETAIL_MAX)) {
			this.typeDetail = newTypeDetail;
		} else {
			throw new TEMException("Attempted to set TYPE_DETAIL out of range: ".concat(String.valueOf(newTypeDetail)));
		}
	}
	
	public void setDangerType(final int newDangerType) throws TEMException {
		if ((newDangerType >= TEMPpty.notAppDangerType) && (newDangerType <= TEMPpty.dangerTypeMax)) {
			this.dangerType = newDangerType;
		} else {
			throw new TEMException("Attempted to set DANGER_TYPE out of range: ".concat(String.valueOf(newDangerType)));
		}
	}
}