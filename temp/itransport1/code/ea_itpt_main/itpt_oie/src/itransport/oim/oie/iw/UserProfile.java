package itransport.oim.oie.iw;

import java.sql.SQLException;

import itransport.oim.oie.db.ope.DB_User_Lib;
import itransport.oim.oie.db.ope.DB_Zone_Coverage;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title: UserProfile
 * </p>
 * <p>
 * Description: The wrap class of the configuration of a user
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0, 10 Jun 2003
 */

public class UserProfile {

	private String _userID;
	private String _iwID;
	private String _profileDescription;
	private String _profileID;
	private byte[] _zoneID;
	private short _trainingFlag;
	private boolean _isZoneBased;

	public static UserProfile getNullUserProfile() {
		return new UserProfile();
	}

	private UserProfile() {
		_userID = "Non";
		_iwID = "Non";
		_profileDescription = "Internal Used by OIE";
		_profileID = "Non";
		_zoneID = new byte[0];
		_trainingFlag = 0;
		_isZoneBased = true;
	}

	public UserProfile(String userID, String iwID, String profileDescription, String profileID, byte[] zoneID,
			short training) {
		_userID = userID;
		_iwID = iwID;
		_profileDescription = profileDescription;
		_profileID = profileID;
		_zoneID = zoneID;
		_trainingFlag = training;
		try {
			_isZoneBased = DB_User_Lib.isUserZoneBased(_profileID);
		} catch (SQLException e) {
			_isZoneBased = true;
			ErrorHandling.DBError(e);
		}
	}

	public short getTrainingFlag() {
		return _trainingFlag;
	}

	public void setIwID(String iwID) {
		_iwID = iwID;
	}

	public void setProfielID(String profID) {
		_profileID = profID;
	}

	// public void setZoneID(byte[] zoneID) {
	// _zoneID = zoneID;
	// }

	public String getUserID() {
		return _userID;
	}

	public String getIwID() {
		return _iwID;
	}

	public String getProfileDescription() {
		return _profileDescription;
	}

	public String getProfileID() {
		return _profileID;
	}

	public byte[] getZoneID() {
		return _zoneID;
	}

	public boolean isZoneBased() {
		return _isZoneBased;
	}

	public boolean isTraining() {
		if (_trainingFlag == 1) {
			return true;
		}
		return false;
	}

	/**
	 * canManageIR
	 * 
	 * @return boolean: true if this user can manage IR
	 */
	public boolean canManageIR() {
		try {
			return DB_User_Lib.canManageIR(this);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	// return true if this user now logged in the zone
	public boolean ownsZone(byte zone_id) {
		if (!_isZoneBased) {
			return true; // not a zone based user will own all zone id
		}

		for (int i = 0; i < _zoneID.length; i++) {
			if (_zoneID[i] == zone_id) {
				return true;
			}
		}
		return false;
	}

	// return true if this user's logged in zones can cover the zone id
	public boolean coversZone(byte zone_id) {
		try {
			itransport.ZoneCoverage[] zc = DB_Zone_Coverage.getAll();
			// if the user logged in COVERING_ZONE
			// then the corresponding COVERED_ZONE is the zone which can also be
			// covered
			for (int i = 0; i < zc.length; i++) {
				if (zc[i].COVERED_ZONE == zone_id && ownsZone(zc[i].COVERING_ZONE)) {
					return true;
				}
			}
			return false;
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	public boolean occupied(byte[] zone_id) {
		for (int i = 0; i < zone_id.length; i++) {
			for (int j = 0; j < _zoneID.length; j++) {
				if (_zoneID[j] == zone_id[i]) {
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public String toString() {
		String logString = "";
		for (int i = 0; i < _zoneID.length; i++) {
			logString += "\nZone ID" + i + "=" + _zoneID[i];
		}
		return "[userID=" + _userID + "|iwID=" + _iwID + "|profileDescription=" + _profileDescription + "|profileID="
				+ _profileID + "|zoneID=" + logString + "]";
	}

	// added for UMH
	public boolean canViewOPE() {
		try {
			return DB_User_Lib.canViewOPE(this);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	// added for UMH
	public boolean canViewWO() {
		try {
			return DB_User_Lib.canViewWO(this);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	// added for UMH
	public boolean canViewWO72hr() {
		try {
			return DB_User_Lib.canViewWO72hr(this);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	// added for UMH
	public boolean canViewHistWO() {
		try {
			return DB_User_Lib.canViewHistWO(this);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

	// added for UMH
	public boolean canManageTechAlarm() {
		try {
			return DB_User_Lib.canManageTechAlarm(this);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return false;
		}
	}

}
