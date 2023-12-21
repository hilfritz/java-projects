<!-- begin jsp\app\multisite\invoice.jsp. -->
<%--
*********************************************************************************************************
Name: invoice.jsp

Page to display invoice  for the multisite setup.
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<%-- Tolerance   bean --%>
<psdi:usembosetbean scope="sacontext" id="tolerance"  parentmbo="rec" relationship="TOLERANCE" classname="psdi.jsp.beans.MboSetBean"  actionset="true"/>

<%-- Maxvarinput  bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="MAXVARINPUT"     actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.multisite.InvoiceOptionsHandler" />
<html>
<head>
<title>MAXIMO - Multisite Setup - Invoice Options</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Invoice Options" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="invoice.jsp">
	<psdi:grid id="grid1"  border="true"  vspacing="-10">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   		 border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"  	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"		mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
  		</psdi:grid>
  	<br>

		<psdi:grid id="grid4"  colwidths="520,440" border="true" form="mainForm">
			<psdi:checkbox label="Enable Invoice Management?" 		gridrow="1" gridcol="2"  	mboattribute="INVOICEMGT" 	 mbosetid="virtualset"/>
		</psdi:grid>

		 <!-- WorkType Table -->
		  <psdi:table id="invoiceoption1"
		  mbosetid="tolerance"
		  tabletype="editable"
		  rowsperpage="6"
		  title = "Tolerance"
		  form="mainForm"
		  width="960"
		  vspacing="15">

		  <psdi:tablebody norowmsg="No tolerance data found." enablefilter="true">
			  <psdi:columndefinition description="Group Name" dataattribute="grpname"/>
			  <psdi:columndefinition description="Upper Invoice Amount" dataattribute="upperinvoiceamt"/>
			  <psdi:columndefinition description="Lower Invoice Amount" dataattribute="lowerinvoiceamt"/>
			  <psdi:columndefinition description="Upper Invoice Percent" dataattribute="upperinvoicepct"/>
			  <psdi:columndefinition description="Lower Invoice Percent" dataattribute="lowerinvoicepct"/>
			  <psdi:columndefinition description="Upper Tax Amount" dataattribute="uppertaxamt"/>
			  <psdi:columndefinition description="Lower Tax Amount" dataattribute="lowertaxamt"/>
		  </psdi:tablebody>

		  <psdi:grid id="Tblbuttons1" buttons="1">
			  <psdi:tablebutton text="New Row" buttontype="new"/>
		  </psdi:grid>

		  <psdi:tabledetails >
		  	 <psdi:grid id="grid3" colwidths="155,150,135,150,155,215"  border="true" form="mainForm" gridpadding="10">
				  <psdi:textinput label="Group Name:"			gridrow="1" gridcol="2" 	mbosetid="tolerance"      mboattribute="grpname"	 defaultfocus="true" lookup="tolerance"	/>
				  <psdi:textinput label="Upper Invoice Amount:"	gridrow="3" gridcol="2" 	mbosetid="tolerance"      mboattribute="upperinvoiceamt" 	displaytype="DATETIME" />
				  <psdi:textinput label="Lower Invoice Amount:"	gridrow="4" gridcol="2" 	mbosetid="tolerance"	 mboattribute="lowerinvoiceamt" 	displaytype="DATETIME"		/>
				  <psdi:textinput label="Upper Invoice Percent:"	gridrow="5" gridcol="2" 	mbosetid="tolerance"	 mboattribute="upperinvoicepct" 	displaytype="DATETIME"		/>
				  <psdi:textinput label="Lower Invoice Percent:"	gridrow="6" gridcol="2" 	mbosetid="tolerance"	 mboattribute="lowerinvoicepct" 	displaytype="DATETIME"		/>
				  <psdi:textinput label="Upper Tax Amount:"		gridrow="3" gridcol="4" 	mbosetid="tolerance"	 mboattribute="uppertaxamt"		displaytype="DATETIME"	/>
				  <psdi:textinput label="Lower Tax Amount:"		gridrow="4" gridcol="4" 	mbosetid="tolerance"	 mboattribute="lowertaxamt"		displaytype="DATETIME"	/>
				  <psdi:textinput label="Upper Tax Percent:"		gridrow="5" gridcol="4" 	mbosetid="tolerance"	 mboattribute="uppertaxpct"		displaytype="DATETIME"	/>
				  <psdi:textinput label="Lower Tax Percent:"		gridrow="6" gridcol="4" 	mbosetid="tolerance"	 mboattribute="lowertaxpct"		displaytype="DATETIME"	/>
				  <psdi:textinput label="Upper Service Amount:"	gridrow="3" gridcol="6" 	mbosetid="tolerance"  	 mboattribute="upperserviceamt" 	displaytype="DATETIME" />
				  <psdi:textinput label="Lower Service Amount:"	gridrow="4" gridcol="6" 	mbosetid="tolerance"	 mboattribute="lowerserviceamt" 	displaytype="DATETIME"	/>
				  <psdi:textinput label="Upper Service Percent:"	gridrow="5" gridcol="6" 	mbosetid="tolerance"	 mboattribute="upperservicepct" 	displaytype="DATETIME"		/>
				  <psdi:textinput label="Lower Service Percent:"	gridrow="6" gridcol="6" 	mbosetid="tolerance"	 mboattribute="lowerservicepct"	displaytype="DATETIME"	/>

				  <psdi:grid id="TblButtons4"   buttons="3" form="mainForm" top="140">
					  <psdi:tablebutton text="New Row" buttontype="new" default="true"/>
					  <psdi:tablebutton text="Done" buttontype="close"/>
					  <psdi:tablebutton text="Delete"		buttontype="delete"/>
				  </psdi:grid>

			</psdi:grid>
		  </psdi:tabledetails>

		</psdi:table>

		<psdi:grid id="grid5" buttons="2" form="mainForm"  >
			<psdi:button text="OK" name="ok" default="true" clickmessage="Invoice Options have been saved." />
			<psdi:button text="Cancel" name="cancel"  />
		</psdi:grid>

	</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\multisite\invoice.jsp. -->
