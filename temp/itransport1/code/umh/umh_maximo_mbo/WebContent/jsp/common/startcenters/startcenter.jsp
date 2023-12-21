<!-- begin jsp\common\startcenters\startcenter.jsp -->

<%-- 
*********************************************************************************************************
Name: startcenter.jsp
		
This page displays the Main Menu for users.  It is automatically launched from the login screen.  
It will forward to the appropriate StartCenter Page based on User...

Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.inbox.*, psdi.jsp.common.startcenters.*"%>

<%@ include file="../../common/system/header.jsp" %>

<% Util.refreshSession(pageContext); %>

<!-- The startCenterHandler will forward to Appropriate Start Center Based on User Profile -->
<psdi:handlerequest classname="psdi.jsp.common.startcenters.startCenterHandler" />

<%@ include file="../../common/system/footer.jsp" %>
  
<!-- end jsp\common\startcenters\startcenter.jsp -->