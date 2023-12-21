<!-- begin jsp\app\multisite\pm.jsp. -->
<%--
*********************************************************************************************************
Name: pm.jsp

Page to display pmoptions  for the multisite setup.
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
<title>MAXIMO - Multisite Setup - PM Options</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="PM Options" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="pm.jsp?">

	<psdi:grid id="grid1"  border="true"  vspacing="-10">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   		 border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"  	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3" 		mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
  		</psdi:grid>

		<psdi:table id="virtualset1"
		  mbosetid="virtualset"
		  tabletype="editable"
		  rowsperpage="6"
		  title = "Sites"
		  form="mainForm"
		  vspacing="15">
		 <psdi:tablebody norowmsg="No sites found." alwaysselected="true" noactioncolumn="true" nocountbutton="true">
			  <psdi:columndefinition description="Site " dataattribute="siteid" />
			  <psdi:columndefinition description="Site Description" dataattribute="site.description" />
		  </psdi:tablebody>
		</psdi:table>

		<psdi:grid id="grid4"  colwidths="380,100,420,60" border="true" form="mainForm" gridpadding="10" left="9">
			<psdi:textinput label="Site :"												gridrow="1" gridcol="2" 		mboattribute="siteid" 			mbosetid="virtualset"    readonly="true"		/>
			<psdi:textinput label="Generate WOs Due on the Current Date Plus the Following Days:" 	gridrow="2" gridcol="2"  	mboattribute="WOGENERATIONDAYS" 	mbosetid="virtualset" />
			<psdi:checkbox label="Use Priority from Job Plans on Sequenced PMs?" 					gridrow="1" gridcol="4"  	mboattribute="PMUSEJPPRIORITY" 	mbosetid="virtualset" />
			<psdi:checkbox label="Use Frequency Criteria?" 									gridrow="2" gridcol="4"  	mboattribute="WOGENUSEFREQCRITRA" 	mbosetid="virtualset" />
                  <psdi:checkbox label="Base Work Order Generation on Meter Reading Only (Do Not Estimate)?" 									gridrow="3" gridcol="4"  	mboattribute="PMACTUALMETER" 	mbosetid="virtualset" />
		</psdi:grid>
		<BR>
		<psdi:grid id="grid5"  height="175"  title=" Stand Alone WO Generation Process Settings" colwidths="350,610" border="true" form="mainForm">
			<psdi:checkbox label="Auto PM WO Generation?" 				gridrow="1" gridcol="2"  	mboattribute="AUTOPMWOGEN" 		 mbosetid="virtualset" />
			<psdi:textarea	label="SQL Where Clause:"					gridrow="2" gridcol="2" 		mboattribute="WOGENWHERECLAUSE"	 mbosetid="virtualset"		numrows="5"	numcols="50" />
			<psdi:textinput label="E-mail Address Notification:" 	          gridrow="6" gridcol="2"  	mboattribute="WOGENEMAIL" 		 mbosetid="virtualset" 		displaytype="DESCRIPTION"/>
		</psdi:grid>

		<psdi:grid id="okbuttongrid"  buttons="2" form="mainForm" >
			<psdi:button text="OK" name="ok" default="true" clickmessage="PM Options have been saved." />
			<psdi:button text="Cancel" name="cancel"  />
		</psdi:grid>
	</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\multisite\pm.jsp. -->
