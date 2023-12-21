package itransport.oim.oie.intf.ea;

import itransport.CVMS_Status;
import itransport.RVMS_Status;

public class EA_Equip_Status_Helper {
	public static Boolean isTravelTimeShown(RVMS_Status status) {
		return status.displayMode == 1;
	}

	public static Boolean isTravelTimeShown(CVMS_Status status) {
		return status.displayMode == 1;
	}

	public static Boolean isToggled(RVMS_Status status) {
		return status.toggleMode == 1;
	}

	public static Boolean isToggled(CVMS_Status status) {
		return status.toggleMode == 1;
	}
}
