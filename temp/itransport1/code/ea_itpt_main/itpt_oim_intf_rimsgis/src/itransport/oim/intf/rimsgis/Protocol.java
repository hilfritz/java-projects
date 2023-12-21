/*
 * Created on 2003-8-4
 *
 * To process messages transmitted between Enhanced RIMS, RIMS Interface
 * and OIEngine.
 */
package itransport.oim.intf.rimsgis;
import java.io.*;
import java.net.*;
import java.util.*;
import java.util.zip.*;
import com.ice.tar.*;
/**
 * @author Cherlyn Loh Siew Mei
 *
 */
public class Protocol {

	/**
	 * The CORRECT_UPDATE flag means the update is correct
	 */
	private static final int CORRECT_UPDATE = 1;

	/**
	 * The WRONG_UPDATE flag means the update is wrong
	 */
	private static final int WRONG_UPDATE = 0;

	/**
	 * The NO_UPDATE flag means the message is a re-request
	 */
	private static final int NO_UPDATE = 2;

	/**
	 * The ADHOC_REQUEST flag means the request is an adhoc request
	 */
	private static final int ADHOC_REQUEST = 1;

	/**
	 * The caller to use for Protocol to know which socket it's dealing with
	 */
	private Socket caller;
        /**
         * adhoc_timer, adhoc_flag is set to ture for sent adhoc
         */
        private Timer adhoc_timer;
        private static boolean adhoc_flag;
        private static boolean exit_flag;
        /**
	 * The out to use for Protocol to output message
	 */
	private PrintWriter out;
        private PrintWriter outRIMS;
          private PrintWriter outRIMSC;
	public Protocol()
	{}

	public Protocol(Socket caller) throws IOException
	{
		this.caller = caller;
                adhoc_timer = new Timer();
		try{
			this.out = new PrintWriter(caller.getOutputStream(), true);
		}
		catch(IOException e)
		{
			throw e;
		}

	}

	/**
	 * process messages coming in, only process 2 types of message
	 * where msgID is "RI1" or "OI1", the rest are ignored
	 * @param inputLine - the in message
	 * @throws IOException
	 */
	public void processInput(String inputLine) throws IOException
	{
		String messageType = inputLine.substring(0,3);

		if (messageType.equals("RI1"))
			processRI1(inputLine);
               else if (messageType.equals("RI2"))
			processRI2(inputLine);
		else if (messageType.equals("OI1"))
			processOI1(inputLine);

	}

	/**
	 * process messages that are "RI1"
	 * @param in - the in message
	 * @throws IOException
	 */
	private void processRI1(String in) throws IOException
	{
		Message rimsMsg = new Message(in);

		// check gis updates
		int flag = checkGISUpdates(rimsMsg.numLayer, rimsMsg.date, rimsMsg.layerName, rimsMsg.area);
		//System.out.println("flag=" + flag);
               String msg;
		msg = ackToRIMS("IR2",rimsMsg.numLayer,rimsMsg.date,flag,rimsMsg.layerName,rimsMsg.area);
		Server.raiseStatus("Send message to Enhanced RIMS: " + msg, new Date());
		out.println(msg);
                //msg=msg+"\n";
                //out.print(msg);

                out.flush();
		if(out.checkError()){
			Server.raiseStatus("fail");
			Server.lastUnsentMsgRIMS = msg;
			rewriteStatusFile();
			throw new IOException("Lost connection with Enhanced RIMS.");
		}
		else{
			// send ACK to RIMS ok, if the update is not correct, do not continue to relay message to OI Engine
                        Server.raiseStatus("Send message to Enhanced RIMS is successful.", new Date());
			if(flag != CORRECT_UPDATE)
				return;

			msg = sendGISUpdatesToOI("IO1",rimsMsg.numLayer,rimsMsg.date,rimsMsg.layerName,rimsMsg.area);
			Server.raiseStatus("Send update message to OI Engine: " + msg, new Date());
			//System.out.println("Now send to OI Engine");
			if(Server.OISocket == null){
				Server.lastUnsentMsgOI = msg;
				rewriteStatusFile();
				Server.raiseStatus("fail. OI Engine is not connected");
				return;
			}

			out = new PrintWriter(Server.OISocket.getOutputStream(), true);
                        //msg=msg+"\n";
			out.println(msg);
                        //out.print(msg);
                        //out.flush();
                       if(out.checkError()){
				Server.raiseStatus("fail");
				Server.lastUnsentMsgOI = msg;
				rewriteStatusFile();
				throw new IOException("No connection with OI Engine.");
			}

		}
	}

	/**
	 * process messages that are "IO2"
	 * @param in - the in message
	 * @throws IOException
	 */
	private void processOI1(String in) throws IOException{
		Message rimsMsg = new Message(in);
		String msg = ackForAdHocToOI("IO2",ADHOC_REQUEST);
		Server.raiseStatus("Send message to OI Engine: " + msg, new Date());
		out.println(msg);

		if(out.checkError()){
			Server.raiseStatus("fail");
			Server.lastUnsentMsgOI = msg;
			rewriteStatusFile();
			throw new IOException("Lost connection with OI Engine.");
		}
		else{
			// sent to OI Engine is successful, now send to Enhanced RIMS
			msg = sendAdHocRequestToRIMS("IR1",rimsMsg.date,rimsMsg.layerName,rimsMsg.area);
			Server.lastAdHocRequestMsg = msg;
			//Server.raiseStatus("Send message to Enhanced RIMS \"" + msg + "\"", new Date());
			Server.lastUnsentMsgRIMS = msg;
                        rewriteStatusFile();
                        //connect to RIMS to send Adhoc request
                        /*if(Server.connectRC_running) Server.reset_connectRC();
                        while(Server.stop_connectRC){
                        try{
                            Thread.currentThread().sleep(200);
                            //System.out.println("stop_connectRC=" + Server.stop_connectRC);
                        }
                        catch(InterruptedException e){
                        }
                        }*/

                        Server.RIMSClient_Connect();
                        if (Server.RClientSocket == null) {
                          Server.lastUnsentMsgRIMS = msg;
                          rewriteStatusFile();
                          Server.raiseStatus("Enhanced RIMS is not connected");
                          return;
                        }
                        //System.out.println("entry2");
                        Server.raiseStatus("Send message to Enhanced RIMS: " + msg, new Date());
                        outRIMSC = new PrintWriter(Server.RClientSocket.getOutputStream(), true);
                        outRIMSC.println(msg);

                        if (outRIMSC.checkError()) {
                          Server.raiseStatus("fail");
                          //Server.lastUnsentMsgRIMS = msg;
                          //rewriteStatusFile();
                          Server.RIMSClient_Close();
                          throw new IOException(
                              "Lost connection with Enhanced RIMS when sending Ad-Hoc");
                        }
                        else {
                          // send to Enhanced RIMS is successful, so start timer to wait for returned ACK
                          (this.new RClientMonitor()).start();
                           StartTimer_AckFromRIMS();
                        }
                }
	}
        private void StartTimer_AckFromRIMS(){
            // send to Enhanced RIMS is successful, so start timer to wait for returned ACK
            adhoc_flag=true;
            exit_flag=false;
            adhoc_timer = new Timer();
            adhoc_timer.schedule(new checkACKTask(), Server.ADHOC_TIME_OUT_SECS*1000);
        }

        private void processRI2(String in) throws IOException
	{
          Server.lastUnsentMsgRIMS = "";
          Server.lastAdHocRequestMsg="";
          rewriteStatusFile();
          if(adhoc_flag){
                       adhoc_flag=false;
                       adhoc_timer.cancel();
            }
          Server.RIMSClient_Close();
       }

        private class checkACKTask extends TimerTask{
                public void run() {
                    if(adhoc_flag){
                        adhoc_flag=false;
                        exit_flag=true;
                        Server.raiseStatus("Timeout for receiving RI2 from Enhanced RIMS after sending AD-HOC ", new Date());
                        //Server.RIMSClient_Close();
                      }
              }
        }
	/**
	 * format the acknowledgement msg to be sent to Enhanced RIMS
	 * @param msgID - the ID of the msg
	 * @param numLayer - the num of layers if the update is for sub-set of data
	 * @param transmitDate - the transmit date for the update
	 * @param flag - the flag indicating of the update is correct
	 * @param layerName - the layer names if the update is for sub-set of data
	 * @param area - the area if the update is for sub-set of data
	 * @return the formatted acknowledgement msg
	 */
	private String ackToRIMS(String msgID, int numLayer, Date transmitDate, int flag, String layerName, String area)
	{
                //System.out.println("numLayer=" + numLayer);
		String msg = msgID + "|";
		if(numLayer != -1)
			msg += "NUM_LYR=" + formatNumLyrParameter(numLayer) + "|";
		if(layerName != null)
			msg += "LYR_NAME={" + layerName + "}|";
		if(area != null)
			msg += "AREA={" + area + "}|";
		if(transmitDate != null)
			//msg += "TRANSMIT_DATE=" + Server.msgDateFormatter.format(transmitDate) + "|";
                        msg += "TRANSMIT_DATE=" + Server.rimsDateFormatter.format(transmitDate) + "|";
		msg += "FLAG=" + flag;
               //System.out.println("msg=" + msg);
		return msg;
	}
        /**
         * format the acknowledgement msg to be sent to Enhanced RIMS
         * @param msgID - the ID of the msg
         * @param uploadDate - theupload date for the upload
         * @param flag - the flag indicating of the update is correct
         * @param layerName - the layer names if the update is for sub-set of data
         * @param area - the area if the update is for sub-set of data
         * @return the formatted acknowledgement msg
         */
        private String re_requestToRIMS_ADHOC(String msgID, Date uploadDate, int flag, String area, String layerName)
        {
                String msg = msgID + "|";
                if(area != null)
                        msg += "AREA={" + area + "}|";
                if(layerName != null)
                        msg += "LYR_NAME={" + layerName + "}|";
                if(uploadDate != null)
                        msg += "UPLOAD_DATE=" + Server.msgDateFormatter.format(uploadDate) + "|";

                msg += "FLAG=" + flag;

                return msg;
        }

	/**
	 * format the adhoc request msg to be sent to Enhanced RIMS
	 * @param msgID - the ID of the msg
	 * @param uploadDate - the upload date for the update
	 * @param layerName - the layer names if the request is for sub-set of data
	 * @param area - the area if the request is for sub-set of data
	 * @return the formatted request msg
	 */
	private String sendAdHocRequestToRIMS(String msgID, Date uploadDate, String layerName, String area)
	{
		String msg = msgID + "|";
                if(area != null)
                  //if (!area.equals("(,),(,)"))
			msg += "AREA={" + area + "}|";
		if(layerName != null)
			msg += "LYR_NAME={" + layerName + "}|";
		if(uploadDate != null)
			msg += "UPLOAD_DATE=" + Server.msgDateFormatter.format(uploadDate);

		return msg;
	}

	/**
	 * format the gis update msg to be sent to OI Engine
	 * @param msgID - the ID of the msg
	 * @param numLayer - the num of layers if the update is for sub-set of data
	 * @param transmitDate - the transmit date for the update
	 * @param layerName - the layer names if the update is for sub-set of data
	 * @param area - the area if the update is for sub-set of data
	 * @return the formatted msg
	 */
	private String sendGISUpdatesToOI(String msgID, int numLayer, Date transmitDate, String layerName, String area)
	{
		String msg = msgID + "|";
		if(numLayer != -1)
			msg += "NUM_LYR=" + formatNumLyrParameter(numLayer) + "|";
		if(layerName != null)
			msg += "LYR_NAME={" + layerName + "}|";
		if(area != null)
			msg += "AREA={" + area + "}|";
		if(transmitDate != null)
			msg += "TRANSMIT_DATE=" + Server.msgDateFormatter.format(transmitDate);

		return msg;
	}

	/**
	 * format the adhoc request acknowledgement msg to be sent to OI Engine
	 * @param msgID - the ID of the msg
	 * @param msgType - the type of msg this acknowledgement is for
	 * @return the formatted msg
	 */
	private String ackForAdHocToOI(String msgID, int msgType)
	{
		String msg = msgID + "|";
		if(msgType != -1)
			msg += "MSG_TYPE=" + msgType;

		return msg;
	}

	/**
	 * format the NUM_LAYER parameter, the parameter is fixed at 3 characters
	 * prefix the number with 0s, eg. 064
	 * @param numLayer - the no. of layer
	 * @return the formatted string
	 */
	private String formatNumLyrParameter(int numLayer){
		String numLyr = String.valueOf(numLayer);
	 	int numChar = 3;
		numChar = numChar - numLyr.length();

		while(numChar > 0)
		{
			numLyr = "0" + numLyr;
			numChar--;
		}

		return numLyr;
	}

	/**
	 * check if the updates is correct
	 * @param numLayer - the number of layer if the update is for sub-set of data
	 * @param transmitDate - the transmit date
	 * @param layerName - the name of the layers if the update is for sub-set of data
	 * @param area - the area if the update is for sub-set of data
	 * @return flag CORRECT_UPDATE or WRONG_UPDATE
	 */
	private int checkGISUpdates(int numLayer, Date transmitDate, String layerName, String area)
	{
		// unzip tar file
                unzipTarFile(transmitDate);

		// check if LAYERS_SUMMARY.TXT and DELETED_<layer_name>.<TimeStamp>.TXT exist
		// must have LAYERS_SUMMARY.TXT for all updates
		String dir = Server.dirDateFormatter.format(transmitDate) + "\\";

		if(!(new File(Server.UPDATES_PATH + dir + "LAYERS_SUMMARY.TXT")).exists()){
                        Server.raiseStatus("File LAYERS_SUMMARY.TXT does not exist");
			return WRONG_UPDATE;
		}

		if(numLayer == -1 && transmitDate != null && layerName == null && area == null)
		{	// pre-schedule update

			// check if total number of layer files is equal to the total number of whole set data layer
			String[] list = (new File(Server.UPDATES_PATH + dir)).list();
			int layerCnt = 0;
			String fileName;
                        String lyrname;
			for ( int i=0; i<list.length; i++)
			{
				fileName = (new File(list[i])).getName();
				if(fileName.endsWith(".shp") && checkLayerFilesExist(transmitDate, fileName.substring(0,fileName.length() - 4))){
                                  layerCnt++;
                                }
			}
                        //System.out.println("total number of layer files=");
			if(layerCnt != Server.NUM_LAYER_WHOLE_SET){
                            Server.raiseStatus("Total number of layer files is not equal to the total number of whole set data layer");
                            return WRONG_UPDATE;
                        }
                        // check all DELETED_<layer_name>_<TimeStamp.TXT files Exist
                        for ( int i=0; i<list.length; i++){
                          fileName = (new File(list[i])).getName();
                          lyrname=fileName.substring(0,fileName.length() - 4);
                          if(fileName.endsWith(".shp") && checkLayerIsIncrement(lyrname)){
                                  if(!checkDeletedTextFileExist(list,lyrname)){
                                     Server.raiseStatus("File DELETED_" + lyrname + "_<TimeStamp>.TXT does not exist for pre-schedule update");
                                     return WRONG_UPDATE;
                                  }
                                }

                        }

		}
		//else if (transmitDate != null && numLayer != -1 && (layerName != null && area != null))
                else if (transmitDate != null && numLayer != -1)
		{
			// ad-hoc update

			// check if total number of layer files is equal to the parameter "NUM_LYR"
			if(numLayer != -1)
			{
				String[] list = (new File(Server.UPDATES_PATH + dir)).list();
				int layerCnt = 0;
				String fileName;
				for ( int i=0; i<list.length; i++)
				{
					fileName = (new File(list[i])).getName();
					if(fileName.endsWith(".shp") && checkLayerFilesExist(transmitDate, fileName.substring(0,fileName.length() - 4)))
						layerCnt ++;
				}
                                //System.out.println("Files_count:" + layerCnt);
                                //System.out.println("numlayer:" + numLayer);
				if(layerCnt != numLayer){
                                  Server.raiseStatus("Total number of layer files is not equal to the total number of ad-hoc msg's NUM_LYR");
                                  return WRONG_UPDATE;
                                }
			}

			// names of layer files are equal to the cooresponding names listed in the
			// parameter of LYR_NAME
			if(layerName != null)
			{
				String[] list = (new File(Server.UPDATES_PATH + dir)).list();
				String nlayerName = "," + layerName + ",";
				String fileName;
				for ( int i=0; i<list.length; i++)
				{
					fileName = (new File(list[i])).getName();
					if(fileName.endsWith(".shp")){
						if(nlayerName.indexOf("," + fileName.substring(0,fileName.length() - 4) + ",")== -1){
                                                  Server.raiseStatus("The name of layer files is not equal to ad-hoc msg's LYR_NAME");
                                                  return WRONG_UPDATE;
                                                }
					}
				}

                                // check all DELETED_<layer_name>_<TimeStamp.TXT files Exist
                                String lyrname;
                                Vector lyrlist=new Vector();
                                Server.bufferLayersName(layerName, lyrlist);
                                //System.out.println("size=" + lyrlist.size());
                                for ( int i=0; i<lyrlist.size(); i++){
                                    lyrname=(String)lyrlist.elementAt(i);
                                    //System.out.println("layerName=" + lyrlist.elementAt(i));
                                    if(checkLayerIsIncrement(lyrname)){
                                        //System.out.println("It is incremental layer=" + lyrname);
                                       if(!checkDeletedTextFileExist(list,lyrname)){
                                          Server.raiseStatus("File DELETED_" + lyrname + "_<TimeStamp>.TXT does not exist");
                                           return WRONG_UPDATE;
                                       }
                                     }
                                 }
			}
                        else{
                          // check all DELETED_<layer_name>_<TimeStamp.TXT files Exist
                          String fileName;
                          String lyrname;
                          String[] list = (new File(Server.UPDATES_PATH + dir)).list();

                          for ( int i=0; i<list.length; i++){
                            fileName = (new File(list[i])).getName();
                            lyrname=fileName.substring(0,fileName.length() - 4);
                            if(fileName.endsWith(".shp") && checkLayerIsIncrement(lyrname)){
                                 if(!checkDeletedTextFileExist(list,lyrname)){
                                    Server.raiseStatus("File DELETED_" + lyrname + "_<TimeStamp>.TXT does not exist");
                                    return WRONG_UPDATE;
                                 }
                               }
                           }
                        }

		}
		else{
			Server.raiseStatus("received message is not in the correct format");
			return WRONG_UPDATE;
		}
		return CORRECT_UPDATE;
	}

	/**
	 * check if the layer files with a name are exists and complete
	 * a completed layer should have .shp, .shx and .dbf files
	 * @param transmitDate - the transmit date
	 * @param lyrName - the layer name
	 * @return true or false
	 */
	private boolean checkLayerFilesExist(Date transmitDate, String lyrName){

		// the directory name are set based on transmit date
		String dir = Server.dirDateFormatter.format(transmitDate) + "\\";

		if(!(new File(Server.UPDATES_PATH + dir + lyrName + ".shp")).exists())
			return false;
		if(!(new File(Server.UPDATES_PATH + dir + lyrName + ".shx")).exists())
			return false;
		if(!(new File(Server.UPDATES_PATH + dir + lyrName + ".dbf")).exists())
			return false;
		return true;
	}
        private boolean checkDeletedTextFileExist( String[] list, String lyrName){

                // the directory name are set based on transmit date
                String fileName;
                String subname;
                String deletedname = "DELETED_" + lyrName;
                //System.out.println("TXTname=" + deletedname);
                //deletedname.toUpperCase();

                for ( int i=0; i<list.length; i++)
                {
                    fileName = (new File(list[i])).getName();
                    //System.out.println("filename=" + filename);
                    if(fileName.startsWith("DELETED_") && fileName.endsWith(".TXT")){
                        subname=fileName.substring(0, deletedname.length());
                        //subname.toUpperCase();
                        //System.out.println("subname=" + subname);
                        if(subname.equals(deletedname)){
                           return true;
                        }
                    }
                    else if(fileName.startsWith("DELETED_") && fileName.endsWith(".txt")){
                        subname=fileName.substring(0, deletedname.length());
                        //subname.toUpperCase();
                        //System.out.println("subname=" + subname);
                        if(subname.equals(deletedname)){
                           return true;
                        }
                    }
                }
                return false;
        }
        private boolean checkLayerIsIncrement(String lyrname){
                String increName;
                int num=Server.INCRELYRS_BUFFER.size();
                for ( int i=0; i<num; i++)
                {
                  increName = (String) Server.INCRELYRS_BUFFER.elementAt(i);
                  lyrname.toLowerCase();
                  increName.toLowerCase();
                  if (lyrname.equals(increName)) {
                    return true;
                  }
                }
                return false;
        }


	/**
	 * sent unsent msg to OI Engine
	 * @throws IOException
	 */
	protected void sendUnsentMessagesOI() throws IOException{

		Server.raiseStatus("Send unsent message to OI Engine \"" + Server.lastUnsentMsgOI + "\"", new Date());
		out.println(Server.lastUnsentMsgOI);
		if(out.checkError()){
			Server.raiseStatus("fail");
			throw new IOException("Lost connection with OI Engine.");
		}
		else
			Server.lastUnsentMsgOI = null;
	}

	/**
	 * sent unsent msg to Enhanced RIMS
	 * @throws IOException
	 */
	protected void sendUnsentMessagesRIMS() throws IOException{
                Server.raiseStatus("Send unsent message to Enhanced RIMS \"" + Server.lastUnsentMsgRIMS + "\"", new Date());
                //Server.RIMSClient_Connect();
                 if(Server.RClientSocket == null){
                    //Server.raiseStatus("Enhanced RIMS is not connected");
                    return;
                  }
                  outRIMSC = new PrintWriter(Server.RClientSocket.getOutputStream(), true);
                  String msg=Server.lastUnsentMsgRIMS;
                  outRIMSC.println(msg);
                  if(outRIMSC.checkError()){
                      Server.raiseStatus("sending unsent Ad-hoc to RIMS fail", new Date());
                      Server.RClientSocket = null;
                      throw new IOException("Lost connection with Enhanced RIMS when sending unsent Ad-hoc");
                  }
                  else{
                       Server.raiseStatus("sending unsent Ad-hoc to RIMS successful", new Date());
                       (this.new RClientMonitor()).start();
                       StartTimer_AckFromRIMS();
                       //Server.lastUnsentMsgRIMS = null;
                       //rewriteStatusFile();
                  }

	}

	/**
	 * send re-request for update to Enhanced RIMS
	 * @throws IOException
	 */
	protected void sentNoUpdatesMessagesRIMS(String strtype) throws IOException{
		String msg = null;
                if(strtype=="adhoc"){
                  if (Server.lastAdHocRequestMsg != null) { // No updates msg for adhoc
                    Message rimsMsg = new Message(Server.lastAdHocRequestMsg);
                    if(rimsMsg.numLayer==-1 && rimsMsg.layerName!=null){
                       //System.out.println("lyrname=" + rimsMsg.layerName);
                      StringTokenizer lyrParts = new StringTokenizer(rimsMsg.layerName, ",");
                      String part;
                      if(lyrParts.hasMoreTokens()){
                         rimsMsg.numLayer=0;
                        while (lyrParts.hasMoreTokens()) {
                          part = lyrParts.nextToken();
                          rimsMsg.numLayer = rimsMsg.numLayer + 1;
                          //System.out.println( part);
                        }
                        //System.out.println("numlyr="+ rimsMsg.numLayer);
                      }
                      else{
                        rimsMsg.numLayer=1;
                      }
                   }
                   else{
                       rimsMsg.numLayer=36;
                   }
                   msg = ackToRIMS("IR2", rimsMsg.numLayer, rimsMsg.date, NO_UPDATE,
                                   rimsMsg.layerName, rimsMsg.area);
                    //msg = re_requestToRIMS_ADHOC("IR2", rimsMsg.date, NO_UPDATE,
                    //               rimsMsg.area,  rimsMsg.layerName);
                  }
                }
		else{  // No updates msg for prescheduled
			msg = ackToRIMS("IR2",-1,Server.requestForUpdates,NO_UPDATE,null,null);
		}
		Server.raiseStatus("Send message to Enhanced RIMS \"" + msg + "\"", new Date());
		out.println(msg);
		if(out.checkError()){
			Server.raiseStatus("fail");
			Server.lastUnsentMsgRIMS = msg;
			rewriteStatusFile();
			throw new IOException("Lost connection with Enhanced RIMS.");
		}

	}

	private void unzipZipFile(GregorianCalendar transmitDate){
		try {
			// the directory name are set based on transmit date
			String dir = Server.dirDateFormatter.format(transmitDate) + "\\";
			String inFilename = "data.zip";
			ZipInputStream inStream = new ZipInputStream(new FileInputStream(Server.UPDATES_PATH + dir + inFilename));

			System.out.println("Unzipping files : ");

			ZipEntry zipEntry;
			OutputStream outStream;
			// loop until getNextEntry() returns null
			while ( ( zipEntry = inStream.getNextEntry() ) != null )
			{
				// if not directory
				if ( !zipEntry.isDirectory() )
				{
					String zipFileName = zipEntry.getName();
					System.out.print(" " + zipFileName + " ");
					outStream = new BufferedOutputStream(
					new FileOutputStream( new File(Server.UPDATES_PATH + dir + zipFileName)));

					int value;
					while ( ( value = inStream.read() ) != -1)
					{
						outStream.write( value );
					}
					inStream.closeEntry();
					outStream.close();
				}
			}
			inStream.close();
			System.out.println("Done.");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * untar the uploaded .Tar file
	 * @param transmitDate
	 */
	private void unzipTarFile(Date transmitDate){

		// the directory name are set based on transmit date
                String dirname = Server.dirDateFormatter.format(transmitDate);
                String tarfile = Server.tarDateFormatter.format(transmitDate);
		String dir = dirname + "\\";
                //String tarname=Server.UPDATES_PATH + dir + Server.TAR_NAME;
                //String tarname=Server.UPDATES_PATH + dir + strtar;
                //System.out.println("tar_file_name=" + tarname);
		InputStream inStream;
                TarArchive archive = null;
                String[] list;

                System.out.println("Checking tar files ...");
                //Find *.tar file---------------------------------------------------
                String update_name=Server.UPDATES_PATH + dir;
                //System.out.println("upfile=" + update_name);

                File upfile = new File(update_name);
                if(!upfile.exists()){
                    Server.raiseStatus("Tar directory:"+update_name+" does not exist");
                    return;
                }
                list = upfile.list();
                String fileName, tmpfile;
                String tarfile_name="";
                String tarname;
                File subfile;
                for ( int i=0; i<list.length; i++)
                {
                    fileName = (new File(list[i])).getName();
                    tmpfile=fileName;
                    tmpfile.toLowerCase();
                    if(tmpfile.startsWith(tarfile) && tmpfile.endsWith(".tar")){
                      tarfile_name=fileName;
                      //break;
                    }
                    if(tmpfile.endsWith(".tar")){

                     }
                     else{
                       subfile=new File(Server.UPDATES_PATH + dir +fileName);
                       //System.out.println("Delete file: " +  subfile.getName());
                       subfile.delete();

                     }

                }
                tarname = Server.UPDATES_PATH + dir + tarfile_name;
                if( tarfile_name==""){
                    Server.raiseStatus("Tar file does not exist");
                    return;
                }
                //--------------------------------------------------------------------
                if(!(new File(tarname)).exists()){
                      Server.raiseStatus("Tar file: " + tarname + " does not exist");
                }
                else{
                    //System.out.println("Untarring files ...");
                     Server.raiseStatus("Untarring "+ tarname + " ......");
                    try {
                  //inStream = new FileInputStream(Server.UPDATES_PATH + dir +Server.TAR_NAME);
                  inStream = new FileInputStream(tarname);
                  archive = new TarArchive(inStream);
                  archive.extractContents(new File(Server.UPDATES_PATH + dir));
                  inStream.close();
                }
                catch (FileNotFoundException ex) {
                  //ex.printStackTrace(System.err);
                }
                catch (InvalidHeaderException ex) {
                  ex.printStackTrace(System.err);
                }
                catch (IOException ex) {
                  ex.printStackTrace(System.err);
                }

                if (archive != null) { // CLOSE ARCHIVE
                  try {
                    archive.closeArchive();
                  }
                  catch (IOException ex) {
                    ex.printStackTrace(System.err);
                  }
                }
                System.out.println("Done.");
             }
	}

	/**
	 * to rewrite the status file so that the status are kept updated in the status file
	 * @throws IOException
	 */
	private void rewriteStatusFile() throws IOException{

		PrintWriter outStream = new PrintWriter(new FileWriter( new File("rims_intf.sta")));

		String msg;
		if(Server.lastUnsentMsgOI == null)
			msg = "";
		else
			msg = Server.lastUnsentMsgOI;

		outStream.println("lastUnsentMsgOI = \"" + msg + "\"");

		if(Server.lastUnsentMsgRIMS == null)
			msg = "";
		else
			msg = Server.lastUnsentMsgRIMS;
		outStream.println("lastUnsentMsgRIMS = \"" + msg + "\"");

		if(Server.lastAdHocRequestMsg == null)
			msg = "";
		else
			msg = Server.lastAdHocRequestMsg;
		outStream.println("lastAdHocRequestMsg = \"" + msg + "\"");

		outStream.close();
	}
        //---------------ConnectionLost----------------------------
        private void  ConnectionLost() throws IOException{
                //System.out.println("connType=Server.OI_CONN" );
                Server.raiseStatus("Connection to Enhanced RIMS lost", new Date());
                Server.RIMSClient_Close();
                //if(Server.connectRC_running) Server.reset_connectRC();

                if(adhoc_flag){
                  adhoc_flag = false;
                  adhoc_timer.cancel();
                }
                //First stop timeout Timer then reconnect to RIMS for resending data
               /*try{
                Thread.currentThread().sleep(500);
               }
               catch(InterruptedException e){
               }*/
               //Server.raiseStatus("to stop last connection loop", new Date());
                /*while(Server.stop_connectRC){
                  try{
                         Thread.currentThread().sleep(200);
                         //System.out.println("stop_connectRC=" + Server.stop_connectRC);
                   }
                    catch(InterruptedException e){
                    }

                }*/
                //Server.raiseStatus("to start new connection loop", new Date());
                Server.RIMSClient_Connect();
                if (Server.RClientSocket != null) {
                      sendUnsentMessagesRIMS();
                    }

           }

        //class for listening RClient_Sockect link
        private class RClientMonitor extends Thread{
          public void run() {
            try {

              Server.raiseStatus("Listen for the ACK from Enhanced RIMS after Sending Ad_hoc request......", new Date());
              String inputLine = null;
              String messageType;
              BufferedReader in = new BufferedReader(new InputStreamReader(Server.RClientSocket.getInputStream()));

              //while(true){
                 try{
                   while ( (inputLine = in.readLine()) != null) {
                     Server.raiseStatus("Receive message from Enhanced RIMS: \"" + inputLine + "\"",
                         new Date());
                     messageType = inputLine.substring(0,3);
                     if(messageType.equals("RI2")){
                       processRI2(inputLine);
                       return;
                       }
                  }
                  //System.out.println("=NULL then connection lost");
                  ConnectionLost();
                  return;
                }
                catch (IOException e) {
                  //throw new SocketException("Connection lost");
                  //System.out.println("IO Exception");
                     ConnectionLost();
                     return;
                 }
              //}
             }
              //catch(SocketException e)
              catch (IOException e)
              {
                }
            //Server.raiseStatus("Exit monitoring the ACK from Enhanced RIMS", new Date());
            }
      }

}

