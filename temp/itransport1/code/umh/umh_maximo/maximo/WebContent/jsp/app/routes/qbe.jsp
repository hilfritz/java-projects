<!-- begin jsp\app\routes\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a Routes.  It is the main page of the Routes search.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1"  vspacing="-19" left="17" height="450" border="true">

      <psdi:grid id="grid2" vspacing="-3" border="true" colwidths="960">

	<psdi:grid id="grid3" colwidths="120,100,300,100,240" form="mainForm" >
		<!-- Row One -->
		<psdi:textinput label="Route:" 				gridrow="1" gridcol="2" 	mbosetid="set"	  mboattribute="route"  				query="true"  	displaytype="DEFAULT"/>
		<psdi:textinput title="Route Description:" 	gridrow="1" gridcol="3" 	mbosetid="set"	  mboattribute="description"	 		query="true"	displaytype="DESCRIPTION"  />
		<psdi:textinput label="Location:" 			gridrow="1" gridcol="5" 	mbosetid="set"	  mboattribute="route_stop.location"	query="true"   displaytype="DEFAULT" lookup="locations" 	menutype="EQLOC" 	applink="location"/>
		<psdi:textinput label="Equipment:" 			gridrow="2" gridcol="2" 	mbosetid="set"	  mboattribute="route_stop.eqnum"	    	query="true"   displaytype="DEFAULT" lookup="equipment" 	menutype="EQLOC" 	applink="equipmnt"/>
		<psdi:textinput label="Job Plan:" 			gridrow="2" gridcol="5" 	mbosetid="set"	  mboattribute="route_stop.jpnum"	    	query="true"   displaytype="DEFAULT" lookup="jobplan" 		menutype="normal" 	applink="jobplan"/>
       </psdi:grid>
       <psdi:grid id="grid4" buttons="2" form="mainForm">
             <psdi:button text="Find" 	name="commonqueryfind" default="true"/>
             <psdi:button text="Clear" 	name="commonqueryclear"/>
       </psdi:grid>

       </psdi:grid>

<!-- Save Query Grid -->
<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>

<!-- end jsp\app\routes\qbe.jsp. -->