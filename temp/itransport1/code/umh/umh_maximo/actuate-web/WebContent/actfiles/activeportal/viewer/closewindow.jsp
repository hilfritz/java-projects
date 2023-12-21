<%--
	@author 	Actuate Corporation
			Copyright (C) 2003 Actuate Corporation. All rights reserved.
	@version	1.0
--%>

<%-- SET THE JSP CONTAINER'S ENCODING --%>
<%@ page contentType="text/html; charset=utf-8" %>

<%-- GATHER AUTHENTICATION CREDENTIALS AT THE TOP OF ALL LEVEL 0 PAGES --%>
<%@ include file="/authenticate.jsp" %>
<% if (sAuthID == null) return; %>

<%-- TO HANDLE EXCEPTIONS --%>
<%@ include file="/private/common/errors/error.jsp" %>

<%-- DECLARE ANY RESOURCE BUNDLES USED IN THIS PAGE --%>
<%@ taglib uri="/i18n" prefix="i18n" %>
<%@ taglib uri="/viewer" prefix="viewer"%>

<%-- LOCALIZED MESSAGES --%>
<%@ page import="java.text.MessageFormat" %>

<%-- DECLARE ANY RESOURCE BUNDLES USED IN THIS PAGE --%>
<i18n:bundle baseName="com.actuate.reportcast.resources.rc.Viewer" id="bdlViewer"  locale="<%= lLocale %>"/>
<i18n:bundle locale="<%= lLocale %>" baseName="com.actuate.reportcast.resources.FilesFolders" id="bdlFF"/>

<%-- TODO: Detect if we are coming from cancelReport or waitForExecuteReport if necessary.
     You can do that by getting this information from the request object or through the query parameter --%>

<%-- TODO: remove the query string in strutsconfig.xml and get status from the request object --%>

<%
	String sCancelStatus = paramBean.getParameter("status");
	String sErrorDescription =  (String) request.getAttribute("errorDescription");
	String sClose = paramBean.getParameter("closex");
	String sFromWhere = paramBean.getParameter("fromWhere");
	String sSaveOutput = paramBean.getParameter("saveOutput");
	if ( sSaveOutput == null )
	{
		sSaveOutput = "";
	}
	if ( sCancelStatus == null )
	{
		sCancelStatus = "";
	}
	
%>

<%-- TODO: With an argument, detect if we went through the WaitForExecuteReport page  --%>
<%-- We need it to know how many pages to go back. --%>

<script>
<%
	if ( sErrorDescription != null )
	{
		String sErrorMsg = MessageFormat.format(bdlFF.getString("ERR_EXEC_REPORT_FAILED_PARAM"), new Object[] { sErrorDescription } );
%>
		alert( "<%= paramBean.encodeQuotes(sErrorMsg) %>" );
<%
	}

	if ( ! sSaveOutput.equals( "false" ) )
	{
		if ( sCancelStatus.equals( "failed") )
		{ %>
			alert( "<%= bdlViewer.getString("TXT_CANCEL_FAILED") %>" );
		<% }
		else if ( sCancelStatus.equals( "inactive" ) )
		{ %>
			alert ( "<%= bdlViewer.getString("TXT_CANCEL_INACTIVE") %>" );
		<% }
	}
%>

	// We close the window if the WaitForReport was in a separate window
    // Otherwise, we go back to the page the report was submitted from.
	if ( "<%= sClose %>" != "false" )
	{
		parent.window.close();
	}
	var curHistoryLength = parent.history.length;
	
	// If the DHTML Client frameset is embedded in another frame, then we are trying to go back using
	// that frame's history list. If the DHTMl Client frameset URL is the first one in the history list
	// of the embedding frame, the exit button will have no action.

	if (curHistoryLength < 2)
	{
		parent.window.close();
	}
	else
	{
		var goBack = -2;
		if ( "<%= sFromWhere %>" == "wait" )
		{
			goBack = -2;
		}
		else if ( "<%= sFromWhere %>" == "viewreport" )
		{
			goBack = -2;
		}
		parent.history.go( goBack );
	}
	
	
</script>


<html>

[ You see this message because your browser window could not be closed. ] 

</html>

