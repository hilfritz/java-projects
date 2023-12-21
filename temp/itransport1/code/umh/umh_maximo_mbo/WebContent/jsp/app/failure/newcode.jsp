<!-- begin jsp\app\failure\newcode.jsp.   -->
<%-- 
*********************************************************************************************************
Name: newcode.jsp

Failure Code's new code message page.
This page is used to 

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.failure.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<html>

<head>
<title>MAXIMO - Failure Codes - New Code Message</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>

<body>
<psdi:dialogtitle title="New Code Message" /> 
<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="newcode.jsp">

<psdi:grid id="grid1" left="14" border="true" height="75" colwidths="970">
	<psdi:grid id="grid1" colwidths="400,455" form="mainForm" gridpadding="1" left="15">
			<psdi:label text="Would you like to be notified when a failure code is used for the first time?"	gridrow="2" gridcol="1" adjtop="-5"/>	
	</psdi:grid>
	
	<psdi:grid id="grid2" buttons="2" form="mainForm" left="0" top="25" colwidths="970" > 
		<psdi:button text="Yes" name="yes" default="true" />
	 	<psdi:button text="No" name="no" />
	</psdi:grid>

</psdi:grid>




</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>


<!-- end jsp\app\failure\newcode.jsp.   -->