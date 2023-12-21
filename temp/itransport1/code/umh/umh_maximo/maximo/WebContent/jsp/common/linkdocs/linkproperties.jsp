<!-- begin jsp\common\linkdocs\linkproperties.jsp. -->
<%--
*********************************************************************************************************
Name: linkproperties.jsp

Page to display the properties of the attached document.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.common.linkdocs.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<%--  DOCLinks bean --%>
<psdi:usembosetbean scope="sacontext" id="linkdocsprops" mboname="DOCLINKS"  classname="psdi.jsp.beans.MboSetBean" />

<%--  DOCLinks bean for WhereUsed tab--%>
<psdi:usembosetbean scope="sacontext" id="whereused" 	 mboname="DOCLINKS"  classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.common.linkdocs.LinkPropertiesHandler" />

<html>
<head>
<title>MAXIMO - Manage this Attachment</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Manage this Attachment" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="linkproperties.jsp?">

<psdi:tabgroup id="linkproperties" tabcount="2"  type="table" param="tabletab" left="15" >
		<psdi:tab
			tabid="properties"
			default="true"
			text="Attachment Properties"
			href="linkproperties.jsp?tabletab=properties" />

		<psdi:tab
			tabid="otherlinks"
			text="Where Used"
			href="linkproperties.jsp?tabletab=otherlinks" />
</psdi:tabgroup>

<psdi:tabbody tabgroup="linkproperties" tabid="properties">
<psdi:grid id="grid1"  left="17" vspacing="0" border="true">

	<psdi:grid id="grid4" colwidths="150,100,100,200,100,120,180" left="16" form="mainForm" vspacing="15" border="true">
		<psdi:textinput label="Document Name:"			gridrow="1" gridcol="2" mbosetid="linkdocsprops"	mboattribute="document"				displaytype="DEFAULT" />
		<psdi:textinput label="Created in Folder:"		gridrow="2" gridcol="2" mbosetid="linkdocsprops"	mboattribute="doctype"				displaytype="DEFAULT" />
		<psdi:textinput									gridrow="2" gridcol="3" mbosetid="linkdocsprops" 	mboattribute="doctypes.description"	displaytype="DESCRIPTION" />
		<psdi:checkbox	label="Print with Work Pack:" 	gridrow="3" gridcol="2" mbosetid="linkdocsprops" 	mboattribute="printthrulink" />
		<psdi:textinput label="Version:"				gridrow="4" gridcol="2" mbosetid="linkdocsprops"	mboattribute="docversion"			displaytype="DEFAULT" />
		<psdi:textinput label="Path:"					gridrow="5" gridcol="2" mbosetid="linkdocsprops"		mboattribute="urlname"				displaytype="DESCRIPTION" />
		<psdi:textinput  								gridrow="1" gridcol="3" mbosetid="linkdocsprops"	mboattribute="description"			displaytype="DESCRIPTION" />
		<psdi:textinput label="Created By:"				gridrow="1" gridcol="7" mbosetid="linkdocsprops"	mboattribute="createby"				displaytype="DEFAULT" />
		<psdi:textinput label="Created Date:"			gridrow="2" gridcol="7" mbosetid="linkdocsprops"	mboattribute="createdate"			displaytype="DATETIME" />
		<psdi:textinput label="Changed By:"				gridrow="3" gridcol="7" mbosetid="linkdocsprops"	mboattribute="changeby"				displaytype="DEFAULT" />
		<psdi:textinput label="Changed Date:"			gridrow="4" gridcol="7" mbosetid="linkdocsprops"	mboattribute="changedate"			displaytype="DATETIME" />
	</psdi:grid>

<%--
	<psdi:grid id="grid3" colwidths="150,100,100,200,100,120,180" left="16" form="mainForm"  title="DMS Document Properties" border="true" >
		<psdi:textinput label="DMS Name:" 			gridrow="1" gridcol="2" mbosetid="linkdocsprops"		mboattribute="dmsname"	 size="30"	displaytype="DESCRIPTION" />
		<psdi:textinput label="DMS Parameter 3:"	gridrow="1" gridcol="7" mbosetid="linkdocsprops"		mboattribute="urlparam3" size="8"	displaytype="DEFAULT" />
		<psdi:textinput label="DMS Parameter 1:"	gridrow="2" gridcol="2" mbosetid="linkdocsprops"		mboattribute="urlparam1" size="32"	displaytype="DEFAULT" />
		<psdi:textinput label="DMS Parameter 4:"	gridrow="2" gridcol="7" mbosetid="linkdocsprops"		mboattribute="urlparam4" size="8"	displaytype="DEFAULT" />
		<psdi:textinput label="DMS Parameter 2:"	gridrow="3" gridcol="2" mbosetid="linkdocsprops"		mboattribute="urlparam2" size="32"	displaytype="DEFAULT" />
		<psdi:textinput label="DMS Parameter 5:"	gridrow="3" gridcol="7" mbosetid="linkdocsprops"		mboattribute="urlparam5" size="8"	displaytype="DEFAULT" />	
	</psdi:grid> -->
--%>

	<psdi:grid id="buttongrid1" buttons="3" top="30" form="mainForm">
		<psdi:button text="OK" name="save" default="true"/>
		<psdi:button text="Cancel" name="cancel"/>
		<psdi:button text="Detach" name="delete"/>
	</psdi:grid>

</psdi:grid>
</psdi:tabbody>

<psdi:tabbody tabgroup="linkproperties" tabid="otherlinks">
<psdi:grid id="grid1"  left="17" vspacing="0" border="true">
	<br>

      <psdi:table id="linkdocs_table"
            mbosetid="whereused"
            tabletype="dataonly"
            rowsperpage="14"
            form="mainForm">

            <psdi:tablebody norowmsg="No data found.">
	            <psdi:columndefinition description="Application"  		dataattribute="keytable"/>
	            <psdi:columndefinition description="ID"			  		dataattribute="keyvalue"/>
	            <psdi:columndefinition description="Document Folder"    dataattribute="doctype"/>
            </psdi:tablebody>

      </psdi:table>

      <psdi:grid id="buttongrid1" buttons="2" form="mainForm">
			<psdi:button text="OK" name="save" default="true"/>
			<psdi:button text="Cancel" name="cancel"/>
      </psdi:grid>

</psdi:grid>
</psdi:tabbody>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\common\linkdocs\linkproperties.jsp. -->
