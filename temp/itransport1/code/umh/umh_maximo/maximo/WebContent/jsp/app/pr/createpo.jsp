<!-- begin jsp\app\pr\creatpo.jsp   -->
<%--
*********************************************************************************************************
Name: creatpo.jsp

Create PO Form.
Copyright 2000-2003 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pr.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="createposet" parentmbo="rec" relationship="POFROMPRINPUT" classname="psdi.jsp.beans.MboSetBean" />


<psdi:handlerequest classname="psdi.jsp.app.pr.CreatePOHandler" />


<html>
<head>
<title>MAXIMO - Purchase Requisitions - Create PO</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Create PO" />
<%@ include file="../../common/system/menubar.jsp" %>
<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>Enter a Purchase Order Number or generate one by selecting&nbsp;<b>Autonumber</b>.</li>
			<li>Select &nbsp;<B>OK</b> to create the Purchase Order.</li>
			</td>
		</tr>
	</table>	
</psdi:helpgrid>

<form name="mainForm" method="post" action="createpo.jsp">
<psdi:table id="createpo_table1"
	mbosetid="createposet"
	rowsperpage="20"
	form="mainForm">

		<psdi:tablebody norowmsg="No rows found.">
		  <psdi:columntextinput  description="PO" 		mboattribute="ponum" size="10" sortable="false"  align="center" width="80"/>
		  <psdi:columntextinput  description="Description" 	mboattribute="description" size="169" sortable="false"  align="center" width="900"/>
		</psdi:tablebody>


	<psdi:grid id="buttongrid3" buttons="3" buttonwidth="100,80,80" form="mainForm">
		<psdi:button text="Autonumber" name="autonumber" />
		<psdi:button text="OK" name="ok" default="true" />
		<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:table>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\pr\creatpo.jsp   -->