<%--
	This page handles the creation of a new job.

	@author 	Actuate Corporation
				Copyright (C) 2003 Actuate Corporation. All rights reserved
	@version	1.0
--%>

<%-- PREPROCESSING SECTION --%>
<%@ page contentType="text/html; charset=utf-8" %>

<%-- GATHER AUTHENTICATION CREDENTIALS AT THE TOP OF ALL LEVEL 0 PAGES --%>
<%@ include file="/authenticate.jsp" %>

<%-- DECLARE ANY RESOURCE BUNDLES USED IN THIS PAGE --%>
<%@ taglib uri="/i18n" prefix="i18n"%>

<i18n:bundle locale="<%= lLocale %>" baseName="com.actuate.reportcast.resources.FilesFolders" id="bdlFF"/>

<%-- MAIN SECTION --%>
<%
	String sObjectId		= paramBean.getParameter("id");
	String sConnectionHandle = paramBean.getParameter("ConnectionHandle");
	String sFwd = paramBean.getParameter("fwd");
	String sOpenViewer = paramBean.getParameter("openViewer");
	String sCloseWindow = paramBean.getParameter("closex");
	String sDocumentName = paramBean.getParameter("outputName");
	String sSaveOutput = paramBean.getParameter("saveOutput");
	String sFormat = paramBean.getParameter("format");
	String sLocation = paramBean.getParameter("location");

	String sOutputFileType =  (String) request.getAttribute("outputFileType");
%>

<%
	boolean bOpenViewer = new Boolean( sOpenViewer ).booleanValue();
	boolean bCloseWindow = new Boolean( sCloseWindow).booleanValue();

	boolean bSaveOutputFile = new Boolean( sSaveOutput ).booleanValue();

	if (bOpenViewer)
	{
		String goTo = "/viewer/viewframeset.jsp";
		if ( sFormat.length() != 0 )
		{
			if ( ("analysis".equalsIgnoreCase(sFormat) ) 
				|| ( "ExcelDataDump".equalsIgnoreCase(sFormat) )
				|| ( "PDF".equalsIgnoreCase(sFormat)) )
			{
				goTo = sLocation;		
			}
			else if (!"DHTML".equalsIgnoreCase(sFormat) && ( sLocation.length() != 0 ) ) 	
			{
			
				goTo = sLocation;
			}
		}
		
		String sContext = request.getContextPath();
		String sUrl = sContext + goTo + "?id=" + sObjectId;
		sUrl += "&connectionhandle=" + StaticFuncs.encode(sConnectionHandle);
		sUrl += "&serverURL=" + StaticFuncs.encode(sServerURL);
		sUrl += "&volume=" + StaticFuncs.encode(sVolume);
		sUrl += "&outputName=" + StaticFuncs.encode(sDocumentName);
		sUrl += "&saveOutput=" + sSaveOutput;
		sUrl += "&fwd=" + StaticFuncs.encode(sFwd);
		sUrl += "&fromwhere=viewreport" + "&format=" + sFormat;
		if ( bCloseWindow )
		{
			
			sUrl += "&closex=true";
		}
		else
		{
			sUrl += "&closex=false";
		}	

		StaticFuncs.dbgln("%%%%%%%%%%%%%%%%% sUrl = " +sUrl);
 %>

		<html>
			<head>
				<meta http-equiv="Content-Type" content="text/html; charset=unicode">
				<script language="JavaScript" src="../../js/helplinks.js"></script>
				<script language="JavaScript" src="../../js/encoder.js"></script>				
				<script language="JavaScript" src="../../js/general.js"></script>				
				<script language="JavaScript">

					window.location.replace( window.history.back( -1 ) );
					location.href = "<%= sUrl %>";

				</script>
			</head>
			<body>
			</body>
		</html>
<%
	}
	else
	{		
		// Getting the output filetype from the response
		// Checking if the output type is a compound document		
		boolean bCompoundDocument = StaticFuncs.isCompoundDocument(sOutputFileType);
		String sContext = request.getContextPath();
		String goTo = "/servlet/DownloadFile";
		String sAction = sContext + goTo;
 %>
 		<html>
			<head>
				<meta http-equiv="Content-Type" content="text/html; charset=unicode">
				<script language="JavaScript" src="../../js/helplinks.js"></script>
				<script language="JavaScript" src="../../js/general.js"></script>				
				<script language="JavaScript">
					function callServlet()
					{						
						document.downloadForm.submit();		
					}
				</script>
			</head>
			<body onload="javascript:callServlet()">
				<form name="downloadForm" action="<%= sAction %>" method="post" target="_self">
					<input type="hidden" name="volume" value="<%= sVolume %>">
					<input type="hidden" name="serverURL" value="<%= sServerURL %>">
					<input type="hidden" name="server" value="<%= sServer %>">
					<input type="hidden" name="authID" value="<%= sAuthID %>">
					<input type="hidden" name="locale" value="<%= lLocale.toString() %>">
                    <%
                        if( !bSaveOutputFile )
                        {
                    %>
					    <input type="hidden" name="connectionHandle" value="<%= sConnectionHandle %>">
					    <input type="hidden" name="outputFileName" value="<%= sDocumentName %>">
                    <%
                        }
                    %>
					<input type="hidden" name="fileid" value="<%= sObjectId %>">
					<input type="hidden" name="outputType" value="<%= sOutputFileType %>">
					<% 
						if (bCompoundDocument)
						{
					%>
						<input type="hidden" name="returnContents" value="true">
					<%
						}
					%>
				</form>
			</body>
		</html>
<%
	}
%>

