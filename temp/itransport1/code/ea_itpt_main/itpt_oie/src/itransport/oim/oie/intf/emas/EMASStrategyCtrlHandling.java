package itransport.oim.oie.intf.emas;

import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.iw.UserProfile;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class EMASStrategyCtrlHandling {
	public static int handleNew(UserProfile user_profile, String EquipmentId, String ControlTypeCode, String NewValue) {
		// strategy control has no ack from EMAS, the result will return as rt
		// attribute, so here
		// is no buffer to handle time out and ack. just send the command to
		// emas.
		DB_His_Log.logEMAS_Eqp_Cmd(user_profile, EquipmentId, ControlTypeCode, NewValue);
		return CorbaClientEMAS.OE_Strategy_Activation(EquipmentId, ControlTypeCode, NewValue);
	}

	private EMASStrategyCtrlHandling() {
	}

}