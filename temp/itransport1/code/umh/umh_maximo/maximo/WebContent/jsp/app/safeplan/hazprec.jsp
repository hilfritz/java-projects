<!-- begin jsp\app\safeplan\hazprec.jsp.   -->
<%--
*********************************************************************************************************
Name: hazprec.jsp

Safety Plan's hazards and precautions form.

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
<title>MAXIMO - Safety Plans - Hazards and Precautions</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<!-- Include navbar here -->
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="hazprec.jsp">

<psdi:grid id="grid1" colwidths="155,100,725" form="mainForm" border="true" left="15" vspacing="-10">
            <psdi:textinput label="Safety Plan:"				gridrow="1" gridcol="2"		mbosetid="rec"		mboattribute="safetyplanid"		displaytype="DEFAULT"/>
            <psdi:textinput title="Safety Plan Description:"		gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="description"		displaytype="DESCRIPTION"		lookup="longdesc"/>
</psdi:grid>

<psdi:table id="hazardsprec_table"
      mbosetid="HazardsPrec"
      parentmbo="rec"
      relationship="ASSOCHAZPREC"
      scope="sacontext"
      form="mainForm"
      rowsperpage="6"
      title="Hazards"
      tabletype="editable">

      <psdi:tablebody norowmsg="No hazards found." enablefilter="true">
            <psdi:columndefinition description="Hazard" 				 	dataattribute="hazardid" sortable="n"/>
            <psdi:columndefinition description="Description" 			 	dataattribute="hazarddescription" sortable="n" />
            <psdi:columndefinition description="Related Location" 			dataattribute="location" 	width="15%"  sortable="n"/>
            <psdi:columndefinition description="Related Equipment" 		 	dataattribute="eqnum" 	width="15%"  sortable="n"/>
            <psdi:columndefinition description="Description" 			 	dataattribute="assetdescription" sortable="n" />
      </psdi:tablebody>

      <psdi:grid id="Tblbuttons1" buttons="1">
            <psdi:tablebutton text="New Row" buttontype="new"/>
      </psdi:grid>

      <psdi:tabledetails>
      <psdi:grid id="grid3" colwidths="150,130,200,500" form="mainForm" gridpadding="10" border="true">
                  <psdi:textinput label="Hazard:"					gridrow="1" gridcol="2" 	mbosetid="HazardsPrec"		mboattribute="hazardid"				displaytype="DEFAULT"	lookup="hazards"	menutype="NORMAL"	applink="hazards"	 defaultfocus="true" required="true"/>
                  <psdi:textinput title="Hazard Description:"			      gridrow="1" gridcol="3" 	mbosetid="HazardsPrec"  	mboattribute="hazarddescription"	      displaytype="DESCRIPTION" readonly="true" />
                  <psdi:textinput label="Related Location:"		            gridrow="2" gridcol="2" 	mbosetid="HazardsPrec"		mboattribute="location"				displaytype="DEFAULT"	menutype="EQLOC"	applink="location"		lookup="locations" />
                  <psdi:textinput title="Loc / Eq Description:"			gridrow="2" gridcol="3" 	mbosetid="HazardsPrec"		mboattribute="assetdescription"		displaytype="DESCRIPTION" readonly="true"/>
                  <psdi:textinput label="Related Equipment:"		      gridrow="3" gridcol="2" 	mbosetid="HazardsPrec"		mboattribute="eqnum"				displaytype="DEFAULT"	menutype="EQLOC"	applink="equipmnt"		lookup="equipment"/>

            <psdi:grid id="TblButtons2" buttons="3" form="mainForm" top="70">
                  <psdi:tablebutton text="New Row" buttontype="new" default="true"/>
                  <psdi:tablebutton text="Done" buttontype="close"/>
                  <psdi:tablebutton text="Delete" buttontype="delete"/>
            </psdi:grid>
      </psdi:grid>
      </psdi:tabledetails>

</psdi:table>

</form>

<form name="mainForm2" method="post" action="hazprec.jsp">

<psdi:table id="precautions_table"
      mbosetid="Precautions"
      parentmbo="HazardsPrec"
      relationship="HAZARDPREC"
      scope="sacontext"
      rowsperpage="6"
      form="mainForm2"
      titleattributes="hazardid"
      title="Precautions for {0}"
      parentemptytitle="Precautions"
      tabletype="editable"
      vspacing="-10">

      <psdi:tablebody noactioncolumn="true" norowmsg="No precautions found." enablefilter="true">
            <psdi:columndefinition description="Precaution" 			 	dataattribute="precautionid"	width="15%"/>
            <psdi:columndefinition description="Description" 			 	dataattribute="precaution.description"  sortable="n"/>
      </psdi:tablebody>

      <psdi:tabledetails>
            <psdi:grid id="grid4" colwidths="150,130,700" form="mainForm2" left="15" gridpadding="10" border="true">
                  <psdi:textinput label="Precaution:"		gridrow="1" gridcol="2" 	mbosetid="Precautions"		mboattribute="precautionid"				displaytype="DEFAULT"	lookup="precaution"	menutype="NORMAL"	applink="precautn"	 defaultfocus="true"/>
                  <psdi:textinput title="Precaution Description:"	gridrow="1" gridcol="3" 	mbosetid="Precautions"  	mboattribute="precaution.description"	displaytype="DESCRIPTION" readonly="true" />
                <psdi:grid id="TblButtons4" top="30" buttons="1" form="mainForm2">
                  <psdi:tablebutton text="Done" buttontype="close"/>
                </psdi:grid>
            </psdi:grid>
      </psdi:tabledetails>

</psdi:table>

</form>


</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>


<!-- end jsp\app\safeplan\hazprec.jsp.   -->