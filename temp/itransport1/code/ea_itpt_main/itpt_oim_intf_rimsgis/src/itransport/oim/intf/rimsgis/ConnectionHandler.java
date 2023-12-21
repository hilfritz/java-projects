/*
 * Created on 2003-8-5
 *
 * This class creates thread to deal with connections.
 * It's able to serve connection to OI Engine and
 * connection from Enhanced RIMS
 */
package itransport.oim.intf.rimsgis;
import java.net.*;
import java.io.*;
import java.util.*;
/**
 * @author Cherlyn Loh Siew Mei
 *
 */
public class ConnectionHandler extends Thread {
	/**
	 * The socket is to use for ConnectionHandler to know which socket it's handling
	 */
	private Socket socket = null;

	/**
	 * The connType is to use for ConnectionHandler to know which type
	 * of connection it's handling - OI Engine or Enhanced RIMS
	 */
	private int connType;

	public ConnectionHandler(Socket socket1, int connType) {
		super("RIMSInterfaceThread");
		this.socket = socket1;
		this.connType = connType;
	}

	public void run() {

	try {
                //System.out.println("listen for messages2");
		String inputLine = null;
		Protocol rip = new Protocol(socket);
		BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

		//System.out.println("listen for messages2");
		while (true) {
			inputLine = null;

			// always try to re-send unsent messages
			rip = new Protocol(socket);
			if(connType == Server.OI_CONN && Server.lastUnsentMsgOI != null)
				rip.sendUnsentMessagesOI();
			//else if(connType == Server.RIMS_CONN && Server.lastUnsentMsgRIMS != null)
			//	rip.sendUnsentMessagesRIMS();

			// read incoming message and use Protocol class to process them
			try{
				  in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                                 try {
                                 //Server.raiseStatus(" Before reading from ...", new Date());
                                 //Server.raiseStatus(" Msg Recvd... " + in.readLine(), new Date());
                                 while ( (inputLine = in.readLine()) != null)
                                 //while (true)
                                 {
                                   //inputLine = in.readLine();
                                   //System.out.println("Receive message: " + inputLine);
                                   Server.raiseStatus("Receive message \"" + inputLine + "\"",
                                                        new Date());
                                   //if(inputLine!=null){
                                     //Server.raiseStatus("Receive message \"" + // + "\"",
                                     //                  new Date());
                                     rip = new Protocol(socket);
                                     rip.processInput(inputLine);
                                   //}
                                 }
                                 //System.out.println(" Read a NULL from RIMS connection");
                                 Server.raiseStatus(" Read a NULL from RIMS connection", new Date());
                                 ConnectionLost();
                                }
                                catch (IOException e) {
                                    //throw new SocketException("Connection lost");
                                     //System.out.println("IO Exception One");
                                     Server.raiseStatus("IO Exception One", new Date());
                                     ConnectionLost();
                                  }

			}
			//catch(SocketException e)
                        catch (IOException e)
			{
				/*if(connType == Server.OI_CONN){
					Server.raiseStatus("Connection to OI Engine lost", new Date());
					reconnectOI();
				}
				else if(connType == Server.RIMS_CONN){
					Server.raiseStatus("Connection to Enhanced RIMS lost", new Date());
					reconnectRIMS();
				}*/
                                //System.out.println("IO Exception Two" );
                                Server.raiseStatus("IO Exception Two", new Date());
                                ConnectionLost();
			}
                        /*try {
                          this.sleep(200);
                        }
                        catch (InterruptedException ex) {
                        }*/
		}
	}
	catch (IOException e) {
		e.printStackTrace();
	}
	}
        /**
         *
         */
        private void  ConnectionLost(){
          if(connType == Server.OI_CONN){
                 //System.out.println("connType=Server.OI_CONN" );
                 Server.raiseStatus("Connection to OI Engine lost", new Date());
                 try{
                   Server.OISocket.close();
                    Server.OISocket=null;
                 }
                 catch(IOException e){
                   e.printStackTrace();
                 }
                   reconnectOI();
          }
          else if(connType == Server.RIMS_CONN){
            //System.out.println("connType=Server.RIMS_CONN" );
            Server.raiseStatus("Connection to Enhanced RIMS lost", new Date());
            try{
                  Server.RIMSSocket.close();
                  Server.RIMSSocket=null;
                }
                catch(IOException e){
                   e.printStackTrace();
                 }
                ListenTo_RIMS();

          }

        }
        /**
	 * reconnect to OI Engine after connection lost
	 * will alert a message after a few retries and
	 * continue to re-connect until successful
	 */
	private void reconnectOI(){
		int i = 0;
                /*try {
                  Server.OISocket.close();
                }
                catch (IOException ex) {
                      //ex.printStackTrace();
                      System.out.println("Close OISocket error");
                }*/
		//Server.raiseStatus("Try to reconnect to OI Engine for " + Server.OI_NUM_RETRY + " times.");
		try{
                       //System.out.println("reconnection to OI Engine start");
			while(true){
				if(i++ == Server.OI_NUM_RETRY){
					Server.raiseAlert("Unable to connect to OI Engine after " + Server.OI_NUM_RETRY + " tries", new Date());
                                        i=1;
                              }
                              sleep(Server.OI_TIME_OUT_SECS * 1000);
				try{
                                       Server.raiseStatus("reconnect to OI Engine attempt " + i,new Date());
					Server.OISocket = new Socket(Server.OI_HOST, Server.OI_PORT);
					//Server.raiseStatus("OI Engine reconnection is successful",new Date());
					break;
				}
				catch(ConnectException e)
				{}
			}
                        Server.raiseStatus("OI Engine reconnection is successful",new Date());
                        //System.out.println("reconnection to OI Engine end");
			this.socket = Server.OISocket;
		}
		catch(InterruptedException e)
		{}
		catch (IOException e) {
			System.err.println("Error while reconnecting to OIEngine : " + e);
		}
	}

	/**
	 * listen for reconnection from Enhanced RIMS after connection lost
	 * will re-initialise current server socket and listen for a period of time
	 * will alert a message if no re-connection for a period and
	 * continue to listen until successful
	 */
	private void ListenTo_RIMS(){
		try {
			// start timer to alert sys admin after one min without reconnection
			//Timer timer = new Timer();
			//timer.schedule(new RIMSTimeOutTask(),Server.RIMS_TIME_OUT_SECS*1000/2, Server.RIMS_TIME_OUT_SECS*1000/2);
			Server.raiseStatus("Listen for reconnection from Enhanced RIMS... ");

			while(true){
				Server.RIMSSocket = Server.socket.accept();
				//timer.cancel();
				Server.raiseStatus("Enhanced RIMS reconnected", new Date());
				break;
			}
			this.socket = Server.RIMSSocket;
		} catch (IOException e) {
			System.err.println("Error while lisen to Enhanced RIMS : " + e);
		}
	}

	public class RIMSTimeOutTask extends TimerTask{
		public void run() {
			//this.cancel();

			Server.raiseAlert("No Enhanced RIMS re-connection after " + Server.RIMS_TIME_OUT_SECS/2 + " seconds", new Date());
			//timer.cancel();
		}
	}
}
