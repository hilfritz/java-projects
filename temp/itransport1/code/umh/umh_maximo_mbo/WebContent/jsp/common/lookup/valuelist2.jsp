<!-- begin jsp\common\lookup\valuelist2.jsp-->

<%--
*************************************************************************************
Name:valuelist.jsp

Displays a valuelist2

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset />


<psdi:handlerequest classname="psdi.jsp.common.Lookup"/>


<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Value</title>
</head>

<body>

<psdi:dialogtitle title="Select Value" height="396" width="580"/> 

<%@ include file="../../common/system/menubarpopup.jsp" %>

<form name="mainForm" method="post">

<br>

<%@ include file="searchbarpopup.jsp" %>

<psdi:table id="lookupTbl" 
		mbosetid="lookup_mboSet"
		tabletype="valuelist"  
		scope="session" 
		rowsperpage="12"
		form="mainForm"
		width="560"
		left="8">

	<psdi:tablebody norowmsg="No values found." enablefilter="open">
		<psdi:columndefinition description="Value" dataattribute="value" width="25%"/>
		<psdi:columndefinition description="Description" dataattribute="valdesc" width="75%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons"  height="200" buttons="1" colwidths="560" left="8">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>


</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\valuelist2.jsp-->
