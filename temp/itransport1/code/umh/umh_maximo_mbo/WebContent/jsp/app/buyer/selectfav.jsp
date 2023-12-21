<!-- begin jsp\app\buyer\selectfav.jsp. -->
<%-- 
*********************************************************************************************************
Name: selectfav.jsp
		
This page displays a list of template requisitions to create requisition from in the wizard

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%> 
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.* "%>

<%@ include file="../../common/system/header.jsp" %>
<%@ include file="getbeans.jsp" %>


<head>
	<title>MAXIMO - Desktop Requisitions - Select Template Requisition</title>	
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<psdi:grid id="grid2" border="true" colwidths="939" left="1" gridpadding="5">		
	
	<psdi:grid id="grid3" vspacing="0" colwidths="160,100,280,222" form="mainForm" border="false">

		<br>

		<% if (!Util.isParam(request, "tableToScroll"))
				favReqs.findFavoriteMRsForCurrentUser(); %>

		<psdi:table id="favreqstbl"   											  
			mbosetid="favReqs"
			scope="sacontext"
			rowsperpage="12" 
			tabletype="multiselect"
			form="mainForm"
			width="940">

			<psdi:tablebody norowmsg="No template requisitions found."> 
				<psdi:columndefinition columntype="data"	description="Requisition"			dataattribute="mrnum"/>  
				<psdi:columndefinition columntype="data"	description="Description"	dataattribute="description"		width="60%"/>  
				<psdi:columndefinition columntype="data"	description="Total Cost"	dataattribute="totalcost" />  
				<psdi:columndefinition columntype="data"	description="Currency"		dataattribute="currencycode" />  
			</psdi:tablebody>

		</psdi:table>
		
		<br>
	
	</psdi:grid>

</psdi:grid>

<input type="hidden" name="selectedreq" value="true">


<!-- end jsp\app\buyer\selectfav.jsp. -->
