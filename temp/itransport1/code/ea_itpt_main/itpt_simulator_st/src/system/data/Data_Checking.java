package system.data;

import system.globals.Globals;

public class Data_Checking {

	public static void initialize_client_session(){
		Globals.OBJ_INTERFACE = null;
		Globals.CLIENT_SESSION_ID = 0;
	}
	
	public static boolean is_valid_client_session_id(){
		return (Globals.CLIENT_SESSION_ID > 0) ? true : false;
	}
	
	public static boolean is_invalid_client_session_id(){
		return (Globals.CLIENT_SESSION_ID <= 0) ? true : false;
	}
	
	public static boolean is_object_interface_null(){
		return (Globals.OBJ_INTERFACE == null) ? true : false;
	}
	
	public static boolean is_client_ping_inactive(){
		
		if (Globals.IS_CLIENT_PING_DEAD){
			Globals.IS_CLIENT_PING_DEAD = false;
			initialize_client_session();
			return true;
		}
		
		return false;
	}
}
