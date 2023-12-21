<!-- begin jsp\app\precautn\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a precautions page.  It is the main page of the precautions search.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">
<!-- Search Grid 1 -->
<psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true">

	<psdi:grid id="grid2" left="8" vspacing="-3" border="true" colwidths="960">

	<psdi:grid id="grid3" colwidths="175,115,655" form="mainForm">
		<psdi:textinput label="Precaution:"	gridrow="1" gridcol="2"				mbosetid="set"			mboattribute="precautionid"			query="true" 		displaytype="DEFAULT"/>
		<psdi:textinput title="Precaution Description:" 					gridrow="1" gridcol="3"				mbosetid="set"			mboattribute="description"			query="true" 		displaytype="DESCRIPTION"/>
		<psdi:textinput label="Associated Hazard:"	gridrow="2" gridcol="2"		mbosetid="set"			mboattribute="hazardprec.hazardid"	query="true" 		displaytype="DEFAULT" menutype="normal"	applink="hazards"	lookup="hazards"/>
	</psdi:grid>

	<psdi:grid id="grid5" buttons="2" form="mainForm">
		<psdi:button text="Find" name="commonqueryfind" default="true"/>
	 	<psdi:button text="Clear" name="commonqueryclear"/>
	</psdi:grid>

</psdi:grid>

<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>

<!-- end jsp\app\precautn\qbe.jsp. -->
