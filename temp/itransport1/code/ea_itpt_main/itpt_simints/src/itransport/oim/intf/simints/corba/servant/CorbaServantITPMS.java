package itransport.oim.intf.simints.corba.servant;

import itransportITPMS.ActionPlanDataHolder;
import itransportITPMS.AuthenticationFailedException;
import itransportITPMS.EquipStatusDataSeqHolder;
import itransportITPMS.IncidentDataHolder;
import itransportITPMS.IncidentDataSeqHolder;
import itransportITPMS.InvalidSessionIdException;
import itransportITPMS.LabelData;
import itransportITPMS.PlantReadingDataSeqHolder;
import itransportITPMS.PredefPlanData;
import itransportITPMS.PredefPlanDataSeqHolder;
import itransportITPMS.RemoteCtrlDataSeqHolder;
import itransportITPMS.TrafficMeasureDataSeqHolder;
import itransportITPMS.VMSMsgData;
import itransportITPMS.VMSMsgDataSeqHolder;
import itransportITPMS.itransport_ITPMS_InterfacePOA;
import itransportITPMS.longSeqHolder;

import java.util.Random;

import org.omg.CORBA.IntHolder;
import org.omg.CORBA.StringHolder;

public class CorbaServantITPMS extends itransport_ITPMS_InterfacePOA {

	Random random = new Random();

	@Override
	public int ITPT_ST_SystemSettings_Get(int sessionID, String configParamName, StringHolder configParamValue)
			throws InvalidSessionIdException {
		if ("NOT_A_VALID_PARAMETER".equals(configParamName)) {
			configParamValue.value = "";
			return -1;
		}
		configParamValue.value = "" + random.nextInt();
		return 0;
	}

	@Override
	public int ITPT_ST_SystemSettings_Set(int sessionID, String configParamName, String configParamValue)
			throws InvalidSessionIdException {
		if ("NOT_A_VALID_PARAMETER".equals(configParamName)) {
			return -1;
		}
		return 0;
	}

	@Override
	public int ITPT_ST_PastStatusChange_Get(int sessionID, long startTime, long endTime, String tunnelID,
			EquipStatusDataSeqHolder statusList) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_PastPlantReading_Get(int sessionID, long startTime, long endTime, String tunnelID,
			PlantReadingDataSeqHolder readingList) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_PastTrafficMeasure_Get(int sessionID, long startTime, long endTime,
			TrafficMeasureDataSeqHolder tmList) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_IR_Label_Update(int sessionID, short labelCategory, LabelData[] labelData)
			throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_Reading_Alarm_Ack(int sessionID, String equipmentID, String failureClass, String alarmCode)
			throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_Tech_Alarm_Ack(int sessionID, String equipmentID, String failureClass, String alarmCode)
			throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_Alert_Ack(int sessionID, String alertID) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_Tagging(int sessionID, String equipmentID, String mode) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_VMSLibrary_GetUpdate(int sessionID, VMSMsgDataSeqHolder msgList)
			throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_VMSLibrary_Get(int sessionID, short categoryID, String equipType, String ewayCode,
			VMSMsgDataSeqHolder msgList) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_VMSLibrary_Update(int sessionID, short categoryID, String equipType, String ewayCode,
			VMSMsgData[] msgList) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_VMSCate_Delete(int sessionID, short categoryID) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_VMSCate_Update(int sessionID, short categoryID, String categoryName)
			throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_VMSCate_Insert(int sessionID, short categoryID, String categoryName)
			throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_PP_GetList(int sessionID, PredefPlanDataSeqHolder ppList) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_PP_Delete(int sessionID, int stPlanID) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_PP_Update(int sessionID, PredefPlanData pp) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_PP_Insert(int sessionID, PredefPlanData pp, IntHolder stPlanID) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_RemoteControl(int sessionID, String execID, String[] classIDList,
			RemoteCtrlDataSeqHolder ctrlDetailList, longSeqHolder retList) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_Equip_Status_Poll(int sessionID, String tunnelID, EquipStatusDataSeqHolder statusList)
			throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_IR_GetList(int sessionID, IncidentDataSeqHolder irList) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_IR_Finished(int sessionID, int stIncidentID) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_AP_Request(int sessionID, int stIncidentID, ActionPlanDataHolder ap)
			throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_IR(int sessionID, IncidentDataHolder incidentRecord) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_Ctrl_Mode(int sessionID, short mode) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_Ping(int sessionID) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_Logout(int sessionID) throws InvalidSessionIdException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int ITPT_ST_Login(String userName, String password) throws AuthenticationFailedException {
		// TODO Auto-generated method stub
		return 311;
	}

}
