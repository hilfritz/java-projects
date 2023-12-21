<%--	
	Actuate Corporation	
	Copyright (C) 2003

	Viewer > Search > Search Result Page
	
--%>
<%@ page contentType="text/html; charset=utf-8" %>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

<%-- GATHER AUTHENTICATION CREDENTIALS AT THE TOP OF ALL LEVEL 0 PAGES --%>
<%@ include file="/authenticate.jsp" %>
<% if (sAuthID == null) return; %>

<%-- DECLARE ANY RESOURCE BUNDLES USED IN THIS PAGE --%>
<% StaticFuncs.encodePageAsUTF8(response); %> <%-- RESTORE PAGE CONTENT TO UNICODE/UTF8 --%>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=unicode">
	<meta http-equiv="Pragma" content="no-cache">
	<meta http-equiv="Cache-Control" content="no-cache">
	<meta http-equiv="Expires" content="-1">
	<style>

		BODY { background-color: #31699C;
			   border-style: solid;
			   border-width: 0px 0px 0px;
			   border-color: black;
			 }

	</style>
	<logic:equal name="userinfobean" property="userAgent.NS4" value="false">
		<LINK href="<html:rewrite page="/css/allstyles.css"/>" type="text/css" rel="stylesheet">
	</logic:equal>
	<logic:equal name="userinfobean" property="userAgent.NS4" value="true">
		<LINK href="<html:rewrite page="/css/allstylesns4.css"/>" type="text/css" rel="stylesheet">
	</logic:equal>	
</head>

<script language="JavaScript" src='../js/browsertype.js'></script>

<script language="JavaScript" >
	var ns4 = (document.layers) ? true : false;

	var buttonsEnabled = false;
	var searchToolbarLoaded = false;

	var g_imageDir = "../images/viewer/";
	var classLinkOff = "LinkOff";
	var classLinkOver = "LinkOver";
	var classLinkDisable = "LinkDisable";

	var str = "";
	var searchHelpURL = eval( 'parent.frames.toolbarframe.g_searchTipURL' );
</script>

<script language="JavaScript" SRC="../js/searchtoolbar.js"></SCRIPT>

<script language="JavaScript" >

	// Use the string to consturct the entire HTML for the toolbar and do a single document.write()
	str += "<BODY marginwidth='0' marginheight='4' topmargin='4' rightmargin='0' link='#6699CC' vlink='#6699CC' onload='STOnLoad()'>";
	str += "<TABLE BORDER=0 CELLSPACING=0 CELLPADDING=0 WIDTH='100%' ALIGN=RIGHT>";
	str += "<TR>";

	if (ns4)
	{
		str += "<TD ALIGN=LEFT>";
		str += "<A HREF='w' style='TEXT-DECORATION: none'>";
		str += "</A>";
		str += "</TD>";
	}
	// New Search button
	str += "<TD NOWRAP ALIGN=LEFT>";
	str += "<B><A Title='<bean:message key="TT_NEW_SEARCH" />' id='newsearchButton' class='LinkDisable' style='TEXT-DECORATION: none' HREF='javascript:clickNewsearch();' onMouseOver='setNewsearch(\"" + classLinkOver + "\");return false;'";
	str += " onMouseOut='setNewsearch(\"" + classLinkOff + "\");return false;'>";
	str += "<bean:message key="BTN_NEW_SEARCH" />";
	str += "</A></B>&nbsp&nbsp";
	str += "</TD>";


	// Search Now Button
	str += "<TD NOWRAP ALIGN=LEFT>";
	str += "<B><A Title='<bean:message key="TT_SEARCH_NOW" />' id='searchnowButton' class='LinkDisable' style='TEXT-DECORATION: none' HREF='javascript:myVoid()' onMouseOver='if (isInRequestMode()) setSearchnow(\"" + classLinkOver + "\"); return false;'";
	str += " onMouseOut='if (isInRequestMode()) setSearchnow(\"" + classLinkOff + "\"); return false;'";
	str += " onClick='if (isInRequestMode()) clickSearchnow(); return false;'>";
	str += "<bean:message key="BTN_SEARCH_NOW" />";
	str += "</A></B>";

	str += "</TD>";

	// Help Button
	str += "<TD NOWRAP ALIGN=RIGHT WIDTH='90%'>";
	str += "<B><A Title='<bean:message key="TT_HELP" />' id='helpButton' class='LinkOff' style='TEXT-DECORATION: none' HREF='javascript:myVoid()' onClick='openNewDefaultWindow(\"" + searchHelpURL + "\", \"blank\"); return false'";
	str += " onMouseOver='setHelp(\"" + classLinkOver + "\");return false;'";
	str += " onMouseOut='setHelp(\"" + classLinkOff + "\");return false;'>";
	str += "<bean:message key="BTN_HELP" />";
	str += "</A></B>";
	str += "</TD>";


	// Exit Button
	str += "<TD NOWRAP ALIGN=RIGHT WIDTH='10%'>";
	str += "<B><A Title='<bean:message key="TT_CLOSE_SEARCH" />' id='closeButton' class='LinkDisable' style='TEXT-DECORATION: none' HREF='javascript:clickClose();' onMouseOver='setClose(\"" + classLinkOver + "\");return false;'";
	str += " onMouseOut='setClose(\"" + classLinkOff + "\");return false;'>";
	str += "<bean:message key="BTN_X" />";
	str += "</A></B>";
	str += "</TD>";

	str += "</TR>";
	str += "</TABLE>";
	str += "</BODY>";

	document.write(str);
</script>

<script>
	forceOnLoad();
</script>

</html>
