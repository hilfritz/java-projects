package itransport.tem.common.emasarterial;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.utils.DataConfig;
import itransport.tem.utils.TEMPpty;

/**
 * Action for EMAS Arterial system. (sysID = "EA")
 */
public abstract class ActionEmasArterial extends Action {
	private static final Log LOG = LogFactory.getLog(ActionEmasArterial.class);

	private static DataConfig dataConfig = DataConfig.getDataConfig();
	private static final int PIC_CODE_MIN = dataConfig.getCodeMin(10);
	private static final int PIC_CODE_MAX = dataConfig.getCodeMax(10);

	public ActionEmasArterial() {
		super();
		this.sysID = "EA";
		this.isRevert = false;
		this.cmdStatus = TEMPpty.ipCmdStatusDef;

	}

	public final int getPicCodeMin() {
		return PIC_CODE_MIN;
	}

	public final int getPicCodeMax() {
		return PIC_CODE_MAX;
	}

}