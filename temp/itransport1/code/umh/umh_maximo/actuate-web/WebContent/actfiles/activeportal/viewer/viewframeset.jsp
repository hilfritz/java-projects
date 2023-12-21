<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:
		Main frame for viewer
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8"  
	import="java.text.MessageFormat"
%>
<%@ page import="ReadPropFile" %>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>



<%-- GATHER AUTHENTICATION CREDENTIALS AT THE TOP OF ALL LEVEL 0 PAGES --%>
<%@ include file="/authenticate.jsp" %>
<% if (sAuthID == null) return; %>
<%@ page errorPage="../errors/error.jsp"%>

<%	
	ReadPropFile propObj = new ReadPropFile();
	
	String[][] reports = new String[1000][2];
	
	reports = propObj.getSections(getClass().getResourceAsStream("/propfiles/reports.properties"));
	
	String arrScalingFactor[] = paramBean.getParameterValues("scalingFactor");
	String arrShowTOC[] = paramBean.getParameterValues("ShowTOC");
	String arrShowSearch[] = paramBean.getParameterValues("ShowSearch");

	long lTimerFFIndex = System.currentTimeMillis(); // TIMING ISSUES
	String sName = paramBean.getParameter("name");
	String sOutputName = paramBean.getParameter("outputName");
	sName = StaticFuncs.stripVersionNumber(sName);
	String sType = StaticFuncs.getFileExtension(sName);

	boolean bExistConnHandle = paramBean.exists("connectionhandle");
	
	String sPage = paramBean.getParameter("page");
	if (sPage != null)
	{
		try
		{
			sPage = sPage.trim();
			Integer.parseInt(sPage);
		}
		catch(Exception e)
		{
			sPage = null;
		}
	}

	String sFwdURL = paramBean.createQueryString(true);
	if (sFwdURL == null || sFwdURL.trim().length() == 0) sFwdURL = "?";
	
			String nameWithoutExt = StaticFuncs.getDocNameForViewerTitle(bExistConnHandle, paramBean);
			if (nameWithoutExt.indexOf("_act") > -1) {
				nameWithoutExt = nameWithoutExt.substring(0, nameWithoutExt.length() - 4);
			}
			
			int jReport = 0;
			String foundFlag = "false";
			String reportName = "";
			String reportLabel = StaticFuncs.getDocNameForViewerTitle(bExistConnHandle, paramBean);
			while (reports[jReport][0] != null && foundFlag == "false") {
				reportName = reports[jReport][0];
				if (reportName.compareTo(nameWithoutExt) == 0) {
					reportLabel = reports[jReport][1];
					foundFlag = "true";
				}
				jReport++;
			}
%>

<HTML>
	<HEAD>
		<%-- SET THE PAGE ENCODING --%>
		<meta http-equiv="Content-Type" content="text/html; charset=unicode">
		<meta http-equiv="Pragma" content="no-cache">
		<meta http-equiv="Cache-Control" content="no-cache">
		<meta http-equiv="Expires" content="-1">

		<TITLE>
			<%=reportLabel%>
		</TITLE>

		<SCRIPT LANGUAGE="JavaScript" SRC='../js/encoder.js'></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/viewframeset.js'></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/cookie.js'></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/viewframesetfuncs.js'></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/browsertype.js'></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/viewer.js'></SCRIPT>

	</HEAD>

	<SCRIPT>
		var sConnectionHandle = (<%= bExistConnHandle %>) ? "<%= StaticFuncs.jsEncode(paramBean.getParameter("connectionhandle")) %>" : null;
		var sSearchable = "<bean:message key="TXT_SEARCHABLE"/>";
		var sRepField = "<bean:message key="TXT_REP_FIELD"/>";
		var sRepValue = "<bean:message key="TXT_REP_VALUE"/>";
		var sRepDisplay = "<bean:message key="TXT_REP_DISPLAY"/>";
		var sTTRepField = "<bean:message key="TT_REP_FIELD"/>";
		var sTTRepValue = "<bean:message key="TT_REP_VALUE"/>";
		var sTTRepDisplay = "<bean:message key="TT_REP_DISPLAY"/>";
        //used to store whether internal or external hyperlink has been clicked. set in handleLinkClick ().
        var bIsLinkInternal = false;

		var sID = (<%= paramBean.exists("id") %>) ? "<%= StaticFuncs.jsEncode(paramBean.getParameter("id")) %>" : null;
		var sServerURL = "<%= StaticFuncs.jsEncode(sServerURL) %>";
		var sVolume = "<%= StaticFuncs.jsEncode(sVolume) %>";
		var g_objectURL = "<%= StaticFuncs.jsEncode(sFwdURL) %>";
		var g_userName = "<%= StaticFuncs.jsEncode(sLoginID) %>";
		var g_currentPageNumber = (<%= (sPage == null) %>) ? null : "<%= StaticFuncs.jsEncode(sPage) %>";

		var str = "";
		var g_platform = navigator.platform;
		var g_browserVersion = parseFloat(window.navigator.appVersion);
		var g_widthCheck = window.innerWidth;
		var g_heightCheck = window.innerHeight;
		var g_curURL = window.document.location.href;
		var g_stopRefresh = true;
		var g_clickActionRefresh = true;
		var isNav4 = (document.layers) ? true : false;

		// The resize handler should be set only for Netscape on MacOS.
		// This because when the browser is resized the event is only caught here, not in the
		// toolbar or in the report frame.
		if (isNav4 && g_platform.indexOf("Mac") != -1)
		{
			window.onResize = resizeFix;
		}

		// Fix to allow Navigation within a parent frame in Netscape 4
		if (isNav4)
		{
			if (parent.setActuateMainFrameURL)
				parent.setActuateMainFrameURL(window.document.location.pathname);
		}

		// ViewFrameset&CheckPermission is forced not to be cached,
		// so the resize problem would occur for this particular URL.
		// We need to replace the window with a URL without CheckPermission.
		if( isNav4 )
		{
			var pos = g_curURL.lastIndexOf("CheckPermission");
			if( pos != -1 )
			{
				var newURL = g_curURL.replace(/&CheckPermission/i, "");
				window.location.replace( newURL );
			}
		}

/////////////////////////////////////////////////////////////////////////////////////////////////////
//							 Global variables
/////////////////////////////////////////////////////////////////////////////////////////////////////

		// This variable will be used by methods in different frames to check if they are in the view frameset.
		var g_inViewFrameset = true;
		var g_commandName = "CommandName";
		var g_beforeHistoryLength = window.history.length;
		var tocOpen = false;
		var g_searchOpen	= false;
		var g_searchResults = false;
		var g_searchInitiated = false;

		// URL for different frames
		var g_toolbarFrameURL  = "";
		var g_reportFrameURL   = "";
		var g_searchFrameURL   = "";
		var g_tocFrameURL      = "";
		var g_searchTBFrameURL = "";

		// Global flags that synchronize among frames
		var g_inSearchRequestForm = false;
		var g_bReportFrameLoaded  = false;
		var g_bToolBarFrameLoaded = false;
		var g_bToolbarPageNumberSet = false;
		var g_bSearchFrameLoaded  = false;
		var g_bTocFrameLoaded  = false;

		// Global values used for the search operations
		var g_amountSearchHitsPerPage = 20;

		// The window name used in storing the location store object
		var g_windowName;

		// No special characters in location store object name.
		var escapedUserName = encode(g_userName);
		escapedUserName = escapedUserName.replace(/[^\w]/g, "pt");

		// For MSIE, use a fixed name for the cookie. Storing the unique cookie name
		// (see NS specific code below) in the parent.name will run into problems with
		// embedded frameset architecture. Each browser window open will have its own
		// cookie alive for the duration of the browser session.

		if (!isNav4)
		{
			g_windowName = escapedUserName + "_LocationStore";
		}

		// For Netscape since browser windows open at the same time overwrite cookies
		// with the same name, we try to find a unique name for the cookie, and store
		// it as the window name.

		if (isNav4)
		{
			g_windowName = parent.name;

			if( g_windowName == null || g_windowName == "" || (g_windowName.indexOf(escapedUserName + "_LocationStore_") == -1))
			{

				var currentDate = new Date();
				var unique_num = (Math.abs(currentDate.getTime()));
				g_windowName = escapedUserName + "_LocationStore_" + unique_num.toString();
				parent.name = g_windowName;
			}
		}

		// The location store object
		var g_locationStoreObject = new LocationStore(g_windowName);

		// The action that resulted in this frameset loading
		var g_loadAction = "UNKNOWN";

////////////////////////////////////////////////////////////////////////////////////////////////////////////
//Location store - get the action that caused this frameset to load. If it was an external
//search hyperlink, then follow the page number set by the web agent via the template variable.
//Otherwise, find out what page was last viewed in that report for the current browser session.

		if (<%= !paramBean.exists("page") %>)
		{
			if ((g_curURL.indexOf("?Search") == -1) && (g_commandName != "searchReport"))
			{
				if (g_locationStoreObject.getAction() != "EHL_CLICK")
				{
					var index = g_locationStoreObject.findAssociation(g_objectURL);
					if (index != -1)
					{
						//g_currentPageNumber = g_locationStoreObject.getAssociationPage(index);
					}
				}
			}
		}

		// IF 'page' IS NOT SPECIFIED, HARDCODE 'page' TO '1'
		if (!g_currentPageNumber)
		{
			g_currentPageNumber = "1";
		}

		////////////////////////////////////////////////////////////////////////////////////////
		//Scaling factor stuff
		////////////////////////////////////////////////////////////////////////////////////////

		//ScalingFactor - Read from the URL first. If it exists, read it
		//from there and set the cookie value, and pass it on along with
		//the ?ViewPage URL. If it doesn't exist in the URL, use the one
		//stored in the cookie.

		var scalingFactorValue = "";
		var writeScalingFactorToCookie = false;

		<% if(arrScalingFactor != null && arrScalingFactor.length > 0){ %>
			scalingFactorValue = "<%= arrScalingFactor[arrScalingFactor.length-1] %>";
			writeScalingFactorToCookie = true;
		<% }else{ 
			String sScalingFactor = (cookieBean.getValue("scalingFactor"));
			if(sScalingFactor == null)
			{
				sScalingFactor = "100";
		%>
				weiteScalingFactorToCookie = true;
		<%
			}
		%>
			scalingFactorValue = <%= sScalingFactor %>;
		<% } %>

		if ( scalingFactorValue == "" )
		{
			scalingFactorValue = "100";
			writeScalingFactorToCookie = true;
		}

		if ( writeScalingFactorToCookie )
		{
			var nextYear = new Date();
			nextYear.setFullYear(nextYear.getFullYear() + 1);
			var expirationDate = nextYear.toGMTString();
			writeCookie("scalingFactor", scalingFactorValue, expirationDate, "/");
		}


		///////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		// Building the frameset
		///////////////////////////////////////////////////////////////////////////////////////////////////////////////////

		g_reportFrameURL = "../servlet/ViewPage" +  replaceDuplicateParams(replaceDuplicateParams(replaceDuplicateParams(g_objectURL , "format", "DHTML") , "page" , g_currentPageNumber ) , "scalingfactor" , scalingFactorValue );
		g_reportFrameURL = removeParams(g_reportFrameURL, "range");

		g_toolbarFrameURL = "../viewer/viewnavigation.jsp" +  replaceDuplicateParams(g_objectURL, "page", g_currentPageNumber);

		g_tocFrameURL = "../viewer/viewtoc.jsp" + replaceDuplicateParams(replaceDuplicateParams(replaceDuplicateParams(g_objectURL , "format", "XMLDisplay" ) , "componentid", "0" ) , "depth", "1" );

		g_searchFrameURL = "../viewer/requestsearch.jsp" + g_objectURL ;

		g_searchTBFrameURL = "../viewer/searchtoolbar.jsp?serverURL=<%= StaticFuncs.encode(sServerURL) %>&volume=<%= StaticFuncs.encode(sVolume) %>";

		// Frameset structure
		<%--  Boolean.valueOf Returns a Boolean with a value represented by the specified String.
			  The Boolean returned represents the value true if the string
			  argument is not null and is equal, ignoring case, to the string "true". --%>
		<% if(arrShowTOC != null && arrShowTOC.length > 0){ %>
			tocOpen = <%= Boolean.valueOf(arrShowTOC[arrShowTOC.length-1]).booleanValue() %>;
		<% }else{ %>
			tocOpen      = (getValueFromUrl("&ShowTOC=",    location.href) == "TRUE") ? true : false;
		<% } %>
		<% if(arrShowSearch != null && arrShowSearch.length > 0){ %>
			g_searchOpen = <%= Boolean.valueOf(arrShowSearch[arrShowSearch.length-1]).booleanValue() %>;
		<% }else{ %>
			g_searchOpen = (getValueFromUrl("&ShowSearch=", location.href) == "TRUE") ? true : false;
		<% } %>


		str += "<HTML>";

		// For Netscape
		if ( isNav4 )
		{

			//toolbar size needs to be increased for Netscape on SunOS
			if ( g_platform.indexOf("SunOS") == -1 )
			{
				str += "<FRAMESET NAME='mainframeset' ROWS='34, *' >";
			}
			else
			{
				str += "<FRAMESET NAME='mainframeset' ROWS='50, *' >";
			}

			str += "<FRAME NAME='toolbarframe' SRC='" + g_toolbarFrameURL + "' SCROLLING=no NORESIZE >";

			if ( tocOpen )
			{
				str += "<FRAMESET NAME='reportframeset' COLS='245,*' >";
					str += "<FRAME NAME='tocframe' SRC='blanknav.html' SCROLLING=auto>";
					str += "<FRAME NAME='reportframe' SRC='" + g_reportFrameURL + "' >";
				str += "</FRAMESET>";
			}
			else if ( g_searchOpen )
			{
				str += "<FRAMESET NAME='reportframeset' COLS='350,*'>";
		    		str += "<FRAMESET NAME='searchtoolbarframeset' ROWS='34,*' BORDER=0 FRAMEBORDER='no'>";
			    		str += "<FRAME NAME='searchtoolbar' SRC='blanknav.html' SCROLLING=no BORDER=0 FRAMEBORDER='no'>";
						str += "<FRAME NAME='searchframe' SRC='blanknav.html' SCROLLING=auto BORDER=0 FRAMEBORDER='no'>";
					str += "</FRAMESET>";
					str += "<FRAME NAME='reportframe' SRC='" + g_reportFrameURL + "' >";
				str += "</FRAMESET>";
			}
			else
			{
	    		str += "<FRAME NAME='reportframe' SRC='" + g_reportFrameURL + "' >";
			}
    		str += "</FRAMESET>";
		}
		else
		{
			if (g_browserType.cannotDynamicallyAdjustFrameset)
			{
				var dummyPage = "SRC='blanknav.html'";
				if (g_browserType.replaceFrameBreaksHistoryList)
					dummyPage = "";
				var outputName = "<%=sOutputName%>";
				var fileType = "<%=sType%>";
				if ((outputName.indexOf("_act") > -1) || (fileType == "roi") || (outputName.indexOf("Lookup") > -1)) {
					str += "<FRAMESET NAME='mainframeset' FRAMEBORDER='no' BORDER=0 ROWS='60, *' >";
				} else {
					str += "<FRAMESET NAME='mainframeset' FRAMEBORDER='no' BORDER=0 ROWS='35, *' >";
				}

					str += "<FRAME NAME='toolbarframe' SRC='" + g_toolbarFrameURL + "' BORDER=0 FRAMEBORDER='no' SCROLLING=no NORESIZE >";

				if ( tocOpen )
				{
					str += "<FRAMESET NAME='reportframeset' COLS='245,*' >";
						str += "<FRAME NAME='tocframe' " + dummyPage + " SCROLLING=auto>";
						str += "<FRAME NAME='reportframe' " + dummyPage + ">";
					str += "</FRAMESET>";
				}
				else if ( g_searchOpen )
				{
					str += "<FRAMESET NAME='reportframeset' COLS='350,*'>";
			    		str += "<FRAMESET NAME='searchtoolbarframeset' ROWS='34,*' BORDER=0 FRAMEBORDER='no'>";
				    		str += "<FRAME NAME='searchtoolbar' " + dummyPage + " SCROLLING=no BORDER=0 FRAMEBORDER='no'>";
							str += "<FRAME NAME='searchframe' " + dummyPage + " SCROLLING=auto BORDER=0 FRAMEBORDER='no'>";
						str += "</FRAMESET>";
						str += "<FRAME NAME='reportframe' " + dummyPage + ">";
					str += "</FRAMESET>";
				}
				else
				{
		    		str += "<FRAME NAME='reportframe' " + dummyPage + ">";
				}
				str += "</FRAMESET>";
			}

			else
			{
				// Need IDs for the framesets and the frames, so that scripts running MSIE on MacOS can refer to the different frames.
				// For MSIE on Windows the NAME is good enough.
				var outputName = "<%=sOutputName%>";
				var fileType = "<%=sType%>";
				if ((outputName.indexOf("_act") > -1) || (fileType == "roi") || (outputName.indexOf("Lookup") > -1)) {
					str += "<FRAMESET NAME='mainframeset' ID='mainframeset' FRAMEBORDER='no' BORDER=0 ROWS='60, *'>";
				} else {
					str += "<FRAMESET NAME='mainframeset' ID='mainframeset' FRAMEBORDER='no' BORDER=0 ROWS='35, *'>";
				}
					str += "<FRAME NAME='toolbarframe' ID='toolbarframe' SRC='" + g_toolbarFrameURL + "' BORDER=0 SCROLLING=no FRAMEBORDER='no' NORESIZE >";

				if (tocOpen && g_searchOpen)
				{
					str += "<FRAMESET NAME='reportframeset' ID='reportframeset' COLS='245,*'>";
				}
				else if (g_searchOpen)
				{
					str += "<FRAMESET NAME='reportframeset' ID='reportframeset' COLS='350,*'>";
				}
				else
				{
					str += "<FRAMESET NAME='reportframeset' ID='reportframeset' COLS='"+(tocOpen ? "245,*" : "0,*")+"'>";
				}
						str += "<FRAMESET NAME='tocAndSearch' ID='tocAndSearch' ROWS='"+(tocOpen ? "*,0" : "0,*")+"' BORDER=0 FRAMEBORDER='no'>";
							str += "<FRAME NAME='tocframe' ID='tocframe' SRC='"+(tocOpen ? g_tocFrameURL : "blanknav.html")+"' SCROLLING=auto BORDER=0 FRAMEBORDER='no'>";
							str += "<FRAMESET NAME='searchtoolbarframeset' ID='searchtoolbarframeset' ROWS='28,*' BORDER=0 FRAMEBORDER='no'>";
					    		str += "<FRAME NAME='searchtoolbar' ID='searchtoolbar' SRC='"+(g_searchOpen ? g_searchTBFrameURL: "blanknav.html")+"' SCROLLING=no BORDER=0 FRAMEBORDER='no'>";
								str += "<FRAME NAME='searchframe' ID='searchframe' SRC='"+(g_searchOpen ? g_searchFrameURL : "blanknav.html")+"' SCROLLING=auto BORDER=0 FRAMEBORDER='no' NORESIZE>";
							str += "</FRAMESET>";
						str += "</FRAMESET>";
						str += "<FRAME NAME='reportframe' ID='reportframe' SRC='blanknav.html'>";
					str += "</FRAMESET>";

			}
		}

		str += "</HTML>";

		document.open();
		document.write( str );
		document.close();
		focus();

	</SCRIPT>
</HTML>
