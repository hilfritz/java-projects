<!-- begin jsp\app\location\applyias.jsp. -->
<%--
*********************************************************************************************************
Name: applyias.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext"	id="topitem"	parentmbo="rec"			relationship="TOPITEMSTRUCT"	classname="psdi.jsp.beans.MboSetBean"	/>
<psdi:usembosetbean scope="sacontext"	id="parentitem"	parentmbo="topitem"		relationship="PARENT"			classname="psdi.jsp.beans.MboSetBean"	/>

<psdi:handlerequest classname="psdi.jsp.app.location.ApplyIASHandler" />


<html>

<head>
	<title>MAXIMO - Locations -  Apply Item Assembly Structure</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Apply Item Assembly Structure" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				Enter the location numbers for the new hierarchy created from the 
				item assembly structure in the table window, or
				select <b>Autonumber All</b> to generate location numbers for each row.
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="applyias.jsp">

<psdi:grid id="grid1" colwidths="125,101,754" border="true" form="mainForm" vspacing="-10">
	<psdi:textinput label="Top Location:"		gridrow="1" gridcol="2"		title="Location"				mbosetid="rec"		mboattribute="location"			displaytype="DEFAULT"		/>
	<psdi:textinput 						gridrow="1" gridcol="3"			title="Location Description"	mbosetid="rec"		mboattribute="description"		displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true"		longdescreadonly="true"/>
	<psdi:textinput label="Top Item:"			gridrow="2" gridcol="2"		title="Item"					mbosetid="rec"		mboattribute="itemnum"			displaytype="DEFAULT"	 	readonly="true"		secondapplink="inventor"	/>
	<psdi:textinput 						gridrow="2" gridcol="3"			title="Item Description"		mbosetid="rec"		mboattribute="item.description"	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true"		longdescreadonly="true"/>
</psdi:grid>
<psdi:grid id="grid2" colwidths="125,101,754" title="Location Hierarchy"	titlealign="left"	border="true" form="mainForm" vspacing="-10">
	<psdi:textinput label="Current Location:"		gridrow="1" gridcol="2"		title="Current Location"				mbosetid="topitem"			mboattribute="location"												displaytype="DEFAULT"/>
	<psdi:textinput 								gridrow="1" gridcol="3"		title="Current Location Description"	mbosetid="topitem"			mboattribute="location.description"				readonly="true"		displaytype="DESCRIPTION"	lookup="longdesc"  />
	<psdi:textinput label="Current Item:"			gridrow="2" gridcol="2"		title="Current Item"					mbosetid="topitem"			mboattribute="itemnum"												displaytype="DEFAULT"	/>
	<psdi:textinput 								gridrow="2" gridcol="3"		title="Current Item Description"		mbosetid="topitem"			mboattribute="item.description"					readonly="true"		displaytype="DESCRIPTION"	lookup="longdesc"  />
	<psdi:textinput label="Belongs To:"				gridrow="3" gridcol="2"		title="Belongs To"						mbosetid="parentitem"		mboattribute="itemnum"												displaytype="DEFAULT"		lookup="item" menutype="itemhier" applink="item" movetoresultset="topitem" movetoattribute="itemnum" movetoqbe="false"/>
	<psdi:textinput 								gridrow="3" gridcol="3"		title="Belongs To Description"			mbosetid="topitem"			mboattribute="parentitem.description"			readonly="true"		displaytype="DESCRIPTION"/>

</psdi:grid>

<psdi:grid id="grid4"  border="true" 	form="mainForm" height="20">
<br>
	<psdi:table id="loc_rotatequip"
		mbosetid="rotatechild"
		parentmbo="topitem"
		relationship="children_rotating_location"
		rowsperpage="10"
		form="mainForm"
		tabletype="editablenodetails"
		title="Location Hierarchy" >

		<psdi:tablebody norowmsg="No location hierarchy to display."	enablefilter="true">
			<psdi:columntextinput description="Location" 					mboattribute="location" 	 		sortable="false"	/>
			<psdi:columntextinput description="Description" 				mboattribute="iasdescription" 		displaytype="DESCRIPTION" 	sortable="false"	size="42"/>
			<psdi:columntextinput description="Item" 						mboattribute="itemnum" 		 		readonly="true" lookup="item" menutype="itemhier" applink="item" movetoresultset="topitem" movetoattribute="itemnum" movetoqbe="false"/>
			<psdi:columntextinput description="Description" 				mboattribute="item.description" 	displaytype="DESCRIPTION"  readonly="true" 	lookup="longdesc"	sortable="false"		size="42"/>
			<psdi:columntextinput description="GL Account" 					mboattribute="glaccount"			displaytype="GLACCOUNT"		 	lookup="glnavigator"	sortable="false"/>
			<psdi:columntextinput description="Rotating Suspense Account" 	mboattribute="rotsuspacct"	 		displaytype="GLACCOUNT"			lookup="glnavigator"	sortable="false"/>
	    </psdi:tablebody>
	</psdi:table>
	
	<psdi:grid id="TblButtons2"  buttons="3" form="mainForm" buttonwidth="110,80,80">
			<psdi:button 	name="autonumberall" 	text="Autonumber All"/>
			<psdi:button  	name="ok" 				text="OK"	/>
			<psdi:button 	name="cancel" 			text="Cancel"/>
	</psdi:grid>
</psdi:grid>	
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\location\applyias.jsp. -->