<!-- begin jsp\app\equipmnt\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for an equipment.  It is the main page of the Equipment search.

Copyright MRO.com, Inc.
*********************************************************************************************************
	--%>


<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp" >

<psdi:grid id="grid1" left="17" vspacing="-19"  border="true" height="450">
	<psdi:grid id="grid2" left="8"  border="true" colwidths="960" vspacing="-3">

	<psdi:grid id="grid3" colwidths="115,118,290,130,140,135" form="mainForm"  >
		<psdi:textinput label="Equipment:" 		gridrow="1" gridcol="2" 	title="Equipment"				mbosetid="set"   	mboattribute="EQNUM"					displaytype="DEFAULT" 					query="true" 	menutype="CUSTOM:ASSETCAT" />
		<psdi:textinput							gridrow="1" gridcol="3"  	title="Equipment Description"	mbosetid="set"   	mboattribute="description"				displaytype="DESCRIPTION"				query="true"	 	/>
		<psdi:label text="From"			 		gridrow="1" gridcol="5"  align="center" style="bold"/>
		<psdi:label text="To"			 		gridrow="1" gridcol="6"  align="center" style="bold"/>

		<psdi:textinput label="Belongs To:" 		gridrow="2" gridcol="2" 	title="Belongs To"				mbosetid="set"   	mboattribute="PARENT"		 					displaytype="DEFAULT"					query="true"	lookup="equipment" 		menutype="eqlochier" 	 />
		<psdi:textinput								gridrow="2" gridcol="3"  	title="Equipment Description"	mbosetid="set"   	mboattribute="parent.description"				displaytype="DESCRIPTION"				query="true"	 	/>
		<psdi:textinput label="Installation Date:"	gridrow="2" gridcol="5"  	title="Installation Date"	mbosetid="set"	 		mboattribute="installdate" 	prepend=">=" 		displaytype="DATETIME"	query="true"	lookup="datelookup" />
		<psdi:textinput label=""					gridrow="2" gridcol="6"  	title="Installation Date"	mbosetid="set"			mboattribute="installdate" 	prepend="<=" 		displaytype="DATETIME"	query="true"	lookup="datelookup" />

		<psdi:textinput label="Location:" 		gridrow="3" gridcol="2"  	title="Location"				mbosetid="set"		mboattribute="location"					displaytype="DEFAULT"					query="true"	lookup="locations" 		menutype="eqloc" 					applink="location" />
		<psdi:textinput							gridrow="3" gridcol="3"   	title="Location Description"	mbosetid="set"		mboattribute="location.description"		displaytype="DESCRIPTION"				query="true"	/>
		<psdi:textinput label="Warranty Date:"	gridrow="3" gridcol="5"  	title="Warranty Date"			mbosetid="set"	 	mboattribute="warrantyexpdate"	prepend=">="		displaytype="DATETIME"	query="true" 	lookup="datelookup"	/>
		<psdi:textinput label=""				gridrow="3" gridcol="6"  	title="Warranty Date"			mbosetid="set"	 	mboattribute="warrantyexpdate" 	prepend="<=" 		displaytype="DATETIME"	query="true"	lookup="datelookup" />

		<psdi:textinput label="Bin:"			gridrow="4" gridcol="2" 	title="Bin"						mbosetid="set"		mboattribute="binnum"					displaytype="DEFAULT"					query="true"	 />
		<psdi:textinput label="Modified Date:"  gridrow="4" gridcol="5" 	title="Modified Date"	mbosetid="set"		mboattribute="changedate"	prepend=">="			displaytype="DATETIME"	query="true"  	lookup="datelookup"/>
		<psdi:textinput label=""				gridrow="4" gridcol="6"  	title="Modified Date"	mbosetid="set"	 	mboattribute="changedate" 	prepend="<=" 			displaytype="DATETIME"	query="true"	lookup="datelookup" />

		
		<psdi:textinput label="Item:"			gridrow="5" gridcol="2"  	title="Item"					mbosetid="set"		mboattribute="itemnum"					displaytype="DEFAULT"					query="true"	lookup="item" 		menutype="item" 	applink="item" secondapplink="inventor"/>
		<psdi:textinput 						gridrow="5" gridcol="3"     title="Item Description"		mbosetid="set"		mboattribute="item.description"			displaytype="DESCRIPTION"				query="true"/>

		<psdi:textinput label="Manufacturer:" 	gridrow="6" gridcol="2" 	title="Manufacturer"				mbosetid="set"		mboattribute="manufacturer"  										displaytype="DEFAULT"		query="true"		lookup="companies"  	menutype="normal"	applink="company" />
		<psdi:textinput 						gridrow="6" gridcol="3"  	title="Manufacturer Description"	mbosetid="set"		mboattribute="manufacturer.name"									displaytype="DESCRIPTION"	query="true"	/>

		<psdi:textinput label="Vendor:"			gridrow="7" gridcol="2" 	title="Vendor"					mbosetid="set"		mboattribute="vendor"					displaytype="DEFAULT"					query="true"	lookup="companies"  	menutype="normal"					applink="company"/>
		<psdi:textinput 						gridrow="7" gridcol="3"  	title="Vendor Description"	mbosetid="set"		mboattribute="companies.name"									displaytype="DESCRIPTION"	query="true"	/>
	</psdi:grid>


	<psdi:grid id="grid99" colwidths="233,175,100,173,100,100" form="mainForm" gridpadding="10" >
		<psdi:textinput label="Search Location Hierarchy:"	gridrow="1" gridcol="2"  	title="Search Location Hierarchy"	mbosetid="set"		mboattribute="PRIMARYSYSLOCEQ.ancestor"															query="true"		lookup="locations" 		menutype="eqloc" 	applink="location" />
		<psdi:textinput label="Failure Class:"	gridrow="1"		gridcol="4"  	title="Failure Class"		mbosetid="set"		mboattribute="failurecode"							displaytype="DEFAULT"	query="true"  	lookup="failureclass"			menutype="normal" 		applink="failure"	 applinkreturn="failurecode"	/>
		<psdi:textinput label="Modified By:"   	gridrow="1" 	gridcol="6" 	title="Modified By"			mbosetid="set"		mboattribute="changeby"								displaytype="DEFAULT"	query="true"	/>

		<psdi:textinput label="Location Type:"	gridrow="2" 	gridcol="2" 	title="Location Type"				mbosetid="set"		mboattribute="location.type"										displaytype="DEFAULT"		query="true"	 />
		<psdi:textinput label="Serial #:"		gridrow="2" 	gridcol="4" 	title="Serial"				mbosetid="set"		mboattribute="serialnum"							displaytype="DEFAULT"	query="true"	/>
		<psdi:textinput label="Priority:"		gridrow="2" 	gridcol="6"  	title="Priority"			mbosetid="set"		mboattribute="priority"								displaytype="DEFAULT"	query="true"	/>

		<psdi:textinput label="Asset:"			gridrow="3" 	gridcol="2" 	title="Asset"				mbosetid="set"		mboattribute="assetnum"	displaytype="DEFAULT"	query="true"	/>
		<psdi:textinput label="Calendar:" 		gridrow="3" 	gridcol="4" 	title="Calendar"			mbosetid="set"		mboattribute="calnum" displaytype="DEFAULT" 	query="true"	lookup="calendar"/>

	</psdi:grid>


	<psdi:grid id="grid5" buttons="2" form="mainForm" colwidths="960">
		<psdi:button text="Find" 	name="commonqueryfind" default="true" />
	 	<psdi:button text="Clear" 	name="commonqueryclear"/>

	</psdi:grid>
</psdi:grid>

<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>

</form>
<!-- end jsp\app\equipmnt\qbe.jsp. -->