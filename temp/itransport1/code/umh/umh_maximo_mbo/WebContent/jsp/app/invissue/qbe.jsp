<!-- begin jsp\app\invissue\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for  invissue.  It is the main page of the invissue search.

Copyright MRO.com, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp" >

<psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true">
	<psdi:grid id="grid2" vspacing="-3"  border="true" >
		<psdi:grid id="grid3" colwidths="160,120,280"	 form="mainForm"  >
			<psdi:textinput label="Storeroom:" 		gridrow="1" gridcol="2" title="Storeroom"				mbosetid="set"		mboattribute="location"					displaytype="DEFAULT"		query="true"		 	 />
			<psdi:textinput							gridrow="1" gridcol="3" title="Location Description"	mbosetid="set"		mboattribute="description"				displaytype="DESCRIPTION"	query="true"	/>
		</psdi:grid>

		<psdi:grid id="grid5" buttons="2" form="mainForm">

			<psdi:button text="Find" 	name="commonqueryfind" default="true"/>
		 	<psdi:button text="Clear" 	name="commonqueryclear"/>

		</psdi:grid>
	</psdi:grid>
<%@ include file="../../common/system/querysave.jsp" %>
</psdi:grid>

</form>
<!-- end jsp\app\invissue\qbe.jsp. -->