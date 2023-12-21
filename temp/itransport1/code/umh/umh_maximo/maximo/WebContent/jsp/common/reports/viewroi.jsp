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
import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.*, psdi.app.report.*, psdi.security.*, psdi.jsp.common.ecatalog.* " %>

<%@ include file="actuatefolder.jsp" %>

<%

MXSession MXsession = (MXSession)session.getValue("MXSession");
ReportServiceRemote reportService = (ReportServiceRemote)MXsession.lookup("REPORT");
String[] names = reportService.getReportServer();
String reportServer = names[0];
String connectString = names[3];
String mroRepName = "";
String test = "";
String mroApp = "";
String schema = "";
String pageType = (String)session.getValue("page");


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

String userName = MXsession.getUserName();
String password = CipherPlusBase64.encrypt(MXsession.getPassword(), "berns");


String mroOverview = (String)session.getValue("mroOverview");


String reqApp = request.getParameter("mroApp");
if (reqApp == null)
{
	reqApp = "";
}

String reqRoiName = request.getParameter("RoiName");
if (reqRoiName == null)
{
	reqRoiName = "";
}


%>
<form name="runReportForm" action="<%=reportURL%>" method="post" >
<input type=hidden name="mroApp" value="<%=reqApp%>">
<input type=hidden name="userName" value="<%=userName%>">
<input type=hidden name="password" value="<%=password%>">
<input type=hidden name="reportServer" value="<%=reportServer%>">
<input type=hidden name="mroSite" value="<%=mroSite%>">
<input type=hidden name="mroOrg" value="<%=mroOrg%>">
<input type=hidden name="mroGroup" value="<%=mroGroup%>">
<input type=hidden name="locale" value="<%=locale%>">
<input type=hidden name="schema" value="<%=schema%>">
<input type=hidden name="RoiName" value="<%=reqRoiName%>">
<input type=hidden name="connectString" value="<%=connectString%>">
<input type=hidden name="pageType" value="<%=pageType%>">
</form>
				
<SCRIPT LANGUAGE="JavaScript">
function redirect()
{
	document.runReportForm.submit();
}

window.onload = redirect;
</SCRIPT>
