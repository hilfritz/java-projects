<%-- SET THE JSP CONTAINER'S ENCODING --%>
<%@ page contentType="text/html; charset=utf-8" import="com.actuate.reportcast.utils.StaticFuncs" errorPage="../errors/error.jsp" %>

<%-- GATHER AUTHENTICATION CREDENTIALS AT THE TOP OF ALL LEVEL 0 PAGES --%>
<%@ include file="/authenticate.jsp" %>
<% if (sAuthID == null) return; %>

<%-- DECLARE ANY RESOURCE BUNDLES USED IN THIS PAGE --%>
<%@ taglib uri="/i18n" prefix="i18n" %>
<%@ taglib uri="/viewer" prefix="viewer" %>
<i18n:bundle baseName="com.actuate.reportcast.resources.rc.Viewer" id="bdlViewer"  locale="<%= lLocale %>"/>

<%
	//Retrieve all the parameters from the url
	String sID = paramBean.getParameter("id");
	String sName = paramBean.getParameter("name");
	System.out.println("SNAME: " + sName);
	String sPage = paramBean.getParameter("page");
	//String sPagesToPrint = ((paramBean.getParameter("pagesToPrint")).toLowerCase()).trim();
	boolean bExistConnHandle = paramBean.exists("connectionhandle");
	String sConnectionHandle = paramBean.getParameter("connectionhandle");
	//String sTotalPages = paramBean.getParameter("page");
	String sRange = paramBean.getParameter("range");
	
	//Construct the range of pages to print
	String sPageRangeToPrint = "1";
	if(sRange != null)
	{
		//If the range is specified then set it to the range.
		sPageRangeToPrint = sRange;
	}
	else if(sPage != null)
	{
		//If the page is specified then set it to the page.
		sPageRangeToPrint = sPage;
	}
	else
	{
		//If the page number or range are both not specified then it means that the entire report needs to be retrieved.
		//Count the total number of pages available in the report
		String sType = null;
		String sVersion = null;
		if(sName != null)
		{
			sType = StaticFuncs.getFileExtension(sName);
			sVersion = StaticFuncs.getVersionFromFilename(sName);
		}
%>
		<viewer:getPageCount authID="<%= sAuthID %>" volume="<%= sVolume %>" serverURL="<%= sServerURL %>" locale="<%= acLocale %>"
			connectionHandle="<%= sConnectionHandle %>" id="<%= sID %>" name="<%= sName %>" type="<%= sType %>" version="<%= sVersion %>" />
			<%-- ERROR HANDLING INCASE AN ERROR OCCURS --%>
		<%
		if (errorPageCount != null)
		{
			String sItem = (sID != null)? sID : ((sName != null)? sName: "");
			errorPageCount.setProperty("clienterrsource", "Custom JSP Tag");
			errorPageCount.setProperty("clientrequest", "getPageCount");
			errorPageCount.setProperty("item", sItem);
			errorPageCount.setProperty("operation", "RETRIEVE PAGE COUNT");
			ErrorObject eo = errorPageCount;
		%>
			<%@ include file="/errors/detail.jsp" %>
		<%
			return;
		}
		//Set the range from 1 to the page count i.e. the entire report.
		sPageRangeToPrint = "1-" + pageCount;
	 }
	
	
	//Now that we have retrieved the parameters construct the url to be sent for retrieving the report in pdf
	String sURL = "../servlet/ViewPage?serverURL=" + paramBean.encode(sServerURL) + "&volume=" + paramBean.encode(sVolume) + "&" +
					 ((sID != null && !sID.equals("null"))?("id=" + sID):("name=" + paramBean.encode(sName))) +
					 ((sConnectionHandle != null?("&connectionHandle=" + paramBean.encode(sConnectionHandle)):"")) +
					 "&range=" + sPageRangeToPrint +
					 "&format=PDF&operation=print";
					 
	//once the URL is constructed we just need to replace it in the page below as appropriate
	
	String sTitle = StaticFuncs.getDocNameForViewerTitle(bExistConnHandle, paramBean);
%>

<HTML>
	<HEAD>
		<title><%= bdlViewer.getString("BTN_PRINT") %> - <%=sTitle%></title>
		<%-- SET THE PAGE ENCODING --%>
	<SCRIPT language="JavaScript">
				
		var isNS4 = (navigator.appName == "Netscape" && parseInt(navigator.appVersion) == 4);
		
		if( isNS4 )
		{
			//If this is Netscape 4 then set the location of the window to the URL.
			//This is being done because Netscape 4 can't populate the print dialog with the range
			//of pages and as a result when you click on print an error is displayed.
			//In Netscape 4, the user will need to explicitly click the print button on the Acrobat plugin toolbar.
			window.location.href="<%= sURL %>";
		}
		function printDocument()
		{
			window.setTimeout("printNow()", 500);
			window.top.opener.setStatus(0,1);
		}
		function printNow()
		{
 			document.Acrobat.printAll();
		}
		 	</SCRIPT>
	</HEAD>
	<FRAMESET ROWS="0,*" onLoad="printDocument()">
	<FRAME NAME="ns4patch">
	<FRAME NAME="printableFrame"  SRC="<%= sURL %>">
	<NOFRAMES>
		<BODY>
			Your browser doesn't support frames
		</BODY>
	</NOFRAMES>
	</FRAMESET>
	<BODY ONLOAD="printDocument()">
		<OBJECT CLASSID='CLSID:CA8A9780-280D-11CF-A24D-444553540000' WIDTH=100% HEIGHT=100% ID='Acrobat'><PARAM NAME='src' VALUE="<%= sURL %>"></OBJECT>
	</BODY>
</HTML>