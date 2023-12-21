package system.data;

import system.globals.*;
import java.io.PrintWriter;
import system.globals.Constants;
import org.omg.CORBA.portable.IDLEntity;
import system.processes.Proc_Buffer;

public class Logger extends Globals{

	/**
	 * Read all IDL Data 
	 */
	public static void read_buffered_data(IDLEntity arg0){
		
		Globals.IDL_ENTITY = arg0;
		
		Proc_Buffer bufferDataProc = new Proc_Buffer();
		
		bufferDataProc.execute();
	}
	
	/**
	 * Read all IDL Data (Array Type)
	 */
	public static void read_buffered_data(IDLEntity[] arg0){
		
		for (IDLEntity eachEntity: arg0){
			
			Globals.IDL_ENTITY = eachEntity;
			
			Proc_Buffer bufferDataProc = new Proc_Buffer();
			
			bufferDataProc.execute();
		}

	}

	/**
	 * This module will display simply log the successful results 
	 */
	public static void seq_log_success_result(String strMsg){
		seq_append_log("SUCCESS:  "+strMsg);
	}
	
	/**
	 * This module will display simply log the failed results 
	 */
	public static void seq_log_failed_result(String strMsg){
		seq_append_log("FAILED:  "+strMsg);
	}
	
	/**
	 * Method Overloading for the Sequencer Failed Reporting
	 */
	public static void seq_log_failed_result(String strMsg, Exception ex){
		seq_append_log("   FAILED:  "+strMsg);
		seq_catch_exception_string(ex);
	}
	
	/**
	 * Sequencer for appending Log
	 */
	public static void seq_append_log(String strLogs){
		Constants.LOG_SYSAPP.info(strLogs);
	}
	
	/**
	 * Method Overloading for the Sequencer Appending Log
	 */
	public static void seq_append_log(String strLogs, boolean boolWrite){
		if (boolWrite){
			Constants.LOG_SYSAPP.info(strLogs);
		}
	}
	
	public static void seq_catch_exception_string(Exception catchException){
		catchException.printStackTrace(new PrintWriter(Globals.WRITE_STRING));
		String stacktrace = Globals.WRITE_STRING.toString();
		seq_append_log(stacktrace);
	}
}
