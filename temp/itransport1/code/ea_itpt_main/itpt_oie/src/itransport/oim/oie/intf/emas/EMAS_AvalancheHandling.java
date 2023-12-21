package itransport.oim.oie.intf.emas;

import org.apache.log4j.Logger;

import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This class handles EMAS Avalanche control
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

public class EMAS_AvalancheHandling {
	private static Logger log = Logger.getLogger(EMAS_AvalancheHandling.class);

	private static boolean _hasSendDefault = false;

	private static EMAS_Avalanche_Buffer _buffer = EMAS_Avalanche_Buffer.getInstance();

	public static int handleEMASAvalancheFilter(EMAS_Avalanche_Item item) {
		log.debug("EMAS_AvalancheHandling.handleEMASAvalancheFilter\n" + item.toString());
		item.createID();
		_buffer.add(item);
		item.sendToEMAS();
		// log user activity
		item.log(DB_His_Log.CMD_TYPE_AVALANCHE_FILTERING);
		return GlobalVars.RETURN_SUCCESS; // 0;
	}

	public static int handleAvalancheAck(String ID, int ackCode) {
		EMAS_Avalanche_Item item = _buffer.getItem(ID);
		if (item != null) {
			log.debug("EMAS_AvalancheHandling.handleAvalancheAck\n" + item.toString());
			item.setAckCode(ackCode);
			// set it to be the current filtering
			_buffer.setCurrentAvalancheFiltering(item);
			item.informCCM();
			_buffer.delete(item.getID());
			return GlobalVars.RETURN_SUCCESS;
		} else { // this shouldn't happend
			Exception e = new Exception("Id not found in buffer. id=" + ID + ",ackCode=" + ackCode);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static EMAS_Avalanche_Item getCurrentAvalancheFiltering() {
		return _buffer.getCurrentAvalancheFiltering();
	}

	public static boolean hasSentDefaultToEMAS() {
		return _hasSendDefault;
	}

	public static void sendDefaultToEMAS() {
		// when first time oi engine connect with EMAS, we should send default
		// avalanche filtering
		// to EMAS
		EMAS_Avalanche_Item item = EMAS_Avalanche_Item.getDefaultItem();
		item.sendToEMAS();
		_hasSendDefault = true;
	}

	private EMAS_AvalancheHandling() {
	}

}
