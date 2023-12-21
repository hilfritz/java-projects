<!-- begin jsp\app\pm\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: find.jsp

This page is used to search by example for a pm.  It is the main page of the pm tracking search.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">
 <psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true">

		<!--Main PM Section-->
		<psdi:grid id="grid3" colwidths="125,110,280,109,130,100,105" vspacing="-3" form="mainForm" border="true" >
			<psdi:textinput label="PM:"			gridrow="1" gridcol="2"		mbosetid="set"	mboattribute="pmnum"		query="true"/>
			<psdi:textinput 					gridrow="1" gridcol="3"		mbosetid="set"	mboattribute="description"	query="true"	displaytype="DESCRIPTION"/>
			<psdi:textinput	label="Master PM?"	gridrow="1" gridcol="5" 	mbosetid="set"	mboattribute="ismasterpm"	query="true"	displaytype="PRIORITYOP"/>

			<psdi:textinput label="Location:"		gridrow="2" gridcol="2" 	mbosetid="set" 	query="true"	mboattribute="location"	lookup="locations"	menutype="eqloc"	applink="location" />
			<psdi:textinput 						gridrow="2" gridcol="3" 	mbosetid="set"	query="true"	mboattribute="locations.description"	displaytype="DESCRIPTION"/>
			<psdi:label text="From"			 		gridrow="2" gridcol="5"  align="center" style="bold"/>
			<psdi:label text="To"		 align="right" gridrow="2" gridcol="6"  align="center" style="bold"/>

			<psdi:textinput label="Equipment:"		gridrow="3" 	gridcol="2" 	mbosetid="set"	query="true"	mboattribute="eqnum"		lookup="equipment"	menutype="eqloc"	applink="equipmnt" />
			<psdi:textinput 						gridrow="3" 	gridcol="3" 	mbosetid="set"	query="true"	mboattribute="equipment.description"	displaytype="DESCRIPTION" />
			<psdi:textinput label="Next Due Date:"	gridrow="3" 	gridcol="5"		mbosetid="set"	mboattribute="nextdate" prepend=">="	displaytype="DATETIME"	query="true"	lookup="datelookup"/>
			<psdi:textinput title="Next Due Date"				gridrow="3" 	gridcol="6"		mbosetid="set"	mboattribute="nextdate" prepend="<="	displaytype="DATETIME"	query="true"	lookup="datelookup"/>

			<psdi:textinput label="Route:"						gridrow="4" gridcol="2" 	mbosetid="set"	query="true"	mboattribute="route"		lookup="routes"	menutype="normal"	applink="routes" />
			<psdi:textinput 									gridrow="4" gridcol="3" 	mbosetid="set"	query="true"	mboattribute="routes.description"	displaytype="DESCRIPTION"/>
			<psdi:textinput label="Next Job Plan:"		gridrow="5" gridcol="2"		mbosetid="set"	query="true"	mboattribute="jpnum"	lookup="jobplan"		menutype="normal" applink="jobplan" />
			<psdi:textinput 							gridrow="5" gridcol="3" 	mbosetid="set"	query="true"	mboattribute="jobplan.description"	displaytype="DESCRIPTION"/>
			<psdi:textinput label="Master PM:" 		gridrow="6" gridcol="2"		mbosetid="set"	query="true"	mboattribute="masterpm"	lookup="pm"/>
			<psdi:textinput 						gridrow="6" gridcol="3"		mbosetid="set"	query="true"	mboattribute="masterpm.description"	displaytype="DESCRIPTION"/>
		</psdi:grid>

		<!--Details Section-->
		<psdi:grid id="grid6"  colwidths="125,130,180,150,120,100,154" form="mainForm"	 vspacing="-4" border="true">
			<psdi:textinput label="Supervisor:"			gridrow="1" gridcol="2" 	mbosetid="set"	query="true"	mboattribute="supervisor"	lookup="labor"	menutype="normal"	applink="labor"/>
			<psdi:textinput label="Work Order Status:" 	gridrow="1" gridcol="4" 	mbosetid="set"	query="true"	mboattribute="wostatus"		lookup="valuelist"/>
			<psdi:textinput label="Storeroom:" 			gridrow="1" gridcol="6" 	mbosetid="set"	query="true"	mboattribute="storeloc"		lookup="storeroom" menutype="normal" applink="storeroom"/>
			<psdi:textinput label="Crew:"				gridrow="2" gridcol="2" 	mbosetid="set"	query="true"	mboattribute="crewid"		lookup="valuelist"/>
			<psdi:textinput label="WO Priority:"	 	gridrow="2" gridcol="4" 	mbosetid="set"	query="true"	mboattribute="priority"		displaytype="PRIORITYOP"/>
			<psdi:textinput	label="Lead Time Active?"	gridrow="2" gridcol="6" 	mbosetid="set"	query="true"	mboattribute="leadtimeactive"	displaytype="PRIORITYOP"/>
			<psdi:textinput label="GL Account:"			gridrow="3" gridcol="2" 	mbosetid="set"	query="true"	mboattribute="glaccount"	displaytype="GLACCOUNT"		lookup="glnavigator"/>
			<psdi:textinput label="Work Type:"		 	gridrow="3" gridcol="4" 	mbosetid="set"	query="true"	mboattribute="worktype"		lookup="worktype"/>
			<psdi:textinput	label="Lead Time (Days):"	gridrow="3" gridcol="6" 	mbosetid="set"	query="true"	mboattribute="leadtime"	/>
			<psdi:textinput label="Interruptible?"		gridrow="4" gridcol="2"		mbosetid="set"  query="true"	mboattribute="interruptable"	displaytype="PRIORITYOP"/>
			<psdi:textinput label="Search Location Hierarchy:"	gridrow="4" gridcol="4"  	mbosetid="set"	mboattribute="primarysyslocpm.ancestor"		query="true"	menutype="CUSTOM:DRILLDOWN,ASSETCAT,HYPERLINK" 	applink="location" />

		<psdi:grid id="grid11" buttons="2" top="100" form="mainForm">
			<psdi:button text="Find" name="commonqueryfind" default="true"/>
		 	<psdi:button text="Clear" name="commonqueryclear"/>
		</psdi:grid>

	</psdi:grid>
	<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>

<!-- end jsp\app\pm\qbe.jsp. -->