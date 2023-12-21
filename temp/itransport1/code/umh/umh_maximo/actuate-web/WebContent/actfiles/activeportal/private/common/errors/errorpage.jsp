<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description: Displays the error detail.
	
--%>

<%@ page language="java" %>
<%@ page contentType="text/html;charset=utf-8" %>
<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-template" prefix="template" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>


<template:insert template="/private/templates/simpletemplate.jsp">
	<template:put name="content" content="/private/common/errors/error.jsp" />
</template:insert>

