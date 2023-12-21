<!-- begin jsp\app\buyer\main.jsp. -->

<%-- 
*********************************************************************************************************
Name: main.jsp
		
This page is used to create a new materials requisition in MAXIMO Buyer.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%> 
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<% 
String previousPage = null;
if (session.getAttribute("common.startcenters") == null)
{	
	previousPage = (String)session.getAttribute("currentPage");
}	
if ((Util.isNull(previousPage)) || (previousPage.indexOf("startcenter") != -1))
{
	previousPage = "../../common/startcenters/startcenter.jsp";
} 
session.setAttribute("MXMessage", Resource.getMessage(request, "jspmessages", "drnotinstalled"));
response.sendRedirect(response.encodeRedirectURL(previousPage));
%>

<!-- end jsp\app\buyer\main.jsp. -->