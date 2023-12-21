import java.lang.*;
//import java.text.SimpleDateFormat;
import java.text.*;
import java.util.*;
import java.io.*;

public class UMHMAXIMOProcess{
	
	/*
	 *	This is a forever loop function to look for any GLIDE alarm close
	 *	which have not been processed. It will get those records
	 *	from ITPT_GLALARMCLOSE_TEMP_T which the processedOK flag is false.
	 *	It will later been update to true if it sent to MAXIMO.
	 *
	 *	
	 *	@Author				Thien Thau Huang
	 *	@Date Created		4 Apr 2005
	 *
 	 *	@Delivery Tag $Tag:  $
	 * 	@CVS $Revision: 1.6 $
 	 *	@Date Modified $Date: 2005/05/14 08:51:35 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: UMHMAXIMOProcess.java,v $
 	 *	@Revision History Revision 1.6  2005/05/14 08:51:35  thauhuang
 	 *	@Revision History athau20050514 : add database pooling sleep time
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/05/06 07:43:31  thauhuang
 	 *	@Revision History athau20050503 : add cvs comment log.
 	 *	@Revision History
 	 *
	 */
	 
	public static void main(String [] args)	{
		
//		INTRouteWO intRoute = new INTRouteWO();
//		intRoute.start();
//		
		String sleepTime = "1000";		
		try{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			sleepTime = pt.getProperty("PTY_POOLDB_SLEEP_TIME");


		}catch(IOException ioe){
			System.out.println("(UMHMAXIMOProcess) IO Exception :"+ioe);
		}
		
		while(true){
			try{
				System.out.println(new java.util.Date()+" Start");
				EMASalarmOpenLoop.EMAlarmOpen();
				GLIDEalarmOpenLoop.GLAlarmOpen();
				GLIDEalarmCloseLoop.GLAlarmClose();
				ITPTeqpStatusLoop.ITPTEqpStatus();
				ITPTsmsLoop.ITPTSms();
				
				SimpleDateFormat sdf = new SimpleDateFormat("HHmmss");
				long nowTime = System.currentTimeMillis();
				java.util.Date nowTimeD = new java.util.Date(nowTime);
				String nowTimeString = sdf.format(nowTimeD);
				System.out.println(nowTimeString);
				
				if(nowTimeString.compareTo("083000") >0){
//					System.out.println("Running LOOP");
					LOOPalarmOpenLoop.LOAlarmOpen();
				}
				
				Thread.sleep(Integer.parseInt(sleepTime));
				
//				INTRouteWO.IntRouteWO();
				
	//			EMASalarmOpenLoop emOpen = new EMASalarmOpenLoop();
	//			emOpen.start();
				
	//			Thread.sleep(5000);
				
	//			GLIDEalarmOpenLoop glOpen = new GLIDEalarmOpenLoop();
	//			glOpen.start();
				
	//			Thread.sleep(5000);
				
	//			GLIDEalarmCloseLoop glClose = new GLIDEalarmCloseLoop();
	//			glClose.start();
				
	//			Thread.sleep(5000);
				
//				ITPTeqpStatusLoop eqpStatus = new ITPTeqpStatusLoop();
//				eqpStatus.start();
				
	//			Thread.sleep(5000);
				
	//			ITPTsmsLoop sms = new ITPTsmsLoop();
	//			sms.start();
				
	//			Thread.sleep(5000);
				
	//			LOOPalarmOpenLoop loopOpen = new LOOPalarmOpenLoop();
	//			loopOpen.start();	
				
			}catch(Exception e){
				System.out.println("Exception in main Thread UMHMAXIMOProcess "+e);
				
			}	
		}
		
	}

}