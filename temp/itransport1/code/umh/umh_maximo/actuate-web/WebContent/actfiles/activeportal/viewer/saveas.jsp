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

<%-- DECLARE ANY RESOURCE BUNDLES USED IN THIS PAGE --%>
<%@ taglib uri="/i18n" prefix="i18n" %>
<%@ taglib uri="/viewer" prefix="viewer" %>
<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-template" prefix="template" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

<%@ page import="com.actuate.reportcast.utils.StaticFuncs" %>
<%@ page errorPage="../errors/error.jsp"%>

<%-- DECLARE ANY RESOURCE BUNDLES USED IN THIS PAGE --%>
<i18n:bundle baseName="com.actuate.reportcast.resources.rc.Viewer" id="bdlViewer"  locale="<%= lLocale %>"/>
<% StaticFuncs.encodePageAsUTF8(response); %> <%-- RESTORE PAGE CONTENT TO UNICODE/UTF8 --%>

<%

	String sId = paramBean.getParameter("id");
	String sName = paramBean.getParameter("name");
	boolean bExistConnHandle = paramBean.exists("connectionhandle");
	String sConnectionHandle = paramBean.getParameter("connectionhandle");

	String sVersionId = StaticFuncs.getVersionFromFilename(sName);
	sName = StaticFuncs.stripVersionNumber(sName);
	String sType = StaticFuncs.getFileExtension(sName);

	String sFormat = paramBean.getParameter("format");
	String sPage = paramBean.getParameter("page");

	try
	{
		Integer.parseInt(sPage.trim());
	}
	catch(Exception e)
	{
		sPage = "1";
	}


	String sFwdURL = paramBean.createQueryString(true);



	String sTotalPages = paramBean.getParameter("pagecount");
	String sCalledFrom = paramBean.getParameter("calledfrom");
	
	String sTitle = StaticFuncs.getDocNameForViewerTitle(bExistConnHandle, paramBean);
%>

<script src="../js/viewer.js"></script>
<%
	if (sCalledFrom == null || !sCalledFrom.equalsIgnoreCase("nav"))
	{
		//need to get the total no. of pages if this page is called directly
%>

		<viewer:getPageCount authID="<%=sAuthID%>" volume="<%=sVolume%>" serverURL="<%=sServerURL%>" locale="<%= acLocale %>"
			connectionHandle="<%=sConnectionHandle%>" id="<%=sId%>" name="<%=sName%>" type="<%=sType%>" version="<%=sVersionId%>" />
			<%-- ERROR HANDLING INCASE AN ERROR OCCURS --%>
		<%
			if (errorPageCount != null)
			{
				String sItem = (sId != null)? sId : ((sName != null)? sName: "");
				errorPageCount.setProperty("clienterrsource", "Custom JSP Tag");
				errorPageCount.setProperty("clientrequest", "getPageCount");
				errorPageCount.setProperty("item", sItem);
				errorPageCount.setProperty("operation", "RETRIEVE PAGE COUNT");
				ErrorObject eo = errorPageCount;
		%>
			<script src="../js/help.js"></script>
			<%@ include file="/errors/detail.jsp" %>
		<%
				return;
			}
		sTotalPages = "" + pageCount;
	}
%>



<HTML>
<head>
		<%-- SET THE PAGE ENCODING --%>
		<meta http-equiv="Content-Type" content="text/html; charset=unicode">
		<meta http-equiv="Pragma" content="no-cache">
		<meta http-equiv="Cache-Control" content="no-cache">
		<meta http-equiv="Expires" content="-1">
		<title><%= bdlViewer.getString("TXT_TITLE") %> - <%=sTitle%></title>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/encoder.js'></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/saveas.js'></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/browsertype.js'></SCRIPT>
		<SCRIPT LANGUAGE="JavaScript" SRC='../js/cookie.js'></SCRIPT>

		<logic:equal name="userinfobean" property="userAgent.IE" value="true">
			<link rel="stylesheet" type="text/css" href="../css/allstyles.css">
		</logic:equal>
		<logic:equal name="userinfobean" property="userAgent.NS4" value="true">
			<link rel="stylesheet" type="text/css" href="../css/allstylesns4.css">
		</logic:equal>	

		<SCRIPT LANGUAGE="JavaScript">
			ERRMSG_INVALID_PAGE_RANGE = "<%= StaticFuncs.jsEncode(bdlViewer.getString("ERRMSG_INVALID_PAGE_RANGE")) %>";
			var g_objectURL = "<%= sFwdURL %>";
			var g_Format = "<%= sFormat %>";
			var TotalPages =<%=sTotalPages%>;
			var currentPage = <%=sPage%>;
			var applyURL = "../servlet/ViewPage" + replaceDuplicateParams(replaceDuplicateParams(g_objectURL , "operation", "print") , "page" , currentPage);
			var g_saveAsForm;

			var ns4 = (document.layers)? true:false;

			var g_pageRange	= "";
		</SCRIPT>
</head>
<BODY onLoad="selectCurrent()" style="margin: 0" >

<DIV STYLE="margin-left: 10;">
	<BR>
	<TABLE WIDTH=98% BORDER="0" CELLSPACING="0" CELLPADDING="0">
	<TR  >
		<TD colspan=2 CLASS="title">			
			<bean:message key="TXT_SV_RP_IN_PDF"/>
		</TD>
		<TD width=12 bgcolor=white ROWSPAN=2>
			&nbsp;
		</TD>
	</TR>
	<TR>
		<TD>
			&nbsp;
		</TD>
		<TD>
			<p dir="ltr">
			<BR>
			<STRONG><bean:message key="TXT_PAGE_RANGE" /><br>
			</STRONG><BR>
			<form name='frmSaveasPDF' method='POST'>
			<INPUT name="pageRange" type="radio" value='a' ><bean:message key="RB_ALL" /><BR>
			<INPUT name="pageRange" type="radio" value='c' CHECKED><bean:message key="RB_CUR_PAGE" /><BR>
			<INPUT name="pageRange" type="radio" value='r' ><bean:message key="RB_PAGES" /><INPUT name='CustomRange' value='' onblur='changeRange(0)' onKeyDown='g_saveAsForm = document.forms[0];' size="20"> <br>
			<bean:message key="TXT_ENTER_PG_NOS" />
			</p>
			<bean:message key="TXT_TIP" />
			<BR><BR>
		</TD>
	</TR>
	</TABLE>

</DIV>

<TABLE WIDTH=96.5% BORDER="0" CELLSPACING="0" CELLPADDING="0" STYLE="margin-left: 10;">
<TR CLASS="filterGray" >
	<TD>
		<DIV STYLE="margin-left: 10;">
    		<INPUT type=button value="<bean:message key="BTN_VIEW_PDF" />" class="button" onclick="applyLinkClick(0 , 0)">
    		<INPUT type=button value="<bean:message key="BTN_SAVE_PDF" />" class="button"  onclick="applyLinkClick(1 , 0)">
		</DIV>
	</TD>
</TR>
</TABLE>
</form>
<form name='frmSaveasEXL' method='POST'>

<DIV STYLE="margin-left: 10;">
<TABLE  WIDTH=98% BORDER="0" CELLSPACING="0" CELLPADDING="0">
<TR>
	<TD>
	&nbsp;
	</TD>
</TR>
<TR  >
	<TD COLSPAN=2 CLASS="title">
		<bean:message key="TXT_EXP_REP_EXCEL" />
	</TD>
	<TD width=12 bgcolor=white ROWSPAN=2>
		&nbsp;
	</TD>
</TR>
<TR>
	<TD>
		&nbsp;
	</TD>
	<TD>
		<p dir="ltr">
		<BR>
		<STRONG><bean:message key="TXT_PAGE_RANGE" /><br>
		</STRONG><BR>

		<INPUT name="pageRange" type="radio" value='a' ><bean:message key="RB_ALL" /><BR>
		<INPUT name="pageRange" type="radio" value='c' CHECKED><bean:message key="RB_CUR_PAGE" /><BR>
		<INPUT name="pageRange" type="radio" value='r' ><bean:message key="RB_PAGES" /><INPUT name='CustomRange' value='' onblur='changeRange(1)'  onKeyDown='g_saveAsForm = document.forms[1];' size="20"> <br>
		<bean:message key="TXT_EXL_ENTER_PG_NOS" />

		<P>
			<bean:message key="TXT_TIP1" />
		</P>
		<BR><BR>
	</TD>
</TR>
</TABLE>
</DIV>

<TABLE WIDTH=96.5% BORDER="0" CELLSPACING="0" CELLPADDING="0" STYLE="margin-left: 10;">
<TR CLASS="filterGray" >
	<TD>
		<DIV STYLE="margin-left: 10;">
		<INPUT type=button value="<bean:message key="BTN_EXP_REP" />" class="button" onclick="applyLinkClick(2 , 1)">
		<INPUT type=button value="<bean:message key="BTN_EXP_TAB" />" class="button" onclick="applyLinkClick(3 , 1)">
		</DIV>
	</TD>
</TR>

</TABLE>
<br>

</form>
</BODY>
</HTML>
