<!-- begin jsp\app\failure\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a failure code.  It is the main page of the failure codes search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1" left="17" vspacing="-19" height="450" border="true">

	<psdi:grid id="grid2"   vspacing="-3" border="true" colwidths="175,90,695"	form="mainForm">

		<psdi:textinput label="Failure Class:"	gridrow="1" gridcol="2"			mbosetid="set"		mboattribute="failurecode"						displaytype="DEFAULT"		query="true"/>
		<psdi:textinput 						gridrow="1" gridcol="3"			mbosetid="set"		mboattribute="failurecode.description"			displaytype="DESCRIPTION"	query="true"/>

	<psdi:grid id="grid4" buttons="2" form="mainForm" top="30">
		<psdi:button text="Find" name="commonqueryfind" default="true"/>
	 	<psdi:button text="Clear" name="commonqueryclear"/>
	</psdi:grid>

</psdi:grid>



<%@ include file="../../common/system/querysave.jsp" %>


</psdi:grid>
</form>

<!-- end jsp\app\failure\qbe.jsp. -->