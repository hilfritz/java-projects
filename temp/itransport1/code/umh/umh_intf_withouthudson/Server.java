/*
 *
 *	Filename: Server.java
 *
 */

import java.util.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*; 
import java.text.SimpleDateFormat;
import UMH.*;
import java.io.*;

public class Server{
	
	/*
	 *	This is to start the server to listen for any method invoked by i-transport
	 *
	 *	@Author 			Thien Thau Huang
	 *	@Date Created		01 Nov 2004
	 *
	 *	@CVS $Revision: 1.1.1.1 $
 	 *	@Date Modified $Date: 2005/12/19 03:54:39 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: Server.java,v $
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/07 03:29:20  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,date modified, modify by author and revision history log information.
 	 *	@Revision History
 	 *
	 */
	 
	public static void main(String [] args){
		
		String nameService = new String();
		String ITRANSPORTContext= new String();
		String UMHContext = new String();
		String serverObject = new String();
		String dirLog = new String();
		try{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			nameService = pt.getProperty("PTY_NAMINGSERVICE");
			//System.out.println("Naming Service :"+nameService);
			ITRANSPORTContext = pt.getProperty("PTY_UMHMAINTCONTEXT");
			UMHContext = pt.getProperty("PTY_UMHCONTEXT");
	 		serverObject = pt.getProperty("PTY_UMHSERVEROBJECT");
	 		
//	 		System.out.println(nameService);
//	 		System.out.println(UMHContext);
//	 		System.out.println(serverObject);
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileUmhServer = new FileWriter(dirLog+"SERVERUMH"+dailylogDate+".txt",true);
			PrintWriter fileOutputUmhServer = new PrintWriter(fileUmhServer);
						
						
			// 1. Initialize the ORB
			org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init(args,null);
//			System.out.println("1");
			
			// 2. Get a reference to the root POA
			org.omg.PortableServer.POA root_poa =
				org.omg.PortableServer.POAHelper.narrow(
					orb.resolve_initial_references("RootPOA"));
//			System.out.println("2");
			// 3. Create policies for the market POA
			org.omg.CORBA.Policy[] umh_policies = {
				root_poa.create_lifespan_policy(
					org.omg.PortableServer.LifespanPolicyValue.PERSISTENT)
			};
//			System.out.println("3");
			// 4. Create market POA capable of creating persistent objects
			org.omg.PortableServer.POA umh_poa =
				root_poa.create_POA("umh_poa",
					root_poa.the_POAManager(), umh_policies);
//			System.out.println("4");
					
			// 5. Create the CORBA object for the UMH
			ITPT_UMHImpl umh_servant = new ITPT_UMHImpl();
			umh_poa.activate_object(umh_servant);
			ITPT_UMH umh = umh_servant._this(orb);
			// ** ITPT_UMH is the interface name ** //
			
//			System.out.println("get reference");
			// 7. Get a reference to the initial naming context
			org.omg.CORBA.Object obj =
				orb.resolve_initial_references(nameService);
			NamingContextExt context =
				NamingContextExtHelper.narrow(obj);
			//System.out.println("Create the UMH context");
			fileOutputUmhServer.println("NameService :" +nameService);
			
			// 8. Create the UMH context
			String str_name = ITRANSPORTContext;
			//String str_name = "ITRANSPORT";
//			System.out.println(str_name);
			fileOutputUmhServer.println("ITRANSPORTCONTEXT :"+str_name);
			
			NameComponent [] name = context.to_name(str_name);
			
//			System.out.println("5");
			//context.bind_new_context(name);
//			System.out.println(name[0]);
			
			try{
				context.bind_new_context(name);	
			}catch(AlreadyBound ex){
//				System.out.println("Try to resolve "+str_name);
				fileOutputUmhServer.println("Try to resolve "+str_name);
				context.resolve(name);
			}
			
			//context.new_context();
			//NamingContext nc1 = context.bind_new_context(name);
			//context.rebind(name,umh);
//			System.out.println("5");
			//System.out.println("Bind umh.UMHObject object with the UMH name");
			
			
			str_name = UMHContext;
			//str_name = "ITRANSPORT/UMH";
			//str_name = "UMH";
			fileOutputUmhServer.println("UMHContext :"+str_name);
			name = context.to_name(str_name);
			try{
				context.bind_new_context(name);
			}catch(AlreadyBound ex){
//				System.out.println("Try to resolve "+str_name);
				fileOutputUmhServer.println("Try to resolve "+str_name);
				context.resolve(name);
			}
			
//			System.out.println(name[0]);
			//System.out.println(name[1]);
			//context.bind_new_context(name);
			//context.bind_new_context(name);
			//context.rebind(name,umh);
			
			// 10. Bind umh.UMHObject object with the UMH name
//			System.out.println("6");
			str_name =serverObject;
			fileOutputUmhServer.println("ITRANSPORT Object :"+str_name);
			//str_name ="ITRANSPORT/UMH/itpt_umh";
			//str_name ="itpt_umh";
			name = context.to_name(str_name);
			
			context.rebind(name,umh);

			// 11. Activate the POA manager
			root_poa.the_POAManager().activate();
			
			// 12. Wait for incoming requests
			fileOutputUmhServer.println(new java.util.Date() +": UMH Server is ready.");
//			System.out.println("UMH Server is ready.");
			fileOutputUmhServer.println();
			fileOutputUmhServer.close();
			orb.run();
			
		}catch(Exception e){
			try{
				SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file= new FileWriter(".//ERRORLOG//SERVEREXCEPTION"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file);
				fileOutput.println("TIME EXCEPTION :"+ new java.util.Date());
				fileOutput.println("SERVER EXCEPTION "+e);
				System.out.println(e);
				fileOutput.close();
				System.out.flush();	
			}catch(Exception ex){
				
			}
			
		}
	}
}