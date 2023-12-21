<!-- begin jsp\app\wotrack\failurecodes.jsp. -->

<%--
*********************************************************************************************************
Name: failurecodes.jsp

Page to display failure codes (problem, cause, remedy, etc.)

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="failurecodes" mboname="FAILURELIST" classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.wotrack.FailureCodesHandler" />

<html>

<head>
<title>MAXIMO - Work Order Tracking - Select Failure Codes</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%
	failurecodes.next();
	String tabtitle = "Select " + failurecodes.getString("type") + " Code";
	String codetype = failurecodes.getString("type");
%>

<psdi:dialogtitle title="<%=tabtitle%>" />
<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="failurecodes.jsp">



<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				<li>Select a Failure Code by clicking anywhere in the row.</li>
				<li>Click the <b>Select</b> button to select the highlighted row and move down to the next level of the failure hierarchy.</li>
				 <li>Click the <b>Select and Return</b> button to select the highlighted row and return without continuing down the hierarchy.</li>
				 <li>Click <b>Cancel</b> to return to the original page with no selections.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>
<br>

	<span id="name" class="startcenterwelcome">&nbsp&nbsp&nbsp&nbsp<%=tabtitle%></span>

	<psdi:table id="failure_codes"
		mbosetid="failurecodes"
		parentmbo="rec"
		relationship=""
		rowsperpage="6"
		form="mainForm">

		<psdi:tablebody norowmsg="No codes found." enablefilter="open">
				<psdi:columndefinition description="Code" 			dataattribute="failurecode"  width="75"/>
				<psdi:columndefinition description="Type" 			dataattribute="type"/>
				<psdi:columndefinition description="Description" 	dataattribute="failurecode.description" sortable="false"/>
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="3" buttonwidth="80,120,80"  form="mainForm" >
			<psdi:button name="select" text="Select" />
			<psdi:button name="return" text="Select and Return" />
			<psdi:button name="close" text="Close" />
		</psdi:grid>

	</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\wotrack\failurecodes.jsp. -->
