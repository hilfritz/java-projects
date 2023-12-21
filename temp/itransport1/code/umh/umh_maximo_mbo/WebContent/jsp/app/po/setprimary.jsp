<!-- begin jsp\app\po\setprimary.jsp.   -->
<%--
*********************************************************************************************************
Name: setprimary.jsp

Set Primary

Copyright 2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="true" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<!-- beans here -->
<psdi:usembosetbean scope="sacontext"	id="setprimary"	mboname="INVVENDOR" parentmbo="viewvendor"  relationship="INVENTORYVENDOR"	 classname="psdi.jsp.beans.MboSetBean"  actionset="true"/>

<!-- Handler for page -->
<psdi:handlerequest classname="psdi.jsp.app.po.SetPrimaryHandler" />


<html>
<head>
	<title>MAXIMO - Purchase Orders -  Set Primary</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Set Primary" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			<li>Choose the storeroom(s) that will use the displayed vendor when ordering the displayed item.</li>
			<li>To refine your search, enter filter criteria for the column(s) and press <b>Enter</b>
			 or click the &nbsp<IMG border="0" SRC="../../images/qf_find.gif"> icon.</li>
			
			<li>Select one or more storerooms by checking the box on the row(s) containing the value(s). 
			To select all values check the box on the header.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>
<br>



<form name="mainForm" method="post" action="setprimary.jsp">
<psdi:grid id="grid1a"  border="true" form="mainForm" height="400">

<psdi:grid id="grid1" colwidths="102,120,322,100,100,100,116" border="true"  form="mainForm"  >
	<psdi:textinput label="Item:"				gridrow="1" gridcol="2"		mbosetid="viewvendor"		mboattribute="itemnum"	readonly="true"/>
	<psdi:textinput title="Item Description"	gridrow="1" gridcol="3"		mbosetid="viewvendor"		mboattribute="item.description"	displaytype="DESCRIPTION"	lookup="longdesc" longdescreadonly="true" readonly="true" />
	<psdi:textinput label="Vendor:"				gridrow="2" gridcol="2"		mbosetid="viewvendor"		mboattribute="vendor"	readonly="true"/>
	<psdi:textinput title="Vendor Description"	gridrow="2" gridcol="3"		mbosetid="viewvendor"		mboattribute="vendor.name"	displaytype="DESCRIPTION"	lookup="longdesc" longdescreadonly="true" readonly="true"/>
</psdi:grid>

<psdi:table id="SetPrimaryTable"
    mbosetid="setprimary"
    scope="sacontext"
    tabletype="multiselect"
    rowsperpage="200"
    form="mainForm"
	vspacing="30">

		<psdi:grid id="grid2" buttons="2" form="mainForm" >
			<psdi:button text="OK" 				name="ok" />
			<psdi:button text="Cancel"			name="cancel" />
		</psdi:grid>

	
    <psdi:tablebody norowmsg="No storerooms found." enablefilter="open" pageselectall="true">
                <psdi:columndefinition description="Storeroom"			dataattribute="location"  		sortable="true" width="25%" />
                <psdi:columndefinition description="Description"		dataattribute="locations.description" 	sortable="false" showfilterfield="true" />
                <psdi:columndefinition description="Current Primary Vendor"				dataattribute="vendor" 	sortable="true"  />
                <psdi:columndefinition description="Manufacturer"	dataattribute="manufacturer" 		sortable="true" />
                <psdi:columndefinition description="Model"			dataattribute="modelnum" 		sortable="true" />
                <psdi:columndefinition description="Catalog #"			dataattribute="catalogcode"  		sortable="true" />
    </psdi:tablebody>


    <psdi:grid id="grid5" buttons="2" form="mainForm" >
        <psdi:button text="OK" 		name="ok" default="true" />
        <psdi:button text="Cancel" 	name="cancel"  />
    </psdi:grid>

</psdi:table>


</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\po\viewvendor.jsp.   -->