import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Date;
import java.util.Properties;

public class UMH_ITPTImpl extends UMH.UMH_ITPTPOA
{	
	boolean loginOK;
	
	public boolean UMH_ITPT_DUP_ALARM_LIST(UMH.DupAlarmWOList[] uDupAlarmList)
	{	
		if(loginOK)
		{
			for(int i=0;i<uDupAlarmList.length;i++)
			{
				System.out.println(uDupAlarmList[i].AlarmObj.AlarmID);
				
				Date date1 = new Date(uDupAlarmList[i].AlarmObj.RptTime);
				System.out.println("Reported Time :"+date1);
				
				Date date2 = new Date(uDupAlarmList[i].AlarmObj.AlarmStartTime);
				System.out.println("Alarm Start Time :"+date2);
				
				System.out.println("Asset Code :"+uDupAlarmList[i].AlarmObj.AssetCode);
				System.out.println("Reported Failure Class :"+uDupAlarmList[i].AlarmObj.RptFailureClass);
				System.out.println("Reported Problem Code :"+uDupAlarmList[i].AlarmObj.RptProblemCode);
				
				System.out.println("WO Description :"+uDupAlarmList[i].AlarmObj.WODesc);
				System.out.println("Remarks :"+uDupAlarmList[i].AlarmObj.Remarks);
				System.out.println("Reported By :"+uDupAlarmList[i].AlarmObj.RptBy);
				System.out.println("Origin :"+uDupAlarmList[i].AlarmObj.Origin);
				System.out.println("Confirm Flag :"+uDupAlarmList[i].AlarmObj.ConfirmFlag);
				System.out.println("WO Priority :"+uDupAlarmList[i].AlarmObj.WOPriority);
				System.out.println("Caller Name"+uDupAlarmList[i].AlarmObj.CallerName);
				System.out.println("Caller Contact No :"+uDupAlarmList[i].AlarmObj.CallerContactNo);
				
				Date date3 = new Date(uDupAlarmList[i].AlarmObj.CallerTime);
				System.out.println("Caller Time :"+date3);
				
				System.out.println("CSO Name :"+uDupAlarmList[i].AlarmObj.CSOName);
							
				for(int j=0;j<uDupAlarmList[i].WOIDs.length;j++){
					System.out.println("WO ID :"+uDupAlarmList[i].WOIDs[j]);	
				}
				System.out.println("count : "+i);
				System.out.println();
			}
			System.out.println("return true");
			return true;	
		}
		else{
			System.out.println("return false");
			return false;
		}
	}
	
	
	public boolean UMH_ITPT_WO(UMH.WO[] uWO)
	{	
		//int i=0;
		//System.out.println(uWO.length);
		if(loginOK)
		{
			for(int i=0; i<uWO.length;i++)
			{
				System.out.println("Count :"+i);
				System.out.println("WO ID :"+uWO[i].WOID);
		    	System.out.println("Parent WO ID :"+uWO[i].ParentWOID );
		    	System.out.println("WO Hierarchy :"+uWO[i].WOHierarchy );
		    	System.out.println(uWO[i].Status);

		    	Date date1 = new Date(uWO[i].StatusTime );
		    	System.out.println("Status Time :"+date1);
		    	System.out.println("Equipment Code :"+uWO[i].EqptCode );
		    	System.out.println("Location Code :"+uWO[i].LocCode );
		    	System.out.println("Reported Failure Class :"+uWO[i].RptFailureClass); 
		    	System.out.println("Reported Problem Code :"+uWO[i].RptProblemCode); 
		    	System.out.println("Problem Code :"+uWO[i].ProblemCode); 
		    	System.out.println("Failure Class :"+uWO[i].FailureClass); 
		    	System.out.println("WO Description :"+uWO[i].WODesc);
		    	System.out.println("Alarm ID :"+uWO[i].AlarmID); 
		    	System.out.println("Remarks :"+uWO[i].Remarks);

		    	Date date2 = new Date(uWO[i].ProblemOccuredTime);
		    	System.out.println("Problem Occured Time :"+date2); 
		    	System.out.println("Contractor ID :"+uWO[i].ContractorID); 
		    	System.out.println("WO Priority :"+uWO[i].WOPriority);
		    	System.out.println("Fault OnSite Indicator :"+uWO[i].FaultOnsiteIndicator);
		    	System.out.println("Caller Name"+uWO[i].Caller_Name);
		    	System.out.println("Caller Contact No :"+uWO[i].Caller_Contact_No);

		    	Date date3 = new Date(uWO[i].Caller_Time);
		    	System.out.println("Caller Time :"+date3);
		    	System.out.println("CSO Name :"+uWO[i].CSO_Name);
		    	System.out.println("Alarm Close Time :"+uWO[i].Alarm_Close_Time);
		    	System.out.println();	
			}
			System.out.println("return true");
			return true;	
		}
		else{
			System.out.println("return false");
			return false;
		}
	}
	
	public boolean UMH_ITPT_FTPRETRY(UMH.FTPRetry[] uFTPretry)
	{
		if(loginOK)
		{
			for(int i=0;i<uFTPretry[0].Filenames.length;i++)
			{
				System.out.println("FTP Retry File Name :"+uFTPretry[0].Filenames[i]);	
			}

			System.out.println("return true");
			System.out.println();
			return true;	
		}
		else
		{
			System.out.println("return false");
			System.out.println();
			return false;
		}
	}
	
	public boolean UMH_ITPT_SMS(UMH.SMSSend[] uSMS)
	{	
		if(loginOK)
		{
			for(int i=0;i<uSMS.length;i++)
			{
				System.out.println("SMS Message :"+uSMS[i].Msg);
				for(int j=0;j<uSMS[i].PhoneNos.length;j++)	{
					System.out.println("SMS Phone No :"+uSMS[i].PhoneNos[j]);
				}
				System.out.println();
			}
			System.out.println("return true");
			return true;	
		}
		else
		{
			System.out.println("return false");
			return false;
			
		}
	}
	
	public boolean UMH_ITPT_PING()
	{
		if(loginOK)
		{
			System.out.println("return true");
			return true;
		}
		else{
			System.out.println("return false");
			return false;	
		}
	}
	
	public boolean UMH_ITPT_LOGIN(String UserID, String EncPwd){
		
		try
		{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");

			pt.load(configStream);
			String loginReturnValue= pt.getProperty("PTY_LOGINRETURNVALUE");

	 		System.out.println("return "+loginReturnValue);
	 		
	 		if(loginReturnValue.equalsIgnoreCase("true")){
	 			loginOK=true;
	 			return true;
	 		}
	 		else{
	 			return false;
	 		}
	 			
		}catch(Exception e){
			System.out.println(e);
			return false;
		}
		
	}
}