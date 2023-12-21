package itransport.oim.oie.intf.umh;

import itransport.oim.oie.corba.client.CorbaClientUMH;
import itransport.oim.oie.util.sys.System_ID;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Notify UMH Interface when any status of EMAS or GLIDE changed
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

public class UMHLinkStatusHandling {

	public static void EAReady() {
		String system_id = System_ID.EA;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { true });
	}

	public static void EAError() {
		String system_id = System_ID.EA;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { false });
	}

	public static void EAInterfaceError() {
		String system_id = System_ID.EA_INTERFACE;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { false });
	}

	public static void EAInterfaceReady() {
		String system_id = System_ID.EA_INTERFACE;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { true });
	}

	public static void PGSReady() {
		String system_id = System_ID.PGS;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { true });
	}

	public static void PGSError() {
		String system_id = System_ID.PGS;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { false });
	}

	public static void EMASReady() {
		String system_id = System_ID.EMAS;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { true });
	}

	public static void EMASError() {
		String system_id = System_ID.EMAS;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { false });
	}

	public static void EMASInterfaceReady() {
		String system_id = System_ID.EMAS_INTERFACE1;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { true });
	}

	public static void EMASInterfaceError() {
		String system_id = System_ID.EMAS_INTERFACE1;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { false });
	}

	public static void EmasInterface2Ready() {
		String system_id = System_ID.EMAS_INTERFACE2;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { true });
	}

	public static void EmasInterface2Error() {
		String system_id = System_ID.EMAS_INTERFACE2;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { false });
	}

	public static void GLIDEInterfaceReady() {
		String system_id = System_ID.GLIDE_INTERFACE;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { true });
	}

	public static void GLIDEInterfaceError() {
		String system_id = System_ID.GLIDE_INTERFACE;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { false });
	}

	public static void GLIDEReady() {
		String system_id = System_ID.GLIDE;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { true });
	}

	public static void GLIDEError() {
		String system_id = System_ID.GLIDE;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { false });
	}

	public static void STInterfaceReady() {
		String system_id = System_ID.ST_INTERFACE;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { true });
	}

	public static void STInterfaceError() {
		String system_id = System_ID.ST_INTERFACE;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { false });
	}

	public static void STReady() {
		String system_id = System_ID.ST;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { true });
	}

	public static void STError() {
		String system_id = System_ID.ST;
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { false });
	}

	public static void STTunnelReady(String tunnelName) {
		CorbaClientUMH.OU_System_Status(new String[] { tunnelName }, new boolean[] { true });
	}

	public static void STTunnelError(String tunnelName) {
		CorbaClientUMH.OU_System_Status(new String[] { tunnelName }, new boolean[] { false });
	}

	public static void TCSError() {
		String system_id = "TCSLINK";
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { false });
	}

	public static void TCSReady() {
		String system_id = "TCSLINK";
		CorbaClientUMH.OU_System_Status(new String[] { system_id }, new boolean[] { true });
	}
}
