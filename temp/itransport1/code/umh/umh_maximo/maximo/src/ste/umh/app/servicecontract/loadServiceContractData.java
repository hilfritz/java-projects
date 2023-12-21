
package ste.umh.app.servicecontract;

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



public class loadServiceContractData{
	
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:54:47 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: loadServiceContractData.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:54:47  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


	protected static String logfile = "";
    private String inputFileName = "",outputFileDir = "",username = "",password = "",hostname = "",siteid = "";
    
    
    
     // Constructor
    public loadServiceContractData(){    	
     	
     	
    }

	public void setKeyData(String inputFileName,String outputFileDir,String username,String password,String hostname,String siteid){
		
		this.inputFileName = inputFileName;
		this.outputFileDir = outputFileDir;
		this.username = username;
		this.password = password;
		this.hostname = hostname;
		this.siteid = siteid;
		
	}

	//SERVICECONTRACT, SERV_COVERAGE
	public String loadServiceContractDataExcel() 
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
			
			String contract = "";
			String vendorContractNum = "";
			String vendor = "";
			String contractDesc = "";
			String contractType = "";
			String startDate = "";
			String endDate = "";			
			String expiryDate = "";
			String extendedDate = "";
			String extendedExpiryDate = "";
			String contractSum = "";
			String percentVariation = "";
			String remarks = "";
			String serviceStartDate = "";
			String serviceEndDate = "";
			String location = "";
			String equipmentType = "";
			String eqnum = "";
			String changeby = "";
			String changedate = "";
			
			ArrayList rowArray = null;
			ArrayList colArray = null;

			l_sb.append("\n\nService Contract Batch Uploading Utility Starts................ \n\n\n");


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
				
					contract = (String)colArray.get(j);
					vendorContractNum = (String)colArray.get(j+1);
					vendor = (String)colArray.get(j+2);
					contractDesc = (String)colArray.get(j+3);
					contractType = (String)colArray.get(j+4);
					startDate = (String)colArray.get(j+5);
					endDate = (String)colArray.get(j+6);				
					expiryDate = (String)colArray.get(j+7);
					extendedDate = (String)colArray.get(j+8);
					extendedExpiryDate = (String)colArray.get(j+9);
					contractSum = (String)colArray.get(j+10);
					percentVariation = (String)colArray.get(j+11);
					remarks = (String)colArray.get(j+12);
					serviceStartDate = (String)colArray.get(j+13);
					serviceEndDate = (String)colArray.get(j+14);
					
					MboSetRemote mbosetremote = mxsession.getMboSet("SERVICECONTRACT");
					
					MboRemote mboremote = mbosetremote.add();
		
					mboremote.setValue("CONTRACT",contract);
					mboremote.setValue("VENDORSCONTRACTNUM",vendorContractNum);
					mboremote.setValue("VENDOR",vendor);
					mboremote.setValue("DESCRIPTION",contractDesc);
					mboremote.setValue("CONTRACTTYPE",contractType,11L);
					mboremote.setValue("STR_DT",startDate);
					mboremote.setValue("END_DT",endDate);
					mboremote.setValue("EXP_DT",expiryDate);
					mboremote.setValue("EXT_DT",extendedDate);
					mboremote.setValue("EXT_EXP_DT",extendedExpiryDate);
					mboremote.setValue("AMT",contractSum);
					mboremote.setValue("PCT_VAR",percentVariation);
					mboremote.setValue("RMK",remarks);
					mboremote.setValue("SERV_STR_DT",serviceStartDate);
					mboremote.setValue("SERV_END_DT",serviceEndDate);
					
					mbosetremote.save();
					
					l_sb.append("Row = " + rowCount + ",CONTRACT = " + contract + ",VENDOR = " + vendor + " is successfully loaded into UMH System.\n");
						
						
				}
				catch(MXException mxe){
					
					l_sb.append("MXException Error occurs @ Row = " + rowCount + ",CONTRACT = " + contract + ",VENDOR = " + vendor + " is not loaded into UMH System.\n");
					
					
				}	
		        catch(RemoteException re){
					l_sb.append("RemoteException Error occurs @ Row = " + rowCount + ",CONTRACT = " + vendor + ",VENDOR = " + vendor + " is not loaded into UMH System.\n");
					
				}
		        catch(NullPointerException  re){
					l_sb.append("NullPointerException Error occurs @ Row = " + rowCount + ",CONTRACT = " + vendor + ",VENDOR = " + vendor + " is not loaded into UMH System.\n");
				
				}      		
				
		
		}//for rowCount
		
	
			workbook.close();
		
			l_sb.append("\n\nService Contract Batch Uploading Utility Ends................ \n\n\n");
			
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
	
	
	
	
	
	public String loadServiceContractCoverageDataExcel() {
		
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
			
		
			String contract = "";
			String contractDesc = "";
			String location = "";
			String loc_typ = "";
			String eqnum = "";
			String failurecode = "";
			String modifiedby = "";
			String modifieddate = "";
			
			ArrayList rowArray = null;
			ArrayList colArray = null;

			l_sb.append("\n\nService Contract Coverage Batch Uploading Utility Starts................ \n\n\n");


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
		
					contract = (String)colArray.get(j);
					contractDesc = (String)colArray.get(j+1);
					location = (String)colArray.get(j+2);
					loc_typ = (String)colArray.get(j+3);
					eqnum = (String)colArray.get(j+4);
					failurecode = (String)colArray.get(j+5);
					
					MboSetRemote mbosetremote = mxsession.getMboSet("SERV_COVERAGE");
					
					
					MboRemote mboremote = mbosetremote.add();
					
					mboremote.setValue("SITEID",siteid);
					mboremote.setValue("LOCATION",location);
					mboremote.setValue("CONTRACT",contract);
					mboremote.setValue("DESCRIPTION",contractDesc);
					mboremote.setValue("EQNUM",eqnum);
					mboremote.setValue("FAILURECODE",failurecode);
					
					mbosetremote.save();
											
					
					l_sb.append("Row = " + rowCount + ",CONTRACT = " + contract + " is successfully loaded into UMH System.\n");
						
						
				}
				catch(MXException mxe){
					
					l_sb.append("MXException Error occurs @ Row = " + rowCount + ",CONTRACT = " + contract +  " is not loaded into UMH System.\n");
					
					
				}	
		        catch(RemoteException re){
					l_sb.append("RemoteException Error occurs @ Row = " + rowCount + ",CONTRACT = " + contract + " is not loaded into UMH System.\n");
					
				}
		        catch(NullPointerException  re){
					l_sb.append("NullPointerException Error occurs @ Row = " + rowCount + ",CONTRACT = " + contract  + " is not loaded into UMH System.\n");
				
				}      		
				
		
		}//for rowCount
		
	
			workbook.close();
		
			l_sb.append("\n\nService Contract Coverage Batch Uploading Utility Ends................ \n\n\n");
			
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