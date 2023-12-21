<%--
	@author 	Actuate Corporation
				Copyright (C) 2003 Actuate Corporation. All rights reserved.
	@version	1.0
--%>

<%-- PREPROCESSING SECTION --%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="java.text.MessageFormat" %>

<%-- GATHER AUTHENTICATION CREDENTIALS AT THE TOP OF ALL LEVEL 0 PAGES --%>
<%@ include file="/authenticate.jsp" %>
<% if (sAuthID == null) return; %>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>

<%
	String sObjectID = paramBean.getParameter("id");
	String sConnectionHandle = paramBean.getParameter("connectionHandle");

	String sHsim = "?id=" + sObjectID;
	sHsim += "&connectionhandle=";
	sHsim += StaticFuncs.encode( sConnectionHandle );
	
	if (sConnectionHandle == null)
	{
		sConnectionHandle = "";
	}
	String sOpenViewer = paramBean.getParameter("openViewer");
	String sFwd = paramBean.getParameter("fwd");
	String sOutputName = paramBean.getParameter("outputName");
	String sCloseX	= paramBean.getParameter("closex");
	String sSaveOutput = paramBean.getParameter("saveOutput");
	String sFormat = paramBean.getParameter("format");
	if ( sFormat == null )
	{
		sFormat = "";
	}
	String sLocation = paramBean.getParameter("location");
	if (sLocation == null )
	{
		sLocation = "";
	}
	String sContext = request.getContextPath();
	String sCancelAction = sContext + "/cancelreport.do";
	String sWaitAction = sContext + "/waitforreportexecution.do";

   	String sTitle = StaticFuncs.stripFolderName( sOutputName , "/");
	if (sTitle != null)
	{ %>
		<TITLE>
			<bean:message
				key="<%= StaticFuncs.getBrowserTitle( pageContext ) %>"
				arg0="<%= sTitle %>" />
		</TITLE>
<%	} %>

<HTML>
<SCRIPT>
var g_beforeHistoryLength = window.history.length ;
var g_hsim = "<%= sHsim %>&closex";
</SCRIPT>
<body style="BACKGROUND-COLOR: #efebd8" >
 <table height=100% width=100%>
   <tr><td align=center valign=center>
     <table>
	<tr> <td align=center style="COLOR: #336699" >
            <B><bean:message key="TXT_REPORT_EXECUTING"/></B>
	</td></tr>
	<tr> <td align=center>
            &nbsp;
	</td></tr>
	<tr><td align=center>
 	    <form name="cancelForm" action="<%= sCancelAction %>" method="post">
		    <input type="hidden" name="connectionHandle" value="<%= sConnectionHandle %>">
		    <input type="hidden" name="id" value="<%= sObjectID %>">
		    <input type="hidden" name="authId" value="<%= sAuthID %>">
		    <input type="hidden" name="serverUrl" value="<%= sServerURL %>">
		    <input type="hidden" name="volume" value="<%= sVolume %>">
		    <input type="hidden" name="closex" value="<%= sCloseX %>">	
		    <input type="hidden" name="fromwhere" value="wait" >
		    <input type="hidden" name="saveOutput" value="<%= sSaveOutput %>">		
		    <input type="submit" name="submit" value="<bean:message key="BTN_CANCEL_EXEC"/>" >		    
	    </form>
	    <form name="waitForm" action="<%= sWaitAction %>" method="post">
		    <input type="hidden" name="connectionHandle" value="<%= sConnectionHandle %>">
		    <input type="hidden" name="id" value="<%= sObjectID %>">
		    <input type="hidden" name="openViewer" value="<%= sOpenViewer %>">
		    <input type="hidden" name="closex" value="<%= sCloseX %>">		
		    <input type="hidden" name="fwd" value="<%= sFwd %>">
		    <input type="hidden" name="outputName" value="<%= sOutputName %>">
		    <input type="hidden" name="saveOutput" value="<%= sSaveOutput %>">
		    <input type="hidden" name="format" value="<%= sFormat %>">
		    <input type="hidden" name="location" value="<%= sLocation %>">
	    </form>
	</td></tr>
      </table>
    </td></tr>
 </table>
</body>


<SCRIPT>
	document.waitForm.submit();
</SCRIPT>

</HTML>




