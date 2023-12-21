<!-- begin jsp\app\location\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a location.  It is the main page of the locations search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp">

 <psdi:grid id="grid1" left="17" vspacing="-19" height="450" border="true" >

	<psdi:grid id="grid2" vspacing="-3"  border="true">

	<psdi:grid id="grid3" colwidths="120,110,325,155,240"	 form="mainForm" >

		<psdi:textinput label="Location:" 			gridrow="1" gridcol="2" 	title="Location"					mbosetid="set"  mboattribute="location"					displaytype="DEFAULT" 	 	query="true" menutype="CUSTOM:ASSETCAT"	/>
		<psdi:textinput								gridrow="1" gridcol="3"  	title="Location Description"		mbosetid="set"	mboattribute="description"  			displaytype="DESCRIPTION"	query="true"	displaytype="DESCRIPTION"		longdescreadonly="true"	/>
		<psdi:textinput label="Type:" 				gridrow="1" gridcol="5" 	title="Type"						mbosetid="set"	mboattribute="type"						displaytype="DEFAULT"		query="true"	lookup="valuelist"	 />

	</psdi:grid>

	<psdi:grid id="grid4" colwidths="120,115,180,135,160,240" form="mainForm" >
		<psdi:textinput label="Failure Class:" 		gridrow="1" gridcol="2" 				title="Failure Code"				mbosetid="set"	mboattribute="locoper.failurecode"		displaytype="DEFAULT"		query="true" 	lookup="failureclass"  menutype="normal"	applink="failure" applinkreturn="failurecode"/>
 		<psdi:textinput label="Status:"				gridrow="1" gridcol="4" 				title="Status"						mbosetid="set"	mboattribute="locoper.status"		 	size="13"					query="true"	lookup="valuelist" />
		<psdi:textinput label="Priority:"	 		gridrow="1" gridcol="6" 				title="Priority"					mbosetid="set"	mboattribute="locoper.locpriority" 		displaytype="DEFAULT"		query="true"	lookup="valuelist" />

		<psdi:textinput label="Item:" 				gridrow="2" gridcol="2"  				title="Item"						mbosetid="set"	mboattribute="locoper.itemnum"		 	displaytype="DEFAULT"		query="true"	lookup="item" 					menutype="item"		applink="item"	secondapplink="inventor"/>
		<psdi:textinput label="Belongs To:"			gridrow="2" gridcol="4"  				title="Location Parent"				mbosetid="set"	mboattribute="LOCHIERLOCONLY.parent"	displaytype="DEFAULT"		query="true"	lookup="locations" 				menutype="eqlochier" 	 size="13"/>
		<psdi:textinput label="Internal Labor Account:"			gridrow="2" gridcol="6"	  	title="Internal Labor Account"		mboattribute="intlabrec"	 		mbosetid="set"	displaytype="GLACCOUNT"		query="true"	lookup="glnavigator"/>

		<psdi:textinput label="GL Account:"  	   	gridrow="3" gridcol="2"    	   			title="Gl Account"					mbosetid="set"	mboattribute="glaccount" 				displaytype="GLACCOUNT"		query="true"	lookup="glnavigator" />
		<psdi:textinput label="Calendar:"		   	gridrow="3" gridcol="4"  				title="Calendar"					mbosetid="set"	mboattribute="locoper.calnum"			displaytype="DEFAULT" 		query="true"	lookup="calendar" size="13"/>
		<psdi:textinput label="System:" 			gridrow="3" gridcol="6" 				title="Location System ID"	 		mbosetid="set"  mboattribute="LOCHIERLOCONLY.systemid"	displaytype="DEFAULT" 		query="true" 	lookup="system"/>
	</psdi:grid>

	<psdi:grid id="grid5" colwidths="120,130,20,135" form="mainForm" >
		<psdi:label text="From"			 			gridrow="1" gridcol="2"  align="center" style="bold"/>
		<psdi:label text="To"			 			gridrow="1" gridcol="4"  align="center" style="bold"/>
		<psdi:textinput label="Warranty Date:"	   	gridrow="2" gridcol="2"  title="Warranty Date"	mbosetid="set"	mboattribute="locoper.warrantyexpdate"	  prepend=">=" displaytype="DATETIME" 		query="true"	lookup="datelookup" />
		<psdi:textinput label=""	   				gridrow="2" gridcol="4"  title="Warranty Date"	mbosetid="set"	mboattribute="locoper.warrantyexpdate"	  prepend="<=" displaytype="DATETIME" 		query="true"	lookup="datelookup" />
	</psdi:grid>

	<psdi:grid id="grid6" buttons="2" form="mainForm" colwidths="960">

		<psdi:button text="Find" name="commonqueryfind" default="true"/>
	 	<psdi:button text="Clear" name="commonqueryclear"/>

	</psdi:grid>

</psdi:grid>

<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>


<!-- end jsp\app\location\qbe.jsp. -->