<!--beginsp\common\lookup\jobplan.jsp-->
<%--
*************************************************************************************
Name	:	jobplan.jsp

Display a list of all job plans

Copyright 2003 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="jobplan" />

<%
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Job Plan</title>
</head>

<body>

<psdi:dialogtitle title="Select Job Plan" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="jobplan.jsp">

<%@ include file="searchbar.jsp" %>
<psdi:handlerequest classname="psdi.jsp.common.JPFilterHandler"/>

<psdi:grid id="grid3" colwidths="20,25,935" form="mainForm" border="true">
	<psdi:unboundcheckbox label="Show only Job Plans associated with current Work Assets." gridrow="1" gridcol="2" name="USEMBODATA" sacattribute="useMboData" align="left" />
	<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm" top="30">
		<psdi:button text="Refresh" name="submit"/>
	</psdi:grid>
</psdi:grid>	

<psdi:table id="JPookupTbl"
		tabletype="lookup"
		mbosetid="lookup_mboSet"
		scope="session"
		rowsperpage="18"
		form="mainForm" 
		vspacing="15">

	<psdi:tablebody	norowmsg="No job plans found." enablefilter="open">
		<psdi:columndefinition description="Job Plan" 		dataattribute="jpnum" 					width="20%"/>
		<psdi:columndefinition description="Description"	dataattribute="description" 			width="80%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/>
	</psdi:grid>

</psdi:table>
</form>


</body>
</html>



<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\jobplan.jsp-->