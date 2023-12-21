import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Properties;

/*
 *
 *	Filename: ITPT_UMHImpl.java	
 *
 */


public class ITPT_UMHImpl extends UMH.ITPT_UMHPOA
{	
	/*
	 *
	 *	This class is to implement the methods to be invoked by i-transport
	 *	The methods are as followed:
	 *	1) public boolean ITPT_UMH_SMS(UMH.SMSRecv[] SMSRecvArray)
	 *	2) public boolean ITPT_UMH_EMALARMOPEN(UMH.GenericAlarmOpen[] EMAlarmOpenArray)
	 *	3) public boolean ITPT_UMH_GLALARMOPEN(UMH.GenericAlarmOpen[] GLAlarmOpenArray)
	 *	4) public boolean ITPT_UMH_GLALARMCLOSE(UMH.GenericAlarmClose[] GLAlarmCloseArray)
	 *	5) public boolean ITPT_UMH_FTPDONE(UMH.FTPDone[] FTPDoneArray)
	 *	6) public boolean ITPT_UMH_SHUTDOWN(UMH.ShutdownSignal[] ShutdownSignalArray)
	 *	7) public boolean ITPT_UMH_EQPSTATUS(UMH.EqptStatus[] EqptStatusArray)
	 *	8) public boolean ITPT_UMH_PING()
	 *	9) public boolean ITPT_UMH_LOGIN(String UserID, String EncPwd)
	 *
	 *	@Author 			Thien Thau Huang
	 *	@Date Created		01 Nov 2004
	 *
	 *	@CVS $Revision: 1.1.1.1 $
 	 *	@Date Modified $Date: 2005/12/19 03:54:39 $
 	 *	@Modify By $Author: thauhuang $
 	 *	@Revision History $Log: ITPT_UMHImpl.java,v $
 	 *	@Revision History Revision 1.1.1.1  2005/12/19 03:54:39  thauhuang
 	 *	@Revision History no message
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/07 02:49:30  thauhuang
 	 *	@Revision History athau20050607 : added cvs revision,dat modified, modify by author and revision history log information.
 	 *	@Revision History
	 */
	
	/*
	 *	For every method invoke, authentication login to UMH must be success.
	 *	IF loginOK is true, it indicates the login is successful and return true.
	 *	IF loginOK is false, it indicates that the login is not sucessful and return false.
	 */
	static boolean loginOK = false;

	public boolean ITPT_UMH_SMS(UMH.SMSRecv[] SMSRecvArray){
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			String dirLog = pt.getProperty("PTY_DIR_LOG");
			
			configStream.close();
			
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItptSms = new FileWriter(dirLog+"ITPT_UMH_SMS"+dailylogDate+".txt",true);
			PrintWriter fileOutputItptSms = new PrintWriter(fileItptSms);
			
			if(loginOK==true){
	//			ITPTsmsThread Isms = new ITPTsmsThread();
	//			ITPTsmsThread.passValue(SMSRecvArray);
	//			Isms.start();
	//			System.out.println("return true");
				
				boolean processedOK = ITPTsmsThread.ITPTsms( SMSRecvArray );
				
				if(processedOK){
//					System.out.println("ITPT_UMH_SMS Process finish ");
//					System.out.println(new Date() + ": return true");
//					System.out.println();
					fileOutputItptSms.println("Date :"+new java.util.Date()+
						" ITPT_UMH_SMS Processed OK return true");
					fileOutputItptSms.println();
				
					return true;
				}
				else{
//					System.out.println("ITPT_UMH_SMS Process unfinish ");
//					System.out.println(new Date() + ": return true");
//					System.out.println();
					fileOutputItptSms.println("Date :"+new java.util.Date()+
						" ITPT_UMH_SMS Processed Not OK return false");
					fileOutputItptSms.println();
					fileOutputItptSms.close();
					return false;
				}
				
					
			}
			else{
//				System.out.println("ITPT_UMH_SMS: Not Login return false");
				fileOutputItptSms.println("Date :"+new java.util.Date()+
						" ITPT_UMH_SMS : Not Login return false");
				fileOutputItptSms.println();
				fileOutputItptSms.close();
				return false;
			}	
		}catch(Exception e){
//			System.out.println("Exception error :"+e);
			return false;
		}
		
	}
	
	public boolean ITPT_UMH_EMALARMOPEN(UMH.GenericAlarmOpen[] EMAlarmOpenArray){
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			String dirLog = pt.getProperty("PTY_DIR_LOG");
			
			configStream.close();
			
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItptEMAlarmOpen = new FileWriter(dirLog+"ITPT_UMH_EMALARMOPEN"+dailylogDate+".txt",true);
			PrintWriter fileOutputEMAlarmOpen = new PrintWriter(fileItptEMAlarmOpen);
			
			if(loginOK==true){
	//			EMASalarmOpenThread EalarmOp = new EMASalarmOpenThread();
	//			EMASalarmOpenThread.passValue(EMAlarmOpenArray);
	//			EalarmOp.start();
	
	
				boolean processedOK=EMASalarmOpenThread.EMASAlarmOpen(EMAlarmOpenArray);
				
				if(processedOK){
//					System.out.println("ITPT_UMH_EMALARMOPEN Process finish ");
//					System.out.println(new Date() + ": return true");
//					System.out.println();
					fileOutputEMAlarmOpen.println("Date :"+new java.util.Date()+
						" ITPT_UMH_EMALARMOPEN Processed OK return true");
					fileOutputEMAlarmOpen.println();
					fileOutputEMAlarmOpen.close();
					return true;
				}
				else{
//					System.out.println("ITPT_UMH_EMALARMOPEN Process unfinish ");
//					System.out.println(new Date() + ": return false");
//					System.out.println();
					fileOutputEMAlarmOpen.println("Date :"+new java.util.Date()+
						" ITPT_UMH_EMALARMOPEN Processed Not OK return false");
					fileOutputEMAlarmOpen.println();
					fileOutputEMAlarmOpen.close();
					return false;
				}
				
			}
			else{
				
//				System.out.println("ITPT_UMH_EMALARMOPEN : Not Login return false");
				
				fileOutputEMAlarmOpen.println("Date :"+new java.util.Date()+
						" ITPT_UMH_EMALARMOPEN : Not Login return false");
				fileOutputEMAlarmOpen.println();
				fileOutputEMAlarmOpen.close();
				return false;
			}	
		}catch(Exception e){
//			System.out.println("Exception error :"+e);
			return false;
		}
		
		
		
	}
	
	public boolean ITPT_UMH_GLALARMOPEN(UMH.GenericAlarmOpen[] GLAlarmOpenArray){
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			String dirLog = pt.getProperty("PTY_DIR_LOG");
			
			configStream.close();
			
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItptGLAlarmOpen = new FileWriter(dirLog+"ITPT_UMH_GLALARMOPEN"+dailylogDate+".txt",true);
			PrintWriter fileOutputGLAlarmOpen = new PrintWriter(fileItptGLAlarmOpen);
			
			if(loginOK==true){
	//			GLIDEalarmOpenThread GalarmOp = new GLIDEalarmOpenThread();
	//			GLIDEalarmOpenThread.passValue(GLAlarmOpenArray);
	//			GalarmOp.start();
				
				
				boolean processedOK = GLIDEalarmOpenThread.GLIDEAlarmOpen(GLAlarmOpenArray);
				
				if(processedOK){
//					System.out.println("ITPT_UMH_GLALARMOPEN Process finish ");
//					System.out.println(new Date() + ": return true");
//					System.out.println();
					fileOutputGLAlarmOpen.println("Date :"+new java.util.Date()+
						" ITPT_UMH_GLALARMOPEN Processed OK return true");
					fileOutputGLAlarmOpen.println();
					fileOutputGLAlarmOpen.close();
					return true;
					
				}
				else{
//					System.out.println("ITPT_UMH_GLALARMOPEN Process unfinish ");
//					System.out.println(new Date() + ": return false");
//					System.out.println();
					fileOutputGLAlarmOpen.println("Date :"+new java.util.Date()+
						" ITPT_UMH_GLALARMOPEN Processed Not OK return false");
					fileOutputGLAlarmOpen.println();
					return false;
				}
	
			}
			else{
//				System.out.println("ITPT_UMH_GLALARMOPEN : Not Login return false");
				fileOutputGLAlarmOpen.println("Date :"+new java.util.Date()+
						" ITPT_UMH_GLALARMOPEN : Not Login return false");
				fileOutputGLAlarmOpen.println();
				fileOutputGLAlarmOpen.close();
				return false;
			}	
		}catch(Exception e){
//			System.out.println("Exception error :"+e);
			return false;
		}
		
		
		
	}
	
	public boolean ITPT_UMH_GLALARMCLOSE(UMH.GenericAlarmClose[] GLAlarmCloseArray){
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			String dirLog = pt.getProperty("PTY_DIR_LOG");
			
			configStream.close();
			
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItptGLAlarmClose = new FileWriter(dirLog+"ITPT_UMH_GLALARMCLOSE"+dailylogDate+".txt",true);
			PrintWriter fileOutputGLAlarmClose = new PrintWriter(fileItptGLAlarmClose);
			
			if(loginOK==true){
	//			GLIDEalarmCloseThread GalarmCl = new GLIDEalarmCloseThread();
	//			GLIDEalarmCloseThread.passValue(GLAlarmCloseArray);
	//			GalarmCl.start();
				
				boolean processedOK = GLIDEalarmCloseThread.GLIDEAlarmClose(GLAlarmCloseArray);
				
				if(processedOK){
//					System.out.println("ITPT_UMH_GLALARMCLOSE Process finish ");
//					System.out.println(new Date() + ": return true");
//					System.out.println();
					
					fileOutputGLAlarmClose.println("Date :"+new java.util.Date()+
						" ITPT_UMH_GLALARMCLOSE Processed OK return true");
					fileOutputGLAlarmClose.println();
					fileOutputGLAlarmClose.close();
					return true;
					
				}
				else{
//					System.out.println("ITPT_UMH_GLALARMCLOSE Process unfinish ");
//					System.out.println(new Date() + ": return false");
//					System.out.println();
					fileOutputGLAlarmClose.println("Date :"+new java.util.Date()+
						" ITPT_UMH_GLALARMCLOSE Processed Not OK return false");
					fileOutputGLAlarmClose.println();
					fileOutputGLAlarmClose.close();
					return false;
				}
	
			}
			else{
//				System.out.println("ITPT_UMH_GLALARMCLOSE : Not Login return false");
				fileOutputGLAlarmClose.println("Date :"+new java.util.Date()+
						" ITPT_UMH_GLALARMCLOSE Not Login return false");
				fileOutputGLAlarmClose.println();
				fileOutputGLAlarmClose.close();
				return false;
			}	
		}catch(Exception e){
//			System.out.println("Exception error :"+e);
			return false;
		}
		
		
		
	}
	
	public boolean ITPT_UMH_FTPDONE(UMH.FTPDone[] FTPDoneArray){
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			String dirLog = pt.getProperty("PTY_DIR_LOG");
			
			configStream.close();
			
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItptFtpDone = new FileWriter(dirLog+"ITPT_UMH_FTPDONE"+dailylogDate+".txt",true);
			PrintWriter fileOutputFtpDone = new PrintWriter(fileItptFtpDone);
			
			if(loginOK==true){
				ITPTftpFilesThread Iftp = new ITPTftpFilesThread();
				ITPTftpFilesThread.passValue(FTPDoneArray);
				Iftp.start();
//				System.out.println("ITPT_UMH_FTPDONE : return true");
				fileOutputFtpDone.println("Date :"+new java.util.Date()+
						" ITPT_UMH_FTPDONE : return true");
				fileOutputFtpDone.println();
				fileOutputFtpDone.close();
				return true;
			}
			else{
//				System.out.println("ITPT_UMH_FTPDONE : Not Login return false");
				fileOutputFtpDone.println("Date :"+new java.util.Date()+
						" ITPT_UMH_FTPDONE Not Login return false");
				fileOutputFtpDone.println();
				fileOutputFtpDone.close();
				return false;
			}	
		}catch(Exception e){
//			System.out.println("Exception error :"+e);
			return false;
		}
	}
	
	public boolean ITPT_UMH_SHUTDOWN(UMH.ShutdownSignal[] ShutdownSignalArray){
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			String dirLog = pt.getProperty("PTY_DIR_LOG");
			
			configStream.close();
			
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItptShutdown = new FileWriter(dirLog+"ITPT_UMH_SHUTDOWN"+dailylogDate+".txt",true);
			PrintWriter fileOutputShutdown = new PrintWriter(fileItptShutdown);
			
			if(loginOK==true){
				ITPTpowerStatusThread IpowerStatus = new ITPTpowerStatusThread();
				ITPTpowerStatusThread.passValue(ShutdownSignalArray);
				IpowerStatus.start();
//				System.out.println("ITPT_UMH_SHUTDOWN : return true");
				fileOutputShutdown.println("Date :"+new java.util.Date()+
						" ITPT_UMH_SHUTDOWN : return true");
				fileOutputShutdown.println();
				fileOutputShutdown.close();
				return true;
			}
			else{
//				System.out.println("ITPT_UMH_SHUTDOWN : Not Login return false");
				fileOutputShutdown.println("Date :"+new java.util.Date()+
						" ITPT_UMH_SHUTDOWN Not Login return false");
				fileOutputShutdown.println();
				fileOutputShutdown.close();
				return false;
			}	
		}catch(Exception e){
//			System.out.println("Exception error :"+e);
			return false;
		}
		
		
	}
	
	public boolean ITPT_UMH_EQPSTATUS(UMH.EqptStatus[] EqptStatusArray){
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			String dirLog = pt.getProperty("PTY_DIR_LOG");
			
			configStream.close();
			
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItptEqpstatus = new FileWriter(dirLog+"ITPT_UMH_EQPSTATUS"+dailylogDate+".txt",true);
			PrintWriter fileOutputEqpstatus = new PrintWriter(fileItptEqpstatus);
			
			if(loginOK==true)
			{
				ITPTeqpStatusThread IeqpStatus = new ITPTeqpStatusThread();
				if (EqptStatusArray != null)
				{
					fileOutputEqpstatus.println("Recieving : "+EqptStatusArray.length + " records.");
				}

				ITPTeqpStatusThread.passValue(EqptStatusArray);
				IeqpStatus.start();
				//System.out.println("ITPT_UMH_EQPSTATUS : return true");
				fileOutputEqpstatus.println("Date :"+new java.util.Date()+
						" ITPT_UMH_EQPSTATUS : return true");
				fileOutputEqpstatus.println();
				fileOutputEqpstatus.close();
				return true;
			}
			else{
//				System.out.println("ITPT_UMH_EQPSTATUS : Not Login return false");
				fileOutputEqpstatus.println("Date :"+new java.util.Date()+
						" ITPT_UMH_EQPSTATUS Not Login return false");
				fileOutputEqpstatus.println();
				fileOutputEqpstatus.close();
				return false;
			}	
		}catch(Exception e){
//			System.out.println("Exception error :"+e);
			return false;
		}
		
		
	}
	
	public boolean ITPT_UMH_PING(){
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			String dirLog = pt.getProperty("PTY_DIR_LOG");
			
			configStream.close();
			
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItptPing = new FileWriter(dirLog+"ITPT_UMH_PING"+dailylogDate+".txt",true);
			PrintWriter fileOutputPing = new PrintWriter(fileItptPing);
			
			if(loginOK==true){
				ITPTpingThread Iping = new ITPTpingThread();
				
				Iping.start();
//				System.out.println("ITPT_UMH_PING : return true");
				fileOutputPing.println("Date :"+new java.util.Date()+
						" ITPT_UMH_PING : return true");
				fileOutputPing.println();
				fileOutputPing.close();
				return true;
			}
			else{
//				System.out.println("ITPT_UMH_PING : Not Login return false");
				fileOutputPing.println("Date :"+new java.util.Date()+
						" ITPT_UMH_PING Not Login return false");
				fileOutputPing.println();
				fileOutputPing.close();
				return false;
			}	
		}catch(Exception e){
//			System.out.println("Exception error :"+e);
			return false;
		}
		
		
	}
	
	
	/*
	 *	Login to UMH from i-transport.
	 *	If login fail, return false.
	 *	If login success, return true.
	 */
	public boolean ITPT_UMH_LOGIN(String UserID, String EncPwd){
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			String dirLog = pt.getProperty("PTY_DIR_LOG");
			
			configStream.close();
			
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileItptLogin = new FileWriter(dirLog+"ITPT_UMH_LOGIN"+dailylogDate+".txt",true);
			PrintWriter fileOutputLogin = new PrintWriter(fileItptLogin);
			
			boolean match = PBEverify.verifyPwd(UserID,EncPwd);
			
//			System.out.println(match);
			if(match){
				
//				System.out.println("Login Successful. return true");
				loginOK = true;
				fileOutputLogin.println("Date :"+new java.util.Date()+
						" ITPT_UMH_LOGIN : Login Successful return true");
				fileOutputLogin.println("USER ID :"+UserID);
				fileOutputLogin.println("ENC PWD :"+EncPwd);
				fileOutputLogin.println();
				fileOutputLogin.close();
				
				return true;
			}
			else{
//				System.out.println("LOGIN NOT Successful. return false");
				fileOutputLogin.println("Date :"+new java.util.Date()+
						" ITPT_UMH_LOGIN LOGIN NOT Successful return false");
				
				fileOutputLogin.println("USER ID :"+UserID);
				fileOutputLogin.println("ENC PWD :"+EncPwd);
				fileOutputLogin.println();
				fileOutputLogin.close();
				return false;
			}	
		}catch(Exception e){
//			System.out.println("Exception error :"+e);
			return false;
		}
		
	}
	
	public boolean ITPT_UMH_ALARMOPEN(UMH.GenericAlarmOpen[] AlarmOpenArray){
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			String dirLog = pt.getProperty("PTY_DIR_LOG");
			
			configStream.close();
			
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileAlarmOpen = new FileWriter(dirLog+"ITPT_UMH_ALARMOPEN"+dailylogDate+".txt",true);
			PrintWriter fileOutputAlarmOpen = new PrintWriter(fileAlarmOpen);
			
			if(loginOK==true){
				boolean processedOK=AlarmOpenThread.AlarmOpen(AlarmOpenArray);

				if(processedOK){

					fileOutputAlarmOpen.println("Date :"+new java.util.Date()+
						" ITPT_UMH_ALARMOPEN Processed OK return true");
					fileOutputAlarmOpen.println();
					fileOutputAlarmOpen.close();
					return true;
				}
				else{
					fileOutputAlarmOpen.println("Date :"+new java.util.Date()+
						" ITPT_UMH_ALARMOPEN Processed Not OK return false");
					fileOutputAlarmOpen.println();
					fileOutputAlarmOpen.close();
					return false;
				}
				
			}
			else{
				fileOutputAlarmOpen.println("Date :"+new java.util.Date()+
						" ITPT_UMH_ALARMOPEN Not Login return false");
				fileOutputAlarmOpen.println();
				fileOutputAlarmOpen.close();
				return false;
			}	
		}catch(Exception e){
//			System.out.println("Exception error :"+e);
			return false;
		}
		
		
	}
	
	public boolean ITPT_UMH_ALARMCLOSE(UMH.GenericAlarmClose[] AlarmCloseArray){
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream("umh.properties");
			pt.load(configStream);
			
			String dirLog = pt.getProperty("PTY_DIR_LOG");
			
			configStream.close();
			
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter fileAlarmClose = new FileWriter(dirLog+"ITPT_UMH_ALARMCLOSE"+dailylogDate+".txt",true);
			PrintWriter fileOutputAlarmClose = new PrintWriter(fileAlarmClose);
			
			if(loginOK==true){
				boolean processedOK = AlarmCloseThread.AlarmClose(AlarmCloseArray);
				
				if(processedOK){
//					System.out.println("ITPT_UMH_GLALARMCLOSE Process finish ");
//					System.out.println(new Date() + ": return true");
//					System.out.println();
					
					fileOutputAlarmClose.println("Date :"+new java.util.Date()+
						" ITPT_UMH_GLALARMCLOSE Processed OK return true");
					fileOutputAlarmClose.println();
					fileOutputAlarmClose.close();
					return true;
					
				}
				else{
//					System.out.println("ITPT_UMH_GLALARMCLOSE Process unfinish ");
//					System.out.println(new Date() + ": return false");
//					System.out.println();
					fileOutputAlarmClose.println("Date :"+new java.util.Date()+
						" ITPT_UMH_GLALARMCLOSE Processed Not OK return false");
					fileOutputAlarmClose.println();
					fileOutputAlarmClose.close();
					return false;
				}
			}
			else{
//				System.out.println("ITPT_UMH_PING : Not Login return false");
				fileOutputAlarmClose.println("Date :"+new java.util.Date()+
						" ITPT_UMH_ALARMCLOSE Not Login return false");
				fileOutputAlarmClose.println();
				fileOutputAlarmClose.close();
				return false;
			}	
		}catch(Exception e){
//			System.out.println("Exception error :"+e);
			return false;
		}
		
		
	}
}