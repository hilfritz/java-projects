<!-- begin jsp\app\multisite\ecommerce.jsp. -->
<%--
*********************************************************************************************************
Name: ecommerce.jsp

Page to display ecommerce setup  for the multisite setup.
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%--   virtualset bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" mboname="SITEECOM" classname="psdi.jsp.beans.MboSetBean" actionset="true"/>
<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>
<head>
<title>MAXIMO - Multisite Setup - E Commerce Setup</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="E Commerce Setup" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="ecommerce.jsp?">
	<psdi:grid id="grid1"  border="true"  vspacing="-10">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   	 border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"   	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
  		</psdi:grid>

		 <!-- Approval limits Table -->
		  <psdi:table id="virtualset1"
		  mbosetid="virtualset"
		  tabletype="editable"
		  rowsperpage="6"
		  title = "Siteecom"
		  form="mainForm"
		  width="960"
		  vspacing="15">

		  <psdi:tablebody norowmsg="No data found." enablefilter="true">
				  <psdi:columndefinition description="Site" dataattribute="siteid"/>
				  <psdi:columndefinition description="Vendor" dataattribute="vendor"/>
				  <psdi:columndefinition description="Marketplace ID" dataattribute="mktplcid"/>
				  <psdi:columndefinition description="Marketplace ID Domain" dataattribute="mktplciddomain"/>
				  <psdi:columndefinition description="Customer Number" dataattribute="custnum"/>
				  <psdi:columndefinition description="Duns Number" dataattribute="dunsnum"/>
		  </psdi:tablebody>

		  <psdi:grid id="Tblbuttons1" buttons="1">
			  <psdi:tablebutton text="New Row" buttontype="new"/>
		  </psdi:grid>

		  <psdi:tabledetails >

			<psdi:grid id="grid3" colwidths="150,200,150,460"  form="mainForm"  gridpadding="10" border="true" >
			  <psdi:textinput label="Site :"				gridrow="1" gridcol="2"  	mbosetid="virtualset"  	mboattribute="siteid"		displaytype="DATETIME" defaultfocus="true"	/>
			  <psdi:textinput label="Vendor:"				gridrow="1" gridcol="4"  	mbosetid="virtualset"  	mboattribute="vendor"		displaytype="DATETIME"	lookup="companies"/>
			  <psdi:textinput label="Marketplace ID:"		gridrow="2" gridcol="2" 		mbosetid="virtualset"  	mboattribute="mktplcid" 		displaytype="NAME"	/>
			  <psdi:textinput label="Marketplace ID Domain:"	gridrow="2" gridcol="4" 		mbosetid="virtualset"	mboattribute="mktplciddomain"		displaytype="NAME"	/>
			  <psdi:textinput label="Customer Number:"			gridrow="3" gridcol="2" 		mbosetid="virtualset"  	mboattribute="custnum" 		displaytype="DATETIME"	/>
			  <psdi:textinput label="Duns Number:"			gridrow="3" gridcol="4" 		mbosetid="virtualset"	mboattribute="dunsnum"		displaytype="DATETIME"	/>

			  <psdi:grid id="TblButtons4"  buttons="3" form="mainForm" top="75">
				  <psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				  <psdi:tablebutton text="Done" buttontype="close"/>
				  <psdi:tablebutton text="Delete"		buttontype="delete"/>
			  </psdi:grid>

			</psdi:grid>

		  </psdi:tabledetails>

		</psdi:table>

		<psdi:grid id="grid3" buttons="2" form="mainForm" left="0"  >
			<psdi:button text="OK" name="ok" default="true" clickmessage="E Commerce Setup has been saved."/>
			<psdi:button text="Cancel" name="cancel"  />
		</psdi:grid>

	</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\multisite\ecommerce.jsp. -->
