<!-- begin jsp\app\labrep\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a labor report.  It is the main page of the labor reporting search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1" left="17" vspacing="-19" height="450" border="true">

	<psdi:grid id="grid2" vspacing="-3" border="true" colwidths="960">


	<psdi:grid id="grid3" colwidths="150,100,680"  form="mainForm"	left="14">
		<psdi:textinput label="Labor/Craft:"			gridrow="1" 	gridcol="2"	mboattribute="laborcode"				mbosetid="set"		query="true" 	displaytype="DEFAULT"/>
		<psdi:textinput title="Labor/Craft Description:"	gridrow="1" 	gridcol="3"	mboattribute="name"					mbosetid="set"		query="true" 	displaytype="DESCRIPTION"/>

	</psdi:grid>


	<psdi:grid id="grid4" colwidths="150,135,107,150,200" form="mainForm"	vspacing="-2" title="&nbsp;&nbsp;&nbsp;&nbsp;Return Laborers who have at least one transaction that matches the following criteria:" titlealign="left"	left="14">
		<psdi:textinput label="Work Type:"			gridrow="2" gridcol="2"	mboattribute="labtrans.transtype"		mbosetid="set"		query="true" 	displaytype="DEFAULT"					lookup="valuelist"/>
		<psdi:textinput label="Approved (Y/N)?"	gridrow="2"	gridcol="4"	mboattribute="labtrans.genapprservreceipt" mbosetid="set"	query="true"	displaytype="YORN"/>

		<psdi:label text="From"			 			gridrow="3" gridcol="2"  align="center" style="bold"/>
		<psdi:label text="To"	  align="center"	gridrow="3" gridcol="3"  align="center" style="bold"/>

		<psdi:textinput label="Transaction Date"	title="From Date" gridrow="4"	gridcol="2"	mboattribute="labtrans.startdate" 		mbosetid="set"		query="true"	displaytype="DATETIME"  		prepend=">="	lookup="datelookup" />
		<psdi:textinput label="" title="To Date"	gridrow="4"	gridcol="3"	mboattribute="labtrans.finishdate" 	mbosetid="set"		query="true"	displaytype="DATETIME"  		prepend="<="	lookup="datelookup" />
	</psdi:grid>




	<psdi:grid id="grid6" buttons="2" form="mainForm" colwidths="677">
		<psdi:button text="Find" name="commonqueryfind" default="true"/>
	 	<psdi:button text="Clear" name="commonqueryclear"/>
	</psdi:grid>

</psdi:grid>



<%@ include file="../../common/system/querysave.jsp" %>


</psdi:grid>
</form>

<!-- end jsp\app\labrep\qbe.jsp. -->