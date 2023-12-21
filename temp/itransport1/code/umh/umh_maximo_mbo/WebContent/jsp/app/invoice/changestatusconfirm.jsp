<!-- begin jsp\app\invoice\changestatusconfirm.jsp -->

<%-- 
*********************************************************************************************************
Name: changestatusconfirm.jsp

This page displays confirmation/errors after the user changes the status of a set of records.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invoice.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.purchasing.ChangeStatusHandler" />

<html>
<head>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Change Status Confirmation</title>
</head>

<body>
<psdi:dialogtitle title="Change Status Confirmation" height="380" width="510"/> 

<%@ include file="../../common/system/menubarpopup.jsp" %>

<br>

<form name="mainForm" method="post" action="changestatusconfirm.jsp">

<psdi:grid id="grid1" border="true" colwidths="480">

	<%String  messages =  (String)sac.getValue("csMessage") ;%>
		<psdi:grid id="grid2" colwidths="15,463">
			All statuses have changed successfully, except the following:
			<textarea class="default" id="errortext" cols=62 rows=19><%= messages %></textarea> 
		</psdi:grid>
	<psdi:grid id="Tblbuttons1"  buttons="1" form="mainForm" >
		<psdi:button text="OK" name="csconfirmok" /> 
	</psdi:grid>

</psdi:grid>

</form>

</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\invoice\changestatusconfirm.jsp -->
