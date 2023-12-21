<!-- begin jsp\app\inventor\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for inventory.  It is the main page of the inventory search.

Copyright MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<psdi:grid id="grid1"  vspacing="-19" height="450" left="17" border="true">
	<psdi:grid id="grid2"  border="true" vspacing="-3">

	<psdi:grid id="grid3" colwidths="160,115,200,30,150,60,130,100" form="mainForm" >

			<psdi:textinput label="Item:" 			gridrow="1" gridcol="2" title="Item Number"					mbosetid="set"   	mboattribute="itemnum"					displaytype="DEFAULT" 		lookup="item"  query="true" menutype="item"/>
			<psdi:textinput							gridrow="1" gridcol="3" title="Item Description"			mbosetid="set"  	mboattribute="item.description"			displaytype="DESCRIPTION"	query="true"	 	/>
			<psdi:textinput label="Lot Type:"  		gridrow="1" gridcol="6" title="Lotted Item"					mbosetid="set"   	mboattribute="item.lottype"				displaytype="DEFAULT" 		query="true" lookup="valuelist" 		/>
			<psdi:textinput label="Bin:"  			gridrow="1" gridcol="8" title="Bin"							mbosetid="set"   	mboattribute="binnum"  					displaytype="DEFAULT" 		query="true" 		/>
			
			<psdi:textinput label="Storeroom:" 		gridrow="2" gridcol="2" title="Storeroom"					mbosetid="set"   	mboattribute="location"					displaytype="DEFAULT" 		query="true" 							menutype="normal"			applink="storeroom"	lookup="storeroom" />
			<psdi:textinput							gridrow="2" gridcol="3" title="Storeroom Description"		mbosetid="set"  	mboattribute="locations.description"	displaytype="DESCRIPTION"	query="true"	 	/>
			<psdi:textinput label="Stock Type:"  	gridrow="2" gridcol="6" title="Stock Type"					mbosetid="set"   	mboattribute="item.stocktype"  			displaytype="DEFAULT" 		query="true" lookup="valuelist" 		/>
			<psdi:textinput label="Hazard:"			gridrow="2" gridcol="8"	title="Hazard"						mbosetid="set"		mboattribute="item.hazardid"  			displaytype="DEFAULT"	   	query="true" lookup="hazards" menutype="normal"  applink="hazards"/>
			
			<psdi:textinput label="Primary Vendor:" gridrow="3" gridcol="2" title="Primary Vendor"				mbosetid="set"   	mboattribute="vendor"					displaytype="DEFAULT" 		query="true" lookup="companies" menutype="normal" applink="company" />
			<psdi:textinput							gridrow="3" gridcol="3" title="Primary Vendor Description" 	mbosetid="set"   	mboattribute="vendor.name" 			  	displaytype="DESCRIPTION"	query="true"	 	/>
			<psdi:textinput label="Catalog #:"		gridrow="3" gridcol="6"	title="Catalog Code"  				mbosetid="set"		mboattribute="catalogcode"  		 	displaytype="DEFAULT"	   	query="true" />

			<psdi:textinput label="Manufacturer:" 	gridrow="4" gridcol="2" title="Manufacturer"				mbosetid="set"   	mboattribute="manufacturer"	  			displaytype="DEFAULT" 		query="true" lookup="companies" menutype="normal" applink="company" />
			<psdi:textinput							gridrow="4" gridcol="3" title="Manufacturer Description" 	mbosetid="set"   	mboattribute="manufacturer.name" 		displaytype="DESCRIPTION"	query="true"	 	/>
			<psdi:textinput label="Model:"			gridrow="4" gridcol="6"	title="Model"						mbosetid="set"		mboattribute="modelnum"  				displaytype="DEFAULT"	   	query="true" />

			<psdi:textinput label="Stock Category:"	gridrow="5" gridcol="2"	title="Stock Category"				mbosetid="set"		mboattribute="category" 		 	  	displaytype="DEFAULT"			lookup="valuelist" query="true" />
			<psdi:textinput label="ABC Type:"		gridrow="5" gridcol="6"	title="ABC Type"					mbosetid="set"		mboattribute="abctype" 			 		displaytype="DEFAULT"	   	query="true" lookup="valuelist"	  />
			<psdi:textinput	label="Rotating?" 		gridrow="5" gridcol="8"	title="Rotating"					mbosetid="set"  	mboattribute="item.rotating"   			displaytype="YORN"	 		query="true"			/>




	</psdi:grid>

	<psdi:grid id="grid4" buttons="2" form="mainForm">
		<psdi:button text="Find" 	name="commonqueryfind" default="true"/>
	 	<psdi:button text="Clear" 	name="commonqueryclear"/>
	</psdi:grid>
	</psdi:grid>

<%@ include file="../../common/system/querysave.jsp" %>
</psdi:grid>

</form>

<!-- end jsp\app\inventor\qbe.jsp. -->