<!-- begin jsp\app\multisite\apprllimits.jsp. -->
<%--
*********************************************************************************************************
Name: apprllimits.jsp

Page to display virtualsets  for the multisite setup.
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%--   virtualset bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" mboname="APPROVALLIMIT" classname="psdi.jsp.beans.MboSetBean" actionset="true"/>
<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />
<html>
<head>
<title>MAXIMO - Multisite Setup - Approval Limits</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Approval Limits" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="apprlimits.jsp?">
	<psdi:grid id="grid1"  border="true" vspacing="-10">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   		 border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"   	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
  		</psdi:grid>

		 <!-- Approval limits Table -->
		  <psdi:table id="virtualset1"
		  mbosetid="virtualset"
		  tabletype="editable"
		  rowsperpage="6"
		  title = "Approval Limits"
		  form="mainForm"
		  width="960"
		  vspacing="15">

		  <psdi:tablebody norowmsg="No approval limits found." enablefilter="true" >
			  <psdi:columndefinition description="Group Name" dataattribute="grpname"/>
			  <psdi:columndefinition description="PR Limit" dataattribute="prlimit"/>
			  <psdi:columndefinition description="PO Limit" dataattribute="polimit"/>
			  <psdi:columndefinition description="Invoice Limit" dataattribute="invoicelimit"/>
		 	  <psdi:columndefinition description="MR Limit" dataattribute="mrlimit"/>
		 </psdi:tablebody>

		  <psdi:grid id="Tblbuttons1" buttons="1">
			  <psdi:tablebutton text="New Row" buttontype="new"/>
		  </psdi:grid>

		  <psdi:tabledetails >

			<psdi:grid id="grid3" colwidths="150,200,150,460"  form="mainForm" border="true" gridpadding="10">
			  <psdi:textinput label="Group Name:"		gridrow="1" gridcol="2"  mbosetid="virtualset"  	mboattribute="grpname"	defaultfocus="true"	 lookup="tolerance"/>
			  <psdi:textinput label="PR Limit:"		gridrow="1" gridcol="4" 	mbosetid="virtualset"  	mboattribute="prlimit"	/>
			  <psdi:textinput label="PO Limit:"		gridrow="2" gridcol="2" 	mbosetid="virtualset"	mboattribute="polimit"		/>
			  <psdi:textinput label="Invoice Limit:"	gridrow="2" gridcol="4" 	mbosetid="virtualset"	mboattribute="invoicelimit"		/>
			  <psdi:textinput label="MR Limit:"		gridrow="3" gridcol="2" 	mbosetid="virtualset"	mboattribute="mrlimit"		/>


				<psdi:grid id="TblButtons4" buttons="3" form="mainForm" top="70">
					<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
					<psdi:tablebutton text="Done" buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
			</psdi:grid>

		  </psdi:tabledetails>

		</psdi:table>

		<psdi:grid id="grid3" buttons="2" form="mainForm" left="0"  >
			<psdi:button text="OK" name="ok" default="true" clickmessage="Approval Limits have been saved."/>
			<psdi:button text="Cancel" name="cancel"  />
		</psdi:grid>

	</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\multisite\apprllimits.jsp. -->
