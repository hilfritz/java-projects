<!-- begin jsp\common\system\runreport.jsp. -->
<%-- 
*********************************************************************************************************
Name: runreport.jsp
		
This page retrieves username, password, application name, current / selected query, web / report server
from the session and put them into hidden inputs which get posted to mroindex.jsp on the report server.
This page is submitted only when the run reports action is performed and is not viewedable by the user.
This page is used specifically to run the Suggested Reorder Report.
Copyright 2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.*, psdi.app.report.*, psdi.security.*, psdi.jsp.common.ecatalog.* " %>

<%@ include file="../../common/system/header.jsp" %>
<%@ include file="actuatefolder.jsp" %>

<%		
		MXSession MXsession = (MXSession)session.getValue("MXSession");
		String mroSelect = (String)session.getValue("ReorderWhere");
		String mroCurrent = "1=1";
		ReportServiceRemote reportService = (ReportServiceRemote)MXsession.lookup("REPORT");
		String[] names = reportService.getReportServer();
		String reportServer = names[0];
		String connectString = names[3];
		String mroApp = "INVENTOR";
		String reportURL = "mroindex.jsp";	
		String mroReport = "detail";
		//String mroSelect = "1=1";
		String mroRepName = "invpurch";
		
		String schema = "";
		String pageType = (String)session.getValue("page");
		
		if(pageType == null)
		{
			pageType = "";
		}
		

		UserInfo u = MXsession.getUserInfo();
			schema = u.getSchemaOwner();
			String mroSite = u.getSite();
			String mroOrg = u.getOrganization();
			String mroGroup = u.getUserGroup();
		
		String userName = MXsession.getUserName();
		String password = CipherPlusBase64.encrypt(MXsession.getPassword(), "berns");
%>
		<form name="overview" method="post" action="<%=reportURL%>?Submit">
			<input type=hidden name="mroCurrent" value="<%=mroCurrent%>">
			<input type=hidden name="mroSelect" value="<%=mroSelect%>">
			<input type=hidden name="userName" value="<%=userName%>">
			<input type=hidden name="password" value="<%=password%>">
			<input type=hidden name="reportServer" value="<%=reportServer%>">
			<input type=hidden name="mroApp" value="<%=mroApp%>">
			<input type=hidden name="mroSite" value="<%=mroSite%>">
			<input type=hidden name="mroOrg" value="<%=mroOrg%>">
			<input type=hidden name="mroGroup" value="<%=mroGroup%>">
			<input type=hidden name="mroReport" value="<%=mroReport%>">
			<input type=hidden name="mroRepName" value="<%=mroRepName%>">
			<input type=hidden name="locale" value="<%=locale%>">
			<input type=hidden name="schema" value="<%=schema%>">
			<input type=hidden name="connectString" value="<%=connectString%>">
			<input type=hidden name="pageType" value="<%=pageType%>">
		</form>
				
<SCRIPT LANGUAGE="JavaScript">
	
	function redirect()
	{
		
		document.overview.submit();
	}
	

	

	window.onload = redirect;
</SCRIPT>
