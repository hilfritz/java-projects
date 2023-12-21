package itransport.oim.oie.ir;

import itransport.structPartialIR;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Draft of OIEngine Framework, implementation of OIEngine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class IR_Partial_Item {
	public static boolean sendUpdateToDEM(structPartialIR pir) {
		if (GlobalVars.isPlatformMode()) {
			return CorbaClientDEM.OD_Partial_IR_Update(pir);
		} else {
			return false;
		}
	}

	public static boolean sendFinishToDEM(structPartialIR pir) {
		if (GlobalVars.isPlatformMode()) {
			return CorbaClientDEM.OD_Partial_IR_Finish(pir);
		} else {
			return false;
		}
	}

	public static boolean sendNewToDEM(structPartialIR pir) {
		if (GlobalVars.isPlatformMode()) {
			return CorbaClientDEM.OD_Partial_IR_New(pir);
		} else {
			return false;
		}
	}

	public static boolean sendClosureToDEM(structPartialIR pir) {
		if (GlobalVars.isPlatformMode()) {
			return CorbaClientDEM.OD_Partial_IR_Update(pir);
		} else {
			return false;
		}
	}

	public static boolean sendUpdateToDEM(structPartialIR[] pir) {
		if (GlobalVars.isPlatformMode()) {
			return CorbaClientDEM.OD_Partial_IRList_Update(pir);
		} else {
			return false;
		}
	}

	public static boolean sendFinishToDEM(structPartialIR[] pir) {
		if (GlobalVars.isPlatformMode()) {
			return CorbaClientDEM.OD_Partial_IRList_Finish(pir);
		} else {
			return false;
		}
	}

	public static boolean sendNewToDEM(structPartialIR[] pir) {
		if (GlobalVars.isPlatformMode()) {
			return CorbaClientDEM.OD_Partial_IRList_New(pir);
		} else {
			return false;
		}
	}

	public static boolean sendClosureToDEM(structPartialIR[] pir) {
		if (GlobalVars.isPlatformMode()) {
			return CorbaClientDEM.OD_Partial_IRList_Update(pir);
		} else {
			return false;
		}
	}
}
