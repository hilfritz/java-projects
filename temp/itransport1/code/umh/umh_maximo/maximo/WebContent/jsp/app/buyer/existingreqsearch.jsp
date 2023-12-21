<!-- begin jsp\app\buyer\existingreqsearch.jsp -->
<%--
*************************************************************************************
Name	:	existingreqsearch.jsp

This page will display a search form for a user to search for an existing req by
Requisition, requested by, and required by fields.  The search results (and the requested
by field) defaults the current user.  The user can copy a req (in search results) to the
shopping cart or view the details of.  From the details screen, they can also add
individual line items to the shopping cart.  The user also has the ability to link
to their favorite reqs (which are the same as recurring reqs)

Copyright 2000-2001 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="reqSearch" mboname="MR" classname="psdi.jsp.app.buyer.MRBean"/>

<psdi:usembosetbean scope="sacontext" id="existingReqs" mboname="MRLINE" classname="psdi.jsp.app.buyer.MRLineBean"  actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.buyer.ExistingReqsHandler" />


<html>
<head>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Desktop Requisitions - Search Existing Requisitions</title>
</head>

<body>


<%-- menu bar includes --%>
<psdi:dialogtitle title="Search Existing Requisitions" />
<%@ include file="../../common/system/menubar.jsp" %>

<psdi:grid id="help_grid" border="true" left="15" vspacing="10" >
	<table class="help">
		<tr>
			<td class="helpspace">&nbsp;</td>
			<td class="help"><IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
					This screen displays the items on requisitions you have created.
				<ul>
					<li>Fill in one or more search fields and <b>Click Find</b> to look for requisitions.</li>
					<li>To select an item to add to your requisition, <b>enter a quantity</b>
					and optionally a Date Needed.</li>
					<li><b>Click Add to Requisition</b> to add the item(s) to your requisition</li>
					
				</ul>
			</td>
		</tr>
	</table>
		
</psdi:grid>

<form name="mainForm" method="post" action="existingreqsearch.jsp?delayedValidation=queryform&mboSetBeanId=existingReqs">


<psdi:grid id="grid1" left="14" colwidths="980" vspacing="0" border="true">


	<psdi:grid id="grid2" left="8" border="true" >

		<psdi:grid id="grid3" colwidths="160,100,280,222,178" form="mainForm" vspacing="10">
			<psdi:textinput label="Requisition:"			gridrow="1" gridcol="2"	mboattribute="mrnum"		mbosetid="existingReqs"		query="true"/>
			<psdi:textinput title="Requisition Description"	gridrow="1" gridcol="3"	mboattribute="mr.description"	mbosetid="existingReqs"		query="true"	displaytype="DESCRIPTION"	title="Requisition Description"/>
			<psdi:textinput label="Status"			gridrow="1" gridcol="5"	mboattribute="mr.status" 	mbosetid="existingReqs"		query="true"	lookup="valuelist" />
		</psdi:grid>

		<psdi:grid id="grid4" colwidths="160,100,110,100,70,122,100" form="mainForm" border="false">
			<psdi:textinput label="Requested By:"	gridrow="1" gridcol="2"	mboattribute="mr.requestedby"	mbosetid="existingReqs"		query="true" 	lookup="laboronly" />
			<psdi:textinput label="Date Entered:"	gridrow="1" gridcol="4"	mboattribute="mr.enterdate"	mbosetid="existingReqs"		query="true"	prepend=">="	displaytype="DATETIME"  lookup="datelookup"	title="enter date from"/>
			<psdi:textinput label="To:"		gridrow="1" gridcol="6"	mboattribute="mr.enterdate"	mbosetid="existingReqs"		query="true"	prepend="<="	displaytype="DATETIME"  lookup="datelookup"	title="enter date to" />
			<psdi:textinput label="Vendor:"		gridrow="1" gridcol="8"	mboattribute="vendor"		mbosetid="existingReqs"		query="true"	lookup="companies"/>
		</psdi:grid>

		<psdi:grid id="grid4a" colwidths="600,160,25" form="mainForm" border="false">
			<psdi:unboundcheckbox 	label="Only Search Templates?" gridrow="1" gridcol="3" checked="<%= (!Util.isNull(reqSearch.getQbe(\"type\")))? \" CHECKED \": \"\" %>"  name="onlyfav"	 />
		</psdi:grid>


		<psdi:grid id="grid5" buttons="2" form="mainForm" colwidths="940">
			<psdi:button text="Find"  name="find" default="true" />
			<psdi:button text="Reset" name="reset" />
		</psdi:grid>

	</psdi:grid>

</form>

<!-- search results -->

<form name="additems" action="main.jsp" method="post">
<br>
	<psdi:table id="reqs"
		mbosetid="existingReqs"
		scope="sacontext"
		rowsperpage="20"
		tabletype="dataonly">

			<psdi:tablebody norowmsg="No matching requisitions found.">
				<psdi:columndefinition columntype="link"	description="Item"			dataattribute="itemnum" 		href="itemdetail.jsp" 		parameters="itemdetails" 	returnvalues="itemnum" />
				<psdi:columndefinition columntype="link"	description="Requisition"			dataattribute="mrnum" 			href="reqdetail.jsp" 	parameters="mrdetails" 		returnvalues="mrnum" />
				<psdi:columndefinition columntype="data"	description="Status"		dataattribute="mr.status" sortable="false"/>
				<psdi:columndefinition columntype="data"	description="Description"	dataattribute="description" />
				<psdi:columndefinition columntype="data"	description="Vendor"		dataattribute="vendor" />
				<psdi:columndefinition columntype="data"	description="Unit Cost"		dataattribute="unitcost" />
				<psdi:columndefinition columntype="input"	description="Qty"			parameters="qty_"			returnvalues="6"   sortable="false"/>
				<psdi:columndefinition columntype="input"	description="Date Needed"	parameters="dateneeded_"	returnvalues="11"  sortable="false"/>
				<psdi:columndefinition columntype="returnrow"	image="../../images/btn_availability.jpg"	href="existingreqsearch.jsp"	parameters="mrlinebean,priceavail"	returnvalues="{existingReqs}" />
			</psdi:tablebody>

			<psdi:grid id="buttongrid2" buttons="1" left="8" buttonwidth="150"	form="additems">
				<psdi:button text="Add to Requisition" name="add"/>
			</psdi:grid>

	</psdi:table>

	<input type="hidden" name="databean" value="existingReqs">

</form>

<form name="cancelform" action="existingreqsearch.jsp" method="post">
	<psdi:grid id="buttongrid3" buttons="1" vspacing="-20" form="cancelform">
		<psdi:button text="Cancel" name="cancel"	default="true" />
	</psdi:grid>

</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\buyer\existingreqsearch.jsp -->
