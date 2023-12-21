import java.io.*;
//import org.omg.*;
import UMH.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;
import java.util.Properties;

public class ServerITPT{
	public static void main(String [] args){
		
		String nameService = new String();
		String ITRANSPORTContext = new String();
		String ITPTContext = new String();
		String serverObject = new String();
		
		try{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			nameService = pt.getProperty("PTY_NAMINGSERVICE");
			System.out.println("Naming Service :"+nameService);
			ITRANSPORTContext= pt.getProperty("PTY_ITRANSPORTTCONTEXT");
			ITPTContext = pt.getProperty("PTY_ITPTCONTEXT");
	 		serverObject = pt.getProperty("PTY_ITPTSERVEROBJECT");
	 		
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			
			// 1. Initialize the ORB
			org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init(args,null);
			System.out.println("Naming Service 1:"+nameService);
			// 2. Get a reference to the root POA
			org.omg.PortableServer.POA root_poa =
				org.omg.PortableServer.POAHelper.narrow(
					orb.resolve_initial_references("RootPOA"));
			System.out.println("Naming Service 2:"+nameService);
			// 3. Create policies for the market POA
			org.omg.CORBA.Policy[] itpt_policies = {
				root_poa.create_lifespan_policy(
					org.omg.PortableServer.LifespanPolicyValue.PERSISTENT)
			};
		System.out.println("Naming Service 3:"+nameService);	
			// 4. Create market POA capable of creating persistent objects
			org.omg.PortableServer.POA itpt_poa =
				root_poa.create_POA("itpt_poa",
					root_poa.the_POAManager(), itpt_policies);
			System.out.println("Naming Service 4:"+nameService);		
			// 5. Create the CORBA object for the UMH
			UMH_ITPTImpl itpt_servant = new UMH_ITPTImpl();
			itpt_poa.activate_object(itpt_servant);
			UMH_ITPT itpt = itpt_servant._this(orb);
			// ** ITPT_UMH is the interface name ** //
			System.out.println("Naming Service 5:"+nameService);			
			// 7. Get a reference to the initial naming context
			org.omg.CORBA.Object obj =
				orb.resolve_initial_references(nameService);
			NamingContextExt context =
				NamingContextExtHelper.narrow(obj);
			
			// 8. Create the UMH context
			String str_name = ITRANSPORTContext;
			//String str_name = "ITRANSPORT";
			System.out.println(str_name);
			NameComponent [] name = context.to_name(str_name);
			//NameComponent [] name = new NameComponent[2];
			//name[0] = new NameComponent(str_name,"");
			
			try{
				context.bind_new_context(name);
			}catch(AlreadyBound ex){
				System.out.println("Try to resolve "+str_name);
				context.resolve(name);
			}
			
			//context.bind_new_context(name);
			
			str_name = ITPTContext;
			name = context.to_name(str_name);
			//name[1] =new NameComponent(str_name,"");
			try{
				context.bind_new_context(name);	
			}catch(AlreadyBound ex){
				System.out.println("Try to resolve "+str_name);
				context.resolve(name);
			}
			//context.bind_new_context(name);
			
			
			// 10. Bind umh.UMHObject object with the UMH name
			str_name = serverObject;
			System.out.println(str_name);
			name = context.to_name(str_name);
			context.rebind(name,itpt);

			// 11. Activate the POA manager
			root_poa.the_POAManager().activate();
			
			// 12. Wait for incoming requests
			System.out.println("ITPT Server is ready.");
			orb.run();
			
		}
		catch (Exception e){
			System.out.println(e);
		}
	}
}

