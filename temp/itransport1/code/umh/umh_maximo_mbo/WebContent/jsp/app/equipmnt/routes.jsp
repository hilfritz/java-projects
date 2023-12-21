<!-- begin jsp\app\equipmnt\routes.jsp.   -->
<%-- 
*********************************************************************************************************
Name: routes.jsp


Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
		 
<%@ include file="../../common/system/header.jsp" %>
  

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" /> 
	

<html>

<head>
<title>MAXIMO - Equipment - Routes</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>
 
<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="routes.jsp?delayedValidation=mainForm">       


<psdi:grid id="grid1" colwidths="102,101,777" border="true" form="mainForm">
	<psdi:textinput label="Equipment:"		gridrow="1" gridcol="2"		title="Equipment"				mbosetid="rec"	mboattribute="eqnum"			displaytype="DEFAULT"		/>	
	<psdi:textinput 						gridrow="1" gridcol="3"		title="Equipment Description"	mbosetid="rec"	mboattribute="description"		displaytype="DESCRIPTION"	lookup="longdesc"  />
</psdi:grid>
	
									    
<br>
	<psdi:grid id="grid2"  border="true">
<br>
		<psdi:table id="hazardous_table"   											
			mbosetid="routes"
			parentmbo="rec"
			relationship="ROUTE_STOP"  
			scope="sacontext"  
			rowsperpage="6" 
			title="Routes"
			form="mainForm"
			tabletype="editable">
			
			<psdi:tablebody norowmsg="No Routes Found."		noactioncolumn="true">  
						<psdi:columndefinition description="Route" 				 		dataattribute="route"/> 
						<psdi:columndefinition description="Description" 			 	dataattribute="routes.description" sortable="false" /> 
			</psdi:tablebody>
			
		<psdi:tabledetails>
			<psdi:grid id="grid3" colwidths="175,120,665" form="mainForm" border="true"	gridpadding="10">		
				<psdi:textinput label="Route:"					gridrow="1" gridcol="2" 		title="Routes"					mbosetid="routes"				mboattribute="route"									displaytype="DEFAULT"				lookup="routes"					menutype="normal"		applink="routes"	defaultfocus="true"/>
				<psdi:textinput 								gridrow="1" gridcol="3" 		title="Routes Description"		mbosetid="routes"  				mboattribute="routes.description"						displaytype="DESCRIPTION"			lookup="longdesc"				longdescreadonly="true"		readonly="true"/>
			</psdi:grid> 
		</psdi:tabledetails>
		<br>
		</psdi:table>
	</psdi:grid>


</form>



</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>		
<!--end jsp\app\equipmnt\routes.jsp  -->
				
