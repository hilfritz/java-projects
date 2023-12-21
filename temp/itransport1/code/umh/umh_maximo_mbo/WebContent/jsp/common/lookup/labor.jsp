<!-- begin jsp\common\lookup\labor.jsp-->
<%--
*************************************************************************************
Name	:	labor.jsp

Display a list of all labor codes

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="labor" />

<psdi:handlerequest classname="psdi.jsp.common.LaborCraftsHandler"/>

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Labor Code</title>
</head>

<body>

<psdi:dialogtitle title="Select Labor Code" /> 

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<%@ include file="searchbar.jsp" %>

<form name="mainForm" method="get">
<% 	String param = request.getParameter("radio");
	if (Util.isNull(param))
	{
		param = "1";
	}

	String checked1 = param.equals("1") ? "Checked" : "";
	String checked2 = param.equals("2") ? "Checked" : "";
	String checked3 = param.equals("3") ? "Checked" : "";
 
	String button1 = "<input type='radio'  style='border:0;'	name='radio' value='1' " + checked1 + ">Show Labor and Crafts";
	String button2 = "<input type='radio'  style='border:0;'	name='radio' value='2' " + checked2 + ">Show Labor Only";
	String button3 = "<input type='radio'  style='border:0;'	name='radio' value='3' " + checked3 + ">Show Crafts Only";
	%>

	<psdi:grid id="grid3" colwidths="50,200,150,150,430" form="mainForm" vspacing="-5" border="true" >
		<psdi:label text="<%= button1 %>" gridrow="1" gridcol="2" style="promptleft" adjtop="-5" />
		<psdi:label text="<%= button2 %>" gridrow="1" gridcol="3" style="promptleft" adjtop="-5"/>
		<psdi:label text="<%= button3 %>" gridrow="1" gridcol="4" style="promptleft" adjtop="-5"/>
		<br>
		<psdi:grid id="Tblbuttons1" buttons="1" vspacing="10" form="mainForm" >
			<psdi:button text="Refresh" name="submit"/>
		</psdi:grid>
	</psdi:grid>

	<br>

<psdi:table id="laborlookupTbl"
		tabletype="lookup"  
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="15"
		vspacing="-5"
		form="mainForm" >

	<psdi:tablebody	norowmsg="No labor codes found."	enablefilter="open">
		<psdi:columndefinition description="Labor Code" dataattribute="laborcode" 	width="15%"/>
		<psdi:columndefinition description="Craft" 		dataattribute="craft" 		width="15%"/>
		<psdi:columndefinition description="Name" 		dataattribute="name" 		width="50%"/>
		<psdi:columndefinition description="Type" 		dataattribute="type" 		width="10%"/>
		<psdi:columndefinition description="Is Craft?" 	dataattribute="isCraft" 	width="10%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	
	
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\labor.jsp-->