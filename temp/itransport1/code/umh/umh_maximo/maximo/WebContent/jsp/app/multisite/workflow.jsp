<!-- begin jsp\app\multisite\workflow.jsp. -->
<%--
*********************************************************************************************************
Name: workflow.jsp

Page to display workflowoptions  for the multisite setup.
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<%--   maxvars bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="MAXVARINPUT"   actionset="true" classname="psdi.jsp.beans.MaxVarInputSetBean"/>
<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />
<html>
<head>
<title>MAXIMO - Multisite Setup - Workflow Options</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Workflow Options" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="workflow.jsp?">
	<psdi:grid id="grid1" border="true"  vspacing="-10">

		<psdi:grid id="grid2" colwidths="100,150,710" form="mainForm"   		left="8" border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"   	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
		</psdi:grid>

		<psdi:table id="virtualset1"
		  mbosetid="virtualset"
		  tabletype="editable"
		  rowsperpage="6"
		  title = "Sites"
		  form="mainForm"
		  vspacing="15">
		 <psdi:tablebody norowmsg="No sites found."  alwaysselected="true"  noactioncolumn="true">
			  <psdi:columndefinition description="Site " dataattribute="siteid" />
			  <psdi:columndefinition description="Site Description" dataattribute="site.description" />
		  </psdi:tablebody>
		</psdi:table>
		<psdi:grid id="grid4"  colwidths="310,100,310,240" border="true" form="mainForm" gridpadding="10" left="9">
			<psdi:textinput label="Site :"						gridrow="1" gridcol="2" 	mboattribute="siteid" 				mbosetid="virtualset"    readonly="true"		/>
			<psdi:checkbox label="Work Orders on PM Generation?" 		gridrow="2" gridcol="2"  mboattribute="WFONPMGENERATION" 		mbosetid="virtualset"/>
			<psdi:checkbox label="Purchase Requisitions on Reorder?" 	gridrow="2" gridcol="4"  mboattribute="WFONPRREORDER" 			mbosetid="virtualset"/>
			<psdi:checkbox label="Purchase Orders on Reorder?" 		gridrow="3" gridcol="2"  mboattribute="WFONPOREORDER" 			mbosetid="virtualset"/>
			<psdi:checkbox label="Work Requests?" 					gridrow="3" gridcol="4"  mboattribute="WFONWORKREQUEST" 		mbosetid="virtualset"/>
			<psdi:checkbox label="Work Orders on PO Approval?" 		gridrow="4" gridcol="2"  mboattribute="WFONPOAPPROVAL" 		mbosetid="virtualset"/>
		</psdi:grid>

		<psdi:grid id="okbuttongrid"  buttons="2" form="mainForm" >
			<psdi:button text="OK" name="ok" default="true" clickmessage="Workflow Options have been saved." />
			<psdi:button text="Cancel" name="cancel"  />
		</psdi:grid>
	</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\multisite\workflow.jsp. -->
