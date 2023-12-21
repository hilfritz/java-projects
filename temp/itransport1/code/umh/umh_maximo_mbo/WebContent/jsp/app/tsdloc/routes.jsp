<!-- begin jsp\app\location\routes.jsp.   -->
<%-- 
*********************************************************************************************************
Name: routes.jsp


Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
		 
<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" /> 	
	

<html>

<head>
<title>MAXIMO - Operating Locations - Routes</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>
 
<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="routes.jsp?delayedValidation=mainForm">       

<psdi:grid id="grid1" colwidths="102,101,777" border="true" form="mainForm">
	<psdi:textinput label="Location:"		gridrow="1" gridcol="2"		mboattribute="location"			title="Location"					mbosetid="rec"	displaytype="DEFAULT"/>	
	<psdi:textinput 						gridrow="1" gridcol="3"		mboattribute="description"		title="Location Description"		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  />
</psdi:grid>

	<br>
	<psdi:grid id="grid2"  border="true" >
	<br>
		<psdi:table id="hazardous_table"   											
			mbosetid="routes"
			parentmbo="rec"
			relationship="ROUTE_STOP"  
			rowsperpage="20" 
			title="Routes"
			form="mainForm"
			tabletype="dataonly">
			
			<psdi:tablebody norowmsg="No Routes Found.">  
						<psdi:columndefinition description="Route" 				 		dataattribute="route"/> 
						<psdi:columndefinition description="Description" 			 	dataattribute="routes.description" sortable="n"/> 
			</psdi:tablebody>
		</psdi:table>
		<br>
	</psdi:grid>



</form>


</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>		
<!--end jsp\app\location\routes.jsp  -->
				
