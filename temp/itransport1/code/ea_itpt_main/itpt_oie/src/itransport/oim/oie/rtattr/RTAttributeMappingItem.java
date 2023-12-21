package itransport.oim.oie.rtattr;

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
 * Company: STEE-InfoComm
 * </p>
 * 
 * @author H.B.
 * @version 6.30 - RT monitoring
 */

public class RTAttributeMappingItem {
	public String class_id;
	public String ctrl_code;
	public String attr_code;
	public int threshold;

	public RTAttributeMappingItem() {
	}

	public RTAttributeMappingItem(String class_id, String ctrl_code, String attr_code, int threshold) {
		this.class_id = class_id;
		this.ctrl_code = ctrl_code;
		this.attr_code = attr_code;
		this.threshold = threshold;
	}

}