package system.application;

import system.globals.Globals;

public class Init_Properties {

	public static void initialize_mapping(){
		
		/* Initialize the ST Client Session ID */
		Globals.STRING_MAP_FIELDS.put("ST_ITPT_SESSION_ID", "0");
		
		/* Initialize the Control Modes */
		// PLATFORM MODE
		Globals.STRING_MAP_FIELDS.put("Ctrl_Mode_0", "PLATFORM MODE");
		
		// FALLBACK MODE
		Globals.STRING_MAP_FIELDS.put("Ctrl_Mode_1", "FALLBACK MODE");
		
		
	}
}
