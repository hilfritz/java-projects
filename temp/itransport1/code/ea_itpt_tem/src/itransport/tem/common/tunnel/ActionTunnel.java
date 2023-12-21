package itransport.tem.common.tunnel;

import itransport.tem.common.Action;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

/**
 * Action for Short Tunnel system. (sysID = "ST")
 */
public abstract class ActionTunnel extends Action {
	private static DataConfig dataConfig = DataConfig.getDataConfig();

	private static final int PIC_CODE_MIN = dataConfig.getCodeMin(10);
	private static final int PIC_CODE_MAX = dataConfig.getCodeMax(10);

	ActionTunnel() {
		super();
		this.sysID = "ST";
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