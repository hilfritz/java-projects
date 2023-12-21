package itransport.oim.oie.intf.kpe;

import java.util.HashSet;
import java.util.Set;

import itransport.oim.oie.db.ope.DB_Eqt_KPE_MCE_Boundary;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Memory catch for DB_KPE_Equip, the content may change so need to
 * reload very day at mid-night. It contains every I-Transport equipment falls
 * in KPE data boundary
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003-2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class KPE_MCE_DataBoundary {
	Set<String> _set = new HashSet<String>();

	KPE_MCE_DataBoundary() {
		reload();
	}

	public void reload() {
		String[] equip_id = DB_Eqt_KPE_MCE_Boundary.getAll();
		synchronized (_set) {
			_set.clear();
			for (int i = 0; i < equip_id.length; i++) {
				_set.add(equip_id[i]);
			}
		}
	}

	/**
	 * Tell if an equipment is in KPE data boundary
	 * 
	 * @param equip_id String
	 * @return boolean
	 */
	public boolean isInBoundary(String equip_id) {
		synchronized (_set) {
			return _set.contains(equip_id);
		}
	}
}
