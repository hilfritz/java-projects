<!-- begin jsp\app\pr\updequip.jsp   -->
<%-- 
*********************************************************************************************************
Name: viewhist.jsp

View Status History Form.
This page is used to provide a list of status changes for Purchase Requisitions.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pr.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
		 
<%@ include file="../../common/system/header.jsp" %>


<html>
<head>
<title>MAXIMO - Purchase Requisitions - Move/Modify Equipment </title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>   
 
<body>
<psdi:dialogtitle title="Move/Modify Equipment" /> 
<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="main.jsp">

</form>
		
</body>     
</html>      
 
<%@ include file="../../common/system/footer.jsp" %>		
<!-- end jsp\app\pr\updequip.jsp   -->