<!-- begin jsp\app\cond\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for an condition monitoring.  It is the main page of the condition monitoring
 search.

Copyright MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<psdi:grid id="grid1"  vspacing="-19" height="450" border="true"   left="17"	>

	<psdi:grid id="grid2" colwidths="130,130,180,100,200,220"	 form="mainForm" vspacing="-3"	 	border="true">

			<psdi:textinput label="Point:"				gridrow="1" gridcol="2"			title="Point Number"							mboattribute="pointnum"					mbosetid="set"	displaytype="DEFAULT"	   	query="true"/>
			<psdi:textinput 							gridrow="1" gridcol="3"			title="Point Descriptoin"						mboattribute="description"	 			mbosetid="set"	displaytype="DESCRIPTION"	query="true"/>
            <psdi:textinput label="Point Name:"			gridrow="1" gridcol="6"	   		title="Point Name"								mboattribute="pointname"			  	mbosetid="set"	displaytype="DEFAULT"		query="true" />

			<psdi:textinput label="Equipment:"			gridrow="2" gridcol="2"			title="Equipment"								mboattribute="eqnum"					mbosetid="set"	displaytype="DEFAULT"							lookup="equipment" 		menutype="eqloc" 	applink="equipmnt"		query="true"/>
			<psdi:textinput 							gridrow="2" gridcol="3"			title="Equipment Description"					mboattribute="equipment.description"	mbosetid="set"	displaytype="DESCRIPTION"	query="true"/>
			<psdi:textinput label="Unit of Measure:" 	gridrow="2" gridcol="6"			title="Unit of Measure" 						mboattribute="unitofmeasure"			mbosetid="set"	displaytype="DEFAULT"	 	query="true"/>

			<psdi:textinput label="Location:"			gridrow="3" gridcol="2"			title="Location"								mboattribute="equipment.location"		mbosetid="set"	displaytype="DEFAULT"							lookup="locations" 		menutype="eqloc" 		applink="location"		query="true" />
			<psdi:textinput 							gridrow="3" gridcol="3"			title="Location Description"					mboattribute="location.description"		mbosetid="set"	displaytype="DESCRIPTION"	query="true"/>

			<psdi:textinput label="PM:" 				gridrow="4" gridcol="2"		 	title="Preventive Maintenance"					mboattribute="pmnum"					mbosetid="set"	displaytype="DEFAULT"							lookup="pm" menutype="NORMAL" applink="pm"		 query="true"/>
			<psdi:textinput 							gridrow="4" gridcol="3"			title="Preventative Maintenance Description"	mboattribute="pm.description"  			mbosetid="set"	displaytype="DESCRIPTION"	query="true"/>

	<psdi:grid id="grid3" buttons="2" form="mainForm" top="100">
		<psdi:button text="Find" name="commonqueryfind" default="true"/>
	 	<psdi:button text="Clear" name="commonqueryclear"/>
	</psdi:grid>
</psdi:grid>
<%@ include file="../../common/system/querysave.jsp" %>
</psdi:grid>
</form>
<!-- end jsp\app\cond\qbe.jsp. -->