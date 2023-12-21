<!-- begin jsp\app\buyer\distcosts.jsp -->
<%--
*************************************************************************************
Name	:	distcosts.jsp

Copyright 2000-2001 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%-- cost bean --%>
<psdi:usembosetbean scope="sacontext" id="MRCost" mboname="MRCOST" parentmbo="reqLine" relationship="MRCOST" classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.buyer.DistCostsHandler" />


<html>

<head>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Desktop Requisitions -  Distribute Costs</title>
</head>

<body>


<%-- menu bar includes --%>
<psdi:dialogtitle title="Distribute Costs" />
<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="distcosts.jsp">

<psdi:grid id="grid1" colwidths="980" border="true" left="15" form="mainForm" vspacing="-10">

	<psdi:grid id="grid2" title="Current Line" colwidths="102,90,90,90,80,90,100,90,100" border="true"  form="mainForm" left="14">
		<psdi:textinput	label="Requisition:"			gridrow="1" gridcol="2" mboattribute="mrnum" 		mbosetid="req" readonly="true"/>
		<psdi:textinput title="Req Description"		gridrow="1" gridcol="3"	mboattribute="description"	mbosetid="req" 	mboattribute="description"	displaytype="description"	readonly="true"/>
		<psdi:textinput	label="Status:"			gridrow="1" gridcol="8" mboattribute="status" 		mbosetid="req" />
		<psdi:textinput	label="Total Cost:"		gridrow="1" gridcol="10" mboattribute="totalcost" 	mbosetid="req" />
		<psdi:textinput label="Item:"			gridrow="3" gridcol="2"	mboattribute="itemnum"		mbosetid="reqLine"	readonly="true"/>
		<psdi:textinput title="Item Description"	gridrow="3" gridcol="3"	mboattribute="item.description" mbosetid="reqLine"	displaytype="DESCRIPTION" readonly="true"/>
		<psdi:textinput label="Quantity:"		gridrow="4" gridcol="2" mboattribute="qty"		mbosetid="reqLine"	readonly="true"/>
		<psdi:textinput label="Order Unit:"		gridrow="4" gridcol="4" mboattribute="orderunit"	mbosetid="reqLine"	readonly="true"/>
		<psdi:textinput label="Unit Cost:"		gridrow="4" gridcol="8" mboattribute="unitcost"		mbosetid="reqLine"	readonly="true"/>
		<psdi:textinput label="Line Cost:"		gridrow="4" gridcol="10" mboattribute="linecost"	mbosetid="reqLine"	readonly="true"/>
		<psdi:textinput label="Work Order:"		gridrow="5" gridcol="2" mboattribute="wonum"		mbosetid="reqLine"	readonly="true" />
		<psdi:textinput label="Location:"		gridrow="5" gridcol="4" mboattribute="location"		mbosetid="reqLine"	readonly="true"	/>
		<psdi:textinput label="Equipment:"		gridrow="5" gridcol="6" mboattribute="eqnum"		mbosetid="reqLine"	readonly="true"  />
		<psdi:textinput label="Debit Account:"		gridrow="5" gridcol="8"	mboattribute="gldebitacct"	mbosetid="reqLine"	displaytype="GLACCOUNT" readonly="true" />
	</psdi:grid>

	<psdi:table id="mrcost_table"
		mbosetid="MRCost"
		scope="sacontext"
		rowsperpage="12"
		title="Distribute Costs"
		tabletype="editable"
		form="mainForm"
		width="960"
            vspacing="20">


		<psdi:tablebody norowmsg="No distribute costs found.">
			<psdi:columndefinition description="Percentage" 	dataattribute="percentage"/>
			<psdi:columndefinition description="Line Cost" 		dataattribute="linecost"/>
			<psdi:columndefinition description="GL Debit Account" 	dataattribute="gldebitacct"/>
		</psdi:tablebody>


		<psdi:grid id="buttongrid1" buttons="1" form="mainForm">
			<psdi:tablebutton text="New Row" 		buttontype="new" />
		</psdi:grid>


		<psdi:tabledetails >

			<psdi:grid id="grid3" border="true" colwidths="960"  left="8" gridpadding="10" form="mainForm">

				<psdi:grid id="grid4" border="false" colwidths="130,130,130,130,130,130" form="mainForm" gridpadding="10">
					<psdi:textinput label="Percentage:"	gridrow="1" gridcol="2" mboattribute="percentage"	mbosetid="MRCost"	defaultfocus="true" />
					<psdi:textinput label="Line Cost:"	gridrow="1" gridcol="4" mboattribute="linecost"		mbosetid="MRCost" />
					<psdi:textinput label="Debit Account:"	gridrow="1" gridcol="6" mboattribute="gldebitacct"	mbosetid="MRCost"	displaytype="GLACCOUNT"  lookup="glnavigator"   />
				</psdi:grid>

				<psdi:grid id="buttongrid2" buttons="3" colwidths="960" form="mainForm">
					<psdi:tablebutton text="New Row"	buttontype="new" />
					<psdi:tablebutton text="Done"  		buttontype="close"/>
					<psdi:tablebutton text="Delete" buttontype="delete"/>
				</psdi:grid>

			</psdi:grid>

		</psdi:tabledetails>

	</psdi:table>

<br>
	<psdi:grid id="buttongrid3" buttons="1" colwidths="980" form="mainForm">
		<psdi:button text="Done" 	name="return"/>
	</psdi:grid>


</psdi:grid>

</form>


<br>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\buyer\distcosts.jsp -->
