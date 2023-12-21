package itransport.tem.common.emas;

import itransport.tem.common.Action;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

/**
 * Action for EMAS system. (sysID = "EM")
 */
public abstract class ActionEmas extends Action {
	private static DataConfig dataConfig = DataConfig.getDataConfig();
	private static final int PIC_CODE_MIN = dataConfig.getCodeMin(10);
	private static final int PIC_CODE_MAX = dataConfig.getCodeMax(10);

	ActionEmas() {
		super();
		this.sysID = "EM";
		this.isRevert = false;
		this.cmdStatus = TEMPpty.ipCmdStatusDef;
	}

	protected final int getPicCodeMin() {
		return PIC_CODE_MIN;
	}

	protected final int getPicCodeMax() {
		return PIC_CODE_MAX;
	}
}