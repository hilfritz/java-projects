package itransport.oim.oie.intf.kpe;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class is a buffer to hold all KPE/MCE IR finished by IW
 * operator. so when an IR comes from KPE, it is not in current buffer does not
 * necessarily mean that the IR is a new one, the posibility of being a finished
 * IR also exists.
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

public class KPE_MCE_Finished_Info {
	public int els_id;
	public int ir_id;
	public long finished_time;
}