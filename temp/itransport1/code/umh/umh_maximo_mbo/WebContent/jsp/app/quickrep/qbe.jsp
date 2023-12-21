<!-- begin jsp\app\quickrep\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a work order.  It is the main page of the quick reporting search.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1" left="17" height="450" vspacing="-19"  border="true">

	<psdi:grid id="grid2" left="8"  vspacing="-3" border="true" colwidths="960">


	<psdi:grid id="grid3" colwidths="110,145,130,300,125"	 form="mainForm"  >

			<psdi:textinput label="Work Order:" 			gridrow="1" gridcol="2" mbosetid="set"		mboattribute="wonum"		query="true" />
			<psdi:textinput	title="Work Order Description:"	gridrow="1" gridcol="3" mbosetid="set"		mboattribute="description"	displaytype="DESCRIPTION"	query="true"	/>
			<psdi:textinput label="Status:" 				gridrow="1" gridcol="5" mbosetid="set"		mboattribute="status"		query="true"	lookup="valuelist" />
			<psdi:textinput label="Location:" 				gridrow="2" gridcol="2" mbosetid="set"		mboattribute="location"		query="true"	lookup="locations" 		menutype="eqloc" 	applink="location" />
			<psdi:textinput	title="Location Description:"	gridrow="2" gridcol="3" mbosetid="set"		mboattribute="location.description"	displaytype="DESCRIPTION"	query="true"		/>
			<psdi:textinput label="GL Account:"				gridrow="2" gridcol="5" mbosetid="set"  	mboattribute="glaccount"  	displaytype="DEFAULT" lookup="glnavigator"	query="true" />
			<psdi:textinput label="Equipment:"				gridrow="3" gridcol="2" mbosetid="set"		mboattribute="eqnum"		query="true"	lookup="equipment" 		menutype="eqloc" 	applink="equipmnt" />
			<psdi:textinput title="Equipment Description:"	gridrow="3" gridcol="3" mbosetid="set"		mboattribute="equipment.description"	displaytype="DESCRIPTION"	query="true"	/>
			<psdi:textinput label="Is Task?"				gridrow="3" gridcol="5" mbosetid="set"		mboattribute="istask" 		displaytype="YORN"	query="true"/>

			<psdi:label text="From"					gridrow="4" gridcol="2" align="center" style="bold" adjleft="-20" />
			<psdi:label text="To"					gridrow="4" gridcol="3" align="center" style="bold" adjleft="-18" />
			<psdi:textinput label="History?" 		gridrow="4" gridcol="5" mbosetid="set"	mboattribute="historyflag"					displaytype="YORN"			query="true"/>

			<psdi:textinput label="Reported Date:"	gridrow="5" gridcol="2" mbosetid="set"	mboattribute="reportdate"	prepend=">="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput title="Reported Date:"	gridrow="5" gridcol="3" mbosetid="set"	mboattribute="reportdate"	prepend="<="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />

			<psdi:textinput label="Reported By:" 	gridrow="5" gridcol="5" mbosetid="set"	mboattribute="reportedby"	query="true"	lookup="laboronly" 	menutype="normal" 	applink="labor" />
	</psdi:grid>

	<psdi:grid id="grid5" buttons="2" form="mainForm">
		<psdi:button text="Find" name="commonqueryfind" default="true"/>
	 	<psdi:button text="Clear" name="commonqueryclear"/>
	</psdi:grid>

</psdi:grid>

	<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>


<!-- end jsp\app\quickrep\qbe.jsp. -->