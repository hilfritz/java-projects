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
	
%>
<SCRIPT language="JScript">


var printStatus = 0;

function doPrint()
{
		document.Acrobat.printAll();
		setTimeout("setPrintStatus(1)", 3000);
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





<BODY onload="doPrint()">


<OBJECT CLASSID='CLSID:CA8A9780-280D-11CF-A24D-444553540000' WIDTH=100% HEIGHT=100% ID='Acrobat'>
	<PARAM NAME='src' VALUE="<%= documentName %>">
</OBJECT>

</BODY>



</html>
