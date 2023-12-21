
package ste.umh.app.equipment;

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
//import psdi.app.equipment.*;
import java.lang.*;
import psdi.app.equipment.EquipmentSetRemote;




public class loadEQPTData{
	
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
    public loadEQPTData(){    	
     	
     	
    }

	public void setKeyData(String inputFileName,String outputFileDir,String username,String password,String hostname,String siteid){
		
		this.inputFileName = inputFileName;
		this.outputFileDir = outputFileDir;
		this.username = username;
		this.password = password;
		this.hostname = hostname;
		this.siteid = siteid;
		
	}

	//EQ
	public String loadEQPTDataExcel() throws MXException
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
			
			String eqNum = "";
			String eqType = "";
			String eqDesc = "";			
			String assetNo = "";
			String assetCost = "";
			String serialNo = "";
			String firmware = "";
			String location = "";
			String ipAddress = "";
			String failureClass = "";
			String weight = "";
			String installDt = "";
			String commissioningDt = "";
			String decommissioningDt = "";
			String replacementDt = "";
			String warrantyStDt = "";
			String warrantyEndDt = "";
			String remarks = "";
			String mtCode="";
			String priority="";
			String installID="";
			String maintID="";
			String modifiedby="";
			String modifiedDT="";
			String disabled="";
			String site="";
			String org="";
			String parent="";
			 
			
			ArrayList rowArray = null;
			ArrayList colArray = null;

			l_sb.append("\n\nEQNUM Batch Uploading Utility Starts................ \n\n\n");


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
					
					eqNum = (String)colArray.get(j);
					eqType = (String)colArray.get(j+1);
					eqDesc = (String)colArray.get(j+2);			
					assetNo = (String)colArray.get(j+3);
					assetCost = (String)colArray.get(j+4);
					serialNo = (String)colArray.get(j+5);
					firmware = (String)colArray.get(j+6);
					location = (String)colArray.get(j+7);
					ipAddress = (String)colArray.get(j+8);
					failureClass = (String)colArray.get(j+9);
					weight = (String)colArray.get(j+10);
					installDt = (String)colArray.get(j+11);
					commissioningDt = (String)colArray.get(j+12);
					decommissioningDt = (String)colArray.get(j+13);
					replacementDt = (String)colArray.get(j+14);
					warrantyStDt = (String)colArray.get(j+15);
					warrantyEndDt = (String)colArray.get(j+16);
					remarks = (String)colArray.get(j+17);
					mtCode=(String)colArray.get(j+18);
					priority=(String)colArray.get(j+19);
					installID=(String)colArray.get(j+20);
					maintID=(String)colArray.get(j+21);
					modifiedby=(String)colArray.get(j+22);
					modifiedDT=(String)colArray.get(j+23);
					disabled=(String)colArray.get(j+24);
					site=(String)colArray.get(j+25);
					org=(String)colArray.get(j+26);	
					
						
					MboSetRemote mbosetremote = mxsession.getMboSet("EQUIPMENT");
					
					MboRemote eqMboremote = mbosetremote.add();
					 l_sb.append(" RAJESH UPLOAD 6 ");
					
					eqMboremote.setValue("EQNUM",eqNum);
					System.out.println("EQNUM = " + eqNum);
					eqMboremote.setValue("EQPT_TYP",eqType);
					//System.out.println("EQPT_TYP = " + eqType);
					eqMboremote.setValue("DESCRIPTION",eqDesc);
					//System.out.println("DESCRIPTION = " + eqDesc);
					eqMboremote.setValue("ASSETNUM",assetNo);
					//System.out.println("ASSETNUM = " + assetNo);
					eqMboremote.setValue("ASSET_COST",assetCost);
					//System.out.println("ASSET_COST = " + assetCost);
					eqMboremote.setValue("serialnum",serialNo);
					//System.out.println("serialnum = " + serialNo);
					eqMboremote.setValue("FIRM_WARE",firmware);
					//System.out.println("FIRM_WARE = " + firmware);
					eqMboremote.setValue("LOCATION",location);
					//System.out.println("LOCATION = " + location);
					eqMboremote.setValue("IP_ADD",ipAddress);
					//System.out.println("IP_ADD = " + ipAddress);
					eqMboremote.setValue("failurecode",failureClass);
					//System.out.println("failurecode = " + failureClass);
					eqMboremote.setValue("weightage",weight);
					//System.out.println("weightage = " + weight);
					eqMboremote.setValue("INSTALLDATE",installDt);
					//System.out.println("INSTALLDATE = " + installDt);
					eqMboremote.setValue("COMM_DT",commissioningDt);
					//System.out.println("COMM_DT = " + commissioningDt);
					eqMboremote.setValue("DECOMM_DT",decommissioningDt);
					//System.out.println("DECOMM_DT = " + decommissioningDt);
					eqMboremote.setValue("REPLACE_DT",replacementDt);
					//System.out.println("REPLACE_DT = " + replacementDt);
					eqMboremote.setValue("WARR_START_DT",warrantyStDt);
					//System.out.println("WARR_START_DT = " + warrantyStDt);
					eqMboremote.setValue("WARR_END_DT",warrantyEndDt);
					//System.out.println("WARR_END_DT = " + warrantyEndDt);
					eqMboremote.setValue("RMK",remarks);
					//System.out.println("RMK = " + remarks);
					eqMboremote.setValue("MT_CODE",mtCode);
					//System.out.println("MT_CODE = " + mtCode);
					eqMboremote.setValue("PRIORITY",priority);
					//System.out.println("PRIORITY = " + priority);
					eqMboremote.setValue("INSTL_CTRT",installID);
					//System.out.println("INSTL_CTRT = " + installID);
					eqMboremote.setValue("MAINT_CTRT",maintID);
					//System.out.println("MAINT_CTRT = " + maintID);
					eqMboremote.setValue("changeby",modifiedby);
					//System.out.println("changeby = " + modifiedby);
					eqMboremote.setValue("changedate",modifiedDT);
					//System.out.println("changedate = " + modifiedDT);
					eqMboremote.setValue("disabled",disabled);
					//System.out.println("disabled = " + disabled);
					eqMboremote.setValue("SITEID",site);
					//System.out.println("SITEID = " + site);
					eqMboremote.setValue("ORGID",org);
					//System.out.println("ORGID = " + org);
					eqMboremote.setValue("PARENT",parent);
					//System.out.println("PARENT = " + parent);
					/*if(leadtime.length() > 0){					
						System.out.println("IS_LEADTIME");
						eqMboremote.setValue("IS_LEADTIME","N");
					}*/
					

								
					mbosetremote.save();
					
					l_sb.append("Row = " + rowCount + ",EQNUM = " + eqNum + ",EQPT_TYP = " + eqType + " is successfully loaded into UMH System.\n");
						
						
				}
				catch(MXException mxe){
					System.out.println("MXException : "+mxe);
					l_sb.append("MXException Error occurs @ Row = " + rowCount + ",EQNUM = " + eqNum + ",EQPT_TYP = " + eqType + " is not loaded into UMH System.\n");
					
					
				}	
		        catch(RemoteException re){
					l_sb.append("RemoteException Error occurs @ Row = " + rowCount + ",EQNUM = " + eqNum + ",EQPT_TYP = " + eqType + " is not loaded into UMH System.\n");
					
				}
		        catch(NullPointerException  re){
					l_sb.append("NullPointerException Error occurs @ Row = " + rowCount + ",EQNUM = " + eqNum + ",EQPT_TYP = " + eqType + " is not loaded into UMH System.\n");
				
				}      		
				
		
		}//for rowCount
		
	
			workbook.close();
		
			l_sb.append("\n\nEQ Batch Uploading Utility Ends................ \n\n\n");
			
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
        	
						
		
	}//EQNUM
	
	
	
	
	
	/*public String loadEQPTRoutesDataExcel() {
		
		try{
			
			StringBuffer l_sb = new StringBuffer();
			l_sb.append(" NEW PGS UPLOAD 1 ");
			java.util.Date dateofLog = new java.util.Date();

			MXSession mxsession = MXSession.getSession();
	        l_sb.append(" NEW PGS UPLOAD 2 ");
//	        
//			System.out.println("Connecting to (" + mxsession.getHost() + "/" + mxsession.getServer() + ")");
//	        System.out.println("Username :" + username + ", password :" + password + ",site id : " + siteid);

			
	       	mxsession.setUserName(username);
	        mxsession.setPassword(password);
	        mxsession.setHost(hostname);
	        mxsession.setSite(siteid);
	        l_sb.append(" NEW PGS UPLOAD 3 ");
	        
	        mxsession.connect();
	        
//	        System.out.println("Successfully connected...");			
		
			java.io.File file = new java.io.File (inputFileName);
			int DEFAULT_SHEET = 2;
			int j = 0;
			
			l_sb.append(" NEW PGS UPLOAD 4 ");
			String eqNum = "";
			String eqType = "";
			String eqDesc = "";			
			String assetNo = "";
			String assetCost = "";
			String serialNo = "";
			String firmware = "";
			String location = "";
			String ipAddress = "";
			String failureClass = "";
			String weight = "";
			String installDt = "";
			String commissioningDt = "";
			String decommissioningDt = "";
			String replacementDt = "";
			String warrantyStDt = "";
			String warrantyEndDt = "";
			String remarks = "";
			String mtCode="";
			String priority="";
			String installID="";
			String maintID="";
			String modifiedby="";
			String modifiedDT="";
			String disabled="";
			String site="";
			String org="";
			
			ArrayList rowArray = null;
			ArrayList colArray = null;

			l_sb.append("\n\nEQUIPMENT Routes Batch Uploading Utility Starts................ \n\n\n");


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
		
					eqNum = (String)colArray.get(j);
					eqType = (String)colArray.get(j+1);
					eqDesc = (String)colArray.get(j+2);			
					assetNo = (String)colArray.get(j+3);
					assetCost = (String)colArray.get(j+4);
					serialNo = (String)colArray.get(j+5);
					firmware = (String)colArray.get(j+6);
					location = (String)colArray.get(j+7);
					ipAddress = (String)colArray.get(j+8);
					failureClass = (String)colArray.get(j+9);
					weight = (String)colArray.get(j+10);
					installDt = (String)colArray.get(j+11);
					commissioningDt = (String)colArray.get(j+12);
					decommissioningDt = (String)colArray.get(j+13);
					replacementDt = (String)colArray.get(j+14);
					warrantyStDt = (String)colArray.get(j+15);
					warrantyEndDt = (String)colArray.get(j+16);
					remarks = (String)colArray.get(j+17);
					mtCode=(String)colArray.get(j+18);
					priority=(String)colArray.get(j+19);
					installID=(String)colArray.get(j+20);
					maintID=(String)colArray.get(j+21);
					modifiedby=(String)colArray.get(j+22);
					modifiedDT=(String)colArray.get(j+23);
					disabled=(String)colArray.get(j+24);
					site=(String)colArray.get(j+25);
					org=(String)colArray.get(j+26);	
										
						
					MboSetRemote mbosetremote = mxsession.getMboSet("EQUIPMENT");
					
					MboRemote eqMboremote = mbosetremote.add();
		
//					System.out.println("SITEID = " + siteid);
					eqMboremote.setValue("EQNUM",eqNum);
					eqMboremote.setValue("EQPT_TYP",eqType);
					eqMboremote.setValue("DESCRIPTION",eqDesc);
					eqMboremote.setValue("ASSETNUM",assetNo);
					eqMboremote.setValue("ASSET_COST",assetCost);
					eqMboremote.setValue("serialnum",serialNo);
					eqMboremote.setValue("FIRM_WARE",firmware);
					eqMboremote.setValue("LOCATION",location);
					eqMboremote.setValue("IP_ADD",ipAddress);
					eqMboremote.setValue("failurecode",failureClass);
					eqMboremote.setValue("weightage",weight);
					eqMboremote.setValue("INSTALLDATE",installDt);
					eqMboremote.setValue("COMM_DT",commissioningDt);
					eqMboremote.setValue("DECOMM_DT",decommissioningDt);
					eqMboremote.setValue("REPLACE_DT",replacementDt);
					eqMboremote.setValue("WARR_START_DT",warrantyStDt);
					eqMboremote.setValue("WARR_END_DT",warrantyEndDt);
					eqMboremote.setValue("RMK",remarks);
					eqMboremote.setValue("MT_CODE",mtCode);
					eqMboremote.setValue("PRIORITY",priority);
					eqMboremote.setValue("INSTL_CTRT",installID);
					eqMboremote.setValue("MAINT_CTRT",maintID);
					eqMboremote.setValue("changeby",modifiedby);
					eqMboremote.setValue("changedate",modifiedDT);
					eqMboremote.setValue("disabled",disabled);
					eqMboremote.setValue("SITEID",site);
					eqMboremote.setValue("ORGID",org);
					/*if(leadtime.length() > 0){					
						System.out.println("IS_LEADTIME");
						eqMboremote.setValue("IS_LEADTIME","N");
					}
					

										
					mbosetremote.save();
										
					
					l_sb.append("Row = " + rowCount + ",EQNUM = " + eqNum + " is successfully loaded into UMH System.\n");
						
						
				}
				catch(MXException mxe){
					
					l_sb.append("MXException Error occurs @ Row = " + rowCount + ",EQNUM = " + eqNum +  " is not loaded into UMH System.\n");
					
					
				}	
		        catch(RemoteException re){
					l_sb.append("RemoteException Error occurs @ Row = " + rowCount + ",EQNUM = " + eqNum + " is not loaded into UMH System.\n");
					
				}
		        catch(NullPointerException  re){
					l_sb.append("NullPointerException Error occurs @ Row = " + rowCount + ",EQNUM = " + eqNum  + " is not loaded into UMH System.\n");
				
				}      		
				
		
		}//for rowCount
		
	
			workbook.close();
		
			l_sb.append("\n\nEQNUM Routes Batch Uploading Utility Ends................ \n\n\n");
			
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
		
		
		
	}//EQUIPMENT_ROUTES 
	
	
	*/
		
	
}//MAXLoadTLSData