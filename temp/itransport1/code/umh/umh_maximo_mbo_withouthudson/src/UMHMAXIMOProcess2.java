import java.text.*;
import java.util.*;
import java.io.*;

public class UMHMAXIMOProcess2
{
	/*
	 *
	 *	
	 *	@Author				Thien Thau Huang
	 *	@Date Created		6 Dec 2005
	 *
 	 *	@Delivery Tag $Name: RD119_MAX_03_31 $
	 * 	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2009/03/03 01:50:32 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: UMHMAXIMOProcess2.java,v $
 	 *	@Revision History Revision 1.4  2009/03/03 01:50:32  thauhuang
 	 *	@Revision History athau20090303 : amend PB WO generation time to 800am
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2009/02/13 02:32:52  thauhuang
 	 *	@Revision History athau20090213 : Amended time to generate PB fault WO to 0900
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2009/02/06 04:08:46  thauhuang
 	 *	@Revision History athau20090206 :  CRF No : 013/10/2008 : Added calling creation of Push Button fault function
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2006/03/08 07:45:56  thauhuang
 	 *	@Revision History athau20060308 : master cron of interface to maximo for phase 2
 	 *	@Revision History
 	 *
	 */
	 
	public static void main(String [] args)	
	{
		//INTRouteWO intRoute = new INTRouteWO();
		//intRoute.start();

		String sleepTime = "1000";		
		try
		{
			/*
	         *	Get the time interval of each message from 
	         *	properties file in umh.properties
	         */
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			sleepTime = pt.getProperty("PTY_POOLDB_SLEEP_TIME");
			sleepTime = (sleepTime == null) ? "1000" : sleepTime;
		}
		catch(IOException ioe)
		{
			System.out.println("(UMHMAXIMOProcess2) IO Exception :"+ioe);
		}

		while(true)
		{
			try
			{
				System.out.println(new java.util.Date()+" Start");
				AlarmOpenLoop.AlarmOpen();
				AlarmCloseLoop.AlarmClose();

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
				
				if(nowTimeString.compareTo("083000") > 0)
				{
					//System.out.println("Running LOOP");
					LOOPalarmOpenLoop.LOAlarmOpen();
				}
				
				if(nowTimeString.compareTo("080000") >0){
					//System.out.println("Running LOOP");
					PBalarmOpenLoop.PBAlarmOpen();
				}
				Thread.sleep(Integer.parseInt(sleepTime));
				
				//INTRouteWO.IntRouteWO();
				
				//EMASalarmOpenLoop emOpen = new EMASalarmOpenLoop();
				//emOpen.start();
				
				//Thread.sleep(5000);
				
				//GLIDEalarmOpenLoop glOpen = new GLIDEalarmOpenLoop();
				//glOpen.start();
				
				//Thread.sleep(5000);
				
				//GLIDEalarmCloseLoop glClose = new GLIDEalarmCloseLoop();
				//glClose.start();
				
				//Thread.sleep(5000);
				
				//ITPTeqpStatusLoop eqpStatus = new ITPTeqpStatusLoop();
				//eqpStatus.start();
				
				//Thread.sleep(5000);
				
				//ITPTsmsLoop sms = new ITPTsmsLoop();
				//sms.start();
				
				//Thread.sleep(5000);
				
				//LOOPalarmOpenLoop loopOpen = new LOOPalarmOpenLoop();
				//loopOpen.start();	
				
			}
			catch(Exception e)
			{
				System.out.println("Exception in main Thread UMHMAXIMOProcess2 "+e);
			}	
		}
	}

}