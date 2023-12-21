<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description:	
		breadcrumbs and my documents link in the top of content area
		
	Accessed URL parameters:
		none
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="com.actuate.reportcast.utils.StaticFuncs" %>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>

<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

<%-- --------------------------------------------------------------------------
	Expected JavaBeans: breadcrumbs please set in action class
-------------------------------------------------------------------------- --%>
<jsp:useBean id="breadcrumbs" class="java.util.Vector" scope="request"/>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" 	scope="session"/>

<%
	if (breadcrumbs.size() == 0) {
		breadcrumbs.add(new com.actuate.activeportal.beans.LinkBean(request.getContextPath() + "/getfolderitems.do","Home"));		
	}
	String getFolderItemsURL =  "/getfolderitems.do?folder=" + StaticFuncs.encode(userinfobean.getHomefolder());
%>



<TABLE border="0" width="100%" cellspacing="0" cellpadding="0">
	<tr><td>&nbsp;</td></tr>
	<TR>
		<%-- BREAD CRUMB --%>
		<DIV id="breadCrumb">
		
		</DIV>
	</TR>
</TABLE>
