<%--
*************************************************************************************
Name	:	itemdetail.jsp

This page is used to display information for a particular item.  The page will display basic
item fields, and values for any attributes that are present.  The user can add items to the
shopping cart from this page.

Copyright 2000-2001 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.app.inbox.* , psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.* ,java.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext" id="iteminfo" mboname="ITEM" classname="psdi.jsp.app.buyer.ItemSearchBean"/>
<psdi:usembosetbean scope="sacontext" id="iteminfospec" mboname="ITEMSPEC" classname="psdi.jsp.app.buyer.ItemSpecBean"/>


<psdi:handlerequest classname="psdi.jsp.app.buyer.ItemDetailsHandler" />


<html>

<head>
	<title>Item Details</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<!-- menu bar includes -->
<psdi:dialogtitle title="Item Details" />
<%@ include file="../../common/system/menubar.jsp" %>
<br>
	<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>This screen shows item detail information.</li>
			</td>
		</tr>
	</table>	
</psdi:helpgrid>


<br>


<form name="itemdetails" action="itemdetail.jsp" method="post">

<psdi:grid id="itemdetails_grid1" border="true" colwidths="980" left="14" gridpadding="5">

	<psdi:grid id="itemdetails_grid2" colwidths="160,120,120,140,240,80" gridpadding="10" form="itemdetails" border="false">

		<psdi:textinput label="Item Number:"		gridrow="1"	gridcol="2"	mboattribute="itemnum" 						mbosetid="iteminfo"	readonly="true"/>
		<psdi:textinput label="Description:"		gridrow="2"	gridcol="2"	mboattribute="description" 					mbosetid="iteminfo"	readonly="true"		displaytype="DESCRIPTION"/>
		<psdi:textinput label="Classification:"		gridrow="3"	gridcol="2"	mboattribute="classstructure.l1classificationid" 		mbosetid="iteminfo"	readonly="true"/>
		<psdi:textinput 				gridrow="3"	gridcol="3"	mboattribute="classstructure.l1classification.description" 	mbosetid="iteminfo"	readonly="true"		displaytype="DESCRIPTION"/>
		<psdi:textinput label="Subclassification:"	gridrow="4"	gridcol="2"	mboattribute="classstructure.l2classificationid" 		mbosetid="iteminfo"	readonly="true"/>
		<psdi:textinput 				gridrow="4"	gridcol="3"	mboattribute="classstructure.l2classification.descriptioN" 	mbosetid="iteminfo"	readonly="true"		displaytype="DESCRIPTION"/>
		<psdi:textinput label="Hazard ID:"		gridrow="5"	gridcol="2"	mboattribute="hazardid" 					mbosetid="iteminfo"	readonly="true"/>
		<psdi:textarea  label="Additional Comments:"	gridrow="6" 	gridcol="2" 	mboattribute="description_longdescription" 			mbosetid="iteminfo"	readonly="true"		numrows="6" 	numcols="60" />

	</psdi:grid>


	<br><br><br><br><br><br>

	<psdi:table id="itemdetails_attributes"
		mbosetid="iteminfospec"
		scope="sacontext"
		rowsperpage="12"
		tabletype="dataonly"
		form="itemdetails"
		width="960">

		<psdi:tablebody norowmsg="No additional item attributes.">
			<psdi:columndefinition description="Attribute"		dataattribute="assetattribute.description" sortable="false"/>
			<psdi:columndefinition description="Numeric Value"	dataattribute="numvalue" />
			<psdi:columndefinition description="Alphanumeric Value"	dataattribute="alnvalue" />
			<psdi:columndefinition description="Measure Unit"	dataattribute="measureunitid" />
		</psdi:tablebody>
	</psdi:table>

	<psdi:grid id="itemdetails_buttongrid1" buttons="1" form="itemdetails">
		<psdi:button text="OK" 	name="cancel"/>
	</psdi:grid>


</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
