<!-- begin jsp\app\equipmnt\applyias.jsp. -->
<%--
*********************************************************************************************************
Name: applyias.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>
<psdi:usembosetbean scope="sacontext"	id="topitem"	parentmbo="rec"			relationship="TOPITEMSTRUCT"	classname="psdi.jsp.beans.MboSetBean"	/>
<psdi:usembosetbean scope="sacontext"	id="parentitem"	parentmbo="topitem"		relationship="PARENT"			classname="psdi.jsp.beans.MboSetBean"	/>

<psdi:handlerequest classname="psdi.jsp.app.equipmnt.ApplyIASHandler" />

<html>

<head>
	<title>MAXIMO - Equipment - Apply Item Assembly Structure</title>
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
				<li>To generate equipment numbers for the whole hierarchy in the Item Assembly Structure, click <b>Autonumber All</b>.</li>
				<li>Alternatively, enter the equipment numbers for the first level in the hierarchy in the Equipment Hierarchy table.</li>
				<li>To move to the second level in the hierarchy, click the detail button next to the <b>Item</b> field in the table and select <b>Move To</b>.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>


<form name="mainForm" method="post" action="applyias.jsp">

<psdi:grid id="grid1" colwidths="125,101,754" border="true" form="mainForm" vspacing="-10">
	<psdi:textinput label="Top Equipment:"	gridrow="1" gridcol="2"		title="Top Equipment"				mbosetid="rec"		mboattribute="eqnum"						displaytype="DEFAULT"		/>
	<psdi:textinput 			gridrow="1" gridcol="3"		title="Top Equipment Description"	mbosetid="rec"		mboattribute="description"					displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true"	 longdescreadonly="true"/>
	<psdi:textinput label="Top Item:"	gridrow="2" gridcol="2"		title="Top Item"					mbosetid="rec"		mboattribute="itemnum"						displaytype="DEFAULT"	 	readonly="true"/>
	<psdi:textinput 			gridrow="2" gridcol="3"		title="Top Item Description"		mbosetid="rec"		mboattribute="item.description"				displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true"	 longdescreadonly="true"/>
</psdi:grid>

<psdi:grid id="grid2" colwidths="125,101,754" title="Item Hierarchy"	titlealign="left"	border="true" form="mainForm" vspacing="-10">
	<psdi:textinput label="Current Equipment:"	gridrow="1" gridcol="2"		title="Current Equipment"				mbosetid="topitem"			mboattribute="eqnum"							readonly="true"		displaytype="DEFAULT"/>
	<psdi:textinput 				gridrow="1" gridcol="3"		title="Current Equipment Description"				mbosetid="topitem"			mboattribute="equipment.description"			readonly="true"		displaytype="DESCRIPTION"	lookup="longdesc"  />
	<psdi:textinput label="Current Item:"		gridrow="2" gridcol="2"		title="Current Item"					mbosetid="topitem"			mboattribute="itemnum"												displaytype="DEFAULT"	/>
	<psdi:textinput 				gridrow="2" gridcol="3"		title="Current Item Description"		mbosetid="topitem"			mboattribute="item.description"					readonly="true"		displaytype="DESCRIPTION"	lookup="longdesc"  />
	<psdi:textinput label="Belongs To:"		gridrow="3" gridcol="2"		title="Belongs To"						mbosetid="parentitem"		mboattribute="itemnum"												displaytype="DEFAULT"		lookup="item" menutype="itemhier" applink="item" movetoresultset="topitem" movetoattribute="itemnum" movetoqbe="false"/>
	<psdi:textinput 				gridrow="3" gridcol="3"	        title="Belongs To Description"			mbosetid="topitem"			mboattribute="parentitem.description"			readonly="true"		displaytype="DESCRIPTION"/>
</psdi:grid>

<psdi:grid id="grid4"  border="true" 	form="mainForm">
<BR>
	<psdi:table id="loc_rotatequip"
		mbosetid="rotatechild"
		parentmbo="topitem"
		relationship="CHILDREN_ROTATING_EQUIPMENT"
		rowsperpage="10"
		form="mainForm"
		tabletype="editablenodetails"
		title="Equipment Hierarchy">

		<psdi:tablebody norowmsg="No equipment hierarchy to display."	enablefilter="true">
			<psdi:columntextinput description="Equipment" 		mboattribute="eqnum"  sortable="false"/>
			<psdi:columntextinput description="Description" 	mboattribute="iasdescription" displaytype="DESCRIPTION" 	sortable="false"	size="42"/>
			<psdi:columntextinput description="Item" 			mboattribute="itemnum"  readonly="true" lookup="item" menutype="itemhier" applink="item" movetoresultset="topitem" movetoattribute="itemnum" movetoqbe="false"/>
			<psdi:columntextinput description="Description" 	mboattribute="item.description" displaytype="DESCRIPTION"  readonly="true" sortable="false"	lookup="longdesc" 	readonly="true"		longdescreadonly="true"		size="42"/>
			<psdi:columntextinput description="GL Account" 		mboattribute="glaccount"	 sortable="false"  displaytype="glaccount"	lookup="glnavigator"/>
			<psdi:columntextinput description="Rotating Suspense Account" 	mboattribute="rotsuspacct"	  	displaytype="glaccount"		sortable="false"	lookup="glnavigator"/>
	    </psdi:tablebody>		
	 </psdi:table>
  	 <psdi:grid id="TblButtons2"  buttons="3" form="mainForm" buttonwidth="110,80,80">
		<psdi:button 	name="autonumberall" 	text="Autonumber All"/>
		<psdi:button  	name="ok" 				text="OK"/>
		<psdi:button 	name="cancel" 			text="Cancel"/>		
	 </psdi:grid>
</psdi:grid>	 	
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\equipmnt\applyias.jsp. -->