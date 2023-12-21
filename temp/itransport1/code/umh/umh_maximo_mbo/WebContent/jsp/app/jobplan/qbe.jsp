<!-- begin jsp\app\jobplan\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a work order.  It is the main page of the job plan search.
Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true">


<psdi:grid id="grid2" vspacing="-3" colwidths="960" border="true" >


	<psdi:grid id="grid3" colwidths="160,105,637" form="mainForm">
		<psdi:textinput label="Job Plan:"				gridrow="1" gridcol="2"		mbosetid="set"		mboattribute="jpnum"			query="true" />
		<psdi:textinput title="Job Plan description" 	gridrow="1" gridcol="3"		mbosetid="set"		mboattribute="description"		query="true" 	displaytype="DESCRIPTION"/>
	</psdi:grid>

	<psdi:grid id="grid4" colwidths="160,100,150,122,188,200" form="mainForm" >
		<!-- Row One -->
			<psdi:textinput label="Supervisor:"		gridrow="1" gridcol="2"			mbosetid="set"		mboattribute="supervisor" 		query="true" 	lookup="labor" 	menutype="normal" 	applink="labor" />
			<psdi:textinput label="Lead Craft:"		gridrow="1" gridcol="4"			mbosetid="set"		mboattribute="laborcode" 		lookup="labor" menutype="normal"  applink="craft" query="true"/>
			<psdi:textinput label="Crew:"			gridrow="1" gridcol="6"			mbosetid="set"		mboattribute="crewid"	 		lookup="valuelist" query="true" />
		<!-- Row Two -->
			<psdi:textinput label="Duration:"		gridrow="2" gridcol="2"			mbosetid="set"		mboattribute="jpduration"		query="true"/>
			<psdi:textinput label="WO Priority:"	gridrow="2" gridcol="4"			mbosetid="set"		mboattribute="priority"			query="true"/>
			<psdi:textinput label="Interruptible?"	gridrow="2" gridcol="6"			mbosetid="set"		mboattribute="interruptable" 	query="true"		displaytype="PRIORITYOP"/>
	</psdi:grid>

	<psdi:grid id="grid5" colwidths="160,100,150,122,188,200" form="mainForm" >
		<!-- Row One -->
			<psdi:textinput label="Location:"		gridrow="1" gridcol="2"			mbosetid="set"		mboattribute="jpassetsplink.location"  	lookup="locations"	menutype="eqloc" 	applink="location"	query="true"/>
			<psdi:textinput label="Equipment:"		gridrow="1" gridcol="4"			mbosetid="set"		mboattribute="jpassetsplink.eqnum" 		lookup="equipment"	menutype="eqloc" 	applink="equipmnt"	query="true"/>
			<psdi:textinput label="Item:"			gridrow="1" gridcol="6"			mbosetid="set"		mboattribute="jpassetsplink.itemnum"	lookup="item" 		menutype="item" 	applink="item"		query="true" 	secondapplink="inventor"/>
	</psdi:grid>

	<psdi:grid id="grid6" buttons="2" form="mainForm">
		<psdi:button text="Find" name="commonqueryfind" default="true"/>
	 	<psdi:button text="Clear" name="commonqueryclear"/>
	</psdi:grid>

</psdi:grid>
<!-- Save Query Table -->
<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>

<!-- end jsp\app\jobplan\qbe.jsp. -->