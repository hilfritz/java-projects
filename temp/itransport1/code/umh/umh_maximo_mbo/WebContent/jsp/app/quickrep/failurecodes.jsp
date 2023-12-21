<!-- begin jsp\app\quickrep\failurecodes.jsp. -->

<%--
*********************************************************************************************************
Name: failurecodesQR.jsp

Page to display failure codes (problem, cause, remedy, etc.)

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="failurecodes" mboname="FAILURELIST" classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.quickrep.FailureCodesHandler" />

<html>

<head>
<title>MAXIMO - Quick Reporting - Select Failure Codes</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

	<%
		failurecodes.next();
		String tabtitle = "Select " + failurecodes.getString("type") + " Code";
	%>

<psdi:dialogtitle title="<%=tabtitle%>" />
<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="failurecodes.jsp">

	<span id="name" class="startcenterwelcome">&nbsp&nbsp&nbsp&nbsp<%=tabtitle%></span>

	<psdi:table id="failure_codes"
		mbosetid="failurecodes"
		parentmbo="rec"
		relationship=""
		rowsperpage="6"
		form="mainForm">

		<psdi:tablebody norowmsg="No codes found." enablefilter="true">
				<psdi:columndefinition description="Code" 			dataattribute="failurecode"  width="75"/>
				<psdi:columndefinition description="Type" 			dataattribute="type"/>
				<psdi:columndefinition description="Description" 	dataattribute="failurecode.description" sortable="false"/>
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="3" buttonwidth="80,120,80"  form="mainForm" >
			<psdi:button name="select" text="Select" />
			<psdi:button name="return" text="Select and Return" />
			<psdi:button name="cancel" text="Close" />
		</psdi:grid>

	</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\quickrep\failurecodes.jsp. -->
