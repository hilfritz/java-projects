<%@ page import="javax.servlet.http.Cookie" %>
<%@ page import="psdi.mbo.MboRemote" %>
<%@ page import="psdi.mbo.MboSetRemote" %>
<%@ page import="psdi.security.UserInfo" %>
<%@ page import="psdi.server.*" %>
<%@ page import="psdi.util.MXException" %>
<%@ page import="java.util.Properties" %>
<%@ page import="psdi.util.MXSession" %>
<%@ page import="java.util.TimeZone" %>
<%  
// get iServer information from MXServer.properties
String iServerURL = "";
MXServer mxserver;
Properties mxServerConfig;

mxserver = MXServer.getMXServer();
mxServerConfig = mxserver.getConfig();
MXSession mxsession = (MXSession)session.getValue("MXSession");

//TimeZone tz = mxsession.getTimeZone();
//String defaultTZ = tz.getID();

iServerURL = mxServerConfig.getProperty("mxe.report.actuate.iServer");

String localTZ = request.getParameter("localTZ");
String path = "";
if(localTZ == null || localTZ == "")
	
{
	
	localTZ = "";
	
}

String mroCurrent   = request.getParameter("mroCurrent");

if(mroCurrent == null || mroCurrent == "")
	
{
	
	mroCurrent = "1=1";
	
}
String mroReport    = request.getParameter("mroReport");

if (mroReport == "" || mroReport == null)
{
	mroReport = " ";
}

String mroRepName   = request.getParameter("mroRepName");

if (mroRepName == "" || mroRepName == null)
{
	mroRepName = " ";
}
String mroGroup     = request.getParameter("mroGroup");

if (mroGroup == "" || mroGroup == null)
{
	mroGroup = " ";
}
String mroSelect    = request.getParameter("mroSelect");

if (mroSelect == "" || mroSelect == null)
{
	mroSelect = "1=1";
}
String mroApp       = request.getParameter("mroApp");

if (mroApp == "" || mroApp == null)
{
	mroApp = " ";
}
String userName     = request.getParameter("userName");

if (userName == "" || userName == null)
{
	userName = " ";
}
String password     = request.getParameter("password");

if (password == "" || password == null)
{
	password = " ";
}
//String webServer    = request.getParameter("webServer");

//if (webServer == "" || webServer == null)
//{
//	webServer = " ";
//}
String reportServer = request.getParameter("reportServer");

if (reportServer == "" || reportServer == null)
{
	reportServer = " ";
}
String adminPass    = request.getParameter("adminPass");

if (adminPass == "" || adminPass == null)
{
	adminPass = " ";
}
String smtpHost     = request.getParameter("smtpHost");

if (smtpHost == "" || smtpHost == null)
{
	smtpHost = " ";
}
String mroOrg       = request.getParameter("mroOrg");

if (mroOrg == "" || mroOrg == null)
{
	mroOrg = " ";
}
String mroSite      = request.getParameter("mroSite");

if (mroSite == "" || mroSite == null)
{
	mroSite = " ";
}
String fromEmail    = request.getParameter("fromEmail");

if (fromEmail == "" || fromEmail == null)
{
	fromEmail = "no";
}

String locale = request.getParameter("locale");
if (locale == "" || locale == null)
{
	locale = "no";
}
else
{
	locale = "/" + locale;
}

String schema = request.getParameter("schema");
if (schema == "" || schema == null)
{
	schema = "no";
}

String connectString = request.getParameter("connectString");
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
	"||mroReport=" + escape("<%=mroReport%>") + "||schema=" + escape("<%=schema%>") + "||localTZ=" + "<%=localTZ%>" +
	"||connectString=" + escape("<%=connectString%>") + "||mroApp=" + escape("<%=mroApp%>") +
	"||pageType=" + escape("<%=pageType%>") + "||iServerURL=" + "<%=iServerURL%>" + "||volume=" + "<%=reportServer%>" + "||";
</script>


<%
String actionString2 = "&ParmPassword=" + password + "&ParmUserName=" + userName + "&mroSite=" + mroSite + "&mroOrg=" + mroOrg;
	   actionString2 = actionString2 + "&schema=" + schema + "&locale=" + locale + "&connectString=" + connectString + "&localTZ=" + localTZ;
	   actionString2 = actionString2 + "&__scheduleType=immediate&__overwrite=new&__wait=wait";
String redirParams = "userID=" + mroGroup + "&folder=" + locale + "&volume=" + reportServer + "&password=" + actionString2;

String redir = "";

if(!RoiName.equals("no"))
{

	redir =  "../../../../acweb/newrequest/do_executereport.jsp?__requesttype=immediate&" + redirParams + "&__executableName=" + locale + "/" + mroApp + "/" + RoiName + "_" + mroOrg + ".roi?ViewDefault";

	
}


else if(mroReport.equals("detail"))
	
{
	if(mroRepName.equals("invpurch"))
	{
		
	    	path =  "../../../../acweb/newrequest/do_executereport.jsp?__progressive=True&__saveOutput=True&__requesttype=schedule&" + redirParams + "&__executableName=" + locale + "/" + mroApp + "/reports/" + mroRepName + "_act.rox";
%>

<script language='javascript'>
	siteCookie = siteCookie + "mroWhere=" + "<%=mroSelect%>" + "||ReportPath=" + escape("<%=path%>") + "||folder=" + "<%=folder%>" + "||folderRedirect=" + "<%=folderRedirect%>" + "||";
</script>

<%
		

		redir = response.encodeRedirectURL("reportsubmit.html");
	}
	else
	{
		path = "../../../../acweb/newrequest/do_executereport.jsp?__progressive=True&__saveOutput=True&__requesttype=schedule&" + redirParams + "&__executableName=" + locale + "/" + mroApp + "/reports/" + mroRepName + "_act.rox";

%>

<script language='javascript'>
	siteCookie = siteCookie + "mroWhere=" + "<%=mroCurrent%>" + "||ReportPath=" + escape("<%=path%>") + "||folder=" + "<%=folder%>" + "||folderRedirect=" + "<%=folderRedirect%>" + "||";
</script>

<%

		redir = response.encodeRedirectURL("reportsubmit.html");
	}
}

else if(mroReport.equals("overview"))
{
	path = "../../../../acweb/newrequest/do_executereport.jsp?__requesttype=immediate&" + redirParams + "&__executableName=" + locale + "/" + mroApp + "/reports/" + mroApp + "_act.rox";

%>

<script language='javascript'>
	siteCookie = siteCookie + "mroWhere=" + "<%=mroSelect%>" + "||ReportPath=" + escape("<%=path%>") + "||folder=" + "<%=folder%>" + "||folderRedirect=" + "<%=folderRedirect%>" + "||";
</script>

<%

	redir = response.encodeRedirectURL("reportsubmit.html");
	
}

else 
	
{

if (mroApp != "" || mroApp != null)
	{
		folder = folder + "/" + mroApp;
	}

%>

<script language='javascript'>
	siteCookie = siteCookie + "mroSelect=" + "<%=mroSelect%>" + "||mroCurrent=" + "<%=mroCurrent%>" + "||folder=" + "<%=folder%>" + "||";
</script>

<%	
	redir = response.encodeRedirectURL("../../../../acweb/login.do?userID=" + mroGroup + "&serverURL=" + iServerURL + "&volume=" + reportServer + "&loginpostback=true&password=");
}

%>


<SCRIPT LANGUAGE="JAVASCRIPT">
window.onload = redirect;

SetCookie("ActuateCookie", siteCookie);
SetCookie("psdiRptAuth", "<%=mroGroup%>+");

function redirect()
{
	setTimeout("self.focus()",2);
	var loc = "<%=redir%>";
	var x = loc.indexOf(";");
	
	if(x > -1)
	{
		loc = loc.slice(0,x);
	}
	window.location = loc;
}

function SetCookie(name,value) 
{
	document.cookie = name + "=" + value + " ; path=/";
}
</SCRIPT>




