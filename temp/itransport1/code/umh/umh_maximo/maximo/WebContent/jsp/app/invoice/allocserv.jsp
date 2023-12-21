<!-- begin jsp\app\invoice\allocserv.jsp. Copyright 2000 PSDI and MRO.com, Inc. -->

<%-- 
*************************************************************************************
Name	:	allocservices.jsp
      
This page is an include to allocate services.  
	
Copyright 2000 PSDI and MRO.COM
*************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invoice.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:dialogtitle title="Allocate Services" /> 


<psdi:usembosetbean scope="sacontext" id="servicesalloc" 	parentmbo="rec"   relationship="PRORATEYLINES"  	classname="psdi.jsp.beans.MboSetBean"	actionset="true"/>
<psdi:usembosetbean scope="sacontext" id="linesalloc" 		parentmbo="rec"   relationship="PRORATENLINES"  	classname="psdi.jsp.beans.MboSetBean"	actionset="true" orderby="invoicelinenum"/>
<psdi:usembosetbean scope="sacontext" id="servicestemp" 	classname="psdi.jsp.beans.MboSetBean"	actionset="true"/>
<psdi:usembosetbean scope="sacontext" id="linestemp" 		classname="psdi.jsp.beans.MboSetBean"	actionset="true" orderby="invoicelinenum"/>


<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.app.invoice.AllocateServicesHandler" />


<html>

<head>
<title>MAXIMO - Invoices - Allocate Services</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>   
 
<body>
<%@ include file="../../common/system/menubar.jsp" %> 

	<psdi:wizard width="980"
		id="allocservices" 
		form="mainForm"
		width="978"
		left="14"
		vspacing="-10">

		<psdi:wizardstep
			title="Services to Allocate" 
			include="servicesalloc.jsp" />
		<psdi:wizardstep 
			title="Line Items Receiving Allocated Cost"
			include="linesalloc.jsp" />
		<psdi:wizardstep 
			title ="Review Allocations"
			include="editallocations.jsp" />

	</psdi:wizard>

</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>		
<!-- end jsp\app\invoice\allocserv.jsp-->

