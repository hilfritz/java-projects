package umh.pda;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONObject;

public class UMHClient extends Thread
{
	private static Socket socket = null;  
	private static BufferedOutputStream os = null;
	private static BufferedReader is = null;

	public static void main(String[] args) 
	 {
		System.out.println("Client start..");

        try
        {
        	socket = new Socket("localhost", 8001);

            //os = new PrintWriter( new BufferedWriter( 
            //        new OutputStreamWriter(socket.getOutputStream())), true);
        	os = new BufferedOutputStream(socket.getOutputStream());
            is = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        } 
        catch (UnknownHostException e) 
        {
            System.err.println("Don't know about host: hostname");
        } 
        catch (IOException e) 
        {
            System.err.println("Couldn't get I/O for the connection to: hostname");
        }

        System.out.println("socket = "+ socket);
        System.out.println("os = "+ os);
        System.out.println("is = "+ is);
        if (socket != null && os != null && is != null) 
        {
            try 
            {
            	//os.println("{\"header\":105,\"content\":{\"username\":\"suharman\",\"password\":\"7VTq2Pzeytook8VVqOKuKg==\"}}");    
            	//os.println("{\"logout\":[{\"sessionId\":\"5e2b09c0e01811dfade00015c5791e9b\"}]}");
            	//os.println("{\"header\":110,\"content\":{\"wotype\":\"CM\",\"sessId\":\"59d2ea80e02911df834d0015c5791e9b==\"}}");
            	//os.println("110{\"wotype\":\"CM\",\"sessId\":\"59d2ea80e02911df834d0015c5791e9b==\"}");
            	//os.flush();

            	//equipment rfid
            	//String message = "cc6e92dd"+((char)0x1f)+"110"+((char)0x1f)+"{\"V1\":\"PM\",\"V0\":\"01bcbee0f8ff11dfa3370019d16528ed\",\"V2\":\"\",\"V3\":\"\",\"V4\":\"0002E5A5914014E0\"}";
            	//location rfid
            	//String message = "33a1736d"+((char)0x1f)+"110"+((char)0x1f)+"{\"V1\":\"PM\",\"V0\":\"01bcbee0f8ff11dfa3370019d16528ed\",\"V2\":\"\",\"V3\":\"\",\"V4\":\"000F5615914014E0\"}";
            	//suharman
            	//String message = "7e40f85d"+((char)0x1f)+"103"+((char)0x1f)+"{\"V1\":\"FG1m/8ylYzoSe6NikESqHQ==\",\"V2\":\"7VTq2Pzeytook8VVqOKuKg==\"}";
            	//String message = "b0268419"+((char)0x1f)+"103"+((char)0x1f)+"{\"V1\":\"FSRg/OyvaPBklsi7CH6mHg==\",\"V2\":\"dB/MkG0R47M=\"}";
            	String message = "5b0372aa"+((char)0x1f)+"120"+((char)0x1f)+"{\"V0\":\"01bcbee0f8ff11dfa3370019d16528ed\",\"V2\":\"TL/10/10038198/\",\"V1\":\"CM\"}";
            	//String message = "a594d47c"+((char)0x1f)+"120"+((char)0x1f)+"{\"V0\":\"01bcbee0f8ff11dfa3370019d16528ed\",\"V2\":\"TL/05/10003235/\",\"V1\":\"PM\"}";
            	//String message = "4f5865e2"+((char)0x1f)+"130"+((char)0x1f)+"{\"V0\":\"01bcbee0f8ff11dfa3370019d16528ed\",\"V1\":\"EM/10/10029719\",\"V2\":\"AMVMS_V6101\",\"V3\":\"0002E5A5914014E0\",\"V4\":\"VMS\",\"V5\":\"Pan Island Expressway - East\",\"V6\":\"EMAS\",\"V7\":\"VMS\",\"V8\":\"\",\"V9\":\"Minor\",\"V10\":0,\"V11\":\"\",\"V12\":\"\",\"V13\":\"\",\"V14\":\"\",\"V15\":\"\",\"V16\":\"\",\"V17\":\"000000\",\"V18\":\"\",\"V19\":\"\",\"V20\":\"\",\"V21\":\"\",\"V22\":\"\",\"V23\":\"EM_CSE\",\"V24\":\"\",\"V25\":\"\",\"V26\":\"\",\"V27\":\"\"}";
            	//String message = "e5d943ca"+((char)0x1f)+"125"+((char)0x1f)+"{\"V0\":\"01bcbee0f8ff11dfa3370019d16528ed\",\"V1\":0,\"V2\":\"XXX\",\"V3\":\"\",\"V4\":\"\",\"V5\":\"\"}";

            	Map map = new HashMap();
            	map.put("V0", "59d2ea80e02911df834d0015c5791e9b");
            	//map.put("V5", "2205");
            	//map.put("V1", "3");
            	//String message = "c68cbe10"+((char)0x1f)+"121"+((char)0x1f)+JSONObject.fromObject(map);
            	
            	//map.put("V2", "TLS");
            	//map.put("V1", "0");
            	//String message = "d235e691"+((char)0x1f)+"121"+((char)0x1f)+JSONObject.fromObject(map);

            	map.put("V1", "TL/05/10004074");
            	map.put("V2", "EQNUM");
            	map.put("V3", "RFID");
            	map.put("V4", "TLS");
            	map.put("V5", "TLS");
            	map.put("V6", "TLS");
            	map.put("V7", "TLS");
            	map.put("V8", "TLS");
            	map.put("V9", "TLS");
            	map.put("V10", "TLS");
            	map.put("V11", "7/1/2005 10:19:38 AM");
            	map.put("V12", "7/1/2005 11:10:38 AM");
            	map.put("V13", "TLS");
            	map.put("V14", "TLS");
            	map.put("V15", "TLS");
            	map.put("V16", "TLS");
            	map.put("V17", "TLS");
            	map.put("V18", "100000");
            	map.put("V19", "7/1/2005 12:19:38 PM");
            	map.put("V20", "SIM1");
            	map.put("V21", "7/1/2005 13:19:38 PM");
            	map.put("V22", "SIM2");
            	map.put("V23", "TLS");
            	map.put("V24", "TLS");
            	map.put("V25", "7/1/2005 14:19:38 PM");
            	
            	//String message = "30e62"+((char)0x1f)+"130"+((char)0x1f)+JSONObject.fromObject(map);

            	byte[] messageBytes = message.getBytes();
                os.write(messageBytes, 0, messageBytes.length);
                os.flush();

            	System.out.println("HEHE: ");

            	String responseLine;
                while ((responseLine = is.readLine()) != null) 
                {
                    System.out.println("Server: " + responseLine);
                    if (responseLine.indexOf("Ok") != -1) 
                    {
                      break;
                    }
                }

            	//System.out.println(is.readLine());

                //Thread t = new Thread(new UMHClient());
            	//t.start();

            	os.close();
                is.close();
                socket.close();   
            } catch (UnknownHostException e) {
                System.err.println("Trying to connect to unknown host: " + e);
            } catch (IOException e) {
                System.err.println("IOException:  " + e);
            }
        }
    } 
	 
	// Background thread runs this: show messages from other window
	public void run() 
	{
		System.out.println("yeah" + is);
		 try {
			 // Receive messages one-by-one, forever
			 while (true) {
				 System.out.println("aaa" + is);
				 // Get the next message
				 String message = is.readLine();
				 //Print it to our text window
				 System.out.println("Received Message = "+ message );
			 }
		 } 
		 catch( IOException ie ) 
		 { 
			 System.out.println( ie ); 
		}
	 }
}
