<!-- begin jsp\app\labor\yrtodate.jsp.   -->
<%-- 
*********************************************************************************************************
Name: yrtodate.jsp

Labor Zero Year to Date page.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.labor.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="ZEROYTD" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" /> 

<html>

<head>
<title>MAXIMO - Labor - Zero Year to Date Hours</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>

<body>

<psdi:dialogtitle title="Zero Year To Date Hours" /> 

<%@ include file="../../common/system/menubar.jsp" %>	

<form name="mainForm" method="post" action="yrtodate.jsp">

	<psdi:grid id="grid1" colwidths="415,20,220,325" form="mainForm"   title="Zero Year to Date Hours" border="true" titlealign="center"	vspacing="-10">	
		<psdi:checkbox label="Zero YTD Regular Hours?" 				gridrow="1" gridcol="2" 	mbosetid="virtualset" 		mboattribute="breported"	 	value="breported" 	align="left"/>
		<psdi:checkbox label="Zero YTD Overtime Hours?" 			gridrow="2" gridcol="2"  	mbosetid="virtualset"		mboattribute="bovertime"		value="bovertime" 	align="left"/>
		<psdi:checkbox label="Zero YTD Overtime Refused Hours?"  	gridrow="3" gridcol="2" 	mbosetid="virtualset"		mboattribute="botrefused"		value="botrefused" 	align="left"/>

		<psdi:grid id="grid2" buttons="2" form="mainForm" top="65" > 
			<psdi:button text="OK" name="ok" clickmessage="YTD hours have been reset."	default="true" />
		 	<psdi:button text="Cancel" name="cancel" />
		</psdi:grid>
	</psdi:grid>
	
</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\labor\yrtodate.jsp.   -->