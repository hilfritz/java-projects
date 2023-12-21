<!-- begin jsp\app\equipmnt\pmservice.jsp.   -->
<%-- 
*********************************************************************************************************
Name: pmervices.jsp

Equipment PM's Services Form.
This page is used to show equipment PM's and Services.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
		 
<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" /> 			

<html>

<head>
<title>MAXIMO - Equipment - PMs - Service Contracts</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>
 
<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="pmservice.jsp?delayedValidation=mainForm">       


	<!--Main Meters Section-->
	
<psdi:grid id="grid1" colwidths="102,101,777" border="true" form="mainForm">
	<psdi:textinput label="Equipment:"		gridrow="1" gridcol="2"		title="Equipment"				mbosetid="rec"	mboattribute="eqnum"			displaytype="DEFAULT"		/>	
	<psdi:textinput 						gridrow="1" gridcol="3"		title="Equipment Description"	mbosetid="rec"	mboattribute="description"		displaytype="DESCRIPTION"	lookup="longdesc"  />
</psdi:grid>
	
	
<br><br>
	
<psdi:table id="pm_table" 
	mbosetid="PM"
	parentmbo="rec"
	relationship="PM"
	rowsperpage="6" 
	title="PMs"
	tabletype="dataonly"
	form="mainForm">
	<psdi:tablebody norowmsg ="No PMs Found.">
	
		<psdi:columndefinition description="PM" 					 	dataattribute="pmnum" />
		<psdi:columndefinition description="Description" 			 	dataattribute="description" sortable="false"/>
		<psdi:columndefinition description="Projected Next Due Date"  	dataattribute="nextdate"/>
		
	</psdi:tablebody>
</psdi:table>
</form>
<br><br>
<form name="mainForm2" method="post" action="pmservice.jsp?delayedValidation=mainForm2">
<psdi:table id="services_table" 
	mbosetid="serv"
	parentmbo="rec"
	relationship="SERVICECONTRACT"
	rowsperpage="6"
	title="Service Contracts" 
	form="mainForm2"
	tabletype="dataonly">
	
	<psdi:tablebody norowmsg="<br>No Service Contracts Found.<br><br>" >
	
		<psdi:columndefinition description="Contract" 					dataattribute="contract"/>
		<psdi:columndefinition description="Description"				dataattribute="description" sortable="false"/>
		
	</psdi:tablebody>
</psdi:table>
	
</form>



</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>		
<!--end jsp\app\equipmnt\pmservice.jsp  -->
				
