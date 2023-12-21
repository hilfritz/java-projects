<!-- begin jsp\app\pm\jobplanseq.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

PM's Job Plan Sequence.
This page is used to work with pm sequences.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Preventive Maintenance - Job Plan Sequence</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="jobplanseq.jsp">
	<!--Main PM Section-->

	<psdi:grid id="grid2" colwidths="118,110,752" form="mainForm"  border="true" left="15" vspacing="-10">
			<psdi:textinput label="PM:"			gridrow="1" gridcol="2"		mbosetid="rec"	mboattribute="pmnum"/>
			<psdi:textinput 					gridrow="1" gridcol="3"		mbosetid="rec"	mboattribute="description"	displaytype="DESCRIPTION"	lookup="longdesc"  />
	</psdi:grid>

	<psdi:grid id="grid3" colwidths="118,110,752"  border="true"	form="mainForm"	height="115" left="15" vspacing="-10">
			<psdi:textinput label="Location:"			gridrow="1" gridcol="2" 	mbosetid="rec"	mboattribute="location"					lookup="locations"	menutype="eqloc"	applink="location" />
			<psdi:textinput 							gridrow="1" gridcol="3" 	mbosetid="rec"	mboattribute="locations.description"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
			<psdi:textinput label="Equipment:"			gridrow="2" gridcol="2" 	mbosetid="rec"	mboattribute="eqnum"					lookup="equipment"	menutype="eqloc"	applink="equipmnt" />
			<psdi:textinput 							gridrow="2" gridcol="3" 	mbosetid="rec"	mboattribute="equipment.description"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
			<psdi:textinput label="Next Job Plan:"		gridrow="3" gridcol="2"		mbosetid="rec"	mboattribute="jpnum"					lookup="jobplan"		menutype="normal" applink="jobplan" />
			<psdi:textinput 							gridrow="3" gridcol="3"		mbosetid="rec"	mboattribute="jobplan.description"		displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
			<psdi:textinput	label="Storeroom:"			gridrow="4" gridcol="2" 	mbosetid="rec"	mboattribute="storeloc"					lookup="storeroom" menutype="normal" applink="storeroom"/>
	</psdi:grid>

      <psdi:table id="sequence_table1"
          mbosetid="PMSequence"
          parentmbo="rec"
          relationship="PMSEQUENCE"
          rowsperpage="7"
          tabletype="editable"
          title="Job Plan Sequence"
          form="mainForm">

          <psdi:tablebody norowmsg="No job plan sequences found." enablefilter="true">
                <psdi:columndefinition description="Job Plan"  		dataattribute="jpnum" width="20%"/>
                <psdi:columndefinition description="Description"	dataattribute="jobplan.description"	sortable="false"/>
                <psdi:columndefinition description="Seq"  			dataattribute="interval" width="10%"/>
          </psdi:tablebody>

          <psdi:grid id="buttongrid1" buttons="1">
                <psdi:tablebutton text="New Row" buttontype="new"/>
          </psdi:grid>

          <psdi:tabledetails >
                <psdi:grid id="grid7"  colwidths="120,110,300,120,330" form="mainForm" gridpadding="15"	border="true">
                      <psdi:textinput label="Job Plan:"		gridrow="1" gridcol="2" 	mbosetid="PMSequence"	mboattribute="jpnum"		displaytype="DEFAULT"		lookup="jobplan"		menutype="normal" applink="jobplan"	defaultfocus="true"/>
                      <psdi:textinput title="Description:"	gridrow="1" gridcol="3" 	mbosetid="PMSequence"  	mboattribute="jobplan.description"		displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"/>
                      <psdi:textinput label="Sequence:"		gridrow="1" gridcol="5" 	mbosetid="PMSequence"	mboattribute="interval" displaytype="PRIORITYOP" />

                      <psdi:grid id="buttongrid2" buttons="3" form="mainForm" top="40">
                            <psdi:tablebutton text="New Row" buttontype="new"	default="true"/>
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
<!--end jsp\app\pm\jobplanseq.jsp  -->

