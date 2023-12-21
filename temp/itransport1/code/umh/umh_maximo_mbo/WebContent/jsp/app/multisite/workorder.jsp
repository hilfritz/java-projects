<!-- begin jsp\app\multisite\workorder.jsp. -->
<%--
*********************************************************************************************************
Name: workorder.jsp

Page to display workorderoptions  for the multisite setup.
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%--  worktype bean --%>
<psdi:usembosetbean scope="sacontext" id="worktype" parentmbo="rec" relationship="WORKTYPE" actionset="true" />

<%--   wpeditsetting bean --%>
<psdi:usembosetbean scope="sacontext" id="wpeditsetting" parentmbo="rec" relationship="WPEDITSETTING"   actionset="true" />

<%--   virtualset bean --%>
<psdi:usembosetbean scope="sacontext"  id="virtualset" parentmbo="rec" relationship="MAXVARINPUT"   actionset="true"/>

<%--   taskid bean bean --%>
<psdi:usembosetbean scope="sacontext" id="taskid"  parentmbo="rec" relationship="MAXVARINPUT2" classname="psdi.jsp.beans.MaxVarInputSetBean"  actionset="true" />

<%-- Handler --%>
<psdi:handlerequest classname="psdi.jsp.app.multisite.WorkOrderOptionsHandler" />

<html>
<head>
<title>MAXIMO - Multisite Setup - Work Order Options</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Work Order Options" />

<%@ include file="../../common/system/menubar.jsp" %>


<psdi:tabgroup id="workorder" tabcount="4" type="table" param="tabletab" left="15">
	   <psdi:tab
		default="true"
		tabid="worktype"
		text="Work Type"
		href="workorder.jsp?tabletab=worktype" />

	<psdi:tab
		tabid="editrules"
		text="Edit Rules"
		href="workorder.jsp?tabletab=editrules" />

	<psdi:tab
		tabid="taskid"
		text="Task IDs"
		href="workorder.jsp?tabletab=taskid" />

	<psdi:tab
		tabid="others"
		text="Others"
		href="workorder.jsp?tabletab=others" />
</psdi:tabgroup>
	

<psdi:tabbody tabgroup="workorder" tabid="worktype" include="worktype.jsp"/>
<psdi:tabbody tabgroup="workorder" tabid="editrules" include="editrules.jsp" />
<psdi:tabbody tabgroup="workorder" tabid="taskid" include="taskid.jsp" />
<psdi:tabbody tabgroup="workorder" tabid="others" include="others.jsp" />

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\multisite\workorder.jsp. -->
