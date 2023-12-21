<!-- begin jsp\common\system\runreport.jsp. -->
<%-- 
*********************************************************************************************************
Name: runreport.jsp

This page retrieves username, password, application name, current / selected query, web / report server
from the session and put them into hidden inputs which get posted to mroindex.asp on the report server.
This page is submitted only when the run reports action is performed and is not viewedable by the user.

Copyright 2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.*, psdi.app.report.*, psdi.security.*, psdi.jsp.common.ecatalog.*, java.util.*" %>


<%@ include file="actuatefolder.jsp" %>

<%

MXSession MXsession = (MXSession)session.getValue("MXSession");
ReportServiceRemote reportService = (ReportServiceRemote)MXsession.lookup("REPORT");
String[] names = reportService.getReportServer();
String reportServer = names[0];
String adminPass = CipherPlusBase64.encrypt(names[1], "berns");
String smtpHost = names[2];
String connectString = names[3];
String mroRepName = "";
String test = "";
String mroReport = "";
String mroApp = "";
String schema = "";
String pageType = (String)session.getValue("page");

if(pageType == null)
{
	pageType = "";
}

if (smtpHost == null)
{
	smtpHost = "no";
}


String reportURL = "mroindex.jsp";	
UserInfo u = MXsession.getUserInfo();
schema = u.getSchemaOwner();
String mroSite = u.getSite();
String mroOrg = u.getOrganization();
String mroGroup = u.getUserGroup();
String laborcode = u.getLaborCode();
MboSetRemote laborSet = MXsession.getMboSet("LABOR");
laborSet.setQbe("laborcode", laborcode);
MboRemote labor = laborSet.moveNext();
String fromEmail = labor.getString("pagepin");
String mroSel = "1=1";
String mroCurr = "1=1";		
String mroCurrent = (String)session.getValue("mroCurrent");
String tableName = "";
String testForSelect = "false";
String testForCurrent = "false";
if(mroCurrent == null || mroCurrent == "")
{
	mroCurrent = "1=1";
}

String mroSelect = (String)session.getValue("mroSelect");

if(mroSelect == null || mroSelect == "")
{
	mroSelect = "1=1";
}

if ((mroSelect.indexOf("select") > -1) || (mroSelect.indexOf("SELECT") > -1)) {
	testForSelect = "true";
}
if ((mroCurrent.indexOf("select") > -1) || (mroCurrent.indexOf("SELECT") > -1)) {
	testForCurrent = "true";
}


mroApp = (String)session.getValue("mroApp");

if(mroApp == null || mroApp.equals("STARTCENTERS"))
{
	mroApp = "";
}
String userName = MXsession.getUserName();
String password = CipherPlusBase64.encrypt(MXsession.getPassword(), "berns");


String mroOverview = (String)session.getValue("mroOverview");

if (fromEmail == null)
{
	fromEmail = "no";
}

if (mroApp != "")
{
	mroReport = (String)session.getValue("mroReport");
	if (mroReport.equals("detail"))
	{
		
		if (mroApp.equals("WOTRACK"))
		{
			test = "yes";
			mroRepName = "woprint";
		}
		else if (mroApp.equals("PO"))
		{
			mroRepName = "poprint";
		}
		else if (mroApp.equals("PR"))
		{
			mroRepName = "prprint";
		}
		else if (mroApp.equals("RFQ"))
		{
			mroRepName = "rfqprint";
		}
		else if (mroApp.equals("INVOICE"))
		{
			mroRepName = "invprint";
		}
		else if (mroApp.equals("QUICKREP"))
		{
			mroRepName = "woprint";
		}
		else if (mroApp.equals("WOREQ"))
		{
			mroRepName = "woprint";
		}
		else if (mroApp.equals("BUYER"))
		{
			mroRepName = "mrprint";
		}
	}
	else if(mroReport.equals("overview"))
	{
		mroRepName = mroApp;
	}
	else
	{
		mroRepName = "";
		
	}
	if (mroApp.equals("WOTRACK"))
	{
		tableName = "workorder";
	}
	else if (mroApp.equals("PO"))
	{
		tableName = "po";
	}
	else if (mroApp.equals("PR"))
	{
		tableName = "pr";
	}
	else if (mroApp.equals("PM"))
	{
		tableName = "pm";
	}
	else if (mroApp.equals("RFQ"))
	{
		tableName = "rfq";
	}
	else if (mroApp.equals("INVOICE"))
	{
		tableName = "invoice";
	}
	else if (mroApp.equals("QUICKREP"))
	{
		tableName = "workorder";
	}
	else if (mroApp.equals("WOREQ"))
	{
		tableName = "workorder";
	}
	else if (mroApp.equals("BUYER"))
	{
		tableName = "mr";
	}	
	else if (mroApp.equals("INVENTOR"))
	{
		tableName = "inventory";
	}
	else if (mroApp.equals("EQUIPMNT"))
	{
		tableName = "equipment";
	}
	else if (mroApp.equals("COND"))
	{
		tableName = "measurepoint";
	}
	else if (mroApp.equals("FAILURE"))
	{
		tableName = "failurelist";
	}
	else if (mroApp.equals("SERV"))
	{
		tableName = "servicecontract";
	}
	else if (mroApp.equals("ROUTES"))
	{
		tableName = "routes";
	}
	else if (mroApp.equals("SAFEPLAN"))
	{
		tableName = "safetyplan";
	}
	else if (mroApp.equals("PRECAUTN"))
	{
		tableName = "precaution";
	}
	else if (mroApp.equals("COMPANY"))
	{
		tableName = "companies";
	}
	else if (mroApp.equals("TOOL"))
	{
		tableName = "tool";
	}
	else if (mroApp.equals("LABOR"))
	{
		tableName = "labor";
	}
	else if (mroApp.equals("LOCATION"))
	{
		tableName = "locations";
	}
	else if (mroApp.equals("ASSIGNQU"))
	{
		tableName = "woassignmntqueue";
	}
	else if (mroApp.equals("HAZARDS"))
	{
		tableName = "hazard";
	}
}
String reqApp = request.getParameter("mroApp");
if (reqApp == null)
{
	reqApp = "";
}

String reqRepName = request.getParameter("mroRepName");
if (reqRepName == null)
{
	reqRepName = "";
}

if(reqApp != "")
{
	mroApp = reqApp;
	if(reqRepName.equals(""))
	{
		mroReport = "report";
	}
	else
	{
		mroRepName = reqRepName;
		mroReport = "detail";
	}
}

int k = 0;
String j = "\\\"";
int i = 0;
int m = mroCurrent.lastIndexOf('\"');
String n = mroCurrent.substring(m+1);
Vector v = new Vector();
do
{
	if (( i = mroCurrent.indexOf("\"",k)) > -1)
	{
		String d = mroCurrent.substring(k,i);
		String e = d + j;
		v.addElement(e);
		k = i + 1;
	}
	
} while(i!=-1);

mroCurrent = "";

for (int p=0; p<v.size(); p++)
{
	mroCurrent = mroCurrent + v.elementAt(p);	
}

mroCurrent = mroCurrent + n;


int r = mroSelect.lastIndexOf('\"');
String s = mroSelect.substring(r+1);
Vector w = new Vector();
k=0;
i=0;
String d=null;
String e=null;

do
{
	if (( i = mroSelect.indexOf("\"",k)) > -1)
	{
		d = mroSelect.substring(k,i);
		e = d + j;
		w.addElement(e);
		k = i + 1;
	}
} while(i!=-1);

mroSelect = "";

for (int p=0; p<v.size(); p++)
{
	mroSelect = mroSelect + w.elementAt(p);	
}

mroSelect = mroSelect + s;

/* ************** Start Of Table Parsing for cookie Where Clauses *********************************/

if (!mroSelect.equals("1=1") && testForSelect.equals("false")) {
	int selectLen = mroSelect.length();
	int count = 0;
	int index = 0;
	String tempMROSelect = "";
	String tempMROSelect2 = "";
	String tempSelect1 = "";
	String tempSelect2 = "";
	String tempSelect3 = "";
	
	if (mroSelect.indexOf("EQNUM") > -1) {
     	index = mroSelect.indexOf("EQNUM");
		if (tableName == "" || tableName == null) {
			tableName = "equipment";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "EQNUM";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("EQNUM");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("eqnum") > -1) {
		index = mroSelect.indexOf("eqnum");
		if (tableName == "" || tableName == null) {
			tableName = "equipment";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "eqnum";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("eqnum");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}

	if (mroSelect.indexOf("ITEMNUM") > -1) {
     	index = mroSelect.indexOf("ITEMNUM");
		
		if (mroApp.indexOf("INVENTOR") > -1) 
		{
			tableName = "inventory";
		} 
		else if (tableName == "" || tableName == null) 
		{
			tableName = "item";
		}
		
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "ITEMNUM";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("ITEMNUM");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("itemnum") > -1) {
		index = mroSelect.indexOf("itemnum");
		if (mroApp.indexOf("INVENTOR") > -1) 
		{
			tableName = "inventory";
		} 
		else if (tableName == "" || tableName == null) 
		{
			tableName = "item";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "itemnum";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("itemnum");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}	
	if (mroSelect.indexOf("WOASSIGNMNTQUEUEID") > -1) {
     	index = mroSelect.indexOf("WOASSIGNMNTQUEUEID");
		if (tableName == "" || tableName == null) 
		{
			tableName = "woassignmntqueue";
		}
		
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "WOASSIGNMNTQUEUEID";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("WOASSIGNMNTQUEUEID");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("woassignmntqueueid") > -1) {
		index = mroSelect.indexOf("woassignmntqueueid");
		if (tableName == "" || tableName == null) 
		{
			tableName = "woassignmntqueue";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "woassignmntqueueid";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("woassignmntqueueid");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}	
	if (mroSelect.indexOf("COMPANY") > -1) {
     	index = mroSelect.indexOf("COMPANY");
		if (tableName == "" || tableName == null) {
			tableName = "companies";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "COMPANY";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("COMPANY");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("company") > -1) {
		index = mroSelect.indexOf("company");
		if (tableName == "" || tableName == null) {
			tableName = "companies";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "company";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("company");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}	
	if (mroSelect.indexOf("FAILURELIST") > -1) {
     	index = mroSelect.indexOf("FAILURELIST");
		if (tableName == "" || tableName == null) {
			tableName = "failurelist";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "FAILURELIST";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("FAILURELIST");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("failurelist") > -1) {
		index = mroSelect.indexOf("failurelist");
		if (tableName == "" || tableName == null) {
			tableName = "failurelist";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "failurelist";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("failurelist");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}	
	if (mroSelect.indexOf("HAZARDID") > -1) {
     	index = mroSelect.indexOf("HAZARDID");
		if (tableName == "" || tableName == null) {
			tableName = "hazard";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "HAZARDID";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("HAZARDID");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("hazardid") > -1) {
		index = mroSelect.indexOf("hazardid");
		if (tableName == "" || tableName == null) {
			tableName = "hazard";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "hazardid";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("hazardid");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}	
	if (mroSelect.indexOf("CONTRACT") > -1) {
     	index = mroSelect.indexOf("CONTRACT");
		if (tableName == "" || tableName == null) {
			tableName = "servicecontract";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "CONTRACT";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("CONTRACT");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("contract") > -1) {
		index = mroSelect.indexOf("contract");
		if (tableName == "" || tableName == null) {
			tableName = "servicecontract";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "contract";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("contract");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}	
	if (mroSelect.indexOf("ROUTE") > -1) {
     	index = mroSelect.indexOf("ROUTE");
		if (tableName == "" || tableName == null) {
			tableName = "routes";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "ROUTE";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("ROUTE");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("route") > -1) {
		index = mroSelect.indexOf("route");
		if (tableName == "" || tableName == null) {
			tableName = "routes";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "route";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("route");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}	
	if (mroSelect.indexOf("MRNUM") > -1) {
     	index = mroSelect.indexOf("MRNUM");
		if (tableName == "" || tableName == null) {
			tableName = "mr";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "MRNUM";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("MRNUM");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("mrnum") > -1) {
		index = mroSelect.indexOf("mrnum");
		if (tableName == "" || tableName == null) {
			tableName = "mr";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "mrnum";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("mrnum");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}	
	if (mroSelect.indexOf("POINTNUM") > -1) {
     	index = mroSelect.indexOf("POINTNUM");
		if (tableName == "" || tableName == null) {
			tableName = "measurepoint";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "POINTNUM";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("POINTNUM");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("pointnum") > -1) {
		index = mroSelect.indexOf("pointnum");
		if (tableName == "" || tableName == null) {
			tableName = "measurepoint";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "pointnum";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("pointnum");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}	
	if (mroSelect.indexOf("LABORCODE") > -1) {
     	index = mroSelect.indexOf("LABORCODE");
		if (tableName == "" || tableName == null) {
			tableName = "labor";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "LABORCODE";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("LABORCODE");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("laborcode") > -1) {
		index = mroSelect.indexOf("laborcode");
		if (tableName == "" || tableName == null) {
			tableName = "labor";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "laborcode";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("laborcode");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("TAGOUTID") > -1) {
     	index = mroSelect.indexOf("TAGOUTID");
		if (tableName == "" || tableName == null) {
			tableName = "tagout";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "TAGOUTID";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("TAGOUTID");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("tagoutid") > -1) {
		index = mroSelect.indexOf("tagoutid");
		if (tableName == "" || tableName == null) {
			tableName = "tagout";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "tagoutid";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("tagoutid");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("TOOLNUM") > -1) {
     	index = mroSelect.indexOf("TOOLNUM");
		if (tableName == "" || tableName == null) {
			tableName = "tool";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "TOOLNUM";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("TOOLNUM");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("toolnum") > -1) {
		index = mroSelect.indexOf("toolnum");
		if (tableName == "" || tableName == null) {
			tableName = "tool";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "toolnum";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("toolnum");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("WONUM") > -1) {
		index = mroSelect.indexOf("WONUM");
		if (tableName == "" || tableName == null) {
			tableName = "workorder";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "WONUM";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("WONUM");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("wonum") > -1) {
		index = mroSelect.indexOf("wonum");
		if (tableName == "" || tableName == null) {
			tableName = "workorder";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "wonum";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("wonum");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("PMNUM") > -1) {
		index = mroSelect.indexOf("PMNUM");
		if (tableName == "" || tableName == null) {
			tableName = "pm";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "PMNUM";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("PMNUM");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("pmnum") > -1) {
		index = mroSelect.indexOf("pmnum");
		if (tableName == "" || tableName == null) {
			tableName = "pm";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "pmnum";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("pmnum");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("JPNUM") > -1) {
		index = mroSelect.indexOf("JPNUM");
		if (tableName == "" || tableName == null) {
			tableName = "jobplan";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "JPNUM";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("JPNUM");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("jpnum") > -1) {
		index = mroSelect.indexOf("jpnum");
		if (tableName == "" || tableName == null) {
			tableName = "jobplan";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "jpnum";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("jpnum");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("PONUM") > -1) {
		index = mroSelect.indexOf("PONUM");
		if (tableName == "" || tableName == null) {
			tableName = "po";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "PONUM";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("PONUM");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("ponum") > -1) {
		index = mroSelect.indexOf("ponum");
		if (tableName == "" || tableName == null) {
			tableName = "po";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "ponum";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("ponum");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("PRNUM") > -1) {
		index = mroSelect.indexOf("PRNUM");
		if (tableName == "" || tableName == null) {
			tableName = "pr";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "PRNUM";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("PRNUM");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("prnum") > -1) {
		index = mroSelect.indexOf("prnum");
		if (tableName == "" || tableName == null) {
			tableName = "pr";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "prnum";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("prnum");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("PRECAUTIONID") > -1) {
		index = mroSelect.indexOf("PRECAUTIONID");
		if (tableName == "" || tableName == null) {
			tableName = "precaution";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "PRECAUTIONID";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("PRECAUTIONID");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("precautionid") > -1) {
		index = mroSelect.indexOf("precautionid");
		if (tableName == "" || tableName == null) {
			tableName = "precaution";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "precautionid";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("precautionid");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("SAFETYPLANID") > -1) {
		index = mroSelect.indexOf("SAFETYPLANID");
		if (tableName == "" || tableName == null) {
			tableName = "safetyplan";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "SAFETYPLANID";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("SAFETYPLANID");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("safetyplanid") > -1) {
		index = mroSelect.indexOf("safetyplanid");
		if (tableName == "" || tableName == null) {
			tableName = "safetyplan";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "safetyplanid";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("safetyplanid");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("RFQNUM") > -1) {
		index = mroSelect.indexOf("RFQNUM");
		if (tableName == "" || tableName == null) {
			tableName = "rfq";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "RFQNUM";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("RFQNUM");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("rfqnum") > -1) {
		index = mroSelect.indexOf("rfqnum");
		if (tableName == "" || tableName == null) {
			tableName = "rfq";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "rfqnum";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("rfqnum");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("INVOICENUM") > -1) {
		index = mroSelect.indexOf("INVOICENUM");
		if (tableName == "" || tableName == null) {
			tableName = "invoice";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!((tempMROSelect.substring(index-1, index).equals(".")) && (tempMROSelect.substring(index+8, index+9).equals("S")))) {
				String fieldName = "INVOICENUM";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("INVOICENUM");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("invoicenum") > -1) {
		index = mroSelect.indexOf("invoicenum");
		if (tableName == "" || tableName == null) {
			tableName = "invoice";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!((tempMROSelect.substring(index-1, index).equals(".")) && (tempMROSelect.substring(index, index+1).equals("s")))) {
				String fieldName = "invoicenum";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("invoicenum");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("LOCATION") > -1) {
		index = mroSelect.indexOf("LOCATION");
		if (tableName == "" || tableName == null) {
			tableName = "locations";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!((tempMROSelect.substring(index-1, index).equals(".")) && (tempMROSelect.substring(index+8, index+9).equals("S")))) {
				String fieldName = "LOCATION";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("LOCATION");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("location") > -1) {
		index = mroSelect.indexOf("location");
		if (tableName == "" || tableName == null) {
			tableName = "locations";
		}
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!((tempMROSelect.substring(index-1, index).equals(".")) && (tempMROSelect.substring(index, index+1).equals("s")))) {
				String fieldName = "location";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("location");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("SITEID") > -1) {
		index = mroSelect.indexOf("SITEID");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "SITEID";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("SITEID");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("ORGID") > -1) {
		index = mroSelect.indexOf("ORGID");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "ORGID";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("ORGID");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("siteid") > -1) {
		index = mroSelect.indexOf("siteid");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "siteid";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("siteid");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	}
	if (mroSelect.indexOf("orgid") > -1) {
		index = mroSelect.indexOf("orgid");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "orgid";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("orgid");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	} 
	if (mroSelect.indexOf("HISTORYFLAG") > -1) {
		index = mroSelect.indexOf("HISTORYFLAG");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "HISTORYFLAG";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("HISTORYFLAG");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	} 
	if (mroSelect.indexOf("historyflag") > -1) {
		index = mroSelect.indexOf("historyflag");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "historyflag";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("historyflag");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	} 
	if (mroSelect.indexOf("ISTASK") > -1) {
		index = mroSelect.indexOf("ISTASK");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "ISTASK";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("ISTASK");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	} 
	if (mroSelect.indexOf("istask") > -1) {
		index = mroSelect.indexOf("istask");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "istask";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("istask");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	} 
	if (mroSelect.indexOf("DESCRIPTION") > -1) {
		index = mroSelect.indexOf("DESCRIPTION");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "DESCRIPTION";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("DESCRIPTION");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	} 
	if (mroSelect.indexOf("description") > -1) {
		index = mroSelect.indexOf("description");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "description";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("description");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	} 
	if (mroSelect.indexOf("NAME") > -1) {
		index = mroSelect.indexOf("NAME");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "NAME";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("NAME");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	} 
	if (mroSelect.indexOf("name") > -1) {
		index = mroSelect.indexOf("name");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "name";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("name");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	} 
		if (mroSelect.indexOf("ISCRAFT") > -1) {
		index = mroSelect.indexOf("ISCRAFT");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "ISCRAFT";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("ISCRAFT");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	} 
	if (mroSelect.indexOf("iscraft") > -1) {
		index = mroSelect.indexOf("iscraft");
		tempMROSelect = mroSelect;
		tempMROSelect2 = "";
		while (index > -1) {
			if (!tempMROSelect.substring(index-1, index).equals(".")) {
				String fieldName = "iscraft";
				tempSelect1 = tempMROSelect.substring(0,index);
				tempSelect2 = tempMROSelect.substring(index, index+fieldName.length());
				tempSelect3 = tempMROSelect.substring(index+fieldName.length(), selectLen);
				tempMROSelect2 = tempMROSelect2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempMROSelect = tempSelect3;
			selectLen = tempMROSelect.length();
			index = tempMROSelect.indexOf("iscraft");
		}
		mroSelect = tempMROSelect2 + tempSelect3;
		selectLen = mroSelect.length();
	} 
}

if (!mroCurrent.equals("1=1") && testForCurrent.equals("false")) {
	int selectLen = mroCurrent.length();
	int count = 0;
	int index = 0;
	String tempmroCurrent = "";
	String tempmroCurrent2 = "";
	String tempSelect1 = "";
	String tempSelect2 = "";
	String tempSelect3 = "";
	
	if (mroCurrent.indexOf("EQNUM") > -1) {
     	index = mroCurrent.indexOf("EQNUM");
		if (tableName == "" || tableName == null) {
			tableName = "equipment";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "EQNUM";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("EQNUM");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	} 
	if (mroCurrent.indexOf("eqnum") > -1) {
		index = mroCurrent.indexOf("eqnum");
		if (tableName == "" || tableName == null) {
			tableName = "equipment";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "eqnum";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("eqnum");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("ITEMNUM") > -1) {
     	index = mroCurrent.indexOf("ITEMNUM");
		if (mroApp.indexOf("INVENTOR") > -1) 
		{
			tableName = "inventory";
		} 
		else if (tableName == "" || tableName == null) 
		{
			tableName = "item";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "ITEMNUM";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("ITEMNUM");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	} 
	if (mroCurrent.indexOf("itemnum") > -1) {
		index = mroCurrent.indexOf("itemnum");
		if (mroApp.indexOf("INVENTOR") > -1) 
		{
			tableName = "inventory";
		} 
		else if (tableName == "" || tableName == null) 
		{
			tableName = "item";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "itemnum";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("itemnum");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}	
	if (mroCurrent.indexOf("COMPANY") > -1) {
     	index = mroCurrent.indexOf("COMPANY");
		if (tableName == "" || tableName == null) {
			tableName = "companies";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "COMPANY";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("COMPANY");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	} 
	if (mroCurrent.indexOf("company") > -1) {
		index = mroCurrent.indexOf("company");
		if (tableName == "" || tableName == null) {
			tableName = "companies";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "company";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("company");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}	
	if (mroCurrent.indexOf("FAILURELIST") > -1) {
     	index = mroCurrent.indexOf("FAILURELIST");
		if (tableName == "" || tableName == null) {
			tableName = "failurelist";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "FAILURELIST";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("FAILURELIST");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	} 
	if (mroCurrent.indexOf("failurelist") > -1) {
		index = mroCurrent.indexOf("failurelist");
		if (tableName == "" || tableName == null) {
			tableName = "failurelist";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "failurelist";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("failurelist");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}	
	if (mroCurrent.indexOf("CONTRACT") > -1) {
     	index = mroCurrent.indexOf("CONTRACT");
		if (tableName == "" || tableName == null) {
			tableName = "servicecontract";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "CONTRACT";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("CONTRACT");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	} 
	if (mroCurrent.indexOf("contract") > -1) {
		index = mroCurrent.indexOf("contract");
		if (tableName == "" || tableName == null) {
			tableName = "servicecontract";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "contract";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("contract");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}	
	if (mroCurrent.indexOf("ROUTE") > -1) {
     	index = mroCurrent.indexOf("ROUTE");
		if (tableName == "" || tableName == null) {
			tableName = "ROUTES";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "ROUTE";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("ROUTE");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	} 
	if (mroCurrent.indexOf("route") > -1) {
		index = mroCurrent.indexOf("route");
		if (tableName == "" || tableName == null) {
			tableName = "routes";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "route";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("route");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}	
	if (mroCurrent.indexOf("MRNUM") > -1) {
     	index = mroCurrent.indexOf("MRNUM");
		if (tableName == "" || tableName == null) {
			tableName = "mr";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "MRNUM";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("MRNUM");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	} 
	if (mroCurrent.indexOf("mrnum") > -1) {
		index = mroCurrent.indexOf("mrnum");
		if (tableName == "" || tableName == null) {
			tableName = "mr";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "mrnum";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("mrnum");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}	
	if (mroCurrent.indexOf("LABORCODE") > -1) {
     	index = mroCurrent.indexOf("LABORCODE");
		if (tableName == "" || tableName == null) {
			tableName = "labor";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "LABORCODE";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("LABORCODE");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	} 
	if (mroCurrent.indexOf("laborcode") > -1) {
		index = mroCurrent.indexOf("laborcode");
		if (tableName == "" || tableName == null) {
			tableName = "labor";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "laborcode";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("laborcode");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("TAGOUTID") > -1) {
     	index = mroCurrent.indexOf("TAGOUTID");
		if (tableName == "" || tableName == null) {
			tableName = "tagout";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "TAGOUTID";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("TAGOUTID");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	} 
	if (mroCurrent.indexOf("tagoutid") > -1) {
		index = mroCurrent.indexOf("tagoutid");
		if (tableName == "" || tableName == null) {
			tableName = "tagout";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "tagoutid";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("tagoutid");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("HAZARDID") > -1) {
     	index = mroCurrent.indexOf("HAZARDID");
		if (tableName == "" || tableName == null) {
			tableName = "hazard";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "HAZARDID";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("HAZARDID");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	} 
	if (mroCurrent.indexOf("hazardid") > -1) {
		index = mroCurrent.indexOf("hazardid");
		if (tableName == "" || tableName == null) {
			tableName = "hazard";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "hazardid";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("hazardid");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("TOOLNUM") > -1) {
     	index = mroCurrent.indexOf("TOOLNUM");
		if (tableName == "" || tableName == null) {
			tableName = "tool";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "TOOLNUM";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("TOOLNUM");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	} 
	if (mroCurrent.indexOf("toolnum") > -1) {
		index = mroCurrent.indexOf("toolnum");
		if (tableName == "" || tableName == null) {
			tableName = "tool";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "toolnum";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("toolnum");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("WONUM") > -1) {
		index = mroCurrent.indexOf("WONUM");
		if (tableName == "" || tableName == null) {
			tableName = "workorder";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "WONUM";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("WONUM");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("wonum") > -1) {
		index = mroCurrent.indexOf("wonum");
		if (tableName == "" || tableName == null) {
			tableName = "workorder";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "wonum";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("wonum");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("PMNUM") > -1) {
		index = mroCurrent.indexOf("PMNUM");
		if (tableName == "" || tableName == null) {
			tableName = "pm";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "PMNUM";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("PMNUM");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("pmnum") > -1) {
		index = mroCurrent.indexOf("pmnum");
		if (tableName == "" || tableName == null) {
			tableName = "pm";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "pmnum";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("pmnum");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("JPNUM") > -1) {
		index = mroCurrent.indexOf("JPNUM");
		if (tableName == "" || tableName == null) {
			tableName = "jobplan";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "JPNUM";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("JPNUM");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("jpnum") > -1) {
		index = mroCurrent.indexOf("jpnum");
		if (tableName == "" || tableName == null) {
			tableName = "jobplan";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "jpnum";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("jpnum");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("POINTNUM") > -1) {
		index = mroCurrent.indexOf("POINTNUM");
		if (tableName == "" || tableName == null) {
			tableName = "measurepoint";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "POINTNUM";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("POINTNUM");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("pointnum") > -1) {
		index = mroCurrent.indexOf("pointnum");
		if (tableName == "" || tableName == null) {
			tableName = "measurepoint";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "pointnum";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("pointnum");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("WOASSIGNMNTQUEUEID") > -1) {
		index = mroCurrent.indexOf("WOASSIGNMNTQUEUEID");
		if (tableName == "" || tableName == null) {
			tableName = "woassignmntqueue";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "WOASSIGNMNTQUEUEID";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("WOASSIGNMNTQUEUEID");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("woassignmntqueueid") > -1) {
		index = mroCurrent.indexOf("woassignmntqueueid");
		if (tableName == "" || tableName == null) {
			tableName = "woassignmntqueue";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "woassignmntqueueid";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("woassignmntqueueid");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("PONUM") > -1) {
		index = mroCurrent.indexOf("PONUM");
		if (tableName == "" || tableName == null) {
			tableName = "po";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "PONUM";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("PONUM");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("ponum") > -1) {
		index = mroCurrent.indexOf("ponum");
		if (tableName == "" || tableName == null) {
			tableName = "po";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "ponum";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("ponum");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("PRNUM") > -1) {
		index = mroCurrent.indexOf("PRNUM");
		if (tableName == "" || tableName == null) {
			tableName = "pr";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "PRNUM";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("PRNUM");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("prnum") > -1) {
		index = mroCurrent.indexOf("prnum");
		if (tableName == "" || tableName == null) {
			tableName = "pr";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "prnum";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("prnum");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("PRECAUTIONID") > -1) {
		index = mroCurrent.indexOf("PRECAUTIONID");
		if (tableName == "" || tableName == null) {
			tableName = "precaution";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "PRECAUTIONID";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("PRECAUTIONID");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("precautionid") > -1) {
		index = mroCurrent.indexOf("precautionid");
		if (tableName == "" || tableName == null) {
			tableName = "precaution";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "precautionid";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("precautionid");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("SAFETYPLANID") > -1) {
		index = mroCurrent.indexOf("SAFETYPLANID");
		if (tableName == "" || tableName == null) {
			tableName = "safetyplan";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "SAFETYPLANID";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("SAFETYPLANID");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("safetyplanid") > -1) {
		index = mroCurrent.indexOf("safetyplanid");
		if (tableName == "" || tableName == null) {
			tableName = "safetyplan";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "safetyplanid";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("safetyplanid");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("RFQNUM") > -1) {
		index = mroCurrent.indexOf("RFQNUM");
		if (tableName == "" || tableName == null) {
			tableName = "rfq";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "RFQNUM";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("RFQNUM");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("rfqnum") > -1) {
		index = mroCurrent.indexOf("rfqnum");
		if (tableName == "" || tableName == null) {
			tableName = "rfq";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "rfqnum";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("rfqnum");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("INVOICENUM") > -1) {
		index = mroCurrent.indexOf("INVOICENUM");
		if (tableName == "" || tableName == null) {
			tableName = "invoice";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!((tempmroCurrent.substring(index-1, index).equals(".")) && (tempmroCurrent.substring(index+8, index+9).equals("S")))) {
				String fieldName = "INVOICENUM";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("INVOICENUM");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
		if (mroCurrent.indexOf("invoicenum") > -1) {
		index = mroCurrent.indexOf("invoicenum");
		if (tableName == "" || tableName == null) {
			tableName = "invoice";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!((tempmroCurrent.substring(index-1, index).equals(".")) && (tempmroCurrent.substring(index+8, index+9).equals("S")))) {
				String fieldName = "invoicenum";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("invoicenum");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("LOCATION") > -1) {
		index = mroCurrent.indexOf("LOCATION");
		if (tableName == "" || tableName == null) {
			tableName = "locations";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!((tempmroCurrent.substring(index-1, index).equals(".")) && (tempmroCurrent.substring(index+8, index+9).equals("S")))) {
				String fieldName = "LOCATION";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("LOCATION");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("location") > -1) {
		index = mroCurrent.indexOf("location");
		if (tableName == "" || tableName == null) {
			tableName = "locations";
		}
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!((tempmroCurrent.substring(index-1, index).equals(".")) && (tempmroCurrent.substring(index+8, index+9).equals("s")))) {
				String fieldName = "location";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("location");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("SITEID") > -1) {
		index = mroCurrent.indexOf("SITEID");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "SITEID";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("SITEID");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("ORGID") > -1) {
		index = mroCurrent.indexOf("ORGID");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "ORGID";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("ORGID");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("siteid") > -1) {
		index = mroCurrent.indexOf("siteid");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "siteid";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("siteid");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("orgid") > -1) {
		index = mroCurrent.indexOf("orgid");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "orgid";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("orgid");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	} 
	if (mroCurrent.indexOf("HISTORYFLAG") > -1) {
		index = mroCurrent.indexOf("HISTORYFLAG");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "HISTORYFLAG";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("HISTORYFLAG");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("historyflag") > -1) {
		index = mroCurrent.indexOf("historyflag");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "historyflag";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("historyflag");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("ISTASK") > -1) {
		index = mroCurrent.indexOf("ISTASK");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "ISTASK";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("ISTASK");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("istask") > -1) {
		index = mroCurrent.indexOf("istask");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "istask";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("istask");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("DESCRIPTION") > -1) {
		index = mroCurrent.indexOf("DESCRIPTION");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "DESCRIPTION";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("DESCRIPTION");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("description") > -1) {
		index = mroCurrent.indexOf("description");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "description";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("description");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("NAME") > -1) {
		index = mroCurrent.indexOf("NAME");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "NAME";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("NAME");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("name") > -1) {
		index = mroCurrent.indexOf("name");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "name";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("name");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("ISCRAFT") > -1) {
		index = mroCurrent.indexOf("ISCRAFT");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "ISCRAFT";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("ISCRAFT");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
	if (mroCurrent.indexOf("iscraft") > -1) {
		index = mroCurrent.indexOf("iscraft");
		tempmroCurrent = mroCurrent;
		tempmroCurrent2 = "";
		while (index > -1) {
			if (!tempmroCurrent.substring(index-1, index).equals(".")) {
				String fieldName = "iscraft";
				tempSelect1 = tempmroCurrent.substring(0,index);
				tempSelect2 = tempmroCurrent.substring(index, index+fieldName.length());
				tempSelect3 = tempmroCurrent.substring(index+fieldName.length(), selectLen);
				tempmroCurrent2 = tempmroCurrent2 + tempSelect1 + " " + tableName + "." + tempSelect2;
			}
			tempmroCurrent = tempSelect3;
			selectLen = tempmroCurrent.length();
			index = tempmroCurrent.indexOf("iscraft");
		}
		mroCurrent = tempmroCurrent2 + tempSelect3;
		selectLen = mroCurrent.length();
	}
}
/* ************** END Of Table Parsing for cookie Where Clauses *********************************/


%>
<form name="runReportForm" action="<%=reportURL%>" method="post" >
	<input type=hidden name="mroCurrent" value="">
	<input type=hidden name="mroSelect" value="">
	<input type=hidden name="mroApp" value="">
	<input type=hidden name="userName" value="">
	<input type=hidden name="password" value="">
	<input type=hidden name="reportServer" value="">
	<input type=hidden name="adminPass" value="">
	<input type=hidden name="smtpHost" value="">
	<input type=hidden name="mroSite" value="">
	<input type=hidden name="mroOrg" value="">
	<input type=hidden name="mroGroup" value="">
	<input type=hidden name="fromEmail" value="">
	<input type=hidden name="mroReport" value="">
	<input type=hidden name="mroRepName" value="">
	<input type=hidden name="locale" value="">
	<input type=hidden name="schema" value="">
	<input type=hidden name="connectString" value="">
	<input type=hidden name="pageType" value="">
	<input type=hidden name="localTZ" value="">
</form>
				
<SCRIPT LANGUAGE="JavaScript">
    var visitortime = new Date();
	var dateCount = 0;
	var i = 0;
	var dateIndex = 0;
	var strTime = visitortime.toString();
	for (i = 0; i < 4; i++) {
		dateIndex = strTime.indexOf(" ");
		var lenTime = strTime.length;
		strTime = strTime.substring(dateIndex+1, lenTime);
	}
	dateIndex = strTime.indexOf(" ");
	var lenTime = strTime.length;
	strTime = strTime.substring(0, dateIndex);
	dateIndex = strTime.indexOf("UTC");
	var lenTime = strTime.length;
	if (dateIndex > -1) {
		strTime = "GMT" + strTime.substring(dateIndex+3, lenTime);
	}
	if (strTime.indexOf("D") > -1) {
	   dateIndex = strTime.indexOf("D");
	   var lenTime = strTime.length;
	   strTime = strTime.substring(0, dateIndex) + "S" + strTime.substring(dateIndex+1, lenTime);
	}
	
function redirect()
{
	document.all.mroCurrent.value="<%=mroCurrent%>";
	document.all.mroSelect.value="<%=mroSelect%>";
	document.all.mroApp.value ="<%=mroApp%>";
	document.all.userName.value="<%=userName%>";
	document.all.password.value="<%=password%>";
	document.all.reportServer.value="<%=reportServer%>";
	document.all.adminPass.value="<%=adminPass%>";
	document.all.smtpHost.value="<%=smtpHost%>";
	document.all.mroSite.value="<%=mroSite%>";
	document.all.mroOrg.value="<%=mroOrg%>";
	document.all.mroGroup.value="<%=mroGroup%>";
	document.all.fromEmail.value="<%=fromEmail%>";
	document.all.mroReport.value="<%=mroReport%>";
	document.all.mroRepName.value="<%=mroRepName%>";
	document.all.locale.value="<%=locale%>";
	document.all.schema.value="<%=schema%>";
	document.all.connectString.value="<%=connectString%>";
	document.all.pageType.value="<%=pageType%>";
	document.all.localTZ.value=strTime;
	document.runReportForm.submit();
}
window.onload = redirect;
</SCRIPT>
