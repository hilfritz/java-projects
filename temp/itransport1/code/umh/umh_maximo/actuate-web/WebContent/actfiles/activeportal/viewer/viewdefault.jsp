<%--
	@author 	Actuate Corporation
				Copyright (C) 2003 Actuate Corporation. All rights reserved.
	@version	1.0
--%>

<%-- PREPROCESSING SECTION --%>
<%@ page contentType="text/html; charset=utf-8" %>

<%-- GATHER AUTHENTICATION CREDENTIALS AT THE TOP OF ALL LEVEL 0 PAGES --%>
<%@ include file="/authenticate.jsp" %>
<% if (sAuthID == null) return; %>

<%-- DECLARE ANY RESOURCE BUNDLES USED IN THIS PAGE --%>
<%@ taglib uri="/i18n" prefix="i18n"%>
<%@ taglib uri="/common" prefix="common" %>
<%@ taglib uri="/users" prefix="users" %>

<%
	String sFormat = null;
	String sViewDefault = StaticFuncs.resolveURL(request, "/servlet/ViewPage");

	String sFwdURL = paramBean.createQueryString(true);

%>
<SCRIPT>
	var g_objectURL = "<%= sFwdURL %>";
</SCRIPT>

<head>
</head>
<%--
<users:selectUsers id="suSelectUsersID" authID="<%= sAuthID %>" volume="<%= sVolume %>" serverURL="<%= sServerURL %>" locale="<%= acLocale %>" timeZone="<%= tzTimeZone %>">
	<common:stringList name="ResultDef">
		<common:string value="ViewPreference"/>
	</common:stringList>
	<common:stringList name="NameList">
		<common:string value="<%=sLoginID%>" />
	</common:stringList>
</users:selectUsers>
--%>
<%-- ERROR HANDLING INCASE AN ERROR OCCURS --%>
<%--
	if (errorSelectUsers != null)
	{
		errorSelectUsers.setProperty("clienterrsource", "Custom JSP Tag");
		errorSelectUsers.setProperty("clientrequest", "selectUsers");
		errorSelectUsers.setProperty("item", sLoginID);
		errorSelectUsers.setProperty("operation", "SELECT USERS");
		ErrorObject eo = errorSelectUsers;
%>
	<script src="../js/help.js"></script>
	<%@ include file="/errors/detail.jsp" %>
<%
		return;
} --%>
<%-- 
<common:iterator content="suSelectUsersID" type="com.actuate.reportcast.dstruct.User" name="userProp">
<%
    sFormat = userProp.getViewPref();
%>
</common:iterator>
--%>
<%
	sFormat = "dhtml";
	if( sFormat != null && !(sFormat.equalsIgnoreCase("default") || sFormat.equalsIgnoreCase("dhtml")) )
	{
		response.sendRedirect(sViewDefault + sFwdURL + "&format=" + sFormat);
		return;
	}
	else
	{%>
		<jsp:forward page="viewframeset.jsp">
		<jsp:param name="format" value="dhtml"/>
		</jsp:forward>
	<%
	}
%>