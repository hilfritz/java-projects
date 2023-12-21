package itransport.oim.intf.emas;

import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: Interface between EMAS and OI engine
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

public class Control_ID_Mapping {
	final private static int MIN = 10000;
	final private static int MAX = 29999;
	private static Logger log = Logger.getLogger(Control_ID_Mapping.class);

	private static int _id = MIN;

	// private static DecimalFormat _df5=new DecimalFormat("00000");
	private static Map<String, String> _map = new HashMap<String, String>(MAX);

	// when a remote control (or default control or claid control) passed from oi,
	// the
	// control id is too long, so change it to shorter one
	public static String getToEMASID(String oi_cmd_id, String eqtID) {
		String emas_cmd_id;
		synchronized (_map) {
			if (_id++ > MAX) {
				_id = MIN;
				// the cmd id send to emas should be: "IT-"+<class id>+"-"+xxxxx
			}
			emas_cmd_id = "IT-" + eqtID.substring(2, 5) + '-' + _id;
			_map.put(emas_cmd_id, oi_cmd_id);
		}
		log.debug("OI Cmd ID=" + oi_cmd_id + " to EMAS Cmd ID=" + emas_cmd_id);
		return emas_cmd_id;
	}

	// when an ack comes back from EMAS, change the cmd id to oi cmd id
	public static String changeBackToOIID(String emas_cmd_id) {
		String oi_cmd_id;
		synchronized (_map) {
			oi_cmd_id = _map.get(emas_cmd_id);
		}
		if (oi_cmd_id == null) {
			oi_cmd_id = "Not Found";
		}
		log.debug("EMAS Cmd ID=" + emas_cmd_id + " to OI Cmd ID=" + oi_cmd_id);
		return oi_cmd_id;
	}

	private Control_ID_Mapping() {
	}

}
