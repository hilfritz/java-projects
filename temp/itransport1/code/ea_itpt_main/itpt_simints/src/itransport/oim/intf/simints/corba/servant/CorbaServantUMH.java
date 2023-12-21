package itransport.oim.intf.simints.corba.servant;

import UMH.EqptStatus;
import UMH.FTPDone;
import UMH.GenericAlarmClose;
import UMH.GenericAlarmOpen;
import UMH.ITPT_UMHPOA;
import UMH.SMSRecv;
import UMH.ShutdownSignal;

public class CorbaServantUMH extends ITPT_UMHPOA {

	@Override
	public boolean ITPT_UMH_ALARMCLOSE(GenericAlarmClose[] AlarmCloseArray) {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean ITPT_UMH_ALARMOPEN(GenericAlarmOpen[] AlarmOpenArray) {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean ITPT_UMH_LOGIN(String UserID, String EncPwd) {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean ITPT_UMH_EQPSTATUS(EqptStatus[] EqptStatusArray) {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean ITPT_UMH_PING() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean ITPT_UMH_SHUTDOWN(ShutdownSignal[] ShutdownSignalArray) {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean ITPT_UMH_SMS(SMSRecv[] SMSRecvArray) {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean ITPT_UMH_FTPDONE(FTPDone[] FTPDoneArray) {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean ITPT_UMH_GLALARMCLOSE(GenericAlarmClose[] GLAlarmCloseArray) {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean ITPT_UMH_GLALARMOPEN(GenericAlarmOpen[] GLAlarmOpenArray) {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean ITPT_UMH_EMALARMOPEN(GenericAlarmOpen[] EMAlarmOpenArray) {
		// TODO Auto-generated method stub
		return true;
	}

}
