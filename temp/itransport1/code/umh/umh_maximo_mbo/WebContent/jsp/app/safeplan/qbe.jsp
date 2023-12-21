<!-- begin jsp\app\safeplan\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a safety plan.  It is the main page of the safety plans search.

Copyright 2000-2002 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1" vspacing="-19" height="450" border="true" left="17">

      <psdi:grid id="grid2" vspacing="-3" border="true" colwidths="960">

      <psdi:grid id="grid3" colwidths="160,110,200,285,170" form="mainForm">
            <psdi:textinput label="Safety Plan:"			 gridrow="1" gridcol="2"			mbosetid="set"		mboattribute="safetyplanid"					query="true" 	displaytype="DEFAULT"/>
            <psdi:textinput title="Safety Plan Description:" 								 gridrow="1" gridcol="3"			mbosetid="set"		mboattribute="description"					query="true" 	displaytype="DESCRIPTION"/>
            <psdi:textinput label="Modified By:"			 gridrow="1" gridcol="5"			mbosetid="set"		mboattribute="changeby"						query="true" 	displaytype="DEFAULT"	/>
            <psdi:textinput	label="Equipment Work Asset:"	 gridrow="2" gridcol="2" 		mbosetid="set"		mboattribute="spworkasset.workequipment"	            query="true" 	displaytype="DEFAULT"		lookup="equipment" menutype="EQLOC" applink="equipmnt"/>
            <psdi:textinput title="Eq / Loc Description:"    gridrow="2" gridcol="3"             mbosetid="set"          mboattribute="spworkasset.assetdescription"           query="true"      displaytype="DESCRIPTION" />
            <psdi:textinput	label="Modified Date:"			 gridrow="2" gridcol="5" 		mbosetid="set"		mboattribute="changedate"					query="true" 	displaytype="DATETIME"		lookup="datelookup" />
            <psdi:textinput	label="Location Work Asset:"	 gridrow="3" gridcol="2" 		mbosetid="set"		mboattribute="spworkasset.worklocation"		      query="true" 	displaytype="DEFAULT"		lookup="locations" menutype="EQLOC" applink="location"/>
            <psdi:textinput	label="Hazard:"	                 gridrow="3" gridcol="4" 		mbosetid="set"		mboattribute="hazard.hazardid"	                  query="true" 	displaytype="DEFAULT"/>
      </psdi:grid>

      <psdi:grid id="grid5" buttons="2" form="mainForm">
            <psdi:button text="Find" name="commonqueryfind" default="true"/>
            <psdi:button text="Clear" name="commonqueryclear"/>
      </psdi:grid>

</psdi:grid>

<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>
<!-- end jsp\app\safeplan\qbe.jsp. -->