<%--	
	Actuate Corporation	
	Copyright (C) 2003
	Simplest template with only Actuate Logo
	No side bar, inlined banner.				

--%>
<%@ page contentType="text/html; charset=utf-8" %>

<%@ taglib uri="/struts-template" prefix="template" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

<HTML>

	<HEAD>

		<TITLE>
			<template:get name="title" flush="true"/>	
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

		<template:get name="head" flush="true"/>

	</HEAD>

	<BODY <template:get name="bodyAttribute" flush="true"/>>
		<template:get name="banner" flush="true"/>
		<template:get name="content" flush="true"/>
	</BODY>

	<jsp:include page="/private/common/closewindow.jsp" flush="true"/>

</HTML>