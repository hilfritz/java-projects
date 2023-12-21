<!-- begin jsp\common\linkdocs\attachdoclinksfile.jsp. -->
<%--
*********************************************************************************************************

Attach a New Document, called from the paperclip toolbar button on all Attached Documents pages.

This page is for attaching a file only.  There is another page for attaching a URL.  The handler switches
between the two depending on the value of the dropdown.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.common.linkdocs.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<html>
<head>
<title>MAXIMO - Attach a New Document</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Attach a New Document" />

<%@ include file="../../common/system/menubar.jsp" %>

<%-- APPDOCTYPE bean --%>
<psdi:usembosetbean scope="sacontext" id="appdoctype" mboname="APPDOCTYPE" classname="psdi.jsp.beans.MboSetBean" />

<%-- VALUELIST bean --%>
<psdi:usembosetbean scope="sacontext" id="valuelist" mboname="VALUELIST" classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.common.linkdocs.AttachDocLinksFileHandler" />

<form enctype="multipart/form-data" name="mainForm" method="post" action="../../common/linkdocs/attachdoclinksfile.jsp">

<psdi:grid id="main" form="mainForm" border="true" gridpadding="15" >

	<psdi:grid id="grid0" form="mainForm" border="true" height="170" left="15" colwidths="950">
		<psdi:grid id="grid1" colwidths="170,150,440" form="mainForm" left="10" >
			<psdi:outputhtml gridrow="1" gridcol="1" text='Attach a file or a URL:' />
			<psdi:outputhtml gridrow="1" gridcol="2" style="promptleft" text='<%= psdi.jsp.common.linkdocs.AttachDocLinksFileHandler.getLinkTypes(pageContext)%>' />
			<psdi:outputhtml gridrow="2" gridcol="1" text='Select a folder:' />
			<psdi:outputhtml gridrow="2" gridcol="2" style="promptleft" text='<%= psdi.jsp.common.linkdocs.AttachDocLinksFileHandler.getDocTypes(pageContext)%>' />
		</psdi:grid>

		<psdi:grid id="grid1" colwidths="170,490" form="mainForm" height="50" top="65" left="10" >
			<psdi:outputhtml gridrow="1" gridcol="2" style="promptleft" text="<IMG border='0' SRC='../../images/icon_details.gif' >" />
			<psdi:outputhtml gridrow="1" gridcol="2" style="promptleft" text="<span style='font-weight:normal'> Click Browse to select the file, or enter the complete path and file name.</span>" adjleft="20"/>
		</psdi:grid>

		<psdi:grid id="grid2" colwidths="170,150,340" form="mainForm" top="82" left="10" >
			<psdi:label      gridrow="1" gridcol="1" style="reqfield" text='*' adjleft="10" />
			<psdi:label      gridrow="1" gridcol="1" text='Specify the file:' />
			<psdi:outputhtml gridrow="1" gridcol="2" style="promptleft" text="<INPUT type='file' name='urlname' size='65' title='Specify the file:' >" />
		</psdi:grid>

		<psdi:grid id="grid3" colwidths="170,490" form="mainForm" height="50" top="117" left="10" >
			<psdi:outputhtml gridrow="1" gridcol="2" style="promptleft" text="<IMG border='0' SRC='../../images/icon_details.gif' >" />
			<psdi:outputhtml gridrow="1" gridcol="2" style="promptleft" text="<span style='font-weight:normal'> Enter a name and a description for this document as you want it displayed in the document tree.</span>" adjleft="20"/>
		</psdi:grid>

		<psdi:grid id="grid4" colwidths="170,92,500" form="mainForm" top="134" left="10" >
			<psdi:label      gridrow="1" gridcol="1" style="reqfield" text='*' adjleft="10" />
			<psdi:label      gridrow="1" gridcol="1" text='Name the document:' />
			<psdi:outputhtml gridrow="1" gridcol="2" style="promptleft" text="<input name='document' size='10' type='text' maxlength='8' title='Name the document:' >" />
			<psdi:outputhtml gridrow="1" gridcol="3" style="promptleft" text="<input name='description' type='text' size='63'  title='Document Description:' >" adjleft="-10" />
		</psdi:grid>
	</psdi:grid>

	<psdi:grid id="grid5" form="mainForm" border="true" height="70" top="205" left="15" colwidths="950" style="display:none;">
		<psdi:grid id="grid6" colwidths="90,810" form="mainForm" height="40" top="15" left="10" >
			<psdi:outputhtml gridrow="1" gridcol="2" style="promptleft" text="<IMG border='0' SRC='../../images/icon_details.gif' >" />
			<psdi:outputhtml gridrow="1" gridcol="2" align="left" text="<span style='font-weight:normal'> Documents can be printed in work packs using the Print with Attachments action.  Select this option if you want this document included in the printed work pack. </span>" adjleft="20"/>
		</psdi:grid>

		<psdi:grid id="grid7" colwidths="90,20,610" form="mainForm" height="20" top="32" left="10" >
			<psdi:unboundcheckbox 	gridrow="1" gridcol="2" align="left" checked="true"  name="printthrulink"	label="Print document with work pack." />
		</psdi:grid>
	</psdi:grid>
	
	<psdi:grid id="grid8" border="true" colwidths="80,20,850" form="mainForm" height="60" top="270" left="15" style="display:none;">
		<psdi:outputhtml 		gridrow="1" gridcol="2" style="promptleft" text="<input name='upload' type='radio' class='readonlycbFALSE' value='upload' checked >" adjleft="20" />
		<psdi:outputhtml 		gridrow="1" gridcol="3" style="promptleft" text="Copy document to the default server location set by your administrator (recommended)." adjleft="20" />
		<psdi:outputhtml 		gridrow="2" gridcol="2" style="promptleft" text="<input name='upload' type='radio' class='readonlycbFALSE' value='' >" adjleft="20" />
		<psdi:outputhtml 		gridrow="2" gridcol="3" style="promptleft" text="Reference document in current location." adjleft="20" />
	</psdi:grid>

	<psdi:grid id="grid9" border="true" colwidths="100,20,830" form="mainForm" height="45" top="328" left="15" style="display:none;">
		<psdi:unboundcheckbox 	gridrow="1" gridcol="2" align="left" checked="true" name="show" label="Add document to the document library for others to use." />
	</psdi:grid>

	<psdi:grid id="buttongrid1" buttons="2" form="mainForm" top="39"  >
		<psdi:button text="OK" name="ok" default="true" />
		<psdi:button text="Cancel" name="docregcancel" />
	</psdi:grid>

</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<SCRIPT LANGUAGE="JavaScript">
function docFormLoaded()
{
    formLoaded();
    document.all.item("urlname").focus();
}
window.onload = docFormLoaded;

</SCRIPT>

<!-- end jsp\common\linkdocs\attachdoclinksfile.jsp. -->
