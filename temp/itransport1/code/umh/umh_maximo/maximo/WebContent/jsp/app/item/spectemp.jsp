<!-- begin jsp\app\item\spectemp.jsp. -->
<%--
*********************************************************************************************************
Name: spectemp.jsp


This page is used to  Associate Specification Template of an item. This is an action item in the Item app.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<%-- spectemp  bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="LINKCLASSSPEC" actionset="true" />

<psdi:dialogtitle title="Associate Specification Template" />
<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>

<head>
	<title>MAXIMO - Item Master - Associate Specification Template </title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="spectemp.jsp">
<!-- Search Grid 1 -->
	<psdi:grid id="grid2"   colwidths="150,150,680"	border="true"  form="mainForm" left="15" vspacing="-10">
			<psdi:textinput label="Item:" 		gridrow="1" gridcol="2" mboattribute="itemnum"			mbosetid="rec"	menutype="item"/>
			<psdi:textinput title="Item Description"	gridrow="1" gridcol="3" mboattribute="description"		mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc" readonly="true" longdescreadonly="true" />
	</psdi:grid>

      <psdi:grid id="grid3" colwidths="150,150,680" border="true" form="mainForm" gridpadding="15" left="15" vspacing="-10">
            <psdi:textinput label="Classification :" 	gridrow="1" gridcol="2" mboattribute="l1classificationid"		mbosetid="virtualset" lookup="assetclass"/>
            <psdi:textinput title="L1Description:" 		gridrow="1" gridcol="3" mboattribute="l1description"	mbosetid="virtualset"	displaytype="DESCRIPTION"  />
            <psdi:textinput label="Subclassification:" 	gridrow="2" gridcol="2" mboattribute="l2classificationid"		mbosetid="virtualset" lookup="assetclass"/>
            <psdi:textinput title="L2 Description:" 	gridrow="2" gridcol="3" mboattribute="l2description"	mbosetid="virtualset"	displaytype="DESCRIPTION"  />

            <psdi:grid id="grid4" buttons="2"   form="mainForm" top="50">
                  <psdi:button text="OK" 		name="ok" default="true" clickmessage="Specification Template Associated."/>
                  <psdi:button text="Cancel" 	name="cancel" />
            </psdi:grid>
      </psdi:grid>

</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\item\spectemp.jsp. -->