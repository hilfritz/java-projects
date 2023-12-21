/*
 * Created on 2003-8-4
 *
 */
package itransport.oim.intf.rimsgis;
import java.net.*;
import java.io.*;
import java.util.*;
import java.text.*;
/**
 * @author Cherlyn Loh Siew Mei
 *
 */
public class OISim {
	protected static Vector clients;
	protected static Vector unsentMsgs;
	protected static final int TIME_OUT_SECS = 10;
	protected static final int NUM_LAYER_WHOLE_SET = 36;
	protected static final String UPDATES_PATH = "c:\\iTransport\\GIS Link\\SSH\\incoming\\";
	private static Timer timer;
        protected static final SimpleDateFormat msgDateFormatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

	public static void main(String[] args) throws IOException {
		clients = new Vector();
		unsentMsgs = new Vector();
		ServerSocket serverSocket = null;
		PrintWriter out = null;
		BufferedReader in = null;

		try {
			serverSocket = new ServerSocket(2525);
		} catch (IOException e) {
			System.err.println("Could not listen on port: 2525.");
			System.exit(1);
		}

		String msg = null, fromClient = null;
		if(args.length > 0){
			if(args[0].equals("adhoc1")) // ad-hoc
			    msg = "OI1|UPLOAD_DATE=08/06/2004";
                        else if(args[0].equals("adhoc2"))
                           msg = "OI1|LYR_NAME={kb,lm,sn}|UPLOAD_DATE=08/06/2004";
                        else if(args[0].equals("adhoc3"))
                           msg = "OI1|AREA={(12345.24,56473.46),(34563.11,34564.55)}|UPLOAD_DATE=08/06/2004";
                           //msg="OI1|AREA={(12795.28,47848.28),(9964.77,30980.76),(29662.8,26475.05),(33706.39,48599.24),(12795.28,47848.28)}|UPLOAD_DATE=08/06/2004";
                        else if(args[0].equals("adhoc4"))
                           msg = "OI1|AREA={(12345.24,56473.46),(34563.11,34564.55)}|LYR_NAME={kb,lm,sn}|UPLOAD_DATE=08/06/2004";
                        else if(args[0].equals("adhoc error")) // ad-hoc (improper msg)
				msg = "RI1|LYR_NAME={cb,dl}|AREA={( , ),��,( , )}|TRANSMIT_DATE=19/01/2003";
		}

		System.out.println("OI Engine started at : " + new Date());
                Timer oitimer = new Timer();
                oitimer.schedule(new OITimerTask(), 30000, 30000);
                System.out.println(msgDateFormatter.format(new Date()) + ":" + "Listen to RIMS Interf connection...");
                while(true){
			try {
                               Socket newClientSocket = serverSocket.accept();
                               oitimer.cancel();
				// deal with this connection
				System.out.println("Get RIMS Interface connection " + new Date());
				out = new PrintWriter(newClientSocket.getOutputStream(), true);
				in = new BufferedReader(new InputStreamReader(newClientSocket.getInputStream()));


				if(msg != null){
					System.out.println(msg);
					out.println(msg);
					if(out.checkError())
						System.out.println("errorr");
					//msg = null;
				}

				while (true) {
					try{
						fromClient = in.readLine();
						if(fromClient != null){
							System.out.println("RIMS Interface : " + fromClient);
							msg = processInput(fromClient);
							if(msg.substring(0,3).equals("OI2")){
								System.out.println("I say : " + msg);
								out.println(msg);
							}
						}
					}
					catch(IOException e)
					{
					}
					//out.println(msg);
				}

			} catch (IOException e) {
				System.err.println("Accept failed.");
			}
		}
	}
        public static class OITimerTask extends TimerTask{
                public void run() {
                        //this.cancel();

                        Server.raiseAlert("No RIMS_Interf connection after " + " 30 seconds", new Date());
                        //timer.cancel();
                }
        }

	private static String processInput(String inputLine)
	{	String messageType = inputLine.substring(0,3);

		if (messageType.equals("IO1"))
			return "OI2|MSG_TYPE=1|MODE=1|STATUS=1";
		else if (messageType.equals("OI2"))
			return "DONOTHING";
		else
			return "DONOTHING";
	}
}
