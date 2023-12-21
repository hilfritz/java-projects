package itransport.oim.oie.pp;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

import itransport.PrdPlanStruct;
import itransport.SchedulePrdPlanStruct;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_Predefined_Plan;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.logging.LogString;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class represents a scheduled Predefined Plan
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class PP_Scheduled_Item {
	public static final int FREQ_TYPE_MINUTE = 0;
	public static final int FREQ_TYPE_HOUR = 1;
	public static final int FREQ_TYPE_DAILY = 2;
	public static final int FREQ_TYPE_ONCE = 3;

	/* ver 6.28 -new PP schedule type : weekdays, Sat and Sun */
	public static final int FREQ_TYPE_WEEKDAYS = 4;
	public static final int FREQ_TYPE_SAT = 5;
	public static final int FREQ_TYPE_SUN = 6;
	// ////////////////////////////////////////////////////////

	public static final String LOG_SCHEDULED_PLAN_ADD = "Add"; // "SPP_A"; //ADD
																// A PREDEFINED
																// PLAN
	public static final String LOG_SCHEDULED_PLAN_MODIFY = "Update"; // SPP_M";
																		// //UPDATE
																		// A
																		// PREDEFINED
																		// PLAN
	public static final String LOG_SCHEDULED_PLAN_DELETE = "Delete"; // SPP_D";
																		// //DELETE
																		// A
																		// PREDEFINED
																		// PLAN

	public static final short INHIBITION_YES = 1; // can not execute
	public static final short INHIBITION_NO = 0; // can execute

	private SchedulePrdPlanStruct _data;
	private UserProfile _user_profile;
	private PrdPlanStruct _plan;

	public boolean isEMASOnlyPlan() {
		return PP_Item.isEMASOnlyPlan(_plan);
	}

	public void notifyIWs() {
		CorbaEventChannel.scheduled_Plan_Timer(_data);
	}

	public boolean isOneTimeOnly() {
		return _data.FREQUENCY_TYPE == FREQ_TYPE_ONCE;
	}

	public boolean shouldStart(long notifyTime) {
		if (_data.FREQUENCY_TYPE < 4) /*
										 * ver 6.28 - old freq type: once, min, hour and day
										 */
		{
			long term = _data.SCHEDULE_DATE - System.currentTimeMillis();
			// if (term <= notifyTime * 1000) { //60000 * 1000
			// ver 6.21 2007-09-14 by H.B.
			if (term <= notifyTime) { // 60000 * 1000
				return true;
			}
			return false;
		} else /* ver 6.28 - new freq type: weekdays, Sat and Sun */
		{
			int _weekDays = getDateField(System.currentTimeMillis(), Calendar.DAY_OF_WEEK);
			boolean _start = checkWeekScheduledStart(_data.SCHEDULE_DATE, System.currentTimeMillis());

			if (_start) {
				if (_data.FREQUENCY_TYPE == FREQ_TYPE_WEEKDAYS) {
					if (_weekDays > 1 && _weekDays < 7)
						return true;
				} else if (_data.FREQUENCY_TYPE == FREQ_TYPE_SAT) {
					if (_weekDays == 7)
						return true;
				} else // freq is SUN
				{
					if (_weekDays == 1)
						return true;
				}
			} // end if(_start)

			return false;
		}

	}

	public boolean isInhibition() { // true==can not excute
		return _plan.PP_HEADER.INHIBITION == PP_Scheduled_Item.INHIBITION_YES;
	}

	public void ajustForNextTime() {

		// for repeat plan, set the data/time for next execute
		long term = _data.FREQUENCY;
		switch (_data.FREQUENCY_TYPE) {
		case FREQ_TYPE_MINUTE:

			// next time should be xx minutes later
			_data.SCHEDULE_DATE += term * 60 * 1000L;

			// ver 6.21 2007-09-14 by H.B.
			while (_data.SCHEDULE_DATE < System.currentTimeMillis()) {
				_data.SCHEDULE_DATE += term * 60 * 1000L;
			}
			break;
		case FREQ_TYPE_HOUR:
			// next time should be xx hours later
			_data.SCHEDULE_DATE += term * 60 * 60 * 1000L;

			// ver 6.21 2007-09-14 by H.B.
			while (_data.SCHEDULE_DATE < System.currentTimeMillis()) {
				_data.SCHEDULE_DATE += term * 60 * 60 * 1000L;
			}

			break;
		case FREQ_TYPE_DAILY:
			// next time should be xx days later
			_data.SCHEDULE_DATE += term * 60L * 60L * 24L * 1000L;

			// ver 6.21 2007-09-14 by H.B.
			while (_data.SCHEDULE_DATE < System.currentTimeMillis()) {
				_data.SCHEDULE_DATE += term * 60L * 60L * 24L * 1000L;
			}

			break;
		case FREQ_TYPE_ONCE:
			Exception e = new Exception("Invalid Frequency Type:" + _data.FREQUENCY_TYPE);
			ErrorHandling.MiscError(e);
			break;

		/* ver 6.28 - new schedule types */
		case FREQ_TYPE_WEEKDAYS:
			// do not need adjust
			break;
		case FREQ_TYPE_SAT:
			// do not need adjust
			break;
		case FREQ_TYPE_SUN:
			// do not need adjust
			break;
		// /////////////////////////////////
		}
	}

	public int getPlanID() {
		return _plan.PP_HEADER.PP_ID;
	}

	public void setPlan(PrdPlanStruct plan) {
		_plan = plan;
	}

	public int getScheduleID() {
		return _data.SCHEDULE_ID;
	}

	public int saveToDB() throws Exception {
		return DB_Predefined_Plan.saveScheduledPlan(_data);
	}

	public int updateDB() throws Exception {
		return DB_Predefined_Plan.modifyScheduledPlan(_data);
	}

	public int deleteFromDB() throws Exception {
		return DB_Predefined_Plan.deleteScheduledPlan(_data.SCHEDULE_ID);
	}

	static public int deleteFromDB(int schedule_id) throws Exception {
		return DB_Predefined_Plan.deleteScheduledPlan(schedule_id);
	}

	public void sendToEMAS(UserProfile userProfile) {
		int ret = CorbaClientEMAS2.OE_SetScheduleScn(_data.SCHEDULE_ID, _plan.PP_HEADER.EXTERNAL_ID,
				_data.SCHEDULE_DATE, _data.FREQUENCY_TYPE, _data.FREQUENCY);
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_SetScheduleScn", LogString.toString(_data));
		}
	}

	public void deleteFromEMAS(UserProfile userProfile) {
		int ret = CorbaClientEMAS2.OE_DeleteScheduledScn(_data.SCHEDULE_ID);
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_DeleteScheduledScn", LogString.toString(_data));
		}
	}

	static public void deleteFromEMAS(UserProfile userProfile, int schedule_id) {
		int ret = CorbaClientEMAS2.OE_DeleteScheduledScn(schedule_id);
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_DeleteScheduledScn", "sch_id=" + schedule_id);
		}
	}

	public void updateEMAS(UserProfile userProfile) {
		int ret = CorbaClientEMAS2.OE_SetScheduleScn(_data.SCHEDULE_ID, _plan.PP_HEADER.EXTERNAL_ID,
				_data.SCHEDULE_DATE, _data.FREQUENCY_TYPE, _data.FREQUENCY);
		if (ret == GlobalVars.RETURN_FAILED) {
			ErrorHandling.EMAS_DBSync_Error(userProfile, "OE_SetScheduleScn", LogString.toString(_data));
		}
	}

	public void log(String cmdType) {
		DB_His_Log.logPPCmd(_user_profile, _plan, cmdType);
	}

	private void getCorrespondingPredefinedPlan() throws Exception {
		// get predefined plan of this scheduled plan
		_plan = DB_Predefined_Plan.getPrdPlan(_data.PP_ID);
	}

	public PP_Scheduled_Item(UserProfile user_profile, SchedulePrdPlanStruct data) throws Exception {
		_data = data;
		_user_profile = user_profile;
		getCorrespondingPredefinedPlan();
	}

	private int getDateField(long time, int field) {
		String[] ids = TimeZone.getAvailableIDs(+8 * 60 * 60 * 1000);
		SimpleTimeZone pdt = new SimpleTimeZone(+8 * 60 * 60 * 1000, ids[0]);

		Calendar calendar = new GregorianCalendar(pdt);
		Date date = new Date(time);
		calendar.setTime(date);
		// calendar.setTimeInMillis(System.currentTimeMillis());

		// sun: 1, monday: 2, ... Sat: 7
		return calendar.get(field);
	}

	private boolean checkWeekScheduledStart(long scheduleTime, long current) {
		int _curHourOfDay = getDateField(current, Calendar.HOUR_OF_DAY);
		int _curMinOfHour = getDateField(current, Calendar.MINUTE);
		int _curYear = getDateField(current, Calendar.YEAR);
		int _curMonth = getDateField(current, Calendar.MONTH);
		int _curDay = getDateField(current, Calendar.DAY_OF_MONTH);

		int _schedHourOfDay = getDateField(scheduleTime, Calendar.HOUR_OF_DAY);
		int _schedMinOfHour = getDateField(scheduleTime, Calendar.MINUTE);
		int _schedYear = getDateField(scheduleTime, Calendar.YEAR);
		int _schedMonth = getDateField(scheduleTime, Calendar.MONTH);
		int _schedDay = getDateField(scheduleTime, Calendar.DAY_OF_MONTH);

		if (_curYear > _schedYear || (_curYear == _schedYear && _curMonth > _schedMonth)
				|| (_curYear == _schedYear && _curMonth == _schedMonth && _curDay >= _schedDay)) {
			if (_curHourOfDay == _schedHourOfDay && _schedMinOfHour == _curMinOfHour)
				return true;
			else
				return false;
		} else {
			return false;
		}
	}
}
