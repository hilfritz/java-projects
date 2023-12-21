<!-- begin jsp\app\assignqu\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a labor group.  It is the main page of the labor groups search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1" left="17" vspacing="-19" height="450" border="true"	>

	<psdi:grid id="grid1" vspacing="-3" colwidths="155,100,705" form="mainForm" border="true"	gridpadding="15">
		<psdi:textinput label="Labor Group:"		gridrow="1" gridcol="2"	mboattribute="woassignmntqueueid"		mbosetid="set"				displaytype="DEFAULT"	query="true"/>
		<psdi:textinput title="Description"		gridrow="1" gridcol="3"	mboattribute="description"			mbosetid="set"				displaytype="DESCRIPTION"	query="true"/>

		<psdi:grid id="grid5" buttons="2" form="mainForm"	top="40">
			<psdi:button text="Find" name="commonqueryfind" default="true"/>
		 	<psdi:button text="Clear" name="commonqueryclear"/>
		</psdi:grid>

	</psdi:grid>



<%@ include file="../../common/system/querysave.jsp" %>


</psdi:grid>
</form>

<!-- end jsp\app\assignqu\qbe.jsp. -->