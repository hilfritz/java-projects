/*
 * Created on 2003-8-4
 *
 */
package itransport.oim.intf.rimsgis;
import java.net.*;
import java.io.*;
import java.text.*;
import java.util.*;
import java.lang.Long;
/**
 * @author Cherlyn Loh Siew Mei
 *
 */
public class EnhancedRIMS {
        protected static final SimpleDateFormat msgDateFormatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        protected static Socket serverSocket;
        protected static ServerSocket RIMSSocket;
        protected static Socket csocket;
        protected static BufferedReader in;
        protected static PrintWriter out;
        protected static long delaytime;
        protected static final SimpleDateFormat alertDateFormatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        //protected static String intf_host="136.10.38.3";
        protected static String intf_host="localhost";

	public static void main(String[] args) throws IOException
        {
               delaytime=0;
               if(args.length > 0){
                  delaytime=Long.parseLong(args[0]);
               }
               if(args.length > 1){
                  serverSocket = null;
                  out = null;
                  in = null;
                  int i = 0;
                  System.out.println(msgDateFormatter.format(new Date()) + ":" +
                                     "Try to connect to RIMS Interf...");
                  while (true) {
                    try {
                      try {
                        Thread.sleep(1000);
                      }
                      catch (InterruptedException ex) {
                      }

                      if (serverSocket == null) {
                        if (i++ == 30) {
                          i = 1;
                          System.out.println(msgDateFormatter.format(new Date()) + ":" +
                                             "Try to connect to RIMS Interf...");
                        }
                        serverSocket = new Socket(intf_host, 2527);
                        System.out.println("Connection to RIMS Interf is ok");
                        out = new PrintWriter(serverSocket.getOutputStream(), true);
                        in = new BufferedReader(new InputStreamReader(serverSocket.
                            getInputStream()));
                        break;
                      }
                      else
                        break;
                    }
                    catch (UnknownHostException e) {
                      System.err.println("Don't know about host.");
                      System.exit(1);
                    }
                    catch (IOException e) {
                      //System.err.println("Couldn't get I/O for the connection to host.");
                      //System.exit(1);
                    }
                  }
                }
		String fromServer;
		String fromUser;

		//sshUpdatesToStaging();

		String msg = null;

		if(args.length > 1){
			if(args[1].equals("scheduled")) // pre-shedule
				//msg = "RI1|TRANSMIT_DATE=2003/01/19 21 30 15";
                                msg ="RI1|TRANSMIT_DATE=2004/11/22 12 43 42";
			else if(args[1].equals("adhoc1")) // ad-hoc
                                msg = "RI1|NUM_LYR=035|TRANSMIT_DATE=2003/01/19 21 30 15";

                       else if(args[1].equals("adhoc2"))
                                //msg = "RI1|NUM_LYR=002|LYR_NAME={cb,dl}|TRANSMIT_DATE=19/01/2003";
                                msg = "RI1|NUM_LYR=002|LYR_NAME={Dl,Cb}|TRANSMIT_DATE=2003/01/19 21 30 15";
                       else if(args[1].equals("adhoc3"))
                               msg = "RI1|NUM_LYR=035|AREA={(12345.11,23345.22),(34567.33,56789.66)}|TRANSMIT_DATE=2003/01/19 21 30 15";
                       else if(args[1].equals("adhoc4"))
                               msg = "RI1|NUM_LYR=002|LYR_NAME={cb,dl}|AREA={12345.11,23345.22),(34567.33,56789.66)}|TRANSMIT_DATE=2003/01/19 21 30 15";
			else if(args[1].equals("adhoc error")) // ad-hoc (improper msg)
				msg = "RI1|LYR_NAME={cb,dl}|AREA={( , ),��,( , )}|TRANSMIT_DATE=2003/01/19 21 30 15";
			System.out.println("I say : " + msg);
                        //msg=msg+"\n";
			out.println(msg);

                        EnhancedRIMS rimss=new EnhancedRIMS();
                        (rimss.new RClientMonitor()).start();

		}
                try {
                          RIMSSocket = new ServerSocket(2528);
                }
                catch (IOException e) {
                                System.out.println("Could not listen on port: 2528");
                                System.exit(1);

                }

                while(true){
                  //Start_RIMSServer();      //just listening connection from RIMSIntf
                  System.out.println("Listen to RIMS Interface connection...");
                  try {
                           // accept connection from Enhanced RIMS
                           if(csocket == null){
                                csocket = RIMSSocket.accept();
                                System.out.println("RIMS Interface connection established");
                           }
                 }
                  catch (IOException e) {
                                        System.err.println("Accept failed.");
                  }
                  //
                  if (csocket != null) {
                    BufferedReader intfin = new BufferedReader(new InputStreamReader(
                        csocket.
                        getInputStream()));
                    PrintWriter intfout = new PrintWriter(csocket.getOutputStream(), true);
                    while (true) {
                      try {
                        fromServer = intfin.readLine();
                        if (fromServer != null) {
                          System.out.println(alertDateFormatter.format(new Date()) + " From RIMS Interface : " + fromServer);
                          msg = processInput(fromServer);
                          if (msg.substring(0, 3).equals("RI2")) {
                            try{
                                   System.out.println(alertDateFormatter.format(new Date()) + " Send ACK after Delay : " + delaytime +" secs...");
                                   Thread.currentThread().sleep(delaytime*1000);
                            }
                            catch(InterruptedException e){

                            }

                            intfout.println(msg);
                            System.out.println(alertDateFormatter.format(new Date()) + " I say : " + msg);
                            //sshUpdatesToStaging();
                            //msg = "RI1|NUM_LYR=064|TRANSMIT_DATE=19/01/2003";
                            //out.println(msg);
                            //System.out.println("Send updates after ad-hoc request");
                            //System.out.println("I say : " + msg);
                          }
                        }
                        csocket.close();
                        csocket = null;
                        System.out.println("Lost connection from RIMS Interface.");
                        break;
                      }
                      catch (IOException e) {
                        csocket.close();
                        csocket = null;
                        System.out.println("Lost connection from RIMS Interface.");
                        break;
                      }
                    }
                  }
                  /*try{
                    Thread.currentThread().sleep(5000);
                  }
                  catch(InterruptedException e)
                  {
                        //e.printStackTrace();
                   }*/
                }
	}

	private static String processInput(String inputLine) throws IOException
	{	String messageType = inputLine.substring(0,3);

		if (messageType.equals("IR1"))
			return "RI2|MSG_TYPE=1";
                        //return "DONOTHING";
		else if (messageType.equals("IR2")){
                  //serverSocket.close();
                  //serverSocket = null;
                  //System.out.println("Disconnect to RIMS Interface after receiving ACK");
                  return "IR2";
		}
		else
			return "DONOTHING";
	}
        private static void Start_RIMSServer(){
          try {
                RIMSSocket = new ServerSocket(2528);
                System.out.println(msgDateFormatter.format(new Date())+" Listen to RIMS Interface connection...");
              }
              catch (IOException e) {
                    System.out.println("Could not listen on port:2528");
                    System.exit(1);
              }

              //while(true){
                 try {
                  // accept connection from Enhanced RIMS
                     if(csocket == null){
                          csocket = RIMSSocket.accept();
                          System.out.println(msgDateFormatter.format(new Date())+" RIMS Interface connection established.");
                         // break;
                    }
                }
                catch (IOException e) {
                    System.err.println("Accept failed.");
                }
            //}
        }

        private class RClientMonitor extends Thread{
          public void run() {
            String fromintf, msg;
            System.out.println("Waiting for ACK from RIMS Interface...");
            while (true) {
                      try{
                              fromintf = in.readLine();
                              if(fromintf != null){
                                      System.out.println("Received message: " + fromintf);
                                      msg = processInput(fromintf);
                                      if(msg=="IR2") {
                                        break;
                                      }
                              }
                      }
                      catch(IOException e)
                      {
                      }
              }
           }
        }
}
