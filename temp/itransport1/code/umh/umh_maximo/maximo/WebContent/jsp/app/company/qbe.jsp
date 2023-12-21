<!-- begin jsp\app\company\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a company.  It is the main page of the companies search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1"  vspacing="-19" left="17" height="450" border="true">
	<psdi:grid id="grid2" left="8"  vspacing="-3" border="true" colwidths="960">

	<psdi:grid id="grid3" colwidths="120,95,120,155,100,100,100,160" form="mainForm" gridpadding="10">
		<psdi:textinput label="Company:"		gridrow="1" gridcol="2"			mbosetid="set"		mboattribute="company"			displaytype="DEFAULT"	query="true"	/>
		<psdi:textinput 						gridrow="1" gridcol="3"			mbosetid="set"		mboattribute="name"				displaytype="DESCRIPTION"		query="true"	/>
		<psdi:textinput label="Customer #:"		gridrow="2" gridcol="2"			mbosetid="set"		mboattribute="customernum"		displaytype="DEFAULT"	query="true"/>
		<psdi:textinput label="Company Type:"	gridrow="2" gridcol="4"			mbosetid="set"		mboattribute="type"				displaytype="DEFAULT"		query="true"	lookup="valuelist"/>
		<psdi:textinput label="Home Page:"		gridrow="2" gridcol="6"			mbosetid="set"		mboattribute="homepage"			displaytype="DEFAULT"	query="true"/>
		<psdi:textinput label="DUNS #:"			gridrow="2" gridcol="8"			mbosetid="set"		mboattribute="dunsnum"			displaytype="DEFAULT"	query="true"/>
	</psdi:grid>

	<psdi:grid id="grid5" buttons="2" form="mainForm">
		<psdi:button text="Find" name="commonqueryfind" default="true"/>
	 	<psdi:button text="Clear" name="commonqueryclear"/>
	</psdi:grid>

</psdi:grid>

<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>
<!-- end jsp\app\company\qbe.jsp. -->