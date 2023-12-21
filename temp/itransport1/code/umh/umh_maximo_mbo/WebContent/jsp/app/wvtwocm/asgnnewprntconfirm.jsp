<!-- begin jsp\app\wotrack\asgnnewprntconfirm.jsp -->

<%--
*************************************************************************************
Name: asgnnewprntconfirm.jsp

This page displays confirmation/errors after the assigns a new parent for a set of Work Orders.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.wotrack.AsgnNewPrntHandler" />

<html>
<head>
	<title>MAXIMO - Work Order Tracking - Assign to a New Parent Confirmation</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Assign to a New Parent Confirmation" />
<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="asgnnewprntconfirm.jsp">
<psdi:grid id="grid1" left="16" border="true" colwidths="980">
	<table>
		<tr>
			<td width="10%">&nbsp;</td>
			<td><%=AsgnNewPrntHandler.getErrors(pageContext)%></td>
		</tr>
	</table>

<psdi:grid id="Tblbuttons1" buttons="1" colwidths="965" vspacing="10" form="mainForm" >
	<psdi:button text="OK" name="apconfirmok" />
</psdi:grid>
</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\wotrack\asgnnewprntconfirm.jsp -->
