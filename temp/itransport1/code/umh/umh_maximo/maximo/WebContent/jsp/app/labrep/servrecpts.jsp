<!-- begin jsp\app\labrep\servrecpts.jsp.   -->
<%--
*********************************************************************************************************
Name: servrecpts.jsp

Labor Reporting Create Service Receipts page.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.labrep.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.labrep.CreateServRecHandler" />

<% 	 SAContext sc = SAContext.get(request);
	String isSet = (String)sc.getValue("isSet");
 if (isSet.equals("true"))
{

%>
	<psdi:usembosetbean id="virtualset" parentmbo="set" relationship="CREATESERVREC" actionset="true"/>
<%
}
else if (isSet.equals("false"))
{

%>
	<psdi:usembosetbean id="virtualset" parentmbo="rec" relationship="CREATESERVREC" actionset="true"/>
<%
}
%>

<html>

<head>
<title>MAXIMO - Labor Reporting - Create Service Receipts</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Create Service Receipts" />
<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="servrecpts.jsp">

<psdi:grid id="grid1"  border="true" height="130" left="15" vspacing="-10">

      <psdi:grid id="grid4" buttons="2" form="mainForm"	top="100">
             <psdi:button text="OK" name="ok" default="true" clickmessage="Service Receipts Created."/>
             <psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

	<psdi:radiobuttongroup  colwidths="50,150" left="100" gridpadding="10" top="10" id="lines" mbosetid="virtualset" title="Create Service Receipts for:" titlealign="center" form="mainForm"  mboattribute="issummary" >
 		<psdi:radiobutton 	gridrow="1" gridcol="2" value="N" 	text="Individual Lines"/>
 		<psdi:radiobutton 	gridrow="2" gridcol="2" value="Y" 	text="Summarized Lines"/>
     </psdi:radiobuttongroup>

	<psdi:grid id="grid2" colwidths="80,150" form="mainForm" gridpadding="10" left="525"  top="10"	title="Select Service Receipts" titlealign="center">
		<psdi:textinput label="From:"	gridrow="1" gridcol="2"	mboattribute="startdate"		mbosetid="virtualset"		displaytype="DATETIME"     	lookup="datelookup"/>
		<psdi:textinput label="To:"		gridrow="2" gridcol="2"	mboattribute="enddate"		mbosetid="virtualset"		displaytype="DATETIME"		lookup="datelookup"/>
	</psdi:grid>

</psdi:grid>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\labrep\servrecpts.jsp.   -->