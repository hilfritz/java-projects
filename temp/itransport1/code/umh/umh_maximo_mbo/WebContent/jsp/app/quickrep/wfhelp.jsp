<!-- begin jsp\app\quickrep\wfhelp.jsp.   -->
<%--
*********************************************************************************************************
Name: wfhelp.jsp

Work Flow Help Screen.

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.security.*, psdi.server.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*, java.util.*"%>

<%@ include file="../../common/system/header.jsp" %>
<psdi:handlerequest classname="psdi.jsp.common.workflow.WFHelpHandler" />

<html xmlns:mro>

<head>
	<title>Work Flow Help</title>
	<link rel='StyleSheet' href='../../css/popup.css'>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<style>
		.grida { background-color: #FFFFFF }
		.helplistitem { font-weight: normal }
		.helpBullet { vertical-align: middle }
		.helplistimage{ vertical-align:top }
		input { border:0px }
	</style>
</head>
<body>
<psdi:dialogtitle title="Work Flow Help" height="320" width="622"/>
<%@ include file="../../common/system/menubarpopup.jsp" %>

<form name="mainForm" method="post">

<psdi:grid id="main" form="mainForm" border="true" left="20" colwidths="580" height="280" vspacing="20" gridpadding="10">
	<psdi:grid id="main0" form="mainForm" colwidths="20,30,530" >
		<psdi:outputhtml gridrow="1" gridcol="2" text="<img border='0' src ='../../images/icon_details.gif' style='position:relative;top:10'>"/>
		<psdi:label gridrow="1" gridcol="3" text="If you are viewing an active assignment from your Workflow Inbox, you can choose from the following actions:" align="left"/>
	</psdi:grid>
	<psdi:grid id="main1" form="mainForm" colwidths="15,505" vspacing="30" left="30" rowheight="18">

		<psdi:outputhtml gridrow="1" gridcol="1" text="<image border='0' class='helpBullet' src='../../images/li_bullet.gif'>"/>
		<psdi:outputhtml gridrow="1" gridcol="2" text="<span class='helplistitem'>To carry out this assignment and route the record to the next assignment, click the <IMG border='0' class='helplistimage' SRC='../../images/nav_icon_route.gif'> button from the toolbar or select <b>Route Work Order</b> from the actions menu.</span>" align="left"/>
		<psdi:outputhtml gridrow="3" gridcol="1" text="<image border='0' class='helpBullet' src='../../images/li_bullet.gif'>"/>
		<psdi:outputhtml gridrow="3" gridcol="2" text="<span class='helplistitem'>To view the history of this record including status and workflow history, select <b>View Status / Workflow History</b> from the actions menu.</span>" align="left"/>
		<psdi:outputhtml gridrow="5" gridcol="1" text="<image border='0' class='helpBullet' src='../../images/li_bullet.gif'>"/>
		<psdi:outputhtml gridrow="5" gridcol="2" text="<span class='helplistitem'>To view cost information associated with this work order select <b>View Costs</b> from the actions menu.</span>" align="left"/>
		<psdi:outputhtml gridrow="6" gridcol="1" text="<image border='0' class='helpBullet' src='../../images/li_bullet.gif'>"/>
		<psdi:outputhtml gridrow="6" gridcol="2" text="<span class='helplistitem'>To Print this record click <b>Print Documents</b> from the actions menu.</span>" align="left"/>
		<psdi:outputhtml gridrow="7" gridcol="1" text="<image border='0' class='helpBullet' src='../../images/li_bullet.gif'>"/>
		<psdi:outputhtml gridrow="7" gridcol="2" text="<span class='helplistitem'>To return to the MAXIMO Start Center to view other records in your Workflow Inbox, click the <IMG border='0' SRC='../../images/btn_startcenter.gif'> <b>Start Center</b> button at the top of the screen.</span>" align="left"/>
	</psdi:grid>
	<psdi:grid id="main2" form="mainForm" colwidths="30,20,350,80,80" vspacing="30" height="30">
		<psdi:unboundcheckbox gridrow="2" gridcol="2" align="left" name="show_wfhelp" label="Show this help when launching records from the inbox?" sacattribute="showWFHelpCheckBox" />
		<psdi:button gridrow="1" gridcol="4" name="ok" text="OK" />
	</psdi:grid>	
</psdi:grid>

</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\quickrep\wfhelp.jsp.   -->