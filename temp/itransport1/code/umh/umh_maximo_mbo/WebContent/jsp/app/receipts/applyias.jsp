<!-- begin jsp\app\receipts\applyias.jsp. -->
<%--
*********************************************************************************************************
Name: applyias.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.receipts.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>
<psdi:usembosetbean scope="sacontext"	id="topitem"	parentmbo="virtualset"			relationship="TOPITEMSTRUCT"	classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext"	id="parentitem"	parentmbo="topitem"				relationship="PARENT"			classname="psdi.jsp.beans.MboSetBean"/>

<psdi:usembosetbean scope="sacontext"	id="rotatechild"	parentmbo="topitem"				relationship="CHILDREN_ROTATING_EQUIPMENT"	classname="psdi.jsp.beans.MboSetBean"/>

<psdi:handlerequest classname="psdi.jsp.app.receipts.ApplyIASHandler" />

<html>

<head>
	<title>MAXIMO - Receiving - Apply Item Assembly Structure</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Apply Item Assembly Structure" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="applyias.jsp">

<psdi:grid id="grid1" colwidths="125,101,754" border="true" form="mainForm">
	<psdi:textinput label="Top Equipment:"		gridrow="1" gridcol="2"		title="Equipment"				mbosetid="virtualset"		mboattribute="eqnum"						displaytype="DEFAULT"		/>
	<psdi:textinput 							gridrow="1" gridcol="3"		title="Equipment Description"	mbosetid="virtualset"		mboattribute="description"					displaytype="DESCRIPTION"	lookup="longdesc"  />
	<psdi:textinput label="Top Item:"			gridrow="2" gridcol="2"		title="Item"					mbosetid="virtualset"		mboattribute="itemnum"						displaytype="DEFAULT"	 	readonly="true"	secondapplink="inventor"/>
	<psdi:textinput 							gridrow="2" gridcol="3"		title="Item Description"		mbosetid="virtualset"		mboattribute="item.description"				displaytype="DESCRIPTION"	lookup="longdesc"  />
</psdi:grid>


<psdi:grid id="grid2" colwidths="125,101,754" title="Item Hierarchy"	titlealign="left"	border="true" form="mainForm">
	<psdi:textinput label="Current Equipment:"		gridrow="1" gridcol="2"		title="Current Equipment"				mbosetid="topitem"			mboattribute="eqnum"							readonly="true"		displaytype="DEFAULT"/>
	<psdi:textinput 								gridrow="1" gridcol="3"		title="Current Description"				mbosetid="topitem"			mboattribute="equipment.description"			readonly="true"		displaytype="DESCRIPTION"	lookup="longdesc"  longdescreadonly="true"/>
	<psdi:textinput label="Current Item:"			gridrow="2" gridcol="2"		title="Current Item"					mbosetid="topitem"			mboattribute="itemnum"												displaytype="DEFAULT"	applink="item"	secondapplink="inventor"/>
	<psdi:textinput 								gridrow="2" gridcol="3"		title="Current Item Description"		mbosetid="topitem"			mboattribute="item.description"					readonly="true"		displaytype="DESCRIPTION"	lookup="longdesc"  longdescreadonly="true"/>
	<psdi:textinput label="Belongs To:"				gridrow="3" gridcol="2"		title="Belongs To"						mbosetid="parentitem"		mboattribute="itemnum"												displaytype="DEFAULT"		lookup="item" menutype="itemhier" applink="item" movetoresultset="topitem" movetoattribute="itemnum" movetoqbe="false"/>
	<psdi:textinput 								gridrow="3" gridcol="3"		title="Belongs To Description"			mbosetid="topitem"			mboattribute="parentitem.description"			readonly="true"		displaytype="DESCRIPTION" longdescreadonly="true"/>
</psdi:grid>

<psdi:grid id="grid3" border="true" vspacing="20" height="80" form="mainForm">
	<br>
	<psdi:table id="loc_rotatequip"
		mbosetid="rotatechild"
		rowsperpage="6"
		form="mainForm"
		tabletype="editablenodetails">

		<psdi:tablebody norowmsg="No rotating equipment to display."	enablefilter="true">
			<psdi:columntextinput description="Equipment" 					mboattribute="eqnum" 			sortable="false"			/>
			<psdi:columntextinput description="Description"					mboattribute="iasdescription" 	displaytype="DESCRIPTION"	sortable="false" 	size="42"/>
			<psdi:columntextinput description="Item" 			 			mboattribute="itemnum" 			lookup="item" menutype="itemhier" applink="item" movetoresultset="topitem" movetoattribute="itemnum" movetoqbe="false"	/>
			<psdi:columntextinput description="Description"					mboattribute="item.description" displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true"		sortable="false"	  size="42"		/>
			<psdi:columntextinput description="GLAccount" 					mboattribute="glaccount"	 	displaytype="GLACCOUNT"		lookup="glnavigator"	sortable="false"		 	/>
			<psdi:columntextinput description="Rotating Suspense Account" 	mboattribute="rotsuspacct"		displaytype="GLACCOUNT"		lookup="glnavigator"	sortable="false" 			/>
	    </psdi:tablebody>

	</psdi:table>

	<psdi:grid id="grid5" buttons="3"  form="mainForm"  buttonwidth="100,80,80">
	 	<psdi:button 	name="autonumberall" 	text="Autonumber All"/>
	 	<psdi:button  	name="ok" 				text="OK"/>
		<psdi:button 	name="cancel" 			text="Cancel"/>
	</psdi:grid>


</psdi:grid>

<br>


</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\equipmnt\applyias.jsp. -->