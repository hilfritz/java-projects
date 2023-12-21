
package ste.umh.app.pm;

import psdi.mbo.MboRemote;
import psdi.mbo.MboSetRemote;
import psdi.app.site.*;
import psdi.util.MXSession;
import psdi.util.Version;
import psdi.util.MXException;
import java.rmi.*;
import java.util.*;
import java.io.*;
import java.lang.*;
import psdi.app.company.*;
import psdi.mbo.*;
import psdi.app.location.*;
import java.rmi.Remote.*; 
import jxl.*;
import jxl.common.*;
import jxl.common.log.*;
import jxl.read.biff.*;
import jxl.write.*;



public class loadPMData{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/06/22 10:52:33 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: loadPMData.java,v $
 	 *	@Revision History Revision 1.3  2005/06/22 10:52:33  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	protected static String logfile = "";
    private String inputFileName = "",outputFileDir = "",username = "",password = "",hostname = "",siteid = "";
    
    
    
     // Constructor
    public loadPMData(){    	
     	
     	
    }

	public void setKeyData(String inputFileName,String outputFileDir,String username,String password,String hostname,String siteid){
		
		this.inputFileName = inputFileName;
		this.outputFileDir = outputFileDir;
		this.username = username;
		this.password = password;
		this.hostname = hostname;
		this.siteid = siteid;
		
	}

	//PM, PM_ROUTES
	public String loadPMDataExcel() 
	{
		try{
			
			StringBuffer l_sb = new StringBuffer();
		
			java.util.Date dateofLog = new java.util.Date();

			MXSession mxsession = MXSession.getSession();
	        
//	        
//			System.out.println("Connecting to (" + mxsession.getHost() + "/" + mxsession.getServer() + ")");
//	        System.out.println("Username :" + username + ", password :" + password + ",site id : " + siteid);

			
	       	mxsession.setUserName(username);
	        mxsession.setPassword(password);
	        mxsession.setHost(hostname);
	        mxsession.setSite(siteid);
	        
	        
	        mxsession.connect();
	        
//	        System.out.println("Successfully connected...");			
		
			java.io.File file = new java.io.File (inputFileName);
			int DEFAULT_SHEET = 1;
			int j = 0;
			
			String pmNum = "";
			String pmDesc = "";
			String pmType = "";
			String contractID = "";
			String frequency = "";
			String freqUnit = "";
			String firstDate = "";
			String nextDate = "";
			String lastStartDate = "";
			String lastCompleteDate = "";
			String contractExpDate = "";
			String priority = "";
			String leadtime = "";
			String workType = "";
			String routeToMaintTeam = "";
			String changeby = "";
			String changedate = "";
			String is_loc = "";
			
			ArrayList rowArray = null;
			ArrayList colArray = null;

			l_sb.append("\n\nPM Batch Uploading Utility Starts................ \n\n\n");


			jxl.Workbook workbook = jxl.Workbook.getWorkbook(file);
			jxl.Sheet sheet = workbook.getSheet(DEFAULT_SHEET);
			rowArray = new ArrayList();
			int rows = sheet.getRows();
			int cols = sheet.getColumns();
			
			
		    for(int rowCount = 1; rowCount < rows; rowCount++){
			   colArray = new ArrayList();
			   
			   int errorRow = rowCount+1;
			   
				for(int colCount = 0; colCount < cols; colCount++) {
					jxl.Cell colCell = sheet.getCell(colCount, rowCount);
					String colContents = colCell.getContents().trim();
					colArray.add(colContents);
				}//for colCount
					
				try{
		
					pmNum = (String)colArray.get(j);
					pmDesc = (String)colArray.get(j+1);
					pmType = (String)colArray.get(j+2);
					contractID = (String)colArray.get(j+3);
					frequency = (String)colArray.get(j+4);
					freqUnit = (String)colArray.get(j+5);
					firstDate = (String)colArray.get(j+6);
					contractExpDate = (String)colArray.get(j+7);
					priority = (String)colArray.get(j+8);
					leadtime = (String)colArray.get(j+9);
					workType = (String)colArray.get(j+10);
					routeToMaintTeam = (String)colArray.get(j+11);
					is_loc = (String)colArray.get(j+12);
					changeby = (String)colArray.get(j+13);
					changedate = (String)colArray.get(j+14);	
					
						
					MboSetRemote mbosetremote = mxsession.getMboSet("PM");
					
					MboRemote pmMboremote = mbosetremote.add();
		
//					System.out.println("SITEID = " + siteid);
					pmMboremote.setValue("SITEID",siteid);
//					System.out.println("PM_TYP = " + pmType);
					pmMboremote.setValue("PM_TYP",pmType);
//					System.out.println("PMNUM = " + pmNum);
					pmMboremote.setValue("PMNUM",pmNum);
//					System.out.println("DESCRIPTION = " + pmDesc);
					pmMboremote.setValue("DESCRIPTION",pmDesc);
//					System.out.println("CONTRACT = " + contractID);
					pmMboremote.setValue("CONTRACT",contractID);
//					System.out.println("FREQUENCY = " + frequency);
					pmMboremote.setValue("FREQUENCY",frequency);
//					System.out.println("FREQUNIT = " + freqUnit);
					pmMboremote.setValue("FREQUNIT",freqUnit);
//					System.out.println("FIRSTDATE = " + firstDate);
					pmMboremote.setValue("FIRSTDATE",firstDate);
//					System.out.println("EXP_DT = " + contractExpDate);
					pmMboremote.setValue("EXP_DT",contractExpDate);
//					System.out.println("PRIORITY = " + priority);
					pmMboremote.setValue("PRIORITY",priority);
//					System.out.println("LEADTIME = " + leadtime);
					pmMboremote.setValue("LEADTIME",leadtime);
//					System.out.println("WORKTYPE = " + workType);
					pmMboremote.setValue("WORKTYPE",workType);
//					System.out.println("ROUTE_TO_MTEAM = " + routeToMaintTeam);
					pmMboremote.setValue("ROUTE_TO_MTEAM",routeToMaintTeam);
					if(leadtime.length() > 0){					
//						System.out.println("IS_LEADTIME");
						pmMboremote.setValue("IS_LEADTIME","N");
					}
					pmMboremote.setValue("DISABLED","N");
					pmMboremote.setValue("IS_LOC",is_loc);
					pmMboremote.setValue("IS_CNTRTOR_SCHD","Y");
					pmMboremote.setValue("IS_HLDY","N");
					pmMboremote.setValue("IS_SSDY","N");
					pmMboremote.setValue("adjnext_due","N");

										
					mbosetremote.save();
					
					l_sb.append("Row = " + rowCount + ",PMNUM = " + pmNum + ",PM_TYP = " + pmType + " is successfully loaded into UMH System.\n");
						
						
				}
				catch(MXException mxe){
					
					l_sb.append("MXException Error occurs @ Row = " + rowCount + ",PMNUM = " + pmNum + ",PM_TYP = " + pmType + " is not loaded into UMH System.\n");
					
					
				}	
		        catch(RemoteException re){
					l_sb.append("RemoteException Error occurs @ Row = " + rowCount + ",PMNUM = " + pmNum + ",PM_TYP = " + pmType + " is not loaded into UMH System.\n");
					
				}
		        catch(NullPointerException  re){
					l_sb.append("NullPointerException Error occurs @ Row = " + rowCount + ",PMNUM = " + pmNum + ",PM_TYP = " + pmType + " is not loaded into UMH System.\n");
				
				}      		
				
		
		}//for rowCount
		
	
			workbook.close();
		
			l_sb.append("\n\nPM Batch Uploading Utility Ends................ \n\n\n");
			
			return l_sb.toString(); 
					
		}
		
		catch(FileNotFoundException FNF){
			System.out.println("File Not Found Exception :" + FNF);
		}
		catch(jxl.read.biff.BiffException be){
			System.out.println("BiffException :"+ be);
		} 
		catch(Exception ex)
        {
        	System.out.println(ex.toString());
        }      	
		
		
        	return "";
        	
						
		
	}//PM
	
	
	
	
	
	public String loadPMRoutesDataExcel() {
		
		try{
			
			StringBuffer l_sb = new StringBuffer();
		
			java.util.Date dateofLog = new java.util.Date();

			MXSession mxsession = MXSession.getSession();
	        
//	        
//			System.out.println("Connecting to (" + mxsession.getHost() + "/" + mxsession.getServer() + ")");
//	        System.out.println("Username :" + username + ", password :" + password + ",site id : " + siteid);

			
	       	mxsession.setUserName(username);
	        mxsession.setPassword(password);
	        mxsession.setHost(hostname);
	        mxsession.setSite(siteid);
	        
	        
	        mxsession.connect();
	        
//	        System.out.println("Successfully connected...");			
		
			java.io.File file = new java.io.File (inputFileName);
			int DEFAULT_SHEET = 2;
			int j = 0;
			
			
			String pmnum = "";
			String location = "";
			String loc_typ = "";
			String junc_typ = "";
			String eqnum = "";
			String eqtype = "";
			String changeby = "";
			String changedate = "";
			
			ArrayList rowArray = null;
			ArrayList colArray = null;

			l_sb.append("\n\nPM Routes Batch Uploading Utility Starts................ \n\n\n");


			jxl.Workbook workbook = jxl.Workbook.getWorkbook(file);
			jxl.Sheet sheet = workbook.getSheet(DEFAULT_SHEET);
			rowArray = new ArrayList();
			int rows = sheet.getRows();
			int cols = sheet.getColumns();
			
			
		    for(int rowCount = 1; rowCount < rows; rowCount++){
			   colArray = new ArrayList();
			   
			   int errorRow = rowCount+1;
			   
				for(int colCount = 0; colCount < cols; colCount++) {
					jxl.Cell colCell = sheet.getCell(colCount, rowCount);
					String colContents = colCell.getContents().trim();
					colArray.add(colContents);
				}//for colCount
					
				try{
		
					pmnum = (String)colArray.get(j);
					location = (String)colArray.get(j+1);
					loc_typ = (String)colArray.get(j+2);
					junc_typ = (String)colArray.get(j+3);
					eqnum = (String)colArray.get(j+4);
					eqtype = (String)colArray.get(j+5);
					changeby = (String)colArray.get(j+6);
					changedate = (String)colArray.get(j+7);
										
						
					MboSetRemote mbosetremote = mxsession.getMboSet("PM_ROUTES");
					
					MboRemote pmMboremote = mbosetremote.add();
		
					pmMboremote.setValue("SITEID",siteid);
//					System.out.println("SITEID = " + siteid);
					pmMboremote.setValue("PMNUM",pmnum);
//					System.out.println("PMNUM = " + pmnum);
					pmMboremote.setValue("JUNC_TYP",junc_typ);
//					System.out.println("JUNC_TYP = " + junc_typ);
					pmMboremote.setValue("LOC_TYP",loc_typ);
//					System.out.println("LOC_TYP = " + loc_typ);
					pmMboremote.setValue("LOCATION",location);
//					System.out.println("LOCATION = " + location);
					pmMboremote.setValue("EQPT_TYP",eqtype);
//					System.out.println("EQPT_TYP = " + eqtype);
					pmMboremote.setValue("EQNUM",eqnum);
//					System.out.println("EQNUM = " + eqnum);
										
					mbosetremote.save();
										
					
					l_sb.append("Row = " + rowCount + ",PMNUM = " + pmnum + " is successfully loaded into UMH System.\n");
						
						
				}
				catch(MXException mxe){
					
					l_sb.append("MXException Error occurs @ Row = " + rowCount + ",PMNUM = " + pmnum +  " is not loaded into UMH System.\n");
					
					
				}	
		        catch(RemoteException re){
					l_sb.append("RemoteException Error occurs @ Row = " + rowCount + ",PMNUM = " + pmnum + " is not loaded into UMH System.\n");
					
				}
		        catch(NullPointerException  re){
					l_sb.append("NullPointerException Error occurs @ Row = " + rowCount + ",PMNUM = " + pmnum  + " is not loaded into UMH System.\n");
				
				}      		
				
		
		}//for rowCount
		
	
			workbook.close();
		
			l_sb.append("\n\nPM Routes Batch Uploading Utility Ends................ \n\n\n");
			
			return l_sb.toString(); 
					
		}
		
		catch(FileNotFoundException FNF){
			System.out.println("File Not Found Exception :" + FNF);
		}
		catch(jxl.read.biff.BiffException be){
			System.out.println("BiffException :"+ be);
		} 
		catch(Exception ex)
        {
        	System.out.println(ex.toString());
        }      	
		
		
        	return "";
		
		
		
	}//PM_ROUTES
	
	
	
		
	
}//MAXLoadTLSData