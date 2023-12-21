<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>


<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-template" prefix="template" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

<HTML>

	<HEAD>

		<TITLE>
			<template:get name="title" flush="true"/>	
		</TITLE>

		<META http-equiv="Content-Type" content="text/html; charset=unicode">
		<META http-equiv="Pragma" content="no-cache">
		<META http-equiv="Cache-Control" content="no-cache">
		<META http-equiv="Expires" content="-1">

		<logic:equal name="userinfobean" property="userAgent.NS4" value="false">
			<LINK href="<html:rewrite page="/css/allstyles.css"/>" type="text/css" rel="stylesheet">
		</logic:equal>
		<logic:equal name="userinfobean" property="userAgent.NS4" value="true">
			<LINK href="<html:rewrite page="/css/allstylesns4.css"/>" type="text/css" rel="stylesheet">
		</logic:equal>	

		<SCRIPT language="javascript" src="<html:rewrite page="/js/allscripts.js"/>"></SCRIPT>
		<SCRIPT language="javascript" src="<html:rewrite page="/js/browsertype.js"/>"></SCRIPT>
		<SCRIPT language="javascript" src="<html:rewrite page="/js/query.js"/>"></SCRIPT>
		<SCRIPT language="javascript" src="<html:rewrite page="/js/strutscommon.js"/>"></SCRIPT>
		<SCRIPT language="javascript" src="<html:rewrite page="/js/encoder.js"/>"></SCRIPT>
		<SCRIPT language="javascript" src="<html:rewrite page="/js/cookie.js"/>"></SCRIPT>
		<SCRIPT>
			initializeSE('<html:rewrite page="/login.do"/>');
		</SCRIPT>

	</HEAD>

	<BODY bgcolor="#ffffff" style="margin: 5">

		<template:get name="banner" flush="true"/>
		
		<TABLE height="89%" cellSpacing="0" cellPadding="0" width="100%" border="0">
			<TR height="100%">
				<TD valign="top">
					<template:get name="content" flush="true"/>
				</TD>
			</TR>
		</TABLE>	

	</BODY>

</HTML>

<logic:present name="javaScriptCommands">
	<%= request.getAttribute("javaScriptCommands") %>
</logic:present>
