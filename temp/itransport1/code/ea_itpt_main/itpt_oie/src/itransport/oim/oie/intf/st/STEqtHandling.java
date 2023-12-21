package itransport.oim.oie.intf.st;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: 1) When equipment status in ST changes, ST interface pass it to
 * OIE, then OIE shall notify all IWs to refresh GIS to show the new status
 * </p>
 * <p>
 * 
 * <p>
 * Copyright: Copyright (c) 2003-2005
 * </p>
 * <p>
 * Company: STEE-InfoComm
 * </p>
 * 
 * @author Yang xiaobo
 */

public class STEqtHandling {
	public STEqtHandling() {
	}

	/**
	 * Equipment status sent from ST interface when it changed. OI notify GIS ti
	 * refresh
	 * 
	 * @param eqt_id String
	 * @param status boolean
	 * @return int
	 */
	public static int ST_Eqt_Refresh(String[] eqt_ids) {
		// inform all IWs
		CorbaEventChannel.notifySTEquip_Refresh(eqt_ids);
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * When ST interface got all data (and saved to DB), GIS should refresh to see
	 * all new status
	 * 
	 * @return int
	 */
	public static int ST_Data_Ready() {
		// inform all IWs
		CorbaEventChannel.sendRefreshGIS();
		return GlobalVars.RETURN_SUCCESS;
	}

}