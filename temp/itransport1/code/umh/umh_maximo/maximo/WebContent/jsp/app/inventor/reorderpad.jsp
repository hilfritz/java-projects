<!-- begin jsp\app\inventor\reorderpad.jsp. -->
<%--
*********************************************************************************************************
Name: reorderpad.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" 	id="reorderpad"	   	mboname="INVENTORY"    							classname="psdi.jsp.beans.MboSetBean"	actionset="true" />

<psdi:handlerequest classname="psdi.jsp.app.inventor.ReorderPad" />


<html>

<head>
	<title>MAXIMO - Inventory - Reorder Items Detail</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="Reorder Items Detail" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="reorderpad.jsp">
<psdi:grid id="grid1" border="true">

<psdi:table id="reorderpad_table"
	mbosetid="reorderpad"
	scope="sacontext"
	startrow="0"
	rowsperpage="18"
	tabletype="editable"
	form="mainForm"
	width="962"
	vspacing="10">


<psdi:tablebody norowmsg="No items found to reorder within the current criteria."	enablefilter="open">
	<psdi:columntextinput description="Item"  				mboattribute="itemnum"					displaytype="DEFAULT"		readonly="true"	menutype="item" />
	<psdi:columntextinput description="Description"  	 	mboattribute="description"				displaytype="DESCRIPTION" 	readonly="true"/>
	<psdi:columntextinput description="Current Balance"		mboattribute="curbal"					displaytype="DEFAULT"		readonly="true"/>
	<psdi:columntextinput description="Order Units"			mboattribute="orderunit"	   			displaytype="DEFAULT" 		readonly="true"/>
	<psdi:columntextinput description="Unit Price"			mboattribute="unitcost"	   				displaytype="DEFAULT" 		/>
	<psdi:columntextinput description="Reorder Quantity"  	mboattribute="reorderqty"				displaytype="DEFAULT"		/>
</psdi:tablebody>


<psdi:tabledetails>
			<psdi:grid id="grid3" colwidths="250,100,150,100,200,163" form="mainForm" gridpadding="10" border="true" >
			<!-- Row One -->
				<psdi:textinput label="Item:"					gridrow="2" gridcol="2" title="Table Window Itemnum"				mbosetid="reorderpad"	mboattribute="itemnum"									displaytype="DEFAULT"		readonly="true"	menutype="item"/>
				<psdi:textinput label="Description:"			gridrow="2" gridcol="4" title="Table Window Item Description"		mbosetid="reorderpad"  	mboattribute="description"					displaytype="DESCRIPTION" 	readonly="true"/>

				<psdi:textinput label="Reorder Quantity:"	 	gridrow="3" gridcol="2" title="Table Window Reorder Quantity"	   	mbosetid="reorderpad"	mboattribute="reorderqty"						displaytype="DEFAULT"		/>
				<psdi:textinput label="Order Units:"			gridrow="3" gridcol="4" title="Table Window Order Units"			mbosetid="reorderpad"  	mboattribute="orderunit"	   			displaytype="DEFAULT" 		readonly="true"		/>

				<psdi:textinput label="Current Balance:"	 	gridrow="4" gridcol="2" title="Table Window Current Balance"	   	mbosetid="reorderpad"	mboattribute="curbal"										displaytype="DEFAULT"		readonly="true"/>
				<psdi:textinput label="Unit Price:"				gridrow="4" gridcol="4" title="Table Window Unit Price"				mbosetid="reorderpad"  	mboattribute="unitcost"	   				displaytype="DEFAULT" />

				<psdi:textinput label="Conversion:"				gridrow="5" gridcol="2" title="Table Window Conversion"				mbosetid="reorderpad"  	mboattribute="conversion"	   		displaytype="DEFAULT" readonly="true"/>

				<psdi:grid id="TblButtons2" buttons="2" form="mainForm" top="120">
					<psdi:tablebutton text="Done" 		buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>

			</psdi:grid>
</psdi:tabledetails>

</psdi:table>

	<psdi:grid id="grid11" buttons="3" form="mainForm2"  buttonwidth="120,120,80" >
		<psdi:button text="Run Reorder" 	name="runreorder" 		default="true" />
		<psdi:button text="Reorder Report" 	name="report"  			buttonlink="javascript: ReportLaunch()"/>
	 	<psdi:button text="Cancel" 			name="cancel" 			/>
	</psdi:grid>

</psdi:grid>




</form>
</body>

<SCRIPT LANGUAGE="JavaScript">
	function ReportLaunch()
	{
		var ht = window.screen.availHeight - (window.screen.availHeight * .1);
		var wdth = window.screen.availWidth - (window.screen.availWidth * .25);

		x = (window.screen.width - wdth) / 2;
		y = (window.screen.height - ht) / 2;
		newWin = window.open("../../common/reports/reorderreport.jsp", "_blank", "toolbar=yes,location=no, menubar=no, resizable=yes, scrollbars=yes, status=yes, titlebar=no");
		newWin.resizeTo(wdth,ht);
		newWin.moveTo(x,y);
	}
</SCRIPT>

</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\reorderpad.jsp. -->