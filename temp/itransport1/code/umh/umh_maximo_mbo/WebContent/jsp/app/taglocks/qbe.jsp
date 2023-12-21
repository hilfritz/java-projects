<!-- begin jsp\app\taglocks\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a Lock Out / Tag Out.
It is the main page of the Lock Out / Tag Outsearch.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">
<!-- Search Grid 1 -->
<psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true">

	<psdi:grid id="grid2" left="8"  vspacing="-3" border="true" colwidths="960">


	<psdi:grid id="grid3" colwidths="230,100,568" form="mainForm">
		<psdi:textinput label="Tag Out Procedure ID:"	gridrow="1" gridcol="2"			mbosetid="set"	mboattribute="tagoutid"		query="true"/>
		<psdi:textinput title="Tag Out Procedure Description:" gridrow="1" gridcol="3"			mbosetid="set"	mboattribute="description"	query="true" 	displaytype="DESCRIPTION"/>
	</psdi:grid>

	<psdi:grid id="grid4" colwidths="230,100,568" form="mainForm">
				<psdi:textinput label="Equipment:"					gridrow="1" gridcol="2" 	mbosetid="set" 			mboattribute="eqnum"					query="true"  	lookup="equipment" 		menutype="eqloc" 	applink="equipmnt" />
				<psdi:textinput title="Equipment Description:"	            gridrow="1" gridcol="3" 	mbosetid="set"			mboattribute="equipment.description" 					displaytype="DESCRIPTION"	query="true"/>
				<psdi:textinput label="Location:"					gridrow="2" gridcol="2" 	mbosetid="set" 			mboattribute="location"					query="true" 	lookup="locations" 		menutype="eqloc" 	applink="location"	/>
				<psdi:textinput title="Location Description:"			gridrow="2" gridcol="3" 	mbosetid="set"			mboattribute="locations.description" 					displaytype="DESCRIPTION"	query="true"/>
				<psdi:textinput label="Required State:"				gridrow="3" gridcol="2"		mbosetid="set"			mboattribute="requiredstate"			query="true"	/>

	</psdi:grid>

	<psdi:grid id="grid5" colwidths="230,100,568"  form="mainForm">
		<psdi:textinput label="Lock Out Operation for Equipment:"	gridrow="1" gridcol="2"	  	mbosetid="set"	mboattribute="lockout.eqnum"		lookup="equipment" 		menutype="normal" 	applink="equipmnt"  query="true"/>
		<psdi:textinput title="Lock Out Operation for Equipment Description:"	gridrow="1" gridcol="3"   	mbosetid="set"	mboattribute="lockout.description"							dynamic="false"	displaytype="DESCRIPTION"	query="true"/>

		<psdi:textinput label="Lock Out Operation for Location:"	gridrow="2" gridcol="2"		mbosetid="set"	mboattribute="lockout.location" 	query="true"  lookup="locations" menutype="normal" 	applink="location" />
		<psdi:textinput title="Lock Out Operation for Location Description:"	gridrow="2" gridcol="3" 	mbosetid="set"	mboattribute="lockout.description" 	displaytype="DESCRIPTION" query="true"/>
	</psdi:grid>

	<psdi:grid id="grid6" buttons="2" form="mainForm">
		<psdi:button text="Find" name="commonqueryfind" default="true"/>
	 	<psdi:button text="Clear" name="commonqueryclear"/>
	</psdi:grid>

</psdi:grid>

<%@ include file="../../common/system/querysave.jsp" %>

<br>
</psdi:grid>
</form>

<!-- end jsp\app\taglocks\qbe.jsp. -->

