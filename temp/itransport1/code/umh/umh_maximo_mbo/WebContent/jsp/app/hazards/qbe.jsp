<!-- begin jsp\app\hazards\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a safety hazard.  It is the main page of the safety hazards search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->

 <psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true">

	<psdi:grid id="grid2" vspacing="-3" border="true" colwidths="960">


	<psdi:grid id="grid3" colwidths="110,113,280,175,260" form="mainForm">
		<psdi:textinput label="Hazard:"					gridrow="1" gridcol="2"		mbosetid="set"		mboattribute="hazardid"			query="true" 	displaytype="DEFAULT"/>
		<psdi:textinput title="Hazard Description:"			gridrow="1" gridcol="3"		mbosetid="set"		mboattribute="description"		query="true" 	displaytype="DESCRIPTION"/>
		<psdi:textinput label="Type:"					gridrow="1" gridcol="5"		mbosetid="set"		mboattribute="hazardtype"		query="true" 	displaytype="PHONE"		lookup="valuelist"/>
	</psdi:grid>

	<psdi:grid id="grid4" colwidths="110,113,150,105,200,260" form="mainForm">
		<psdi:textinput	label="Precautions:"			gridrow="1" gridcol="2" 	mbosetid="set"		mboattribute="precautionenabled"	query="true"	displaytype="PRIORITYOP"/>
		<psdi:textinput	label="Hazardous Materials:"	gridrow="1" gridcol="4" 	mbosetid="set"		mboattribute="hazmatenabled"		query="true"	displaytype="PRIORITYOP"/>
		<psdi:textinput	label="Tag Out Procedures:"		gridrow="1" gridcol="6" 	mbosetid="set"		mboattribute="tagoutenabled"		query="true"	displaytype="PRIORITYOP"/>
	</psdi:grid>

	<psdi:grid id="grid5" buttons="2" form="mainForm" colwidths="940">
		<psdi:button text="Find" name="commonqueryfind" default="true"/>
	 	<psdi:button text="Clear" name="commonqueryclear"/>
	</psdi:grid>

</psdi:grid>

<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>

<!-- end jsp\app\hazards\qbe.jsp. -->