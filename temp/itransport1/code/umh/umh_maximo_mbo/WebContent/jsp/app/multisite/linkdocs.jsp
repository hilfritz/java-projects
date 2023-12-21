<!-- begin jsp\app\multisite\linkdocs.jsp. -->
<%--
*********************************************************************************************************
Name: linkdocs.jsp

Page to display pmoptions  for the multisite setup.
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%--   maxvars bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="MAXVARINPUT"   actionset="true" classname="psdi.jsp.beans.MaxVarInputSetBean"/>



<html>
<head>
<title>MAXIMO - Multisite Setup - Attached Documents</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Attached Documents Options" />

<%@ include file="../../common/system/menubar.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<form name="mainForm" method="post" action="linkdocs.jsp?">

	<psdi:grid id="grid1" border="true" vspacing="-10">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   		 border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2" 		mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
  		</psdi:grid>

		<psdi:table id="virtualset1"
		  mbosetid="virtualset"
		  tabletype="editable"
		  rowsperpage="6"
		  title = "Sites"
		  form="mainForm"
		  width="960"
              vspacing="15">
		 <psdi:tablebody norowmsg="No sites found." alwaysselected="true" noactioncolumn="true" nocountbutton="true">
			  <psdi:columndefinition description="Site " dataattribute="siteid"  />
			  <psdi:columndefinition description="Site Description" dataattribute="site.description" />
		  </psdi:tablebody>
		</psdi:table>

		<psdi:grid id="grid4"  colwidths="350,610" border="true" form="mainForm" gridpadding="10" left="9">
			<psdi:textinput label="Document Folder for IPC Equipment Manuals:"			gridrow="1" gridcol="2" 		mboattribute="IPCEQDOCTYPE"   	mbosetid="virtualset"    		/>
			<psdi:textinput label="Document Folder for IPC Parts Documents:" 			gridrow="2" gridcol="2"  	mboattribute="IPCITEMDOCTYPE"  	mbosetid="virtualset" />
		</psdi:grid>

		<psdi:grid id="okbuttongrid"  buttons="2" form="mainForm" >
			<psdi:button text="OK" name="ok" default="true" clickmessage="Attached Documents Options have been saved." />
			<psdi:button text="Cancel" name="cancel"  />
		</psdi:grid>
	</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\multisite\pm.jsp. -->
