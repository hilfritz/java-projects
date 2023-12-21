<!-- begin jsp\app\location\specifications.jsp.   -->
<%--
*********************************************************************************************************
Name: specifications.jsp

Equipment Resident Form.


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Locations - Specifications</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="specifications.jsp?delayedValidation=mainForm">


		<psdi:grid id="grid2"  colwidths="150,100,730" form="mainForm"  border="true" vspacing="-10">
				<psdi:textinput label="Location:"					gridrow="1" gridcol="2"	title="Location"				mboattribute="location"						mbosetid="rec"	displaytype="DEFAULT"/>
				<psdi:textinput 									gridrow="1" gridcol="3"	title="Description"				mboattribute="description"					mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  />
		</psdi:grid>
		<br>
		<psdi:grid id="grid3"  colwidths="150,100,730" form="mainForm"  border="true" vspacing="-10">
				<psdi:textinput label="Classification:"				gridrow="1" gridcol="2"	title="Classification"					mboattribute="classstructure.L1CLASSIFICATIONID"			mbosetid="rec"	displaytype="DEFAULT"/>
				<psdi:textinput										gridrow="1" gridcol="3" title="Classification Description"		mboattribute="CLASSSTRUCTURE.L1CLASSIFICATION.DESCRIPTION"	mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc" readonly="true" 	longdescreadonly="true"/>
				<psdi:textinput label="Subclassification:"		   	gridrow="2" gridcol="2"	title="Subclassification"				mboattribute="classstructure.L2CLASSIFICATIONID"			mbosetid="rec"	displaytype="DEFAULT"/>
				<psdi:textinput										gridrow="2" gridcol="3" title="Subclassification Description"	mboattribute="CLASSSTRUCTURE.L2CLASSIFICATION.DESCRIPTION"	mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc" readonly="true" 	longdescreadonly="true"/>
				<psdi:textinput label="Specification Template:"		gridrow="3" gridcol="2"	title="Specification Template"			mboattribute="classstructure.description"	mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"		readonly="true"		longdescreadonly="true" size="70"/>

		<psdi:grid id="buttongrid1" buttons="1"  buttonwidth="230" form="mainForm"	top="75">
			<psdi:button 		text="Associate Specification Template" buttonlink="specifications.jsp?actions=spectemp" name="spectemp"/>
		</psdi:grid>

		</psdi:grid>

		<psdi:table id="specifications_table"
		mbosetid="specifications"
		parentmbo="rec"
		relationship="LOCATIONSPECCLASS"
		rowsperpage="9"
		title="Specifications"
		tabletype="editable"
		orderby="displaysequence"
		form="mainForm">

		<psdi:tablebody norowmsg="No specifications found."	enablefilter="true">
				<psdi:columndefinition description="Attribute" 		   		dataattribute="assetattrid" 					sortable="true" />
				<psdi:columndefinition description="Description"	  		dataattribute="assetattribute.description" 		sortable="false" 		showfilterfield="true"/>
				<psdi:columndefinition description="Type"	 		 	 	dataattribute="assetattribute.datatype" 			sortable="false" 		showfilterfield="true"/>
				<psdi:columndefinition description="Alphanumeric Value"	  	dataattribute="alnvalue" 					sortable="true" />
				<psdi:columndefinition description="Numeric Value" 		  	dataattribute="numvalue" 					sortable="true" />
				<psdi:columndefinition description="Measure Unit"	  		dataattribute="measureunitid" 				sortable="true" />
		</psdi:tablebody>

		<psdi:tabledetails >
			<psdi:grid id="griddetails" 	colwidths="980" form="mainForm"  border="true" >
				<psdi:grid id="griddetails1" 	colwidths="134,100,300,444" form="mainForm"   >
					<psdi:textinput label="Attribute:"				gridrow="1" gridcol="2" 		mbosetid="specifications" 	mboattribute="assetattrid"										displaytype="DEFAULT" 	/>
					<psdi:textinput title="Description:"	  		gridrow="1" gridcol="3"   	mbosetid="specifications"  	mboattribute="assetattribute.description"						displaytype="DESCRIPTION"   	readonly="true" />
				</psdi:grid>
				<psdi:grid id="griddetails2" 	colwidths="134,110,150,574" form="mainForm"   >
					<psdi:textinput label="Type:"					gridrow="1" gridcol="2" 		mbosetid="specifications"	mboattribute="assetattribute.datatype"							displaytype="DEFAULT"		readonly="true"/>			
                    <psdi:textinput label="Numeric Value:"			gridrow="1" gridcol="4" 		mbosetid="specifications"	mboattribute="numvalue"											displaytype="DEFAULT"		lookup="numdomain"/>
					<psdi:textinput label="Measure Unit:"  			gridrow="2" gridcol="2" 		mbosetid="specifications"	mboattribute="measureunitid"									displaytype="DEFAULT"		lookup="measureunit"/>
					<psdi:textinput label="Alphanumeric Value:"		gridrow="2" gridcol="4" 		mbosetid="specifications"	mboattribute="alnvalue"											displaytype="DEFAULT"		lookup="alndomain"/>
				</psdi:grid>

				<psdi:grid id="buttongrid2" buttons="2">
					<psdi:tablebutton text="Done" buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>

			</psdi:grid>
		</psdi:tabledetails>

		</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\location\specifications.jsp  -->

