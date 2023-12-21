package itransport.oim.oie.intf.emas;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import itransport.Equip_AckStatus;
import itransport.oim.oie.db.ope.DB_Eqt_Ack;
import itransport.oim.oie.util.ErrorHandling;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The class is for Ack status persistance.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 22 Jul 2004
 */

public class EMAS_AckStatus_Buffer {
	private static Map<String, List<Equip_AckStatus>> _map; // eqt id the key, a list the value of which the
	// members are Equip_AckStatus

	public static synchronized void add(String eqt_id, String ctrlType, String ctrlValue, String iw_id, int ackStatus) {
		Equip_AckStatus ack = new Equip_AckStatus();
		ack.ctrlType = ctrlType;
		ack.ackStatus = ackStatus;

		List<Equip_AckStatus> list = _map.get(eqt_id);

		if (list == null) { // a new entry, to insert
			list = new LinkedList<Equip_AckStatus>();
			list.add(ack);
			_map.put(eqt_id, list);
			try {
				DB_Eqt_Ack.save(eqt_id, ctrlType, ctrlValue, iw_id, ackStatus);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
		} else { // an old entry, to update
			list.add(ack);
			try {
				DB_Eqt_Ack.update(eqt_id, ctrlType, ctrlValue, iw_id, ackStatus);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
		}
	}

	public static synchronized Equip_AckStatus get(String eqt_id, String ctrlType) {

		List<Equip_AckStatus> list = _map.get(eqt_id);
		if (list == null) {
			return null;
		} else {
			Iterator<Equip_AckStatus> it = list.iterator();
			while (it.hasNext()) {
				Equip_AckStatus ack = it.next();
				if (ack.ctrlType.equals(ctrlType)) {
					return ack;
				}
			}
			return null;
		}
	}

	public static synchronized Equip_AckStatus[] get(String eqt_id) {

		List<Equip_AckStatus> list = _map.get(eqt_id);
		if (list == null) {
			return new Equip_AckStatus[0];
		} else {
			return list.toArray(new Equip_AckStatus[0]);
		}
	}

	public static void init() {
		if (_map != null) {
			_map.clear();
			_map = null;
		}

		try {
			_map = DB_Eqt_Ack.readAll();
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			_map = new HashMap<String, List<Equip_AckStatus>>();
		}
	}

}
