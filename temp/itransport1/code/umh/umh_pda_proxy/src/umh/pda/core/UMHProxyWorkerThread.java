package umh.pda.core;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Properties;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.ConnectionClosedException;

import umh.common.util.UMHUtil;

import edu.emory.mathcs.backport.java.util.concurrent.atomic.AtomicBoolean;

/**
 * 
 * @author suharman.djaja
 *
 */
public class UMHProxyWorkerThread extends Thread 
{
	private static Log logger = LogFactory.getLog(UMHProxyWorkerThread.class);

    private final Socket socket;

    private AtomicBoolean actionProcessed = new AtomicBoolean(false);
    private final Properties configuration;

    public UMHProxyWorkerThread(final Socket socket)
	{
		super();

		this.socket = socket;
    	this.configuration = UMHUtil.getPropertyConfiguration();
	}
	
	public synchronized void run() 
	{
        logger.trace("New connection thread ["+ Thread.currentThread().getName()+"] started.");

        try 
        {
        	//Retrieve message
    		readInput(this.socket);

    		actionProcessed.set(true);
        } 
        catch (ConnectionClosedException ex) 
        {
            logger.error("Client closed connection");
        }
        catch (IOException ex) 
        {
        	//timeout Read timed out
        	logger.error("I/O error: " + ex.getMessage());
        } 
        finally 
        {
        	//shutdown all
        	//to communicate with .NET this must be commented
            /*try 
            {
            	this.out.close();
            } 
            catch (IOException ignore) 
            {
            }*/
        }
    }

	private void readInput(Socket socket) throws IOException
    {
		if (socket == null)
			return;

		StringBuffer strMessage = null;
		BufferedReader reader = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
		DataOutputStream out = new DataOutputStream(this.socket.getOutputStream());

		int c = 0;
		while(!Thread.interrupted() && !actionProcessed.get())
        {
			try
			{
				char[] buf = new char[5000];
				strMessage = new StringBuffer();

				c = reader.read(buf);
				strMessage.append(buf);

				if (StringUtils.isEmpty(strMessage.toString()))
				{
					continue;
				}
				System.out.println("Retrieving message = "+ strMessage);
				logger.info("Retrieving message = " + strMessage);

				String ipAddress = configuration.getProperty("PTY_UMHSERVER_IP");
				String port = configuration.getProperty("PTY_UMHSERVER_PORT");

				StringBuffer returnMsg = new StringBuffer();
				if (!StringUtils.isEmpty(ipAddress) && !StringUtils.isEmpty(port))
				{
					Socket targetSocket = new Socket(ipAddress, Integer.parseInt(port));
					BufferedOutputStream os = new BufferedOutputStream(targetSocket.getOutputStream());
					BufferedReader is = new BufferedReader(new InputStreamReader(targetSocket.getInputStream()));

					if (targetSocket != null && os != null && is != null) 
			        {
						UMHUtil.println("Sending message..");
						byte[] messageBytes = strMessage.toString().getBytes();
		                os.write(messageBytes, 0, messageBytes.length);
		                os.flush();

		                //delay
		                Thread.sleep(0);

		                UMHUtil.println("Receving message..");
		                char[] buf1 = new char[5000];
		    			c = is.read(buf1);
		    			returnMsg.append(buf1);
			        }

					os.close();
	                is.close();
					targetSocket.close();
				}
				
		        //Send back to client
	           	if (!StringUtils.isEmpty(returnMsg.toString()))
	       		{
					UMHUtil.println("returnMsg = "+ returnMsg);
	           		logger.debug("Send output = "+ returnMsg);

	               	StringBuffer sb = new StringBuffer();
	               	for(int i = 0; i < returnMsg.toString().getBytes().length; i++)
	               	{
	               	   sb.append(returnMsg.toString().getBytes()[i]+",");
	               	}
	               	logger.debug("Bytes = "+sb.toString());
	
	       			out.write(returnMsg.toString().getBytes());
	       			out.flush();
	       		}
			}
			catch (UnknownHostException e) 
	        {
	            UMHUtil.println("Don't know about host: hostname");
	            logger.error("Don't know about host: hostname");
	        } 
	        /*catch (IOException e) 
	        {
	        	UMHUtil.println("Couldn't get I/O for the connection to: hostname");
	        }*/
	        catch(InterruptedException ie)
	        {
	        	UMHUtil.println("Interrupted Exception occured.");
	            logger.error("Interrupted Exception occured.");
	        }
        }
    }
}
