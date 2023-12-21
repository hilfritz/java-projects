package ste.sgt.app.pm;

import java.rmi.RemoteException;
import java.util.Calendar;

import psdi.app.common.AncMbo;
import psdi.app.pm.PM;
import psdi.app.pm.PMRemote;
import psdi.mbo.HierarchicalMboRemote;
import psdi.mbo.LinkedMboRemote;
import psdi.mbo.MboRemote;
import psdi.mbo.MboSet;
import psdi.mbo.MboSetRemote;
import psdi.util.MXApplicationException;
import psdi.util.MXException;

/**
 * 
 * @author adji
 */

public class STEPM extends PM implements PMRemote, HierarchicalMboRemote, LinkedMboRemote, AncMbo {

	/*
	 * @Date 15 April 2014
	 */

	public STEPM(MboSet ms) throws MXException, RemoteException {
		super(ms);

	}

	public void add() throws MXException, RemoteException {
		super.add();
		setValue("wostatus", "WAPPR");

	}

	protected java.util.Date getContractExpiry(String sSiteID, String contractID) throws MXException, RemoteException {

		MboSetRemote mbosetremote = getMboSet("PM_SERV");
		mbosetremote.setWhere("CONTRACT = '" + contractID + "' AND SITEID = '" + sSiteID + "' ");
		mbosetremote.reset();

		if (mbosetremote == null) {

			throw new MXApplicationException("ste_custom", "missingservicecontract");
		} else {

			MboRemote mboremote1 = mbosetremote.getMbo(0);
			java.util.Date sDLPEndDate = null;

			sDLPEndDate = mboremote1.getDate("EXT_EXP_DT");
			if (sDLPEndDate == null) {
				sDLPEndDate = mboremote1.getDate("EXT_DT");
				if (sDLPEndDate == null) {
					sDLPEndDate = mboremote1.getDate("EXP_DT");
					if (sDLPEndDate == null) {
						sDLPEndDate = mboremote1.getDate("END_DT");
					}
				}
			}

			return sDLPEndDate;
		}

	}

	public void save() throws MXException, RemoteException {
		if (isNull("MT_CODE")) {
			throw new MXApplicationException("ste_custom", "requiredmtcode");
		}

		String checkString = "";
		int pmcounter, tempInt;
		//		
		// setValue("exp_dt",getContractExpiry(sSiteID,sTargetContract));

		// System.out.println("entering  1 saving of mother --------------------------------");

		// UPDATE NEXT DATE IF PMCOUNTER = 0

		if (!isNull("frequency") && getInt("frequency") < 1) {
			throw new MXApplicationException("ste_custom", "invalidFrequency");
		}

		pmcounter = getInt("pmcounter");
		if (pmcounter == 0) {

			checkString = getString("firstdate");

			if (checkString != null) {
				Calendar thecalendar = Calendar.getInstance();

				checkString = getString("frequnit");
				java.util.Date lastCompDate = getDate("firstdate");
				thecalendar.setTime(lastCompDate);

				if (checkString.equalsIgnoreCase("DAYS")) {
					// Days Case
					tempInt = getInt("frequency");
					thecalendar.add(Calendar.DATE, tempInt);
				} else if (checkString.equalsIgnoreCase("WEEKS")) {
					// Week Case
					tempInt = getInt("frequency") * 7;
					thecalendar.add(Calendar.DATE, tempInt);
				} else if (checkString.equalsIgnoreCase("MONTHS")) {
					// Months Case
					tempInt = getInt("frequency");
					thecalendar.add(Calendar.MONTH, tempInt);
				} else {
					// Year Case
					tempInt = getInt("frequency");
					thecalendar.add(Calendar.YEAR, tempInt);
				}

				java.util.Date nextDate = thecalendar.getTime();
				java.util.Date actnextdue_dt = null;

				//		    	 	
				// java.util.Date nextDate = getDate("firstdate");
				// java.util.Date lastCompDate = null;
				// java.util.Date actnextdue_dt = null;
				// java.util.Date now = new java.util.Date();
				//					

				java.util.Date now = new java.util.Date();
				while (nextDate.before(now)) {
					lastCompDate = nextDate;
					thecalendar.setTime(lastCompDate);
					if (checkString.equalsIgnoreCase("DAYS")) {
						// Days Case
						tempInt = getInt("frequency");
						thecalendar.add(Calendar.DATE, tempInt);
					} else if (checkString.equalsIgnoreCase("WEEKS")) {
						// Week Case
						tempInt = getInt("frequency") * 7;
						thecalendar.add(Calendar.DATE, tempInt);
					} else if (checkString.equalsIgnoreCase("MONTHS")) {
						// Months Case
						tempInt = getInt("frequency");
						thecalendar.add(Calendar.MONTH, tempInt);
					} else {
						// Year Case
						tempInt = getInt("frequency");
						thecalendar.add(Calendar.YEAR, tempInt);
					}

					nextDate = thecalendar.getTime();
				}

				String sLeadtimeactive = getString("is_leadtime");
				int leadtimeInt = getInt("leadtime");
				//
				// Lead Time Case
				//

				if (leadtimeInt < 0) {
					leadtimeInt = 0;
				}
				leadtimeInt = -1 * leadtimeInt;

				if (nextDate != null && sLeadtimeactive.equalsIgnoreCase("Y")) {
					thecalendar.setTime(nextDate);
					thecalendar.add(Calendar.DATE, leadtimeInt);
					actnextdue_dt = thecalendar.getTime();
				} else if (nextDate != null && sLeadtimeactive.equalsIgnoreCase("N")) {
					actnextdue_dt = nextDate;
				}
				//
				// End of Lead Time Case
				//

				// set the computed value to the field
				setValue("nextDate", nextDate, 11L);
				setValue("lastCompDate", lastCompDate, 11L);
				setValue("actnextdue_dt", actnextdue_dt, 11L);

			} else {
				setValue("nextDate", "", 11L);
				setValue("lastCompDate", "", 11L);
				setValue("actnextdue_dt", "", 11L);
			}
		}

		if (!isNull("DUR_MAX_DAY") && getInt("DUR_MAX_DAY") < getInt("DUR_MIN_DAY")) {
			throw new MXApplicationException("ste_custom", "maxdaylessthanminday");
		}
		if (!isNull("DUR_MIN_DAY") && getInt("DUR_MAX_DAY") < getInt("DUR_MIN_DAY")) {
			throw new MXApplicationException("ste_custom", "maxdaylessthanminday");
		}

		super.save();

	}

	public void appValidate() throws MXException, RemoteException {
	}

	public void validateEqLoc(boolean flag, boolean flag1) throws MXException, RemoteException {
	}

}