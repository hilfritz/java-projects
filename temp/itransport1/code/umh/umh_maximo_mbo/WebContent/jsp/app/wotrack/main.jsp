<!-- begin jsp\app\wotrack\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Work Order Main Form.
This page is used to create a new work order, view an existing work order, and edit a work order.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<%--  Result set, Workorder, query, bookmark, userprefs beans --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="psdi.jsp.app.wotrack.WorkOrderBean" actionclass="psdi.jsp.app.wotrack.Actions" />

<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"  	classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"  	classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"  	classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--Bean for children table on Plans and Actuals tab -->
<psdi:usembosetbean	id="children" parentmbo="rec"	relationship="SHOWCHILDREN" />

<psdi:actionpopupslist actionslist="STATUS,CHLDSTATUS,TASKSTATUS"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Work Order Tracking - Work Order</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

<psdi:grid id="grid1" left="15" border="true" height="450" vspacing="-10">
	<!--Main Work Order Section-->
	<psdi:grid id="grid2" border="true" height="138" left="0" top="0" height="153" >
			<psdi:grid id="grid3" colwidths="100,110,330,130,70,110,118" form="mainForm" >

					<psdi:textinput label="Work Order:"			gridrow="1" gridcol="2"		mbosetid="rec"		mboattribute="wonum"	  />
					<psdi:textinput title="Description"			gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="description"			displaytype="DESCRIPTION"	lookup="longdesc"  />

					<psdi:checkbox  label="In Workflow?"		gridrow="1" gridcol="5"		mbosetid="rec"		mboattribute="wfactive" 	/>

					<psdi:textinput label="Work Type:"			gridrow="1"	gridcol="7"	 	mbosetid="rec"		mboattribute="worktype" 				lookup="worktype"/>


					<psdi:textinput label="Location:"			gridrow="2" gridcol="2" 	mbosetid="rec" 		mboattribute="location"					lookup="locations"	menutype="eqloc"	applink="location" />
					<psdi:textinput title="Location Description"							gridrow="2" gridcol="3" 	mbosetid="rec"		mboattribute="location.description"		displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
					<psdi:textinput label="WO Priority:"		gridrow="2"	gridcol="5"		mbosetid="rec"		mboattribute="wopriority"				displaytype="PRIORITYOP" />


					<psdi:textinput label="GL Account:" 		gridrow="2" gridcol="7"		mbosetid="rec"		mboattribute="glaccount"				displaytype="GLACCOUNT"	lookup="glnavigator" />

					<psdi:textinput label="Equipment:"			gridrow="3" gridcol="2" 	mbosetid="rec"		mboattribute="eqnum"					lookup="equipment"	menutype="eqloc"	applink="equipmnt" />
					<psdi:textinput title="Equipment Description"							gridrow="3" gridcol="3" 	mbosetid="rec"		mboattribute="equipment.description"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
					<psdi:textinput label="Loc/Eq Priority:"	gridrow="3" gridcol="5"		mbosetid="rec"		mboattribute="eqlocpriority"			displaytype="PRIORITYOP" />


					<psdi:textinput label="Warranty:" 			gridrow="3" gridcol="7" 	mbosetid="rec"		mboattribute="equipment.warrantyexpdate"	readonly="true"/>
			</psdi:grid>

			<psdi:grid id="grid4" colwidths="100,100,130,100,240,180,118" form="mainForm" >
					<psdi:textinput label="Reported By:"		gridrow="1" gridcol="2" mboattribute="reportedby"			mbosetid="rec"		lookup="laboronly" menutype="normal" 	applink="labor" />
					<psdi:textinput label="Reported Date:"		gridrow="1" gridcol="4" mboattribute="reportdate"			mbosetid="rec"		displaytype="DATETIME"	lookup="datelookup"  />
					<psdi:checkbox	label="Equipment Up?"		gridrow="1" gridcol="6" mboattribute="equipment.isrunning"	mbosetid="rec"	readonly="true" />
					<psdi:textinput label="Work Phone:"			gridrow="1" gridcol="7" mboattribute="phone"				mbosetid="rec" 	displaytype="PHONE"/>

					<psdi:textinput label="Status:" 			gridrow="2" gridcol="2" mboattribute="status"				mbosetid="rec"	  />
					<psdi:textinput label="Status Date:"		gridrow="2" gridcol="4" mboattribute="statusdate"			mbosetid="rec"	displaytype="DATETIME"	lookup="datelookup"  />
					<psdi:checkbox	label="Charge To Store?"	gridrow="2" gridcol="6" mboattribute="chargestore"			mbosetid="rec" value="chargestore"	  />

					<psdi:textinput label="Parent WO:" 	   		gridrow="3" gridcol="2" mboattribute="parent"				mbosetid="rec"	displaytype="DEFAULT" menutype="hier" movetoattribute="wonum" movetoresultset="rec" lookup="workorderistask" />
					<psdi:checkbox	label="Is Task?"			gridrow="3" gridcol="4" mboattribute="istask"				mbosetid="rec" />
					<psdi:checkbox	label="Change Status on Child Work Orders?"	gridrow="3" gridcol="6" mboattribute="changechildstatus"	mbosetid="rec" value="changechildstatus"/>
			</psdi:grid>
	</psdi:grid>

	<!--job Details Section-->
	<psdi:grid id="grid5" colwidths="102,102,122,104" title="Job Details" top="152" border="true" height="100" form="mainForm" >
		<psdi:textinput label="Job Plan:" 			gridrow="1" gridcol="2"	mboattribute="jpnum"		mbosetid="rec"								lookup="jobplan"									menutype="normal" applink="jobplan" />
		<psdi:textinput label="PM:"  				gridrow="1" gridcol="4" mboattribute="pmnum"		mbosetid="rec"								lookup="pm"											menutype="normal" applink="pm"/>
		<psdi:textinput label="Safety Plan:" 		gridrow="2" gridcol="2" mboattribute="safetyplanid" 	mbosetid="rec"	lookup="actions=selectsp"						menutype="normal" applink="safeplan" />
		<psdi:textinput label="Service Contract:" 	gridrow="2" gridcol="4" mboattribute="contract"		mbosetid="rec"								lookup="servicecontract" menutype="normal" applink="serv" />
	</psdi:grid>
	<!--Problem Section-->
	<psdi:grid id="grid7" title="Problem" top="152" left="429" colwidths="118,124" border="true" height="100" form="mainForm" >
		<psdi:textinput label="Failure Class:" 	gridrow="1" gridcol="2"	mboattribute="failurecode"	mbosetid="rec"  lookup="failureclass"	menutype="normal"	applink="failure"  	applinkquery="FAILURE.FAILURELIST.failurelist" applinkkey="failurelist" applinkreturn="failurecode"/>
		<psdi:textinput label="Problem Code:"	gridrow="2" gridcol="2"	mboattribute="problemcode"	mbosetid="rec"  lookup="problemcode" />
	</psdi:grid>
	<!--Follow-up Work Section-->
	<psdi:grid id="grid9" title="Follow-up Work" colwidths="180,150" border="true" top="152" left="650" height="100" form="mainForm" >
		<psdi:textinput label="Originating WO:"			gridrow="1" gridcol="2"	mboattribute="followupfromwonum"	mbosetid="rec"					lookup="workorder" 	menutype="hier"		movetoresultset="rec"	movetoattribute="wonum"/>
		<psdi:checkbox	label="Has Follow-up Work?"		gridrow="2" gridcol="2" mboattribute="hasfollowupwork"		mbosetid="rec" value="hasfollowupwork"  />
	</psdi:grid>
	<!--Scheduling Information Section-->
	<psdi:grid id="grid10" top="251" title="Scheduling Information" colwidths="504" border="true" height="219" >
		<psdi:grid id="grid11" colwidths="220,200" top="35" left="2" >
			<psdi:label text="Start"	gridid="grid11" gridrow="1" gridcol="1"  style="bold" adjleft="-15" />
			<psdi:label text="Finish"	gridid="grid11" gridrow="1" gridcol="2"  style="bold" adjleft="-35" />
		</psdi:grid>
		<psdi:grid id="grid12" colwidths="130,110,85,154" form="mainForm" top="60" left="2" >
			<psdi:textinput title="Target Start:" label="Target:"				gridrow="1" gridcol="2"	mboattribute="targstartdate"	mbosetid="rec"	displaytype="DATETIME"	lookup="datelookup" />
			<psdi:textinput title="Target Finish:"							gridrow="1" gridcol="4"	mboattribute="targcompdate"		mbosetid="rec"	displaytype="DATETIME"	lookup="datelookup" adjleft="-20" />
			<psdi:textinput title="Scheduled Start:" label="Scheduled:"			gridrow="2" gridcol="2" mboattribute="schedstart"		mbosetid="rec"	displaytype="DATETIME"	lookup="datelookup" />
			<psdi:textinput title="Scheduled Finish:" form="mainForm"	 			gridrow="2" gridcol="4"	mboattribute="schedfinish"		mbosetid="rec"	displaytype="DATETIME"	lookup="datelookup" adjleft="-20" />
			<psdi:textinput title="Actual Start:" label="Actual:"				gridrow="3" gridcol="2"	mboattribute="actstart"			mbosetid="rec"	displaytype="DATETIME"	lookup="datelookup" />
			<psdi:textinput	title="Actual Finish:"							gridrow="3" gridcol="4"	mboattribute="actfinish"		mbosetid="rec"	displaytype="DATETIME"	lookup="datelookup" adjleft="-20" />
			<psdi:textinput label="Estimated Duration:"	gridrow="5" gridcol="2" mboattribute="estdur"			mbosetid="rec"	  />
			<psdi:textinput	label="Crew:"				gridrow="5" gridcol="4" mboattribute="crewid"   		mbosetid="rec"							lookup="valuelist" />
			<psdi:textinput label="Remaining Duration:" gridrow="6" gridcol="2"	mboattribute="remdur"			mbosetid="rec" />
			<psdi:checkbox	label="Interruptible?"		gridrow="6" gridcol="4" mboattribute="interruptable"	mbosetid="rec" value="interruptable" />
		</psdi:grid>

	</psdi:grid>
	<!--Responsibility Section-->
	<psdi:grid id="grid13" title="Responsibility" left="503" top="251" colwidths="176,301" border="true" height="120" form="mainForm" >
		<psdi:textinput label="Supervisor:"			gridrow="1" gridcol="2"	mboattribute="supervisor"	mbosetid="rec"	size="20"   													lookup="labor" 			menutype="normal" applink="labor" />
		<psdi:textinput label="Labor Group:"		gridrow="2" gridcol="2"	mboattribute="woassq" 		mbosetid="rec"	size="20"	mboattribute="woassignmntqueueid"	lookup="laborgroup"		menutype="normal" applink="assignqu" />
		<psdi:textinput label="Lead Craft/Person:"	gridrow="3" gridcol="2"	mboattribute="leadcraft"	mbosetid="rec"	size="20"	lookup="labor" menutype="normal" applink="labor"  applinkkey="laborcode" />
	</psdi:grid>
	<!--Modified Section-->
	<psdi:grid id="grid15" title="Modified" left="503" top="370" colwidths="176,301" border="true" height="100" form="mainForm">
		<psdi:textinput label="By:"		gridrow="1" gridcol="2"	mboattribute="changeby"		mbosetid="rec"  size="20"	/>
		<psdi:textinput label="Date:"	gridrow="2" gridcol="2"	mboattribute="changedate"	mbosetid="rec"  size="20"	lookup="datelookup"   />
	</psdi:grid>


</psdi:grid>
</form>



</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\wotrack\main.jsp  -->

