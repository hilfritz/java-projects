/*
 * Created on 2004-5-4
 *
 * This class creates the RIMS Interface.
 * It opens a client socket to connect to OI Engine
 * and opens a server socket to accept connection from Enhanced RIMS.
 * Company: Singapore Technologies Electronics Pte Ltd (Info-Comm System)
 * @author Zhang Li
 */
package itransport.oim.intf.rimsgis;
import java.net.*;
import java.io.*;
import java.util.*;
import java.text.*;

public class Server {

	/**
	 * The transmissionDateTimes to use for storing transmission dates and times, initialise from gis_upd_cfg.pro file
	 */
	private static Vector transmissionDateTimes;

	/**
	 * The lastUnsentMsgOI to use for storing unsent msg to OI Engine, initialise from rims_intf.sta file
	 */
	protected static String lastUnsentMsgOI;

	/**
	 * The lastUnsentMsgRIMS to use for storing unsent msg to Enhaced RIMS, initialise from rims_intf.sta file
	 */
	protected static String lastUnsentMsgRIMS;

	/**
	 * The lastAdHocRequestMsg to use for storing adhoc request msg to Enhanced RIMS, initialise from rims_intf.sta file
	 */
	protected static String lastAdHocRequestMsg;

	/**
	 * The CHK_UPDATES_HRS to use for RIMS Interface to check if
	 * there are updates after a transmission date, initialise from gis_upd_cfg.pro file
	 */
	protected static int CHK_UPDATES_HRS;

        protected static int CHK_UPDATES_MINS;
	/**
	 * The RIMS_TIME_OUT_SECS to use for RIMS Interface to alert sys admin
	 * when there's no reconnection from Enhanced RIMS,
	 * initialise from gis_upd_cfg.pro file
	 */
	protected static int RIMS_TIME_OUT_SECS;
        /**
         * The ADHOC_TIME_OUT_SECS to use for No Ack from RIMS to alert sys admin
         * After sending ADHOC to Enhanced RIMS,
         * configurable from gis_upd_cfg.pro file
         */
        protected static int ADHOC_TIME_OUT_SECS;

	/**
	 * The OI_TIME_OUT_SECS to use for RIMS Interface to alert sys admin
	 * when OI Engine cannot be connected,
	 * initialise from gis_upd_cfg.pro file
	 */
	protected static int OI_TIME_OUT_SECS;

	/**
	 * The OI_NUM_RETRY to use for RIMS Interface to alert sys admin
	 * after unsuccessful attempts to reconnect,
	 * initialise from gis_upd_cfg.pro file
	 */
	protected static int OI_NUM_RETRY;

        /**
        * The RIMSC_TIME_OUT_SECS to use for RIMS Interface to alert sys admin
        * when Enhanced RIMS cannot be connected,
        * initialise from gis_upd_cfg.pro file
        */
        protected static int RIMSC_TIME_OUT_SECS;

        /**
        * The RIMSC_NUM_RETRY to use for RIMS Interface to alert sys admin
        * after unsuccessful attempts to reconnect,
        * initialise from gis_upd_cfg.pro file
        */
        protected static int RIMSC_NUM_RETRY;

	/**
	 * The NUM_LAYER_WHOLE_SET to set the number of layers for whole data set,
	 * initialise from gis_upd_cfg.pro file
	 */
	protected static int NUM_LAYER_WHOLE_SET;
        /**
         *WHOLELYRS_BUFFER and INCRELYRS_BUFFER to set layer's name for Whole and incremental layers
         */
       protected static Vector WHOLELYRS_BUFFER;
       protected static Vector INCRELYRS_BUFFER;
	/**
	 * The UPDATES_PATH to use for RIMS Interface to retrieve uploaded data
	 * files from this path on THSS,
	 * initialise from gis_upd_cfg.pro file
	 */
	protected static String UPDATES_PATH;

	/**
	 * The TAR_NAME to set the .Tar file name on THSS,
	 * initialise from gis_upd_cfg.pro file
	 */
	protected static String TAR_NAME;

	/**
	 * The OI_PORT to use for RIMS Interface to connect to OI Engine,
	 * initialise from gis_upd_cfg.pro file
	 */
	protected static int OI_PORT;
        /**
         *  The OI_HOST to use for RIMS Interface to connect to OI Engine
         */
        protected static String OI_HOST;
	/**
	 * The RIMS_PORT to use for RIMS Interface to listen for connection
	 * from Enhanced RIMS,
	 * initialise from gis_upd_cfg.pro file
	 */
	protected static int RIMS_PORT;
        /**
                 * The RIMS_CLIENT_PORT to use for RIMS Interface to connect
                 * to Enhanced RIMS,
                 * initialise from gis_upd_cfg.pro file
        */
        protected static int RIMS_CLIENT_PORT;
        /**
                *  The RIMS_HOST to use for RIMS Interface to connect to Enhanced RIMS
                * initialise from gis_upd_cfg.pro file
        */
        protected static String RIMS_HOST;
	/**
	 * The requestForUpdates to use for RIMS Interface to know
	 * when it had sent a re-request for data to Enhanced RIMS
	 */
	protected static Date requestForUpdates;
	/**
	 * The socket to use for RIMS Interface to store the server socket.
	 */
	protected static ServerSocket socket;
	/**
	 * The OISocket to use for RIMS Interface to store the socket to OI Engine.
	 */
	protected static Socket OISocket;
        /**
         * The OISocket to use for RIMS Interface to store the socket to OI Engine.
         */
        protected static Socket RClientSocket;

        protected static volatile boolean stop_connectRC=false;
        protected static volatile boolean connectRC_running=false;
	/**
	 * The RIMSSocket to use for RIMS Interface to store the socket from Enhanced RIMS.
	 */
	protected static Socket RIMSSocket;

	/**
	 * The dirDateFormatter to use for RIMS Interface to store uploaded dir name format on THSS.
	 */
	protected static final SimpleDateFormat dirDateFormatter = new SimpleDateFormat("yyyyMMdd");
        protected static final SimpleDateFormat tarDateFormatter = new SimpleDateFormat("yyyyMMddHHmmss");
	/**
	 * The alertDateFormatter to use for RIMS Interface to timestamp all alerts.
	 */
	protected static final SimpleDateFormat alertDateFormatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

	/**
	 * The msgDateFormatter to use for RIMS Interface to format transmit_date and
	 * upload_date parameters for all messages.
	 */
        protected static final SimpleDateFormat rimsDateFormatter = new SimpleDateFormat("yyyy/MM/dd HH mm ss");
	protected static final SimpleDateFormat msgDateFormatter = new SimpleDateFormat("dd/MM/yyyy");
        protected static final SimpleDateFormat logDateFormatter = new SimpleDateFormat("yyyy_MM_dd");
	/**
	 * The RIMS_CONN that determines if conection is Enhanced RIMS.
	 */
	protected static final int RIMS_CONN = 1;

	/**
	 * The OI_CONN that determines if conection is OI Engine.
	 */
	protected static final int OI_CONN = 2;

	/**
	 * The main entry point
	 * @param args
	 * @throws IOException
	 */
	public static void main(String[] args) throws IOException {

		// read configuration file

		try{
                       System.out.println("RIMS Interface v1.01");
                       readConfigFile("gis_upd_cfg.pro");
		}
		catch(Exception e)
		{
			systemExit("Error while reading configuration file " + e);
		}

		// read status file
		try{
			readStatusFile("rims_intf.sta");
		}
		catch(Exception e)
		{
			systemExit("Error while reading status file " + e);
		}
                raiseStatus("RIMS Interface started",new Date());
		// start threads for connections
		Server s = new Server();

		(s.new OIConnect()).start();
		(s.new RIMSConnect()).start();
                //Send unsent Ag-hoc msg to RIMS
                s.stop_connectRC=false;
                s.connectRC_running=false;
                if((Server.lastUnsentMsgRIMS != null) && (Server.lastUnsentMsgRIMS !=""))
                //if((Server.lastUnsentMsgRIMS == null) || (Server.lastUnsentMsgRIMS ==""))
                {
                   try{
                     Thread.currentThread().sleep(1000);
                     s.RIMSClient_Connect();
                     if (Server.RClientSocket != null) {
                       //Server.raiseStatus("Enhanced RIMS is not connected");
                       //Thread.currentThread().sleep(5000);
                       (new Protocol(RClientSocket)).sendUnsentMessagesRIMS();
                     }
                   }
                   catch(InterruptedException e){

                   }
                }
		// check every minute to raise "No Updates"
		//Timer timer = new Timer();
		//timer.schedule(s.new checkUpdatesTask(), 1000, 60000);
	}

	/**
	 * Read status file to load status of RIMS Interface when last shut down
	 * @param inFilename -  the filename of the status file
	 * @throws Exception
	 */
	private static void readStatusFile(String inFilename) throws Exception{

		BufferedReader inStream = new BufferedReader (new FileReader(inFilename));
		String line;

		System.out.println("Reading " + inFilename + " status file ");
		int lineNum = 1;
		while ( ( line = inStream.readLine() ) != null )
		{
			line = line.trim();
			if(line.startsWith("lastUnsentMsgOI = "))
			{
				lastUnsentMsgOI = line.substring(19, line.length() - 1);
				if(lastUnsentMsgOI.length() == 0)
					lastUnsentMsgOI = null;
			}
			else if(line.startsWith("lastUnsentMsgRIMS = "))
			{
				lastUnsentMsgRIMS = line.substring(21, line.length() - 1);
				if(lastUnsentMsgRIMS.length() == 0)
					lastUnsentMsgRIMS = null;
			}
			else if(line.startsWith("lastAdHocRequestMsg = "))
			{
				lastAdHocRequestMsg = line.substring(23, line.length() - 1);
				if(lastAdHocRequestMsg.length() == 0)
					lastAdHocRequestMsg = null;
			}
		}
	}

	/**
	 * Read configuration file to set parameters for RIMS Interface to work
	 * @param inFilename - filename of the configuration file
	 * @throws Exception
	 */
	private static void readConfigFile_old(String inFilename) throws Exception{

		BufferedReader inStream = new BufferedReader (new FileReader(inFilename));
		String line;
		transmissionDateTimes = new Vector();
		Date transDate = null;

                Calendar transcal = Calendar.getInstance();
		System.out.println("Reading " + inFilename + " configuration file ");
		int lineNum = 1;
		while ( ( line = inStream.readLine() ) != null )
		{
			line = line.trim();
			System.out.println("Line " + (lineNum++) + " : " + line);
			if(line.startsWith("Transmission") && line.indexOf(".Date = ") >= 13)
			{
				int date = Integer.parseInt(line.substring(line.length() - 5, line.length() - 3));
				int month = Integer.parseInt(line.substring(line.length() - 2));
				//transDate = new Date(now.get(Calendar.YEAR)-1900, month, date);
                                transcal.set(Calendar.MONTH, month-1);
                                transcal.set(Calendar.DATE, date);
                                transDate =transcal.getTime();

			}
			else if(line.startsWith("Transmission") && line.indexOf(".Time = ") >= 13)
			{
				int hour = Integer.parseInt(line.substring(line.length() - 4, line.length() - 2));
				int min = Integer.parseInt(line.substring(line.length() - 2));
				//transDate.setHours(hour);
				//transDate.setMinutes(min);
                                transcal.set(Calendar.HOUR_OF_DAY, hour);
                                transcal.set(Calendar.MINUTE, min);
                                transcal.set(Calendar.SECOND, 0);
                                transDate =transcal.getTime();
                                System.out.println("transDate:" + alertDateFormatter.format(transDate));
				transmissionDateTimes.add(transDate);

				//System.out.println(transDate.getMonth() + "IN: " + transDate.getDate() + " " + transDate.getHours() + " " + transDate.getMinutes());
			}
			else if(line.startsWith("CHK_UPDATES_HRS = "))
			{
				CHK_UPDATES_HRS = Integer.parseInt(line.substring(18));
			}
                        else if(line.startsWith("CHK_UPDATES_MINS = "))
                        {
                                CHK_UPDATES_MINS = Integer.parseInt(line.substring(19));
                        }
			else if(line.startsWith("RIMS_TIME_OUT_SECS = "))
			{
				RIMS_TIME_OUT_SECS = Integer.parseInt(line.substring(21));
			}
                        else if(line.startsWith("ADHOC_TIME_OUT_SECS = "))
                        {
                                ADHOC_TIME_OUT_SECS = Integer.parseInt(line.substring(22));
                        }
			else if(line.startsWith("OI_NUM_RETRY = "))
			{
				OI_NUM_RETRY = Integer.parseInt(line.substring(15));
			}
			else if(line.startsWith("OI_TIME_OUT_SECS = "))
			{
				OI_TIME_OUT_SECS = Integer.parseInt(line.substring(19));
			}
			else if(line.startsWith("NUM_LAYER_WHOLE_SET = "))
			{
				NUM_LAYER_WHOLE_SET = Integer.parseInt(line.substring(22));
			}
			else if(line.startsWith("UPDATES_PATH = "))
			{
				UPDATES_PATH = line.substring(16, line.length() - 1);
			}
			else if(line.startsWith("TAR_NAME = "))
			{
				TAR_NAME = line.substring(12, line.length() - 1);
			}
			else if(line.startsWith("OI_PORT = "))
			{
				OI_PORT = Integer.parseInt(line.substring(10));
			}
                        else if(line.startsWith("OI_HOST = "))
                        {
                                OI_HOST = line.substring(10);
                        }
			else if(line.startsWith("RIMS_PORT = "))
			{
				RIMS_PORT = Integer.parseInt(line.substring(12));
			}
		}
		if(transmissionDateTimes.size() == 0){
			throw new Exception("There is no transmission date information in gis_upd_cfg.pro");
		}
		System.out.println("Done.");
		inStream.close();
	}
        private static void readConfigFile(String inFilename) throws Exception{

                Properties props;
                String line;
                int date;
                int month;
                int hour;
                int min;
                transmissionDateTimes = new Vector();
                Date transDate = null;

                Calendar transcal = Calendar.getInstance();
                props = loadProperties(inFilename);
                System.out.println("Reading " + inFilename + " configuration file ");
                //get Transmission1.Date or Time
                line=(String)props.getProperty("Transmission1.Date", "");
                line = line.trim();
                System.out.println("Transmission1.Date= " + line);
                date = Integer.parseInt(line.substring(0, 2));
                month = Integer.parseInt(line.substring(line.length() - 2));
                transcal.set(Calendar.MONTH, month-1);
                transcal.set(Calendar.DATE, date);
                transDate =transcal.getTime();
                line=(String)props.getProperty("Transmission1.Time", "");
                line = line.trim();
                System.out.println("Transmission1.Time=" + line);
                hour = Integer.parseInt(line.substring(0, 2));
                min = Integer.parseInt(line.substring(line.length() - 2));
                transcal.set(Calendar.HOUR_OF_DAY, hour);
                transcal.set(Calendar.MINUTE, min);
                transcal.set(Calendar.SECOND, 0);
                transDate =transcal.getTime();
                System.out.println("transDate1:" + alertDateFormatter.format(transDate));
                transmissionDateTimes.add(transDate);
                //get Transmission2.Date or Time
                line=(String)props.getProperty("Transmission2.Date", "");
                line = line.trim();
                System.out.println("Transmission2.Date=" + line);
                date = Integer.parseInt(line.substring(0, 2));
                month = Integer.parseInt(line.substring(line.length() - 2));
                transcal.set(Calendar.MONTH, month-1);
                transcal.set(Calendar.DATE, date);
                transDate =transcal.getTime();
                line=(String)props.getProperty("Transmission2.Time", "");
                line = line.trim();
                System.out.println("Transmission2.Time=" + line);
                hour = Integer.parseInt(line.substring(0, 2));
                min = Integer.parseInt(line.substring(line.length() - 2));
                transcal.set(Calendar.HOUR_OF_DAY, hour);
                transcal.set(Calendar.MINUTE, min);
                transcal.set(Calendar.SECOND, 0);
                transDate =transcal.getTime();
                System.out.println("transDate2:" + alertDateFormatter.format(transDate));
                transmissionDateTimes.add(transDate);
                //get Transmission3.Date or Time
               line=(String)props.getProperty("Transmission3.Date", "");
               line = line.trim();
               System.out.println("Transmission3.Date=" + line);
               date = Integer.parseInt(line.substring(0, 2));
               month = Integer.parseInt(line.substring(line.length() - 2));
               transcal.set(Calendar.MONTH, month-1);
               transcal.set(Calendar.DATE, date);
               transDate =transcal.getTime();
               line=(String)props.getProperty("Transmission3.Time", "");
               line = line.trim();
               System.out.println("Transmission3.Time=" + line);
               hour = Integer.parseInt(line.substring(0, 2));
               min = Integer.parseInt(line.substring(line.length() - 2));
               transcal.set(Calendar.HOUR_OF_DAY, hour);
               transcal.set(Calendar.MINUTE, min);
               transcal.set(Calendar.SECOND, 0);
               transDate =transcal.getTime();
               System.out.println("transDate3:" + alertDateFormatter.format(transDate));
               transmissionDateTimes.add(transDate);
               //get Transmission4.Date or Time
              line=(String)props.getProperty("Transmission4.Date", "");
              line = line.trim();
              System.out.println("Transmission4.Date=" + line);
              date = Integer.parseInt(line.substring(0, 2));
              month = Integer.parseInt(line.substring(line.length() - 2));
              transcal.set(Calendar.MONTH, month-1);
              transcal.set(Calendar.DATE, date);
              transDate =transcal.getTime();
              line=(String)props.getProperty("Transmission4.Time", "");
              line = line.trim();
              System.out.println("Transmission4.Time=" + line);
              hour = Integer.parseInt(line.substring(0, 2));
              min = Integer.parseInt(line.substring(line.length() - 2));
              transcal.set(Calendar.HOUR_OF_DAY, hour);
              transcal.set(Calendar.MINUTE, min);
              transcal.set(Calendar.SECOND, 0);
              transDate =transcal.getTime();
              System.out.println("transDate4:" + alertDateFormatter.format(transDate));
              transmissionDateTimes.add(transDate);

              line=(String)props.getProperty("CHK_UPDATES_HRS", "");
              System.out.println("CHK_UPDATES_HRS=" + line);
              CHK_UPDATES_HRS = Integer.parseInt(line.trim());

              line=(String)props.getProperty("CHK_UPDATES_MINS", "");
              System.out.println("CHK_UPDATES_MINS=" + line);
              CHK_UPDATES_MINS = Integer.parseInt(line.trim());

              line=(String)props.getProperty("RIMS_TIME_OUT_SECS", "");
              System.out.println("RIMS_TIME_OUT_SECS=" + line);
              RIMS_TIME_OUT_SECS = Integer.parseInt(line.trim());

              line=(String)props.getProperty("ADHOC_TIME_OUT_SECS", "");
              System.out.println("ADHOC_TIME_OUT_SECS=" + line);
              ADHOC_TIME_OUT_SECS = Integer.parseInt(line.trim());

              line=(String)props.getProperty("OI_NUM_RETRY", "");
              System.out.println("OI_NUM_RETRY=" + line);
              OI_NUM_RETRY = Integer.parseInt(line.trim());

              line=(String)props.getProperty("OI_TIME_OUT_SECS", "");
              System.out.println("OI_TIME_OUT_SECS= " + line);
              OI_TIME_OUT_SECS = Integer.parseInt(line.trim());

              line=(String)props.getProperty("RIMSC_NUM_RETRY", "");
              System.out.println("RIMSC_NUM_RETRY=" + line);
              RIMSC_NUM_RETRY = Integer.parseInt(line.trim());

              line=(String)props.getProperty("RIMSC_TIME_OUT_SECS", "");
              System.out.println("RIMSC_TIME_OUT_SECS= " + line);
              RIMSC_TIME_OUT_SECS = Integer.parseInt(line.trim());

              line=(String)props.getProperty("UPDATES_PATH", "");
              System.out.println("UPDATES_PATH=" + line);
              UPDATES_PATH = line.trim();

              line=(String)props.getProperty("TAR_NAME", "");
              System.out.println("TAR_NAME=" + line);
              TAR_NAME = line.trim();

              line=(String)props.getProperty("OI_PORT", "");
              System.out.println("OI_PORT=" + line);
              OI_PORT = Integer.parseInt(line.trim());

              line=(String)props.getProperty("OI_HOST", "");
              System.out.println("OI_HOST=" + line);
              OI_HOST = line.trim();

              line=(String)props.getProperty("RIMS_PORT", "");
              System.out.println("RIMS_PORT=" + line);
              RIMS_PORT = Integer.parseInt(line.trim());

              line=(String)props.getProperty("RIMS_CLIENT_PORT", "");
              System.out.println("RIMS_CLIENT_PORT=" + line);
              RIMS_CLIENT_PORT = Integer.parseInt(line.trim());

              line=(String)props.getProperty("RIMS_HOST", "");
              System.out.println("RIMS_HOST=" + line);
              RIMS_HOST = line.trim();

              line=(String)props.getProperty("WHOLE_LAYERS", "");
              System.out.println("WHOLE_LAYERS=" + line);
              String WHOLE_LAYERS = line.trim();
              WHOLELYRS_BUFFER= new Vector();
              bufferLayersName(WHOLE_LAYERS,WHOLELYRS_BUFFER);
              int num= WHOLELYRS_BUFFER.size();
              System.out.println("WHOLE_LAYERS Total No=" + num);
              for (int i = 0; i < num; i++) {
                  System.out.println("WHOLE_LAYER's Name=" + WHOLELYRS_BUFFER.elementAt(i));
               }
              line=(String)props.getProperty("INCREMENTAL_LAYERS", "");
              System.out.println("INCREMENTAL_LAYERS=" + line);
              String INCREMENTAL_LAYERS = line.trim();
              INCRELYRS_BUFFER= new Vector();
              bufferLayersName(INCREMENTAL_LAYERS,INCRELYRS_BUFFER);
              int num1= INCRELYRS_BUFFER.size();
              System.out.println("INCREMENTAL_LAYERS Total No=" + num1);
              for (int i = 0; i < num1; i++) {
                  System.out.println("INCREMENTAL_LAYER's Name=" + INCRELYRS_BUFFER.elementAt(i));
               }

              //line=(String)props.getProperty("NUM_LAYER_WHOLE_SET", "");
              //System.out.println("NUM_LAYER_WHOLE_SET=" + line);
              //NUM_LAYER_WHOLE_SET = Integer.parseInt(line.trim());
              NUM_LAYER_WHOLE_SET = WHOLELYRS_BUFFER.size() + INCRELYRS_BUFFER.size();
              System.out.println("NUM_LAYER_WHOLE_SET=" +  NUM_LAYER_WHOLE_SET);

              if(transmissionDateTimes.size() == 0){
                        throw new Exception("There is no transmission date information in gis_upd_cfg.pro");
                }
                System.out.println("Done.");

        }

        /**
         * Load properity file
         */
        private static Properties loadProperties(String propfilelocation) {

          Properties Props = null;
          try {
            File propFile = new File(propfilelocation);
            InputStream PropertyFile = new FileInputStream(propFile);
            Props = new Properties();
            Props.load(PropertyFile);
            PropertyFile.close();
          }
          catch (Exception pe) {
            pe.printStackTrace();
            System.exit(1);
          }
          return Props;
        }

	/**
	 * The OIConnect class is to use for establishing initial connection to OI Engine
	 */
	private class OIConnect extends Thread{
		public void run(){
                       int i=0;
                       raiseStatus("Try to connect to OI Engine...",new Date());
			while(true){
				try {
					// try to establish connection to OI Engine every sec
                                        //sleep(1000);
					if(OISocket == null){
                                                if(i++ == 30){
                                                  raiseStatus("Try to connect to OI Engine...", new Date());
                                                  i=1;
                                                }
                                                //System.out.println("OI_HOST=" + OI_HOST);
						//OISocket = new Socket("localhost", OI_PORT);
                                                OISocket = new Socket(OI_HOST, OI_PORT);
						raiseStatus("Connection to OI Engine is successful",new Date());
                                                i=0;
						new ConnectionHandler(OISocket, Server.OI_CONN).start();
                                                break;
					}
				} catch (UnknownHostException e) {
					systemExit("Don't know about host.");
				} catch (IOException e) {
				}
                                try{
                                  sleep(1000);

                                }
                                catch (InterruptedException e)
				{}
			}
		}
	}

	/**
	 * The RIMSConnect class is to use for listening connection from Enhanced RIMS
	 */
	private class RIMSConnect extends Thread{
		public void run(){
			// establish server socket
			try {
				socket = new ServerSocket(RIMS_PORT);
			} catch (IOException e) {
				systemExit("Could not listen on port: " + RIMS_PORT);
			}

			System.out.println();
			raiseStatus("Listen to Enhanced RIMS connection on port: " + socket.getLocalPort()+"...",new Date());
                        //Timer rtimer = new Timer();
			//rtimer.schedule(new RIMSTimerTask(), Server.RIMS_TIME_OUT_SECS*1000/2, Server.RIMS_TIME_OUT_SECS*1000/2);
			while(true){
				try {
					// accept connection from Enhanced RIMS
					if(RIMSSocket == null){
                                               RIMSSocket = socket.accept();
                                                //rtimer.cancel();
						// start a new thread to deal with this connection
						raiseStatus("Enhanced RIMS connection established from IP address: " +  RIMSSocket.getInetAddress().getHostAddress(),new Date());
						new ConnectionHandler(RIMSSocket, Server.RIMS_CONN).start();
                                                break;
					}
				} catch (IOException e) {
					System.err.println("Accept failed.");
				}
			}
		}

                public class RIMSTimerTask extends TimerTask{
                public void run() {
                        //this.cancel();

                        Server.raiseAlert("No Enhanced RIMS connection after " + Server.RIMS_TIME_OUT_SECS/2 + " seconds", new Date());
                        //timer.cancel();
                }
        }

	}

	/**
	 * The checkUpdatesTask is a TimerTask to use for RIMS Interface
	 * to check if there's a need to re-request data from Enhanced RIMS
	 */
	private class checkUpdatesTask extends TimerTask{
		public void run() {
			Date transDate;
			Iterator iter = transmissionDateTimes.iterator();

			requestForUpdates = null;

			// check if there's ad hoc update
			if(Server.lastAdHocRequestMsg != null){
				Message rimsMsg = new Message(Server.lastAdHocRequestMsg);
				if(rimsMsg.date != null)
                                        //System.out.println("Check it is time for adhoc update");
                                        //System.out.println("input H & M:" + CHK_UPDATES_HRS + "," + CHK_UPDATES_MINS);
                                        isTimeForUpdate(rimsMsg.date, 24 + CHK_UPDATES_HRS, CHK_UPDATES_MINS, 0);
                                        if(requestForUpdates != null && RIMSSocket != null){
                                             raiseAlert("Send re-request(NoUpdatesMessage to RIMS) for ad-hoc updates on ", new Date());
                                             sendReRequestMessagesRIMS("adhoc");
                                             Server.lastAdHocRequestMsg=null;
                                        }
			}
			// check if there's pre-scheduled update
                       requestForUpdates = null;
			while(iter.hasNext()){
				transDate = (Date)iter.next();
                                //System.out.println("Check it is time for pre-scheduled update");
				isTimeForUpdate(transDate, CHK_UPDATES_HRS, CHK_UPDATES_MINS, 1);
				if(requestForUpdates != null){
                                    break;
                                }
			}
			if(requestForUpdates != null && RIMSSocket != null){
				raiseAlert("Send re-request(NoUpdatesMessage to RIMS) for pre-scheduled updates on ", new Date());
				sendReRequestMessagesRIMS("schedule");
			}
		}

		private void sendReRequestMessagesRIMS(String strtype){
			// send re-requests to ask for updates
			try{
				Protocol rip = new Protocol(RIMSSocket);
				rip.sentNoUpdatesMessagesRIMS(strtype);
				requestForUpdates = null;
			}
			catch(IOException e){
			}
		}

		/**
		 * Check if it's time for RIMS Interface to re-request updates
		 * @param transDate - transmission date and time / the last adhoc request date
		 * @param offsetHour - the number of hour after @transDate to check
		 */
		private void isTimeForUpdate(Date transDate, int offsetHour, int offsetMins, int type){
			Calendar now = Calendar.getInstance();

			Calendar calendar = Calendar.getInstance();
                        calendar.setTime(transDate);
                        calendar.add(Calendar.HOUR_OF_DAY, offsetHour);
                        calendar.add(Calendar.MINUTE, offsetMins);

                        //System.out.println(alertDateFormatter.format(transDate));
                        //if(type == 1){
                        /*if(type == 0){
                              System.out.println("upload Date: "+(calendar.get(Calendar.MONTH) + 1)
                                                 + "/"+calendar.get(Calendar.DATE)+" "+calendar.get(Calendar.HOUR_OF_DAY)
                                                 + ":" +calendar.get(Calendar.MINUTE));
                              //System.out.println(calendar.get(Calendar.MONTH) + 1);
                              //System.out.println(calendar.get(Calendar.DATE));
                              //System.out.println(calendar.get(Calendar.HOUR_OF_DAY));
                              //System.out.println(calendar.get(Calendar.MINUTE));
                              System.out.println("Now: "+(now.get(Calendar.MONTH) + 1)
                                                + "/"+now.get(Calendar.DATE)+" "+now.get(Calendar.HOUR_OF_DAY)
                                                + ":" +now.get(Calendar.MINUTE));

                            //System.out.println("Now:");
                              //System.out.println(now.get(Calendar.MONTH) + 1);
                              //System.out.println(now.get(Calendar.DATE));
                              //System.out.println(now.get(Calendar.HOUR_OF_DAY));
                              //System.out.println(now.get(Calendar.MINUTE));
                        }*/
                      if(now.get(Calendar.MONTH) == calendar.get(Calendar.MONTH) &&
		      		now.get(Calendar.DATE) == calendar.get(Calendar.DATE) &&
				now.get(Calendar.HOUR_OF_DAY) == calendar.get(Calendar.HOUR_OF_DAY) &&
				now.get(Calendar.MINUTE) == calendar.get(Calendar.MINUTE))
                             {

    				// ok, check if there's dir for updates exists
				System.out.println(UPDATES_PATH + dirDateFormatter.format(now.getTime()));
				File dir = new File(UPDATES_PATH + dirDateFormatter.format(now.getTime()));
				if(!dir.exists())
					requestForUpdates = now.getTime();
			}
		}
	}

	/**
	 * print alert with a box and timestamp
	 * @param alert - the alert message
	 * @param date - the timestamp for the alert
	 */
	protected static void raiseAlert(String alert, Date date){
		System.out.println();
		System.out.println("--------------------------------------------------");
		System.out.println("|  " + alert.trim());
		System.out.println("|  " + alertDateFormatter.format(date));
		System.out.println("--------------------------------------------------");
		System.out.println();
		writeLog(alert.trim() + " " + alertDateFormatter.format(date));
	}

	/**
	 * print message with a timestamp
	 * @param msg - the message
	 * @param date - the timestamp for the message
	 */
	protected static void raiseStatus(String msg, Date date){
		msg = alertDateFormatter.format(date) + " : " + msg.trim();
		System.out.println(msg);
		writeLog(msg);
	}

	/**
	 * print message
	 * @param msg - the message
	 */
	protected static void raiseStatus(String msg){
		msg = "... " + msg.trim();
		System.out.println(msg);
		writeLog(msg);
	}

	/**
	 * print message when system exits
	 * @param msg - the message
	 */
	private static void systemExit(String msg){
		System.out.println(msg.trim());
		writeLog(alertDateFormatter.format(new Date()) + " System exited");
		System.exit(1);
	}

	/**
	 * write to log file
	 * @param msg - the message to write to log file
	 */
	private static void writeLog(String msg){
		String Logfile_name="RIMSIntfLog_" + logDateFormatter.format(new Date()) + ".txt";
                //System.out.println("log file name=" + Logfile_name);
               try{
			//PrintWriter outStream = new PrintWriter(new FileOutputStream("rims_intf.log", true));
			PrintWriter outStream = new PrintWriter(new FileOutputStream(Logfile_name, true));
                        outStream.println(msg);
			outStream.close();
		}
		catch(IOException e){}
	}
        public static void bufferLayersName(String lyrnames,Vector lyrnameBuffer) {
          StringTokenizer tokens = new StringTokenizer(lyrnames, ",");
          int num = tokens.countTokens();
          for (int i = 0; i < num; i++) {
            lyrnameBuffer.addElement(tokens.nextToken());
          }

        }
        /**
         *  The RIMSClient_Connect is to use for establishing initial connection to Enhanced RIMS
        */
        public static void reset_connectRC(){
          stop_connectRC=true;
        }
       public static void RIMSClient_Connect(){
         int i = 0;

         if(connectRC_running) reset_connectRC();
         while(stop_connectRC){
             try{
                   Thread.currentThread().sleep(200);
                   //System.out.println("stop_connectRC=" + Server.stop_connectRC);
                   //System.out.println("Wait for last connection termination....");
             }
             catch(InterruptedException e){
             }
          }

         connectRC_running=true;
         while(true){

           if(stop_connectRC) {
                    stop_connectRC=false;
                    connectRC_running=false;
                    //raiseStatus("stop_connectRC=" + stop_connectRC, new Date());
                    raiseStatus("Stop last connection try.", new Date());
                    break;
            }

            try{
              if(RClientSocket == null){
                  if (i++ == RIMSC_NUM_RETRY) {
                      raiseAlert("Unable to connect to Enhanced RIMS after " +
                                    RIMSC_NUM_RETRY + " tries", new Date());
                      i = 1;
                      break;
                  }

                  raiseStatus("connect to Enhanced RIMS attempt... " + i, new Date());
                  RClientSocket = new Socket(RIMS_HOST, RIMS_CLIENT_PORT);
                  raiseStatus("Connection to Enhanced RIMS is successful.", new Date());
                  stop_connectRC=false;
                  connectRC_running=false;
                   //raiseStatus("stop_connectRC=" + stop_connectRC, new Date());
                  break;
                }
            }
            catch (UnknownHostException e) {
                systemExit("Don't know about host.");
            }
            catch (IOException e) {
               //System.err.println("Error while connecting to Enhanced RIMS: " + e);
            }
            //delay 1 min then to retry connection to RIMS
            try{
              Thread.currentThread().sleep(RIMSC_TIME_OUT_SECS * 1000);
            }
            catch(InterruptedException e)
            {
               //e.printStackTrace();
            }
       }
       connectRC_running=false;
    }
    public static void RIMSClient_Close(){
      //if(RClientSocket != null){
        try{
                raiseStatus("Close Connection to Enhanced RIMS.", new Date());
                if(RClientSocket != null) RClientSocket.close();
                RClientSocket=null;

        }
        catch(IOException e){
             e.printStackTrace();
        }
      //}
    }

}
