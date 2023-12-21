<!-- begin jsp\app\pm\pmhier.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

PM's Hierarchy Form.
This page is used to work with pm hierarchy.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Preventive Maintenance - PM Hierarchy</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="pmhier.jsp?">
	<!--Main PM Section-->

	<psdi:grid id="grid3" colwidths="118,110,752" form="mainForm"   border="true" left="15" vspacing="-10">
			<psdi:textinput label="PM:"			gridrow="1" gridcol="2"			mbosetid="rec"	mboattribute="pmnum"/>
			<psdi:textinput 					gridrow="1" gridcol="3"			mbosetid="rec"	mboattribute="description"	displaytype="DESCRIPTION"	lookup="longdesc"  longdescreadonly="true"/>
			<psdi:textinput label="Belongs To:"	gridrow="2" gridcol="2" 		mbosetid="rec"	mboattribute="parent"	menutype="hier"		movetoresultset="rec"	movetoattribute="pmnum" lookup="pm"/>
			<psdi:textinput 					gridrow="2" gridcol="3" 		mbosetid="rec"	mboattribute="parent.description"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
	</psdi:grid>

      <psdi:table id="children_table1"
          mbosetid="children"
          parentmbo="rec"
          relationship="CHILDREN"
          rowsperpage="12"
          tabletype="editable"
          title="Children"
          form="mainForm">

          <psdi:tablebody norowmsg="No children found." enablefilter="true">
                <psdi:columndefinition description="Seq"  					dataattribute="wosequence" width="5%"/>
                <psdi:columndefinition description="PM"  					dataattribute="pmnum" width="10%"/>
                <psdi:columndefinition description="Description"			dataattribute="description"/>
                <psdi:columndefinition description="Equipment"				dataattribute="eqnum"/>
                <psdi:columndefinition description="Equipment Description"	dataattribute="equipment.description" sortable="false" />
                <psdi:columndefinition description="Location"				dataattribute="location"/>
                <psdi:columndefinition description="Location Description"	dataattribute="locations.description" sortable="false" />
          </psdi:tablebody>

          <psdi:grid id="buttongrid1" buttons="1">
                <psdi:tablebutton text="New Row" buttontype="new"/>
          </psdi:grid>

          <psdi:tabledetails >
                <psdi:grid id="grid5" colwidths="120,110,300,120,330" form="mainForm" gridpadding="15"	border="true">
                      <psdi:textinput label="Sequence:"					gridrow="1" gridcol="2" 		mbosetid="children"		mboattribute="wosequence"		defaultfocus="true" displaytype="PRIORITYOP"/>
                      <psdi:textinput label="PM:"						gridrow="2" gridcol="2"			mbosetid="children"		mboattribute="pmnum" 			lookup="pm"					menutype="hier"		movetoresultset="rec"	movetoattribute="pmnum"/>
                      <psdi:textinput title="Description:"				gridrow="2" gridcol="3" 		mbosetid="children"  	mboattribute="description"		displaytype="DESCRIPTION" lookup="longdesc" sizeintable="30" readonly="true"/>
                      <psdi:textinput label="Equipment:"					gridrow="3" gridcol="2"			mbosetid="children"		mboattribute="eqnum"													lookup="equipment"	menutype="eqloc"	applink="equipmnt"/>
                      <psdi:textinput title="Equipment Description:"		gridrow="3" gridcol="3" 		mbosetid="children"  	mboattribute="equipment.description"		displaytype="DESCRIPTION"	lookup="longdesc" sizeintable="30" readonly="true"/>
                      <psdi:textinput label="Location:"					gridrow="4" gridcol="2"			mbosetid="children"		mboattribute="location"													lookup="locations"	menutype="eqloc"	applink="location"/>
                      <psdi:textinput title="Location Description:"		gridrow="4" gridcol="3" 		mbosetid="children"  	mboattribute="locations.description"		displaytype="DESCRIPTION"	lookup="longdesc" sizeintable="30" readonly="true"/>

                      <psdi:grid id="buttongrid2" buttons="3" form="mainForm" top="100">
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
<!--end jsp\app\pm\pmheir.jsp  -->

