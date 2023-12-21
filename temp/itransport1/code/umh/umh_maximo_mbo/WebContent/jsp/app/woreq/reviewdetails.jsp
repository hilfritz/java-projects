<!-- begin jsp\app\woreq\reviewdetails.jsp. -->

<%--
*************************************************************************************
Name	:	reviewdetails.jsp

This page displays detailed work request information to the user.

Copyright 2000-2002 MRO Software, Inc.
*************************************************************************************
--%>
<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*, psdi.workflow.* , psdi.jsp.app.inbox.*"%>

<%@ include file="../../common/system/header.jsp" %>

<!-- Show Work Request Details -->
<psdi:grid id="maingrid" border="true"  vspacing="0" left="17">
<psdi:grid id="maingrid2" border="true"  vspacing="0" border="true" height="220">
	<psdi:grid id="grid1" colwidths="100,110,300" form="mainForm"  left="0">
			<psdi:textinput label="Request #:"				gridrow="1" gridcol="2"		mbosetid="rec" 		mboattribute="wonum" 		displaytype="DEFAULT"/>
			<psdi:textinput title="Request Description:"	gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="description"	displaytype="DESCRIPTION"/>
			<psdi:textinput label="Status:"					gridrow="2" gridcol="2"		mbosetid="rec" 		mboattribute="status" 		displaytype="DEFAULT"/>
			<psdi:textinput label="Location:"				gridrow="3" gridcol="2"		mbosetid="rec"		mboattribute="location"		lookup="locations" menutype="eqloc" applink="location"/>
			<psdi:textinput title="Location Description:"	gridrow="3" gridcol="3"		mbosetid="rec"		mboattribute="location.description"		readonly="true"	longdescreadonly="true"		lookup="longdesc"	displaytype="DESCRIPTION"/>
			<psdi:textinput label="Equipment:"				gridrow="4" gridcol="2"		mbosetid="rec"		mboattribute="eqnum"		lookup="equipment" menutype="eqloc" applink="equipmnt"/>
			<psdi:textinput title="Equipment Description:"	gridrow="4" gridcol="3"		mbosetid="rec"		mboattribute="equipment.description"	readonly="true"	longdescreadonly="true"		lookup="longdesc"	displaytype="DESCRIPTION"/>
	</psdi:grid>
	<psdi:grid id="grid2" colwidths="100,100,210,130" form="mainForm"  left="0">
			<psdi:textinput label="Failure Class:" 			gridrow="1" gridcol="2"	mbosetid="rec"  	mboattribute="failurecode"	lookup="failurelist"	menutype="normal"	applink="failure" applinkquery="FAILURE.FAILURELIST.failurelist" applinkkey="failurelist" applinkreturn="failurecode"/>
			<psdi:textinput label="Problem Code:"			gridrow="1" gridcol="4"	mbosetid="rec"		mboattribute="problemcode"	lookup="failurelist"/>
			<psdi:textinput label="Reported By:"			gridrow="2" gridcol="2"	mbosetid="rec" 		mboattribute="reportedby"	displaytype="DEFAULT"/>
			<psdi:textinput label="Reported Date:"			gridrow="2" gridcol="4"	mbosetid="rec"		mboattribute="reportdate"	lookup="datelookup" 	displaytype="DATETIME" />
			<psdi:textinput label="Work Phone:"				gridrow="3" gridcol="2"	mbosetid="rec" 		mboattribute="phone"		displaytype="PHONE"/>
			<psdi:textinput label="WO Priority:"			gridrow="3" gridcol="4"	mbosetid="rec" 		mboattribute="wopriority"	displaytype="DEFAULT"/>
			<psdi:textinput label="Work Type:"				gridrow="4" gridcol="2"	mbosetid="rec"		mboattribute="worktype"		lookup="worktype"/>
	</psdi:grid>
	<psdi:grid id="grid15" colwidths="50,350" top="5" form="mainForm"  left="550">
		<psdi:label		text="Additional Comments" 	gridrow="1" gridcol="2" align="left"/>
		<psdi:textarea  title="Additional Comments"	gridrow="2" gridcol="2" mbosetid="rec"	mboattribute="description_longdescription" numrows="12" numcols="65" />
	</psdi:grid>
</psdi:grid>
<psdi:grid id="maingrid3" border="true"  vspacing="0" border="true" height="230">
	<psdi:grid id="grid4" colwidths="210,150,120"  form="mainForm"  title="Costs" titlealign="center" top="1" left="15" gridpadding="10">
			<psdi:label		text="Current Estimate" 		gridrow="1" gridcol="1" adjleft="-30" />
			<psdi:label		text="Estimate at Approval" 	gridrow="1" gridcol="2" adjleft="-25" />
			<psdi:label		text="Actual" 					gridrow="1" gridcol="3" adjleft="-30"/>
	</psdi:grid>


	<psdi:grid id="grid14" colwidths="100,110,40,110,40,100" top="50" form="mainForm"  left="1" gridpadding="10" height="170">
			<psdi:textinput label="Labor Hours:"			gridrow="1" gridcol="2"	mbosetid="rec"		mboattribute="estlabhrs" 		  displaytype="DEFAULT" />
			<psdi:textinput title="Labor Hours:"			gridrow="1" gridcol="4"	mbosetid="rec"		mboattribute="estatapprlabhrs" 	  displaytype="DEFAULT" />
			<psdi:textinput title="Labor Hours:"			gridrow="1" gridcol="6"	mbosetid="rec"		mboattribute="actlabhrs" 		  displaytype="DEFAULT" />
			<psdi:textinput label="Labor Cost:"				gridrow="2" gridcol="2"	mbosetid="rec"		mboattribute="estlabcost" 		  displaytype="DEFAULT" />
			<psdi:textinput title="Labor Cost:"				gridrow="2" gridcol="4"	mbosetid="rec"		mboattribute="estatapprlabcost"   displaytype="DEFAULT" />
			<psdi:textinput title="Labor Cost:"	 			gridrow="2" gridcol="6"	mbosetid="rec"		mboattribute="actlabcost" 		  displaytype="DEFAULT" />
			<psdi:textinput label="Material Cost:"		 	gridrow="3" gridcol="2"	mbosetid="rec"		mboattribute="estmatcost" 		  displaytype="DEFAULT" />
			<psdi:textinput title="Material Cost:"			gridrow="3" gridcol="4"	mbosetid="rec"		mboattribute="estatapprmatcost"   displaytype="DEFAULT" />
			<psdi:textinput title="Material Cost:"			gridrow="3" gridcol="6"	mbosetid="rec"		mboattribute="actmatcost" 		  displaytype="DEFAULT" />
			<psdi:textinput label="Tool Cost:"			 	gridrow="4" gridcol="2"	mbosetid="rec"		mboattribute="esttoolcost" 		  displaytype="DEFAULT" />
			<psdi:textinput title="Tool Cost:"				gridrow="4" gridcol="4"	mbosetid="rec"		mboattribute="estatapprtoolcost"  displaytype="DEFAULT" />
			<psdi:textinput title="Tool Cost:"				gridrow="4" gridcol="6"	mbosetid="rec"		mboattribute="acttoolcost" 		  displaytype="DEFAULT" />
			<psdi:textinput label="Service Cost:"		 	gridrow="5" gridcol="2"	mbosetid="rec"		mboattribute="estservcost" 		  displaytype="DEFAULT" />
			<psdi:textinput title="Service Cost:"			gridrow="5" gridcol="4"	mbosetid="rec"		mboattribute="estatapprservcost"  displaytype="DEFAULT" />
			<psdi:textinput title="Service Cost:"			gridrow="5" gridcol="6"	mbosetid="rec"		mboattribute="actservcost" 		  displaytype="DEFAULT" />
			<psdi:textinput label="Total Cost:"				gridrow="6" gridcol="2"	mbosetid="rec"		mboattribute="esttotalcost" 	  displaytype="DEFAULT" />
			<psdi:textinput title="Total Cost:"				gridrow="6" gridcol="4"	mbosetid="rec"		mboattribute="estatapprtotalcost" displaytype="DEFAULT" />
			<psdi:textinput title="Total Cost:"				gridrow="6" gridcol="6"	mbosetid="rec"		mboattribute="acttotalcost" 	  displaytype="DEFAULT" />
			<psdi:textinput label="GL Account:"				gridrow="7" gridcol="2"	mbosetid="rec"		mboattribute="glaccount" 		  displaytype="DEFAULT"	lookup="glnavigator"/>
	</psdi:grid>
</psdi:grid>
<psdi:grid id="grid3" colwidths="190,269" form="mainForm" top="231" title="Scheduling Information" titlealign="center" left="510" gridpadding="10" border="true" height="230">
		<psdi:textinput label="Target Start:"		gridrow="1" gridcol="2"	mbosetid="rec"	mboattribute="targstartdate"	lookup="datelookup" 	displaytype="DATETIME" />
		<psdi:textinput label="Scheduled Start:"	gridrow="2" gridcol="2"	mbosetid="rec"	mboattribute="schedstart"		lookup="datelookup" 	displaytype="DATETIME" />
		<psdi:textinput label="Target Finish:"		gridrow="3" gridcol="2"	mbosetid="rec"	mboattribute="targcompdate"		lookup="datelookup" 	displaytype="DATETIME" />
		<psdi:textinput label="Scheduled Finish:"	gridrow="4" gridcol="2"	mbosetid="rec"	mboattribute="schedfinish"		lookup="datelookup" 	displaytype="DATETIME" />
</psdi:grid>
<%
	psdi.jsp.beans.WFMboSetBean rec = (psdi.jsp.beans.WFMboSetBean)psdi.jsp.util.Util.getRecordBean(pageContext);
	if(rec.isWorkflowStarted())
	{
%>
<psdi:grid id="grid6" colwidths="970" buttons="2"  top="0" form="mainForm">
		<psdi:button 		text="OK"				name="saveedit"	default="true"/>
		<psdi:button 		text="Cancel" 			name="canceledit"/>
</psdi:grid>
<%
	}
	else
	{
%>
	<psdi:grid id="grid7" colwidths="970" buttons="3" buttonwidth="100,80,80" top="0" form="mainForm">
			<psdi:button 		text="Change Status" 	name="chstatus"	action="status" />
			<psdi:button 		text="OK"				name="saveedit"	default="true"/>
			<psdi:button 		text="Cancel" 			name="canceledit"/>
	</psdi:grid>
<%
	}
%>


</psdi:grid>

<!-- end jsp\app\woreq\reviewdetails.jsp -->