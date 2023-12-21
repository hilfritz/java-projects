<!-- begin jsp\common\drilldown\eqdrilldowntree.jsp. -->
<%-- 
*********************************************************************************************************
Name: eqdrilldowntree.jsp
		
This is the drilldownTree page which is displayed in the Drilldown Tree Frame

Copyright 2003  MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="1048kb" autoFlush="false" errorPage="../../common/system/error.jsp"
    import="psdi.jsp.beans.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.inbox.*, psdi.jsp.common.drilldown.*"%>


<%@ include file="../../common/system/header.jsp" %>

<psdi:drilldown id="eqdrilldown" mboname="equipment" keyattribute="eqnum" />
<psdi:handlerequest classname="psdi.jsp.common.drilldown.DrilldownPageHandler" />

<%@ include file="../../common/system/navbarsupport.jsp" %>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<STYLE>
		img { height:20 ; border:0; verticalAlign:middle }
		div { position:block; cursor:default; font-size:12 }
		hiddenFld { visibility:hidden }
	</STYLE>
	<title>MAXIMO - Drilldown</title>
</head>

<body class="drilldownTreebody">
	
<psdi:drilldowntree drilldownid="eqdrilldown" nodrilldownmsg="<center>No equipment found.</center>" htmlclass="drilldownTree">
	<psdi:drilldowntreedisplay attribute="eqnum" separator=" : " title="Equipment" htmlclass="drillkey" />
	<psdi:drilldowntreedisplay attribute="location" separator=" : " title="Location" htmlclass="drilleqloc" />
	<psdi:drilldowntreedisplay attribute="description" title="Description" htmlclass="drilldesc" />
</psdi:drilldowntree>

</body>
</html>
 
<!-- end jsp\common\drilldown\eqdrilldowntree.jsp. -->


