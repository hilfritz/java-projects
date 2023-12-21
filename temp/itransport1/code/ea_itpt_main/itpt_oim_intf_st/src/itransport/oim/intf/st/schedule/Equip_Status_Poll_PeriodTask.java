package itransport.oim.intf.st.schedule;

import itransport.oim.intf.st.corba.client.STClient;
import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant.Tunnel;
import itransport.oim.intf.st.util.Recorder;
import itransport.oim.intf.st.util.ServiceLocator;
import itransport.utils.run.Sched.SchedJob;
import itransportITPMS.EquipStatusData;
import itransportITPMS.EquipStatusDataSeqHolder;
import itransportITPMS.itransport_ITPMS_Interface;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: Equip_Status_Poll_PeriodTask
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public class Equip_Status_Poll_PeriodTask extends SchedJob {

	private final Logger log = Logger.getLogger(this.getClass());

	@Override
	public void exec() {
		for (Tunnel tunnel : Tunnel.values()) {
			pollEquipStatus(tunnel.getID());
		}
	}

	private void pollEquipStatus(String tunnelID) {
		try {
			this.log.info("pollEquipStatus(" + tunnelID + ") Starting...");

			if (!BeanFactory.getOIEITClient().isConnected() || !BeanFactory.getSTITClient().isConnected()) {
				this.log.info("pollEquipStatus(" + tunnelID + ") OI_IT_Link down!");
				return;
			}

			final EquipStatusDataSeqHolder list = new EquipStatusDataSeqHolder();
			final itransport_ITPMS_Interface object = ServiceLocator.getInstance().getItransport_ST_Interface();
			final int _result = object.ITPT_ST_Equip_Status_Poll(STClient.sessionID, tunnelID, list);
			final EquipStatusData[] eqList = list.value;

			if (eqList == null) {
				this.log.debug("pollEquipStatus(" + tunnelID + ") no equipments found!");
				return;
			}
			this.log.info("pollEquipStatus(" + tunnelID + ") Poll Result: "
					+ Recorder.getEquipStatusRecord_init(eqList));

			BeanFactory.getITSTServer().process_Equip_Status_All(eqList); // update GIS and HIS
			this.log.info("pollEquipStatus(" + tunnelID + ") end <" + _result + ">");
		} catch (final Exception ex) {
			log.error("pollEquipStatus(" + tunnelID + ") fail ", ex);
		}

	}
}