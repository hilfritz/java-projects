<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

	
	Description:
		included with <template:put name="sidebar"
		render side bar component		
		
	Accessed URL parameters:
		none	
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="org.apache.struts.util.RequestUtils, 
	org.apache.struts.action.Action, com.actuate.reportcast.utils.StaticFuncs" %>
<%@ page errorPage="/error.jsp" %>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/actabpanel" prefix="ui" %>

<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>


<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean"
	scope="session"/>
<jsp:useBean id="AcBrowserSettings" class="com.actuate.reportcast.dstruct.JsprcBrowserSettings"
	scope="session"/>

<%
	String TTIP_SHORTCUT_TO_arg0 = RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "SBAR_PERSONAL_CHANNEL",  null);
	String selectedChannel = StaticFuncs.fixUTF8(request.getParameter("__channel"));
 %>

 
<table border="0" height="100%" cellspacing="0" cellpadding="0" background="/actuate/default/images/hp_img2.jpg">
<!-- Content Begin --> 
<TR>	  
<TD WIDTH="149" BGCOLOR="#EDEDED" VALIGN="TOP"><IMG SRC="/actuate/default/images/img_space.gif" HEIGHT="5" WIDTH="149"></TD>
<TD HEIGHT="400" WIDTH="5" VALIGN="top" BGCOLOR="#999999"><IMG SRC="/actuate/default/images/img_space.gif" WIDTH="5" HEIGHT="400" BORDER="0"></TD>
<TD WIDTH="5" BGCOLOR="white" VALIGN="TOP"><IMG SRC="/actuate/default/images/img_space.gif" HEIGHT="5" WIDTH="5"></TD>
<TD COLSPAN="2" VALIGN="top">
</TR>
<TABLE border="0" cellspacing="0" cellpadding="0">
<td width="154" height="2" bgcolor="#999999" valign="top"></td>
</TABLE>
<!-- Content End -->