<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.*, psdi.app.report.*, psdi.security.*, psdi.jsp.common.ecatalog.*, java.util.*, psdi.server.*" %>
<%@ include file="../reports/actuatefolder.jsp" %>

<html>											 

<head>
<title>MAXIMO - Print Documents</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">    
</head>

<% 
	Vector printList = (Vector)session.getValue("PRINT_LIST");
	String documentName = (String)printList.elementAt(Integer.parseInt(request.getParameter("vectorindex")));
	MXSession MXsession = (MXSession)session.getValue("MXSession");
	
	ReportServiceRemote reportService = (ReportServiceRemote)MXsession.lookup("REPORT");
	String[] names = reportService.getReportServer();
	String reportServer = names[0];
	String adminPass = CipherPlusBase64.encrypt(names[1], "berns");
	String smtpHost = names[2];	
	String connectString = names[3];
		
	String userName = MXsession.getUserName();
	String password = CipherPlusBase64.encrypt(MXsession.getPassword(), "berns");
	String reportURL = "../reports/reportsubmit.html";
	UserInfo u = MXsession.getUserInfo();
	String laborcode = u.getLaborCode();
	MboSetRemote laborSet = MXsession.getMboSet("LABOR");
	laborSet.setQbe("laborcode", laborcode);
	MboRemote labor = laborSet.moveNext();
	String fromEmail = labor.getString("pagepin");	

	String mroSite = u.getSite();
	String mroOrg = u.getOrganization();
	String mroGroup = u.getUserGroup();	
	String iServerURL = "";
	String schema = "";
	
	MXServer mxserver;
	Properties mxServerConfig;
	schema = u.getSchemaOwner();
	mxserver = MXServer.getMXServer();
	mxServerConfig = mxserver.getConfig();	
	iServerURL = mxServerConfig.getProperty("mxe.report.actuate.iServer");

	String path = "";
    String mroRepName = "";
	String test = "";
	String tableName = "";
	

String mroCurrent    = (String)session.getValue("mroCurrent");
String mroApp       = (String)session.getValue("mroApp");

if (mroApp == "" || mroApp == null)
{
	mroApp = " ";
}

String mroReport    = (String)session.getValue("mroReport");

if (mroReport == "" || mroReport == null)
{
	mroReport = " ";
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
			tableName = "workorder";
		}
		else if (mroApp.equals("PO"))
		{
			mroRepName = "poprint";
			tableName = "po";
		}
		else if (mroApp.equals("PR"))
		{
			mroRepName = "prprint";
			tableName = "pr";
		}
		else if (mroApp.equals("RFQ"))
		{
			mroRepName = "rfqprint";
			tableName = "rfq";
		}
		else if (mroApp.equals("INVOICE"))
		{
			mroRepName = "invprint";
			tableName = "invoice";
		}
		else if (mroApp.equals("QUICKREP"))
		{
			mroRepName = "woprint";
			tableName = "workorder";
		}
		else if (mroApp.equals("WOREQ"))
		{
			mroRepName = "woprint";
			tableName = "workorder";
		}
		else if (mroApp.equals("BUYER"))
		{
			mroRepName = "mrprint";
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
	}
}

if(mroCurrent == null || mroCurrent == "")
	
{
	
	mroCurrent = "1=1";
	
}

if (mroRepName == "" || mroRepName == null)
{
	mroRepName = " ";
}

if (mroGroup == "" || mroGroup == null)
{
	mroGroup = " ";
}
String mroSelect    = request.getParameter("mroSelect");

//if (mroSelect == "" || mroSelect == null)
//{
//	mroSelect = "1=1";
//}

if (userName == "" || userName == null)
{
	userName = " ";
}

if (password == "" || password == null)
{
	password = " ";
}
//String reportServer = request.getParameter("reportServer");

if (reportServer == "" || reportServer == null)
{
	reportServer = " ";
}


if (adminPass == "" || adminPass == null)
{
	adminPass = " ";
}

if (smtpHost == "" || smtpHost == null)
{
	smtpHost = " ";
}

if (mroOrg == "" || mroOrg == null)
{
	mroOrg = " ";
}

if (mroSite == "" || mroSite == null)
{
	mroSite = " ";
}

if (locale == "" || locale == null)
{
	locale = "no";
}
else
{
	locale = "/" + locale;
}

if (schema == "" || schema == null)
{
	schema = "no";
}

if (connectString == "" || connectString == null)
{
	connectString = " ";
}


String pageType = request.getParameter("pageType");
if (pageType == "" || pageType == null)
{
	pageType = "";
}

String RoiName = request.getParameter("RoiName");
if (RoiName == "" || RoiName == null)
{
	RoiName = "no";
}

String folder = locale;
String folderRedirect = locale;



if (mroApp != "" || mroApp != null)
	{
		folderRedirect = folderRedirect + "/" + mroApp;
	}

%>

<script language='javascript'>
	
  var siteCookie = "mroSite=" + escape("<%=mroSite%>") + "||mroOrg=" + escape("<%=mroOrg%>") + 
  	"||userName=" + escape("<%=userName%>") + "||password=" + escape("<%=password%>") +
  	"||smtpHost=" + escape("<%=smtpHost%>") + "||fromEmail=" + escape("<%=fromEmail%>") +
  	"||locale=" + escape("<%=locale%>") + "||adminPass=" + escape("<%=adminPass%>") +
	"||schema=" + escape("<%=schema%>") + "||PrintAttach=" + "true" +
	"||connectString=" + escape("<%=connectString%>") + "||mroApp=" + escape("<%=mroApp%>") +
	"||pageType=" + escape("<%=pageType%>") + "||iServerURL=" + "<%=iServerURL%>" + "||volume=" + "<%=reportServer%>" + "||";
</script>


<%
String actionString2 = "&ParmPassword=" + password + "&ParmUserName=" + userName + "&mroSite=" + mroSite + "&mroOrg=" + mroOrg;
	   actionString2 = actionString2 + "&schema=" + schema + "&locale=" + locale + "&connectString=" + connectString;
	   actionString2 = actionString2 + "&__scheduleType=immediate&__overwrite=new&__wait=wait";
String redirParams = "userID=" + mroGroup + "&folder=" + locale + "&volume=" + reportServer + "&password=" + actionString2;
String redir = "";

if(mroReport.equals("detail"))
{
	path = "../../../../acweb/newrequest/do_executereport.jsp?__progressive=True&__saveOutput=True&__requesttype=schedule&" + redirParams + "&__executableName=" + locale + "/" + mroApp + "/reports/" + mroRepName + "_act.rox";
}

 %>
<script language='javascript'>
	siteCookie = siteCookie + "mroWhere=" + "<%=mroCurrent%>" + "||ReportPath=" + escape("<%=path%>") + "||folder=" + "<%=folder%>" + "||folderRedirect=" + "<%=folderRedirect%>" + "||";
</script>

<form name="runReportForm" action="<%=reportURL%>" method="get" >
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
</form>

<script language='javascript'>

	SetCookie("psdiRptAuth", "DEFLT+");
	SetCookie("ActuateCookie", siteCookie);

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
	document.runReportForm.submit();
	
}


	window.onload = redirect;

	function SetCookie(name,value) 
	{
		document.cookie = name + "=" + value + " ; path=/";
	}
	function Get_Cookie(name) 
	{ 
		var start = document.cookie.indexOf(name+'=');
		var len = start+name.length+1;
		if ((!start) && (name != document.cookie.substring(0,name.length))) return null;
		if (start == -1) return null;
		var end = document.cookie.indexOf('||',len);
		if (end == -1) end = document.cookie.length;
		return unescape(document.cookie.substring(len,end));
	}

</script>


<SCRIPT language="JScript">


var printStatus = 0;

function doPrint()
{
	setTimeout("setPrintStatus(1)", 2000);
}

function getPrintStatus()
{
	return printStatus;
}

function setPrintStatus(value)
{
	printStatus = value;
	window.opener.setStatus(<%= Integer.parseInt(request.getParameter("vectorindex")) %>, value);
}

</SCRIPT>

</html>
