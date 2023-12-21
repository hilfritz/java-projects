package itransport.tem.common.glide;

import itransport.tem.common.Action;
import itransport.tem.utils.TEMPpty;

public abstract class ActionGlide extends Action {
	ActionGlide() {
		this.sysID = "GL";
		this.isRevert = false;
		this.cmdStatus = TEMPpty.ipCmdStatusDef;
	}
}