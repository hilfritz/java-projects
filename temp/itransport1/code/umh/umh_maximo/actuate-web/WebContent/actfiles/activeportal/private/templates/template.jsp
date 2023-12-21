<%--	
	This is the template page that will be used by all page in ActivePortal. 
	By changing the layout of this page, all the pages inside the ActivePortal 
	will be changed automatically. 

	@author 	Actuate Corporation
				Copyright (C) 2003 Actuate Corporation. All rights reserved.
--%>
<%@ page contentType="text/html; charset=utf-8" %>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-template" prefix="template" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>
<%@ taglib uri="/struts-html" prefix="html" %>

<HTML>

	<HEAD>

		<TITLE>
			Maximo Business Analysis and Reporting
		</TITLE>

		<META http-equiv="Content-Type" content="text/html; charset=unicode">

		<META http-equiv="Cache-Control" content="no-cache">
		<META http-equiv="Pragma" content="no-cache">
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


	<BODY bgColor="#ffffff" leftMargin="0" topMargin="0">

		<TABLE height="100%" cellSpacing="0" cellPadding="0" width="100%" border="0">
			
			<TR>
				<TD colSpan="3">
					<template:get name="banner" flush="true"/>
				</TD>
			</TR>
			<TR>
				<TD vAlign="top" width="10%" height="100%">
					<template:get name="sidebar" flush="true"/>
				</TD>
				<TD vAlign="top" height="100%">
					<jsp:include page="/private/common/breadcrumb.jsp" flush="true"/>
					<template:get name="content" flush="true"/>
				</TD>
			</TR>

		</TABLE>	

	</BODY>

</HTML>

<jsp:include page="/private/common/errors/error.jsp" flush="true"/>
