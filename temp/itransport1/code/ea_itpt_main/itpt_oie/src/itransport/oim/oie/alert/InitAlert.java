package itransport.oim.oie.alert;

import java.sql.SQLException;

import itransport.Traffic_Alert_EMAS;
import itransport.Traffic_Alert_EMAS_SeqHolder;
import itransport.Traffic_Alert_GLIDE;
import itransport.Traffic_Alert_GLIDE_SeqHolder;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.corba.client.CorbaClientGLIDE;
import itransport.oim.oie.db.ope.DB_Traffic_Alert;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: OIE will initilize current alert buffer when start.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class InitAlert {
	private static boolean _need_init_emas_alert = false;
	private static boolean _need_init_glide_alert = false;

	public static boolean needInitEMASAlert() {
		return _need_init_emas_alert;
	}

	public static void setNeedInitEMASAlert(boolean newValue) {
		_need_init_emas_alert = newValue;
	}

	public static boolean needInitGlideAlert() {
		return _need_init_glide_alert;
	}

	public static void setNeedInitGlideAlert(boolean newValue) {
		_need_init_glide_alert = newValue;
	}

	public static void clearCurrentDB() {
		try {
			DB_Traffic_Alert.deleteAllEMAS();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		try {
			DB_Traffic_Alert.deleteAllGLIDE();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		try {
			DB_Traffic_Alert.deleteAllST();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		try {
			DB_Traffic_Alert.deleteAllEA();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

	}

	public static boolean initFromEMAS2() {
		Traffic_Alert_EMAS[] alert_emas = getFromEMAS2();
		if (alert_emas != null) {
			TrafficAlertHandling.initBufferFromEMAS2(alert_emas);
			// tell IW to refresh traffic alert list
			CorbaEventChannel.alertListRefresh();
			return true;
		} else {
			return false;
		}
	}

	private static Traffic_Alert_EMAS[] getFromEMAS2() {
		// read current alerts from EMAS2 to buffer
		Traffic_Alert_EMAS_SeqHolder alert = new Traffic_Alert_EMAS_SeqHolder();
		if (CorbaClientEMAS2.OE_CurrentAlerts(alert) == GlobalVars.RETURN_SUCCESS) {
			// Once the EMAS link is established, OI engine will
			// get EMAS technical alarms to update Technical_Alarm_Buffe
			try {
				DB_Traffic_Alert.deleteAllEMAS();
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
			return alert.value;
		} else {
			return null;
		}
	}

	public static boolean initFromGlide() {
		Traffic_Alert_GLIDE[] alerts = getFromGlide();
		if (alerts != null) {
			TrafficAlertHandling.initBufferFromGlide(alerts);
			// tell IW to refresh traffic alert list
			CorbaEventChannel.alertListRefresh();
			return true;
		} else {
			return false;
		}
	}

	private static Traffic_Alert_GLIDE[] getFromGlide() {
		// Once the GLIDE link is established, OI engine will use
		// get GLIDE technical alarms to update Technical_Alarm_Buffe
		Traffic_Alert_GLIDE_SeqHolder holder = new Traffic_Alert_GLIDE_SeqHolder();
		if (CorbaClientGLIDE.OG_getUnusualCongestion(holder) != GlobalVars.RETURN_FAILED) {
			try {
				DB_Traffic_Alert.deleteAllGLIDE();
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
			return holder.value;
		} else {
			return null;
		}
	}
}
