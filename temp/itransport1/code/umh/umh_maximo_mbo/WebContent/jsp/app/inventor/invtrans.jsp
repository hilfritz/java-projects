<!-- begin jsp\app\inventor\invtrans.jsp. -->
<%--
*********************************************************************************************************
Name: invtrans.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>
<psdi:usembosetbean scope="sacontext" 	id="MATRECTRANS"  	   			parentmbo="rec"				  orderby="actualdate desc"		relationship="matrectrans"				classname="psdi.jsp.beans.MboSetBean" 		actionset="true"/>
<psdi:usembosetbean scope="sacontext" 	id="MATUSETRANS"  	   			parentmbo="rec"				  orderby="actualdate desc"		relationship="matusetrans"				classname="psdi.jsp.beans.MboSetBean" 		actionset="true"/>
<psdi:usembosetbean scope="sacontext" 	id="INVTRANS"  	   				parentmbo="rec"				  orderby="transdate desc"		relationship="invtrans"					classname="psdi.jsp.beans.MboSetBean" 		actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.inventor.InvTransHandler" />

<html>
<head>
	<title>MAXIMO - Inventory - View Inventory Transactions</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="View Inventory Transactions" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="invtrans.jsp">

			<psdi:tabgroup tabcount="3" id="viewtrans" type="table" param="tabletab" left="15">
					<psdi:tab
						tabid="receipts"
						default="true"
						text="Receipts & Transfers"
						href="invtrans.jsp?tabletab=receipts"/>

					<psdi:tab
						tabid="issues"
						text="Issues & Returns"
						href="invtrans.jsp?tabletab=issues"/>

					<psdi:tab
						tabid="adjustments"
						text="Adjustments"
						href="invtrans.jsp?tabletab=adjustments"/>
			</psdi:tabgroup>

</form>
<psdi:tabbody tabgroup="viewtrans" tabid="receipts" 	include="receipts.jsp" />
<psdi:tabbody tabgroup="viewtrans" tabid="issues" 		include="issues.jsp" />
<psdi:tabbody tabgroup="viewtrans" tabid="adjustments" 	include="adjustments.jsp" />

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\invtrans.jsp. -->