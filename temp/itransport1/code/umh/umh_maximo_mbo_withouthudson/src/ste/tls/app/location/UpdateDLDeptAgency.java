package ste.tls.app.location;

import oracle.jdbc.driver.*;
import java.sql.*;
import java.util.Properties;
import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.*;
import java.util.*;

public class UpdateDLDeptAgency{
	
	/*
	 *	
	 *
	 *	
	 *	@Author				Thien Thau Huang
	 *	@Date Created		20 Jan 2006
	 *
 	 *	@Delivery Tag $Name: RD119_MAX_03_14 $
	 * 	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2006/03/27 09:08:17 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: UpdateDLDeptAgency.java,v $
 	 *	@Revision History Revision 1.4  2006/03/27 09:08:17  adji
 	 *	@Revision History adji20060327: additional space for arguments
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2006/03/27 06:50:56  adji
 	 *	@Revision History adji20060327: Move the Processing to UpdateDLDeptAgencyProcessing to fork out new thread
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2006/03/27 05:58:11  thauhuang
 	 *	@Revision History athau20060327 : Road Opening Restriction detector loop counting
 	 *	@Revision History
 	 *
	 */
	 
	public static void main(String [] args){
		

	try{
	
		Runtime ste_run = Runtime.getRuntime();
		Process ste_process;
	    
	    
		ste_process = ste_run.exec("java  ste.tls.app.location.UpdateDLDeptAgencyProcessing " + args[0] + "   " + args[1] );
		
		System.out.println("java  ste.tls.app.location.UpdateDLDeptAgencyProcessing    " + args[0] + "   " + args[1]  );
		
	}
	catch(Exception e){
		
		System.out.println(e.toString());
		
	}


		
	}// end public static void main(String [] args)
	
	
}// end public class UpdateDLDeptAgency