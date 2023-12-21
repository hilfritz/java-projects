package itransport.tim.diss.sysaw;

import itransport.sysaw.corba.DissemAlarmSeqHolder;
import itransport.sysaw.corba.DissemIRSeqHolder;
import itransport.sysaw.corba.SysawDissemIR;
import itransport.sysaw.corba.SysawDissemTechAlarm;

public class DissemIrTechAlarm {

	public static boolean getAllDissemAlarm(DissemAlarmSeqHolder dissemAlarmList) {
		boolean result = false;

		try {
			dissemAlarmList.value = DissemDbDao.loadAlarms().toArray(new SysawDissemTechAlarm[0]);
			result = true;
		} catch (Exception ex) {
			System.out.println("Error in getAllDissemAlarm");
			ex.printStackTrace();

			result = false;
			dissemAlarmList.value = new SysawDissemTechAlarm[0];
		}

		return result;
	}

	public static boolean getAllDissemIR(DissemIRSeqHolder dissemIRList) {
		boolean result = false;

		try {
			dissemIRList.value = DissemDbDao.loadIRs().toArray(new SysawDissemIR[0]);
			result = true;
		} catch (Exception ex) {
			System.out.println("Error in getAllDissemIR");
			ex.printStackTrace();

			result = false;
			dissemIRList.value = new SysawDissemIR[0];
		}

		return result;
	}

	public static boolean updateDissemTechAlarmStatus(String alrmID, boolean newStatus) {
		return DissemDbDao.updateAlarm(alrmID, newStatus);
	}

	public static boolean updateDissemIRStatus(int irID, boolean newStatus) {
		return DissemDbDao.updateIR(irID, newStatus);
	}
}
