<!-- begin jsp\app\equipmnt\metread.jsp. -->
<%--
*********************************************************************************************************
Name: metread.jsp

Page to display/entere Meter Readings
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" 	id="eqhist" 	mboname="METERREADING" 	classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.equipmnt.MeterHistoryHandler" />


<html>
<head>
<title>MAXIMO - Equipment - Update Meter History</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Update Meter History" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="<%=request.getRequestURI() %>">

<psdi:grid id="grid1" border="true"  >
	<psdi:grid id="grid2" colwidths="160,150,150,150,150,150" form="mainForm" title="Filter By" titlealign="left">
		<psdi:textinput label="Meter:" 	  	gridrow="1" gridcol="2" title="Meter"		  		mbosetid="eqhist"		mboattribute="metername"		displaytype="DEFAULT"		query="true" 	lookup="meter"			menutype="normal"	applink="meter"/>
		<psdi:textinput label="From Date:" 	gridrow="2" gridcol="2" title="From Date"		  	mbosetid="eqhist"		mboattribute="readingdate"		displaytype="DATETIME"		query="true" 	lookup="datelookup"		prepend=">="	/>
		<psdi:textinput label="To Date:" 	gridrow="2" gridcol="4" title="To Date"		 	 	mbosetid="eqhist"		mboattribute="readingdate"		displaytype="DATETIME"		query="true" 	lookup="datelookup"		prepend="=<"	/>
	</psdi:grid>

	<psdi:grid id="grid3" buttons="2" form="mainForm">
		<psdi:button text="Find" 			name="queryfind" default="true" />
	 	<psdi:button text="Clear" 			name="queryclear" />
	</psdi:grid>
</psdi:grid>

</form>

<form name="mainForm2" method="post" action="methist.jsp?delayedValidation=mainForm2">

	<psdi:table id="meter_hist"
		mbosetid="eqhist"
		mboname="METERREADING"
		parentmbo="eqhist"
		rowsperpage="20"
		tabletype="editable"
		form="mainForm2">

		<psdi:tablebody norowmsg="No equipment meters found.">
			<psdi:columndefinition description="Meter"	    			dataattribute="metername" 			sortable="true"		/>
			<psdi:columndefinition description="Description"    		dataattribute="meter.description" 	sortable="false"	/>
			<psdi:columndefinition description="Reading"   				dataattribute="reading" 			sortable="true" 	/>
			<psdi:columndefinition description="Delta" 					dataattribute="delta" 				sortable="true"	/>
			<psdi:columndefinition description="Reading Date" 			dataattribute="readingdate"			sortable="true"	/>
	    </psdi:tablebody>

		<psdi:tabledetails >
			<psdi:grid id="grid4" colwidths="980" form="mainForm2" left="15" 	gridpadding="15"	border="true">
				<psdi:grid id="grid5" colwidths="180,130,140,120,140,270" form="mainForm2"  	>
					<psdi:textinput label="Meter:"					gridrow="1" gridcol="2" 	title="Table Window Meter Name"   			mbosetid="eqhist"		mboattribute="metername"			displaytype="DEFAULT"		defaultfocus="true"		lookup="metername"	menutype="normal" applink="meter"/>
					<psdi:textinput 								gridrow="1" gridcol="3" 	title="Table Window Meter Description"  	mbosetid="eqhist"		mboattribute="description"			displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true"	longdescreadonly="true"/>

					<psdi:textinput label="UOM:"					gridrow="1" gridcol="6" 	title="Table Window UOM"   					mbosetid="eqhist"		mboattribute="uom"					displaytype="DEFAULT"		lookup="metername"/>
				</psdi:grid>

				<psdi:grid id="grid6" colwidths="180,130,140,140,120,270" form="mainForm2"  >
					<psdi:textinput label="Group:"					gridrow="1" gridcol="2" 	title="Table Window Meter Group"   			mbosetid="eqhist"		mboattribute="groupname"			displaytype="DEFAULT"		menutype="normal"	applink="metergrp"/>
					<psdi:textinput label="Rollover:"				gridrow="1" gridcol="4" 	title="Table Window Rollover"   			mbosetid="eqhist"		mboattribute="rollover"				displaytype="DEFAULT"		/>
					<psdi:textinput label="Inspector:"				gridrow="1" gridcol="6" 	title="Table Window Inspector"   			mbosetid="eqhist"		mboattribute="inspector"			displaytype="DEFAULT"		menutype="normal"	applink="labor" 	lookup="labor"/>

					<psdi:textinput label="Reading:"				gridrow="2" gridcol="2" 	title="Table Window Reading"   				mbosetid="eqhist"		mboattribute="reading"				displaytype="DEFAULT"		/>
					<psdi:textinput label="Reading Date:"			gridrow="2" gridcol="4" 	title="Table Window Reading Date"			mbosetid="eqhist"		mboattribute="readingdate"			displaytype="DATETIME"		/>
					<psdi:checkbox 	label="Did Inherit?"			gridrow="2" gridcol="6" 	title="Table Window Did Inherit?"   		mbosetid="eqhist"		mboattribute="didinherit"			/>

					<psdi:textinput label="Source:"					gridrow="3" gridcol="2" 	title="Table Window Source"   				mbosetid="eqhist"		mboattribute="source"				displaytype="DEFAULT"		/>
					<psdi:textinput label="Reason:"					gridrow="3" gridcol="4" 	title="Table Window Reason" 	 			mbosetid="eqhist"		mboattribute="reason"				displaytype="DESCRIPTION"	/>

				</psdi:grid>

			</psdi:grid>
		</psdi:tabledetails>
	</psdi:table>

	<psdi:grid id="grid7" buttons="2" form="mainForm2"  left="15" >
		<psdi:button text="OK" 				name="ok" default="true" />
		<psdi:button text="Cancel"			name="cancel" />
	</psdi:grid>


</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\equipmnt\methist.jsp. -->

