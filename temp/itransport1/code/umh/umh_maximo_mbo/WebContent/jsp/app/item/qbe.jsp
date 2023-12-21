<!-- begin jsp\app\item\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp


This page is used to search by example for an item.  It is the main page of the item search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
	<psdi:grid id="grid1" left="17" vspacing="-19" height="450" border="true">

		<psdi:grid id="grid5"  colwidths="125,115,200,190,160,170" vspacing="-3" form="mainForm"  border="true" >
			<psdi:textinput 	label="Item:" 			  	gridrow="1" gridcol="2" mboattribute="ITEMNUM"			mbosetid="set"	query="true"	menutype="item"/>
			<psdi:textinput 	title="Item Description"  	gridrow="1" gridcol="3" mboattribute="DESCRIPTION"		mbosetid="set"	displaytype="DESCRIPTION"  query="true"/>
			<psdi:textinput 	label="Stock Type:" 		gridrow="2" gridcol="2" mboattribute="STOCKTYPE"			mbosetid="set"	query="true"	lookup="valuelist"   			/>
			<psdi:textinput 	label="Hazard:" 			gridrow="2" gridcol="4" mboattribute="HAZARDID"				mbosetid="set"	query="true"	lookup="hazards"  menutype="normal" applink="hazards" />
			<psdi:textinput  	label="Add as Spare Part?" 	gridrow="2" gridcol="6" mboattribute="SPAREPARTAUTOADD"	  	mbosetid="set"	query="true"	displaytype="PRIORITYOP"/>
			<psdi:textinput 	label="Lot Type:" 			gridrow="3" gridcol="2" mboattribute="LOTTYPE"				mbosetid="set"	query="true"	lookup="valuelist"    		/>
			<psdi:textinput 	label="MSDS:" 				gridrow="3" gridcol="4" mboattribute="MSDSNUM"				mbosetid="set"	query="true" 	displaytype="default"			/>
			<psdi:textinput  	label="Inspect On Receipt?" gridrow="3" gridcol="6" mboattribute="INSPECTIONREQUIRED"	mbosetid="set"	query="true" 	displaytype="PRIORITYOP"/>
			<psdi:textinput  	label="Rotating?" 			gridrow="4" gridcol="2" mboattribute="ROTATING"				mbosetid="set"	query="true" 	displaytype="PRIORITYOP"/>
			<psdi:textinput  	label="Capitalized?" 		gridrow="4" gridcol="4" mboattribute="CAPITALIZED"			mbosetid="set"	query="true" 	displaytype="PRIORITYOP"/>
			<psdi:textinput  	label="Outside?" 			gridrow="4" gridcol="6" mboattribute="OUTSIDE"				mbosetid="set"	query="true" 	displaytype="PRIORITYOP"/>

			<psdi:grid id="grid6" buttons="2"  top="90" form="mainForm">
				<psdi:button text="Find" 	name="commonqueryfind" default="true"/>
				<psdi:button text="Clear" 	name="commonqueryclear"/>
			</psdi:grid>
		</psdi:grid>

	<%@ include file="../../common/system/querysave.jsp" %>

	</psdi:grid>
</form>

<!-- end jsp\app\item\qbe.jsp. -->