<!-- begin jsp\app\craft\qbe.jsp. -->
<%-- 
*********************************************************************************************************
Name: qbe.jsp
		
This page is used to search by example for a Craft.  It is the main page of the Craft search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1" left="17" vspacing="-19" height="450" border="true"	colwidths="980"	>

	<psdi:grid id="grid2" 	border="true" vspacing="-3">                         


	<psdi:grid id="grid3" colwidths="125,115,280,95,250" form="mainForm">
		<!-- Row One -->			
		<psdi:textinput label="Craft:" 				gridrow="1" gridcol="2" mboattribute="laborcode"			mbosetid="set"	query="true"  />
		<psdi:textinput								gridrow="1" gridcol="3" mboattribute="name" 				mbosetid="set"	displaytype="DESCRIPTION"   	query="true" 	/>
		<psdi:textinput label="Pay Rate:"			gridrow="1" gridcol="5" mboattribute="payrate"			mbosetid="set"	query="true" />
	</psdi:grid>

	<psdi:grid id="grid4" colwidths="125,45,70,250,125,250" form="mainForm">
		<psdi:textinput label="Outside?"				gridrow="1" gridcol="2" mboattribute="outside"			mbosetid="set"	displaytype="PRIORITYOP" query="true"/>
		<psdi:textinput label="Calendar:" 				gridrow="1" gridcol="4" mboattribute="calnum" 			mbosetid="set"	query="true" lookup="calendar"   />		
		<psdi:textinput label="Overtime Scale:" 		gridrow="1" gridcol="6" mboattribute="otscale" 			mbosetid="set"	query="true" 	lookup="valuelist" />
	</psdi:grid>
								
	<psdi:grid id="grid5" buttons="2" form="mainForm"> 
		<psdi:button text="Find" name="commonqueryfind" default="true"/>
	 	<psdi:button text="Clear" name="commonqueryclear"/>
	</psdi:grid>
			
</psdi:grid>

<!-- Save Query Grid -->

<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>

<!-- end jsp\app\craft\qbe.jsp. -->