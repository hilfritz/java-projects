package itransport.oim.oie.alarm.reading;

import org.apache.log4j.Logger;
import org.omg.CORBA.Any;

import itransport.oim.oie.alarm.tech.Tech_Alarm_Base;
import itransport.oim.oie.intf.umh.UMHSend_Base;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class represents a EA reading alarm
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: STERIA
 * </p>
 * 
 * @author MTAN
 * @version DEC 2010
 */

public class Reading_Alarm_EA_Item extends Reading_Alarm_Base {
	private static Logger log = Logger.getLogger(Reading_Alarm_EA_Item.class);
	private itransportEA.Tech_Alarm_EA _data;

	public Reading_Alarm_EA_Item(itransportEA.Tech_Alarm_EA data) {
		_data = data;
		_data.alarm_id = createID();

		if ("0".equals(_data.status)) {
			_data.status = Reading_Alarm_Base.STATUS_OPEN;
		}

		if (_data.status.equals("2") && (_data.ackDate != 0)) {
			_data.status = Tech_Alarm_Base.STATUS_CLOSED;
		}

		appendDescription();
	}

	@Override
	public void UMHDupAlarm() {
		// TODO Auto-generated method stub

	}

	@Override
	public boolean allowSendToUMH() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void appendDescription() {
		// TODO Auto-generated method stub

	}

	@Override
	public boolean canBeRemoved() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	protected String createID() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean deleteFromDB() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public String equipmentID() {
		return _data.equipmentId;
	}

	@Override
	public long getAckTime() {
		return 0;
	}

	@Override
	public int getAlarmType() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public long getClearTime() {
		return _data.clearDate;
	}

	@Override
	public String getID() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UMHSend_Base getSendItem() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean isAcknowledged() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isClosed() {
		return _data.status.equals(Tech_Alarm_Base.STATUS_CLOSED);
	}

	@Override
	public boolean isUMHFlag_Error() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isUMHFlag_New() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isUMHFlag_Sent() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isUMHFlag_Wait() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void logUMHCancelSend(UserProfile user_profile) {
		// TODO Auto-generated method stub

	}

	@Override
	public void logUMHSend(UserProfile user_profile) {
		// TODO Auto-generated method stub

	}

	@Override
	public boolean needSendCloseToUMH() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean notifyUMHSendSuccess() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean passFilter() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean saveToDB() {
		if (_saved) {
			deleteFromDB();

		}
		try {
			// DB_Reading_Alarm.saveFire(_data);
			_saved = true;
			return true;
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			log.error("Save To DB Failed, alarm_id=" + _data.alarm_id);
			return false;
		}
	}

	@Override
	public boolean saveToHisDB() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void sendAckToAllCCMs() {
		// TODO Auto-generated method stub

	}

	@Override
	public void sendCloseToAllCCMs() {
		// TODO Auto-generated method stub

	}

	@Override
	public void sendCloseWithoutAckToAllCCMs() {
		// TODO Auto-generated method stub

	}

	@Override
	public void sendToAllCCMs() {
		// TODO Auto-generated method stub

	}

	@Override
	public void sendToAllCCMsReplace() {
		// TODO Auto-generated method stub

	}

	@Override
	public void setAckTime(long time) {
		// TODO Auto-generated method stub

	}

	@Override
	public void setClearTime(long clearTime) {
		_data.clearDate = clearTime;
	}

	@Override
	public void setStatus(String status) {
		_data.status = status;
	}

	@Override
	public void setStatusToACK() {
		// TODO Auto-generated method stub

	}

	@Override
	public void setStatusToAcknowledged() {
		// TODO Auto-generated method stub

	}

	@Override
	public void setStatusToClose() {
		// TODO Auto-generated method stub

	}

	@Override
	public void setStatusToOpen() {
		// TODO Auto-generated method stub

	}

	@Override
	public void setUMHFlag_Error() {
		// TODO Auto-generated method stub

	}

	@Override
	public void setUMHFlag_New() {
		// TODO Auto-generated method stub

	}

	@Override
	public void setUMHFlag_Sent() {
		// TODO Auto-generated method stub

	}

	@Override
	public void setUMHFlag_Wait() {
		// TODO Auto-generated method stub

	}

	@Override
	public void setUser(UserProfile user_profile) {
		_user_profile = user_profile;
		_data.userId = _user_profile.getUserID();
	}

	@Override
	public Any toAny() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean updateClearTimeToDB() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updateClearToDB() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void updateGISDB() {
		// TODO Auto-generated method stub

	}

	@Override
	public void updateUMHRelatedFields() {
		// TODO Auto-generated method stub

	}

}
