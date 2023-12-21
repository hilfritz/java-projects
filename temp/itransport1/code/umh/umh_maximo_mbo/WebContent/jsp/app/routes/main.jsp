<!-- begin jsp\app\routes\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Routes Main Form.
This page is used to create a new route, view an existing routes, and edit a route stop.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.routes.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey beans --%>
<psdi:standardappsets mboname="ROUTES" actionclass="psdi.jsp.app.routes.Actions"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>

<html>

  <head>
  <title>MAXIMO - Routes - Route </title>
  <link rel=stylesheet type="text/css" href="../../css/power.css">
  </head>


	<body>
	  <%@ include file="../../common/system/navbar.jsp" %>
	  <%@ include file="tabbar.jsp" %>

	  <form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">
		<!--Main Routes Section-->
              <psdi:grid id="grid3" colwidths="100,100,300,360,120" form="mainForm"  border="true" left="15" vspacing="-10">
                    <psdi:textinput label="Route:" 						gridrow="1" gridcol="2" mboattribute="route"				mbosetid="rec"	  	   	displaytype="DEFAULT"/>
                    <psdi:textinput	title="Route Description:"			      gridrow="1" gridcol="3" mboattribute="description" 		mbosetid="rec"		displaytype="DESCRIPTION"	lookup="longdesc"		/>
                    <psdi:checkbox	label="Change Status on Child Work Orders?"	gridrow="1" gridcol="5" mboattribute="changechildstatus"	mbosetid="rec"  value="changechildstatus"/>
              </psdi:grid>

              <psdi:table id="routestop_table"
                    mbosetid="routestop"
                    rowsperpage="20"
                    tabletype="editable"
                    form="mainForm"
                    title="Route Stops"   mboname="ROUTE_STOP" parentmbo="rec" relationship="ROUTE_STOP"   orderby="stopsequence">

                      <psdi:tablebody norowmsg="No route stops found." enablefilter="true">
                            <psdi:columndefinition description="Seq" 			dataattribute="stopsequence" />
                            <psdi:columndefinition description="Location" 	      dataattribute="location" />
                            <psdi:columndefinition description="Equipment" 	      dataattribute="eqnum" />
                            <psdi:columndefinition description="Asset Description" 	dataattribute="assetdescription" sortable="false" />
                            <psdi:columndefinition description="Job Plan" 	      dataattribute="jpnum" />
                            <psdi:columndefinition description="Route Stop Description" 	dataattribute="description"  />
                      </psdi:tablebody>

                      <psdi:grid id="buttongrid1" buttons="1">
                                  <psdi:tablebutton text="New Row" buttontype="new"/>
                      </psdi:grid>

                    <psdi:tabledetails >
                          <psdi:grid id="grid4" colwidths="150,110,150,570" form="mainForm" border="true"  >
                                <psdi:textinput label="Seq:"					gridrow="1" gridcol="2" 		mbosetid="routestop"		mboattribute="stopsequence"		displaytype="DEFAULT" defaultfocus="true"/>
                                <psdi:textinput title="Route Stop Description:"	      gridrow="1" gridcol="3"		      mbosetid="routestop"		mboattribute="description"		displaytype="DESCRIPTION"/>
                                <psdi:textinput label="Location:"				gridrow="2" gridcol="2" 		mbosetid="routestop"		mboattribute="location"			displaytype="DEFAULT" 		lookup="locations" 	menutype="EQLOC" 	applink="location" />
                                <psdi:textinput title="Asset Description:"	      gridrow="2" gridcol="3"		      mbosetid="routestop"		mboattribute="assetdescription"	displaytype="DESCRIPTION" 	lookup="longdesc" 	readonly="true" 	longdescreadonly="true"  sizeintable="30"/>
                                <psdi:textinput label="Equipment:"				gridrow="3" gridcol="2" 		mbosetid="routestop"  		mboattribute="eqnum"			displaytype="DEFAULT" 		lookup="equipment" 	menutype="EQLOC" 	applink="equipmnt" />
                                <psdi:textinput label="Job Plan:"				gridrow="4" gridcol="2" 		mbosetid="routestop"		mboattribute="jpnum"			displaytype="DEFAULT" 		lookup="jobplan" 	      menutype="normal" 	applink="jobplan"/>
                                <psdi:textinput title="Job Plan Description:"	      gridrow="4" gridcol="3" 		mbosetid="routestop"		mboattribute="jobplan.description"	displaytype="DESCRIPTION" 	lookup="longdesc" 	readonly="true" 	longdescreadonly="true" />
                                <psdi:grid id="buttongrid2" buttons="3" form="mainForm" top="95">
                                      <psdi:tablebutton text="New Row" buttontype="new" default="true"/>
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
<!--end jsp\app\routes\main.jsp  -->

