package itransport.oim.intf.st.schedule;

import itransport.oim.intf.st.buffer.STEquipMappingManager;
import itransport.oim.intf.st.util.Recorder;
import itransport.utils.run.Sched.SchedJob;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: Mapping_Table_PeriodTask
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

public class Mapping_Table_PeriodTask extends SchedJob {

	private final Logger log = Logger.getLogger(this.getClass());

	@Override
	public void exec() {
		this.log.info("[Mapping_Table_PeriodTask] Starting...");

		try {
			// refer to ST_EQUIP_MAPPING table
			STEquipMappingManager.getInstance().load();
			System.err.println(Recorder.getMappingRecord(STEquipMappingManager.getInstance()));
			this.log.info("[Mapping_Table_PeriodTask] "
					+ Recorder.getMappingRecord(STEquipMappingManager.getInstance()));
		} catch (final Exception ex) {
			this.log.debug("[Mapping_Table_PeriodTask]Database Backend Error", ex);
		}
		this.log.info("[Mapping_Table_PeriodTask] done!");
	}
}