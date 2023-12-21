<!-- begin jsp\app\safeplan\hazmaterial.jsp.   -->
<%--
*********************************************************************************************************
Name: hazmaterial.jsp

Safety Plan's Hazardous Materials Form.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.safeplan.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />


<html>

<head>
<title>MAXIMO - Safety Plans - Hazardous Materials</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<!-- Include navbar here -->
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="hazmaterial.jsp">

<psdi:grid id="grid1" colwidths="155,100,725" form="mainForm" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Safety Plan:"				gridrow="1" gridcol="2"		mbosetid="rec"		mboattribute="safetyplanid"		displaytype="DEFAULT"/>
		<psdi:textinput title="Safety Plan Description:"		gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="description"		displaytype="DESCRIPTION"		lookup="longdesc"/>
</psdi:grid>

<psdi:table id="hazardous_table"
	mbosetid="Hazardous"
	parentmbo="rec"
	relationship="ASSOCHAZMAT"
	scope="sacontext"
	form="mainForm"
	rowsperpage="13"
	title="Hazardous Materials"
	tabletype="editable">

	<psdi:tablebody norowmsg="No hazardous materials found." enablefilter="true">
		<psdi:columndefinition description="Hazard" 				 	dataattribute="hazardid" sortable="n"/>
		<psdi:columndefinition description="Description" 			 	dataattribute="hazarddescription" sortable="n"/>
            <psdi:columndefinition description="Related Location" 		 	dataattribute="location" 	width="15%"  sortable="n"/>
		<psdi:columndefinition description="Related Equipment" 		 	dataattribute="eqnum" 	width="15%"  sortable="n"/>
		<psdi:columndefinition description="Description" 			 	dataattribute="assetdescription" sortable="n"/>
   	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid3" colwidths="150,110,150,70,190,310" form="mainForm" left="15" gridpadding="10" border="true">
			<psdi:textinput label="Hazard:"					gridrow="1" gridcol="2" 		mbosetid="Hazardous"		mboattribute="hazardid"				displaytype="DEFAULT" 		lookup="hazards"	menutype="NORMAL"	applink="hazards"  defaultfocus="true" required="true"/>
                  <psdi:textinput title="Hazard Description:"		      gridrow="1" gridcol="3" 		mbosetid="Hazardous"  		mboattribute="hazarddescription"	displaytype="DESCRIPTION" 	readonly="true" />
                  <psdi:textinput label="MSDS:"					      gridrow="1" gridcol="6" 		mbosetid="Hazardous"		mboattribute="msdsnum"				displaytype="DEFAULT"		readonly="true"/>
                  <psdi:grid id="grid31" title="NFPA Ratings" titlealign="top" colwidths="150,110,150,70,190,90,100" form="mainForm" top="40" border="true">
                     <psdi:textinput label="Health:"			 gridrow="1" gridcol="2" 		mbosetid="Hazardous"		mboattribute="healthrating"			displaytype="DEFAULT"		readonly="true"/>
			   <psdi:textinput label="Flammability:"	       gridrow="1" gridcol="4" 		mbosetid="Hazardous"		mboattribute="flammabilityrating"	      displaytype="DEFAULT"		readonly="true"/>
			   <psdi:textinput label="Reactivity:"		 gridrow="1" gridcol="6" 		mbosetid="Hazardous"		mboattribute="reactivityrating"		displaytype="DEFAULT"		readonly="true"/>
			   <psdi:textinput label="Contact:"			 gridrow="1" gridcol="8" 		mbosetid="Hazardous"		mboattribute="contactrating"		      displaytype="DEFAULT"		readonly="true"/>
                     <psdi:textinput label="Related Location:"	 gridrow="2" gridcol="2" 		mbosetid="Hazardous"		mboattribute="location"				displaytype="DEFAULT"		menutype="EQLOC"	applink="location"		lookup="locations" />
                     <psdi:textinput title="Loc / Eq Description:" gridrow="2" gridcol="3"            mbosetid="Hazardous"          mboattribute="assetdescription"	      displaytype="DESCRIPTION" 	readonly="true"/>
                     <psdi:textinput label="Related Equipment:"	 gridrow="3" gridcol="2" 		mbosetid="Hazardous"		mboattribute="eqnum"				displaytype="DEFAULT"		menutype="EQLOC"	applink="equipmnt"		lookup="equipment"/>
                  </psdi:grid>
                  <psdi:grid id="TblButtons2" buttons="3" form="mainForm" top="135">
			   <psdi:tablebutton text="New Row"       buttontype="new" default="true"/>
			   <psdi:tablebutton text="Done"          buttontype="close"/>
			   <psdi:tablebutton text="Delete"        buttontype="delete"/>
		      </psdi:grid>
	      </psdi:grid>
	</psdi:tabledetails>

</psdi:table>

</form>


</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>


<!-- end jsp\app\safeplan\hazmaterial.jsp.   -->