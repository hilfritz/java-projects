package itransport.oim.oie.util.site;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: This buffer saves the site plan status (site id is the key) to
 * decide if the values changed. if yes, return true and replace old with new
 * one, otherwise, we do not bother to update it into database so we save lot of
 * CPU horseforce.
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
class Site_Plan_Status_Wrapper {
	byte _link_plan_no;
	short _cycle_time;

	Site_Plan_Status_Wrapper(byte link_plan_no, short cycle_time) {
		_link_plan_no = link_plan_no;
		_cycle_time = cycle_time;
	}
}

public class Site_Plan_Status_Buffer {
	private static Map<Integer, Site_Plan_Status_Wrapper> _buffer = new HashMap<Integer, Site_Plan_Status_Wrapper>(
			2501);

	public static boolean needUpdate(Integer site_id, byte link_plan_no, short cycle_time) {
		Site_Plan_Status_Wrapper wrapper = _buffer.get(site_id);

		if (wrapper != null) { // the site id is already in the buffer
			if (wrapper._link_plan_no == link_plan_no && wrapper._cycle_time == cycle_time) {
				return false; // the value is not changed, return false
			} else { // else the value is changed, replace old value with new
						// values and return true
				wrapper._link_plan_no = link_plan_no;
				wrapper._cycle_time = cycle_time;
				return true;
			}
		} else { // the site id is not in the buffer, save the values and return
					// ture
			wrapper = new Site_Plan_Status_Wrapper(link_plan_no, cycle_time);
			_buffer.put(site_id, wrapper);
			return true;
		}
	}

}
