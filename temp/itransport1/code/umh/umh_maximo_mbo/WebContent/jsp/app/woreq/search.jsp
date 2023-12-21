<!-- begin jsp\app\woreq\search.jsp. -->
<%--
*********************************************************************************************************
Name: search.jsp

This page is used to search by example for a work request.  It is the main page of the work requests search.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.woreq.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
 <psdi:handlerequest classname="psdi.jsp.app.woreq.SearchHandler" />

<head>
	<title>MAXIMO - Work Requests - Search</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>



<%@ include file="../../common/system/ssnavbar.jsp" %>


<form name="mainForm" method="post" action="search.jsp">


<psdi:grid id="help_grid" border="true" left="15" vspacing="-10" >
	<table class="help">
		<tr>
			<td class="helpspace">&nbsp;</td>
			<td class="help"><IMG border="0" SRC="../../images/icon_details.gif">&nbsp;Use this screen to search for your own or others' work requests.
				<ul>
				<li>To create a new work request, click <a href="search.jsp?insert.x=-1&insert.y=-1" ><b> New Work Request</b></a>.</li>
				<li>To find work orders, type the appropriate data in one or more search fields and click &nbsp<a href="search.jsp?query.x=-1&query.y=-1" ><b>Find</b></a>.</li>
				<li>To display a work request or to change its status, click the request number.</li>
				</ul>
			</td>
		</tr>
	</table>

	<div id='mainForminsert_button'  class='buttondiv' STYLE='position:absolute; left:10; width:175; height:19; top:95; text-align:center; display:block;'>
		<img class='buttonimage' id='mainForminsert_button_img' SRC='../../images/txt_btn_blank_on_175.gif' style='left:10; width:175; height:19' top:10; z-index='4' alt="">
		<A class='button' style='position:relative; top:-22; left:6; width:175; height:19' href="javascript:document.getElementById('mainForminsert_button_hidden').click()" >
		<CENTER>New Work Request
		</CENTER>
		</A>
		<input id='mainForminsert_button_hidden' type='image' src=''  border='0' name='insert' style='visibility:hidden;height:0'>
	</div>
	<br>
</psdi:grid>

<psdi:grid id="grid11" border="true" gridpadding="0">

	<psdi:grid id="grid2" left="8" colwidths="962" border="true" vspacing="10">

		<psdi:grid id="grid3" colwidths="90,110,280,100" form="mainForm" vspacing="10">
			<psdi:textinput label="Request #:"			gridrow="1" gridcol="2"	mbosetid="set"	mboattribute="wonum"		query="true"/>
			<psdi:textinput title="Request Description"	gridrow="1" gridcol="3"	mbosetid="set"	mboattribute="description"	query="true"	displaytype="DESCRIPTION"	/>
			<psdi:textinput label="Status"			gridrow="2" gridcol="2"	mbosetid="set"	mboattribute="status"		query="true"	lookup="valuelist" />
			<psdi:grid id="dateGrid" colwidths="90,100,110,110" form="mainForm" border="false" left="2" top="45" >
				<psdi:textinput label="Location:"			gridrow="1" gridcol="2"	mbosetid="set"	mboattribute="location"		query="true"	lookup="locations" menutype="eqloc" applink="location"/>
				<psdi:textinput label="Equipment:"			gridrow="1" gridcol="4"	mbosetid="set"	mboattribute="eqnum"		query="true"	lookup="equipment" menutype="eqloc" applink="equipmnt"/>
			</psdi:grid>
		</psdi:grid>

		<psdi:grid id="grid_label" form="mainForm" colwidths="120,100,60,120" top="5" left="500" height="25" >
			<psdi:label text="From"	gridid="grid_label" gridrow="1" gridcol="2"  style="bold" align="center" />
			<psdi:label text="To"	gridid="grid_label" gridrow="1" gridcol="4"  style="bold" align="center" />
		</psdi:grid>
		<psdi:grid id="dateGrid" form="mainForm" colwidths="120,100,60,130" top="25" left="500" height="60" >
				<psdi:textinput label="Reported Date:"		gridrow="1" gridcol="2"	mbosetid="set"	mboattribute="reportdate"	query="true"	prepend=">="	displaytype="DATETIME"  lookup="datelookup"		/>
				<psdi:textinput title="To:"				gridrow="1" gridcol="4"	mbosetid="set"	mboattribute="reportdate"	query="true"	prepend="<="	displaytype="DATETIME"  lookup="datelookup"		 />
				<psdi:textinput label="Reported By:"		gridrow="2" gridcol="2"	mbosetid="set"	mboattribute="reportedby"	query="true" lookup="laboronly" />
		</psdi:grid>

		<psdi:grid id="grid5" buttons="2" form="mainForm" top="45">
			<psdi:button text="Find"  name="query" default="true" />
			<psdi:button text="Reset" name="reset" />
		</psdi:grid>

	</psdi:grid>


<psdi:table id="woreqs"
		mbosetid="set"
		scope="sacontext"
		form="mainForm"
		rowsperpage="10"
            title="&nbsp;"
            vspacing="10">

		<psdi:tablebody norowmsg="No work requests found." noactioncolumn="true">
			<psdi:columndefinition 	 columntype="results"	description="Request"		dataattribute="wonum" 		 />
			<psdi:columndefinition 	description="Description"	dataattribute="description" />
			<psdi:columndefinition 	description="Reported By"	dataattribute="reportedby" />
			<psdi:columndefinition 	description="Reported Date"	dataattribute="reportdate" />
			<psdi:columndefinition 	description="Location"		dataattribute="location" />
			<psdi:columndefinition 	description="Equipment"		dataattribute="eqnum" />
			<psdi:columndefinition 	description="Problem"		dataattribute="problemcode" />
			<psdi:columndefinition 	description="Priority"		dataattribute="wopriority" />
			<psdi:columndefinition 	description="Status"		dataattribute="status" />
			<psdi:columndefinition 	description="Sched Start"	dataattribute="schedstart" />
		</psdi:tablebody>


</psdi:table>

<br><br>
</psdi:grid>


</form>





<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\woreq\search.jsp. -->