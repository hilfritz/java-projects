<!-- begin jsp\app\quickrep\followup.jsp -->
<%-- 
*********************************************************************************************************
Name: followup.jsp
Author: SCS
		
This page represents the action menu for generating followup work order.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<%--  Followupworkorder bean --%>
<psdi:usembosetbean scope="sacontext" id="followup" mboname="WORKORDER" parentmbo="rec" relationship="FOLLOWUPWOS" classname="psdi.jsp.beans.MboSetBean" >
<%
	MboSetBean rec = Util.getRecordBean(pageContext);
%>
</psdi:usembosetbean>

<psdi:handlerequest classname="psdi.jsp.app.quickrep.GenerateFollowUpHandler" />

<html>

<head>
	<title>Quick Reporting -  Generate Follow Up Work</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Generate Follow Up Work Order" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="followup.jsp">  

<%
	MboSetBean rec = Util.getRecordBean(pageContext);
%>    

			<psdi:grid id="grid3" colwidths="200,200,580" form="mainForm"  border="true" left="14">
				<psdi:label	gridrow="1" gridcol="1"  text='Originating Work Order:' adjtop="-5" />
				<psdi:label	style="promptleft" gridrow="1" gridcol="2"  text='<%= rec.getString("wonum") %>' align="right" adjtop="-5"	/>
				<psdi:label	style="promptleft" gridrow="1" gridcol="3"  text='<%= rec.getString("description") %>' align="left"	adjtop="-5" />		
			</psdi:grid>

<psdi:grid id="grid4" left="14" border="true" vspacing="60" height="80">
	<!--Display Section for the workorder-->
	<psdi:grid id="grid6" colwidths="250,730" left="0" vspacing="10" form="mainForm" >
		<psdi:textinput label="Follow Up Work Order:" 	gridrow="1" gridcol="2"	mbosetid="followup"	mboattribute="wonum"	displaytype="DEFAULT"/>
	</psdi:grid>
	<psdi:grid id="grid8" buttons="2"  form="mainForm" top="80" colwidths="978"> 
		<psdi:button text="OK" name="ok" gridcol="1" default="true" clickmessage="Follow up workorder has been generated." />
	 	<psdi:button text="Cancel" name="cancel"  gridcol="2"/>
	</psdi:grid>
	
</psdi:grid>


</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>						

<!-- end jsp\app\quickrep\followup.jsp. -->