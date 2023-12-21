<!-- begin jsp\app\storeroom\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp


This page is used to search by example for a storeroom.  It is the main page of the storeroom search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<br>

<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1" left="17"  vspacing="-19" height="450"  border="true">

	<psdi:grid id="grid2"  border="true" vspacing="-3"  >
			<psdi:grid id="grid4" colwidths="150,120"  form="mainForm"  >
				<psdi:textinput label="Storeroom:" 	gridrow="1" gridcol="2" mboattribute="LOCATION"			mbosetid="set"	query="true" />
				<psdi:textinput						gridrow="1" gridcol="3" mboattribute="DESCRIPTION"		mbosetid="set"	displaytype="DESCRIPTION"   query="true"/>
			</psdi:grid>

		<psdi:grid id="grid6" buttons="2"    form="mainForm">
			<psdi:button text="Find" 	name="commonqueryfind" default="true"/>
		 	<psdi:button text="Clear" 	name="commonqueryclear"/>
		</psdi:grid>
	</psdi:grid>


<%@ include file="../../common/system/querysave.jsp" %>


</psdi:grid>
</form>



<!-- end jsp\app\storeroom\qbe.jsp. -->