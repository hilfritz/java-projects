package itransportEA.oim.intf.ea.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.utils.run.Sched.SchedJob;
import itransportEA.EquipStatusData;
import itransportEA.EquipStatusDataSeqHolder;
import itransportEA.VMSMsgData;
import itransportEA.VMSMsgDataSeqHolder;
import itransportEA.oim.intf.ea.function.ExternalProcessor;
import itransportEA.oim.intf.ea.util.BeanFactory;
import itransportEA.oim.intf.ea.util.Constant;

/**
 * <p>
 * Title: Equip_Status_Poll_PeriodTask
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * <p>
 * Company: Steria Asia Pte Ltd
 * </p>
 * 
 * @author Rong Ji Lim
 * @version 1.0
 */

public class Equip_Status_Poll_PeriodTask extends SchedJob {

	private final ExternalProcessor _external_processor = BeanFactory.getExternalProcessor();

	private static Logger logger = Logger.getLogger(Equip_Status_Poll_PeriodTask.class);

	// Buffers
	private Map<String, List<EquipStatusData>> equipStatusBuffers = null;
	private Map<String, List<VMSMsgData>> vmsMsgBuffers = null;

	public Equip_Status_Poll_PeriodTask() {
		// Init Buffers
		equipStatusBuffers = new HashMap<String, List<EquipStatusData>>();
		equipStatusBuffers.put(Constant.SYSTEM_ID_EA, new ArrayList<EquipStatusData>());
		equipStatusBuffers.put(Constant.SYSTEM_ID_PGS, new ArrayList<EquipStatusData>());
		equipStatusBuffers.put(Constant.SYSTEM_ID_RCS, new ArrayList<EquipStatusData>());

		vmsMsgBuffers = new HashMap<String, List<VMSMsgData>>();
		vmsMsgBuffers.put(Constant.SYSTEM_ID_EA, new ArrayList<VMSMsgData>());
		vmsMsgBuffers.put(Constant.SYSTEM_ID_PGS, new ArrayList<VMSMsgData>());
	}

	@Override
	public void exec() {

		logger.info("ITPT_EA_Equip_Status_Poll() Starting...");

		if (!BeanFactory.getEAITClient().isConnected()) {
			logger.warn("ITPT_EA_Equip_Status_Poll() Invliad session ID!");
			return;
		}

		if (!BeanFactory.getOIEITClient().isConnected()) {
			logger.warn("ITPT_EA_Equip_Status_Poll() OI_IT_Link down!");
			return;
		}

		logger.info("ITPT_EA_Equip_Status_Poll() Request Status in EA");
		requestStatus(); // Request Status in EA
		logger.info("ITPT_EA_Equip_Status_Poll() Update Status in OIE");
		updateStatus(); // Update Status in OIE

		logger.info("ITPT_EA_Equip_Status_Poll() Request VMS messages in EA");
		requestVMSMessages(); // Request VMS messages in EA
		logger.info("ITPT_EA_Equip_Status_Poll() Request VMS messages in OIE");
		updateVMSMessages(); // Request VMS messages in OIE
		logger.info("ITPT_EA_Equip_Status_Poll() End");
	}

	private void requestStatus() {
		for (String systemID : equipStatusBuffers.keySet()) {
			// Poll Equipment Status
			EquipStatusDataSeqHolder list = new EquipStatusDataSeqHolder();
			BeanFactory.getEAITClient().send_Equipment_StatusAll_Poll(systemID, list);

			EquipStatusData[] eqList = list.value;
			if (eqList != null) {
				for (int i = 0; i < eqList.length; i++) {
					equipStatusBuffers.get(systemID).add(eqList[i]);
				}
			}
		}
	}

	private void updateStatus() {
		for (String systemID : equipStatusBuffers.keySet()) {
			EquipStatusData[] eqList = equipStatusBuffers.get(systemID).toArray(new EquipStatusData[0]);

			if (_external_processor.process_Equip_Status_All(systemID, eqList) == Constant.SUCCESS) {
				equipStatusBuffers.get(systemID).clear();
			}
		}
	}

	private void requestVMSMessages() {
		for (String systemID : vmsMsgBuffers.keySet()) {
			// Poll Equipment Status
			VMSMsgDataSeqHolder list = new VMSMsgDataSeqHolder();
			BeanFactory.getEAITClient().send_VMSDisplayAll_Poll(systemID, list);

			VMSMsgData[] vmsList = list.value;
			if (vmsList != null) {
				for (int i = 0; i < vmsList.length; i++) {
					vmsMsgBuffers.get(systemID).add(vmsList[i]);
				}
			}
		}
	}

	private void updateVMSMessages() {
		for (String systemID : vmsMsgBuffers.keySet()) {
			VMSMsgData[] vmsList = vmsMsgBuffers.get(systemID).toArray(new VMSMsgData[0]);

			if (_external_processor.process_VMSMessage_InitialAll(systemID, vmsList) == Constant.SUCCESS) {
				vmsMsgBuffers.get(systemID).clear();
			}
		}
	}
}