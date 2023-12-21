import java.io.*;
import java.net.*;
import java.awt.*;
import java.awt.event.*;

public class SocketClient2 {
	
	/*
	 *	This function is to send shutdown signal to all the 
	 *	intended server/pc for informing them to shutdown.
	 *	
	 *
	 *	@Author				Thien Thau Huang
	 *	@Date Created		10 Nov 2004
	 *	
	 *	@CVS $Revision: 1.1.1.1 $
 	 *	@Date Modified $Date: 2005/12/19 03:54:39 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: SocketClient2.java,v $
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/06/07 03:37:10  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,date modified, modify by author and revision history log information.
 	 *	@Revision History Checkout for testing to communicate with a vb socket program which to be run in pc. The function implemented is client1() but is not used as the vb program only can be started after login to window.
 	 *	@Revision History
	 *	
	 */	
	
	private ObjectOutputStream output;
	private ObjectInputStream input;
	private String message = "";
	private String chatServer;
	private Socket client;

	public SocketClient2( String host )
	{
		// set server to which this client connects
		chatServer = host;
	}
	
	public void runClient()
	{
		// connect to server, get streams, process connection
		try {
		
			// Step 1: Create a Socket to make connection
			connectToServer();
			
			// Step 2: Get the input and output streams
			getStreams();
			
			// Step 3: Process connection
			processConnection();
			
			// Step 4: Close connection
			closeConnection();
		}
		// server closed connection
		catch (Exception e ) {
			System.out.println( "Client Exception :"+e );
		}
		
	}
	
	private void getStreams() throws IOException
	{
		System.out.println("Setting up IO Stream");
		// set up output stream for objects
		output = new ObjectOutputStream(
		client.getOutputStream() );
		
		// flush output buffer to send header information
		output.flush();
		
		// set up input stream for objects
		input = new ObjectInputStream(
		client.getInputStream() );
		System.out.println("Set Up Done");
	}
	private void connectToServer() throws IOException
	{
		System.out.println("Connecting to Server");
		// create Socket to make connection to server
		client = new Socket(
		InetAddress.getByName( chatServer ), 20000 );
		System.out.println("Connected: "+chatServer);

	}
	private void processConnection() throws IOException
	{
		// process messages sent from server
		// read message and display it
		try {
			message = ( String ) input.readObject();
			sendData( "CALL TO SHUTDOWN" );
			System.out.println(message);
		
		}catch ( ClassNotFoundException classNotFoundException ) {
			System.out.println( "Unknown object type received" );
		}// catch problems reading from server
	
	} // end method process connection
	
	private void closeConnection() throws IOException
	{
		System.out.println( "Closing connection" );
		output.close();
		input.close();
		client.close();
	}

	// send message to server
	private void sendData( String message )
	{
		// send object to server
		try {
//			output.writeObject( "CLIENT>>> " + message );
//			output.flush();
			message="SHUTDOWN";
			output.writeObject( message );
			output.flush();
			System.out.println( "Message Sent :" + message );
		}
		
		// process problems sending object
		catch ( IOException ioException ) {
			System.out.println( "\nError writing object" );
		}
	}

	// execute application
	public static void shutdown()
	{
		SocketClient2 applicationRpt = new SocketClient2("192.168.10.30");
		applicationRpt.runClient();
		SocketClient2 applicationDb = new SocketClient2("192.168.10.20");
		applicationDb.runClient();
		
		SocketClient2 applicationWin1 = new SocketClient2("192.168.10.40");
		applicationWin1.runClient();
		SocketClient2 applicationWin2 = new SocketClient2("192.168.10.50");
		applicationWin2.runClient();
		SocketClient2 applicationLinux = new SocketClient2("192.168.10.60");
		applicationLinux.runClient();
		SocketClient2 applicationAdminWin2k = new SocketClient2("192.168.10.70");
		applicationAdminWin2k.runClient();
		SocketClient2 applicationDevWinXP = new SocketClient2("192.168.10.90");
		applicationDevWinXP.runClient();
		SocketClient2 applicationDev = new SocketClient2("192.168.10.80");
		applicationDev.runClient();
		SocketClient2 applicationPrx = new SocketClient2("192.168.20.10");
		applicationPrx.runClient();
		
		SocketClient2 applicationApp = new SocketClient2("192.168.10.10");
		applicationApp.runClient();

	}
	
	public boolean client1()
	{
		
		byte[] buff= new byte[2000];
		int len;
		try
		{	
			System.out.println("Connecting to Server");
			// create Socket to make connection to server
			client = new Socket(
			InetAddress.getByName( chatServer ), 20000 );
			System.out.println("Connected: "+chatServer);
			
			DataOutputStream out = new DataOutputStream(client.getOutputStream());
	  	
	    	try
	   	 	{
	   	 		/*
	   	 		 *	Send Shut Down Signal
	   	 		 */
	   	 		String shutdownString = "SHUTDOWN";
	   	 		buff = shutdownString.getBytes();
	    		len = buff.length;
	    		out.write(buff,0,len);
	    		
	    		/*
	   	 		 *	Send Close Connection Signal
	   	 		 */
	    		String quitString = "quit";
	   	 		buff = quitString.getBytes();
	    		len = buff.length;
	    		out.write(buff,0,len);
	    		
	       	} catch (IOException err) {}
	
			out.close();
			client.close();
			
		} catch (IOException err) {
			System.out.println(err);
		}
		return true;
	}

}
